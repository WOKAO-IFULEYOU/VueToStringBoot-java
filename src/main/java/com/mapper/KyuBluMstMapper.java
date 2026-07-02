package com.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.entity.KyuBluMst;
import com.entity.KyuBluMstExample;
import com.entity.KyuBluMstKey;

@Mapper
public interface KyuBluMstMapper {
    long countByExample(KyuBluMstExample example);

    int deleteByExample(KyuBluMstExample example);

    int deleteByPrimaryKey(KyuBluMstKey key);

    int insert(KyuBluMst record);

    int insertSelective(KyuBluMst record);

    List<KyuBluMst> selectByExample(KyuBluMstExample example);

    KyuBluMst selectByPrimaryKey(KyuBluMstKey key);

    int updateByExampleSelective(@Param("record") KyuBluMst record, @Param("example") KyuBluMstExample example);

    int updateByExample(@Param("record") KyuBluMst record, @Param("example") KyuBluMstExample example);

    int updateByPrimaryKeySelective(KyuBluMst record);

    int updateByPrimaryKey(KyuBluMst record);
}