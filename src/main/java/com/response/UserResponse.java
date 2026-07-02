package com.response;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.common.MyResponse;
import com.entity.Test;
import com.entity.TestEntity;
import com.entity.TestExample;
import com.mapper.TestMapper;

@Repository
public class UserResponse {

	@Autowired
	TestMapper testMapper;

	public List<TestEntity> getTest(int id){

		TestExample example = new TestExample();

		//检索时候条件
		List<Integer> age = new ArrayList<>();
		age.add(20);
		age.add(35);
		example.createCriteria()
				.andIdEqualTo(id)
				.andAgeIn(age);
		example.setOrderByClause("ID");

		List<Test> list = testMapper.selectByExample(example);

		List<Test> testList = list.stream().map(
			ls -> MyResponse.buildNullToEmpty(ls))
			.collect(Collectors.toList());

		List<String> ls = testList.stream()
				.map(Test :: getName)
				.collect(Collectors.toList());

		ls.forEach(l->System.out.println(l));

		List<TestEntity> listEntity = testList.stream().map(lsen ->{
			TestEntity testEntity = new TestEntity();
			BeanUtils.copyProperties(lsen, testEntity);
			return testEntity;
		}).collect(Collectors.toList());

		return listEntity;
	}
}
