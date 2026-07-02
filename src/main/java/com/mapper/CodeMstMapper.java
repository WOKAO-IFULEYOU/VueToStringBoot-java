package com.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.entity.CodeMst;
import com.entity.CodeMstExample;
import com.entity.CodeMstKey;

@Mapper
public interface CodeMstMapper {
    long countByExample(CodeMstExample example);

    int deleteByExample(CodeMstExample example);

    int deleteByPrimaryKey(CodeMstKey key);

    int insert(CodeMst record);

    int insertSelective(CodeMst record);

    List<CodeMst> selectByExample(CodeMstExample example);

    CodeMst selectByPrimaryKey(CodeMstKey key);

    int updateByExampleSelective(@Param("record") CodeMst record, @Param("example") CodeMstExample example);

    int updateByExample(@Param("record") CodeMst record, @Param("example") CodeMstExample example);

    int updateByPrimaryKeySelective(CodeMst record);

    int updateByPrimaryKey(CodeMst record);
}