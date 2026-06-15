package org.example.cloud.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.example.cloud.demo.entity.Resident;

@Mapper//是一个 Mapper 接口，需要交给 MyBatis 管理
public interface ResidentMapper extends BaseMapper<Resident> {
}
