package com.pcy.service;

import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.dto.UserScoreDTO;
import com.pcy.entity.UserScore;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.vo.UserCoreVO;
import org.springframework.web.bind.annotation.RequestBody;

public interface UserScoreService {
    Result userInScore(UserScoreDTO userScoreDTO);

    PageResult pageQuery(AdminPageQueryDTO adminPageQueryDTO);

    void deleteById(Integer id);

    UserCoreVO getById(Integer id);
}
