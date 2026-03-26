package com.pcy.controller.user;

import com.pcy.entity.WebSocketMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import com.alibaba.fastjson.JSON;
import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@ServerEndpoint("/websocket/{userId}")
@Component
@Slf4j
public class ChatEndpoint {

    private Session session;
    private String userId;

    // session集合,存放对应的session
   // private static ConcurrentHashMap<String, Session> sessionPool = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Session> sessionPool = new ConcurrentHashMap<>();

    // 存放当前所有连接的Session
    private static CopyOnWriteArraySet<Session> sessionSet = new CopyOnWriteArraySet<>();

    // 用于存放离线消息
    private static ConcurrentHashMap<String, List<WebSocketMessage>> offlineMessageMap = new ConcurrentHashMap<>();
    /**
     * 建立WebSocket连接
     *
     * @param session
     * @param userId  用户ID
     */
    @OnOpen
    public void onOpen(Session session, @PathParam(value = "userId") String userId) {
        log.info("WebSocket建立连接中,连接用户ID：{}", userId);
        try {
            Session historySession = sessionPool.get(userId);
            // historySession不为空,说明已经有人登陆账号,应该删除登陆的WebSocket对象
            if (historySession != null) {
                // 使用并发集合的remove方法，这里不需要额外同步
                sessionSet.remove(historySession);
                historySession.close();
                sessionPool.remove(userId); // 同时从sessionPool中移除
            }
        } catch (IOException e) {
            log.error("重复登录异常,错误信息：{}", e.getMessage(), e);
        }
        // 建立连接
        this.session=session;
        this.userId = userId;
        sessionSet.add(session);
        sessionPool.put(userId, session);
        //从离线消息队列里面获取消息
        if (offlineMessageMap.containsKey(userId)) {
            List<WebSocketMessage> list = offlineMessageMap.get(userId);
            Iterator<WebSocketMessage> it = list.iterator();
            while (it.hasNext()) {
                WebSocketMessage message = it.next();
                try {
                    // 发送离线消息，并处理可能的异常
                    Boolean success = sendOfflineMessageByUser(JSON.toJSONString(message));
                    if (success) {
                        log.debug("从队列中删除离线消息：{}", message);
                        it.remove();
                    } else {
                        log.warn("发送离线消息失败：{}", message);
                    }
                } catch (Exception e) {
                    log.error("发送离线消息时发生异常：{}", e.getMessage(), e);
                }
            }
            if (list.isEmpty()) {
                offlineMessageMap.remove(userId); // 如果列表为空，从map中移除
            }
        }
        log.info("建立连接完成,当前在线人数为：{}", sessionSet.size());
    }

    /**
     * 发生错误
     *
     * @param throwable e
     */
    @OnError
    public void onError(Throwable throwable) {
        throwable.printStackTrace();
    }

    /**
     * 连接关闭
     */
    @OnClose
    public void onClose() {
        sessionSet.remove(this);
        sessionPool.remove(this.userId);
        log.info("连接断开,当前在线人数为：{}", sessionSet.size());
    }

    /**
     * 接收客户端消息
     *
     * @param message 接收的消息
     */
    @OnMessage
    public void onMessage(String message) {
        log.info("收到客户端发来的消息：{}", message);
        sendMessageByUser(message);
    }

    /**
     * 推送消息到指定用户
     *
     * @param message 发送的消息
     */
    public static Boolean sendMessageByUser(String message) {
        WebSocketMessage msg = JSON.parseObject(message, WebSocketMessage.class);
        log.info("用户ID：" + msg.getToOtherId() + ",推送内容：" + message);
        Session session = sessionPool.get(msg.getToOtherId());
        //判断session是否正常
        if (session == null || !session.isOpen()) {
            log.info("用户ID：" + msg.getToOtherId() + ",离线，放入离线消息队列中");
            if (offlineMessageMap.containsKey(msg.getToOtherId())) {
                List<WebSocketMessage> list = offlineMessageMap.get(msg.getToOtherId());
                // 确保list是一个可修改的列表
                if (!(list instanceof ArrayList)) {
                    list = new ArrayList<>(list);
                    offlineMessageMap.put(msg.getToOtherId(), list); // 更新map中的列表引用
                }
                // 直接使用更新后的引用添加消息，或者确保下面的调用使用的是更新后的列表
                list.add(msg);
                // 这里不需要再次调用offlineMessageMap.put，因为list已经是更新后的引用
            } else {
                // 使用ArrayList来确保列表是可修改的
                offlineMessageMap.put(msg.getToOtherId(), new ArrayList<>(Collections.singletonList(msg)));
            }
        }//发送消息
        else {
            try {
                session.getBasicRemote().sendText(message);
            } catch (IOException e) {
                log.error("推送消息到指定用户发生错误：" + e.getMessage(), e);
                return false;
            }
        }
        return true;
    }

    //发送离线消息
    public static Boolean sendOfflineMessageByUser(String message) {
        WebSocketMessage msg = JSON.parseObject(message, WebSocketMessage.class);
        log.info("用户ID：" + msg.getToOtherId() + ",推送内容：" + message);
        Session session = sessionPool.get(msg.getToOtherId());
        try {
            session.getBasicRemote().sendText(message);
        } catch (IOException e) {
            log.error("推送消息到指定用户发生错误：" + e.getMessage(), e);
            return false;
        }
        return true;
    }

    /**
     * 群发消息
     *
     * @param message 发送的消息
     */
    public static void sendAllMessage(String message) {
        log.info("发送消息：{}", message);
        for (Session session : sessionSet) {
            if (session.isOpen()) { // 确保Session是打开的
                try {
                    session.getBasicRemote().sendText(message);
                } catch (IOException e) {
                    log.error("向用户{}发送消息时发生错误：{}", session.getId(), e.getMessage(), e);
                }
            } else {
                log.debug("Session {} is closed, skipping message delivery.", session.getId());
            }
        }
    }

}
