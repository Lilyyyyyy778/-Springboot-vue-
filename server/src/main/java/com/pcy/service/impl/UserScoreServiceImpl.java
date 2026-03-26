package com.pcy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.pcy.context.BaseContext;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.dto.UserScoreDTO;
import com.pcy.entity.User;
import com.pcy.entity.UserScore;
import com.pcy.mapper.UserScoreMapper;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.UserScoreService;
import com.pcy.vo.UserCoreVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Service
public class UserScoreServiceImpl implements UserScoreService {

    @Autowired
    UserScoreMapper userScoreMapper;

    @Override
    public Result userInScore(UserScoreDTO userScoreDTO) {
        Long te_id = BaseContext.getCurrentId();
        LocalDateTime localDate = LocalDateTime.now();
        UserScore userScore = new UserScore();
        BeanUtils.copyProperties(userScoreDTO, userScore);
        userScore.setTeId(te_id.intValue());
        userScore.setTime(localDate);
        userScoreMapper.userInScore(userScore);
        return Result.success();
    }

    @Override
    public PageResult pageQuery(AdminPageQueryDTO adminPageQueryDTO) {
        //PageHelper插件
        //开始分页查询
        PageHelper.startPage(adminPageQueryDTO.getPage(),adminPageQueryDTO.getPageSize());
        Page<UserCoreVO> page = userScoreMapper.pageQuery(adminPageQueryDTO);
        long total = page.getTotal();
        List<UserCoreVO> records = page.getResult();
        return new PageResult(total,records);
    }

    @Override
    public void deleteById(Integer id) {
        userScoreMapper.deleteById(id);
    }

    @Override
    public UserCoreVO getById(Integer id) {
        UserCoreVO userCoreVO = userScoreMapper.getById(id);

        return userCoreVO;
    }
}
