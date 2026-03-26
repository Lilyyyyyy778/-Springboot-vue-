package com.pcy.mapper;

import com.github.pagehelper.Page;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.entity.UserScore;
import com.pcy.vo.UserCoreVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserScoreMapper {
    void userInScore(UserScore userScore);

    Page<UserCoreVO> pageQuery(AdminPageQueryDTO adminPageQueryDTO);

    @Delete("delete from user_score where id = #{id}")
    void deleteById(Integer id);

    UserCoreVO getById(Integer id);
}
