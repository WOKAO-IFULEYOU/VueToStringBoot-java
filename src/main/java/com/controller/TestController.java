package com.controller;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.common.CaseUtils;
import com.common.Category;
import com.common.ConvertUtils;
import com.entity.TestEntity;
import com.response.UserResponse;
import com.service.MstService;

@RestController
public class TestController {

	@Autowired
	MstService mstService;
	@Autowired
	UserResponse userResponse;

	@RequestMapping(value="/test",method=RequestMethod.POST)
//	使用过滤器来实现跨域请求问题，所以下边注释的方法，可以用过滤器来实现。
//	@CrossOrigin("http://localhost:8080")
	public void test(@RequestParam("id") int id){

		//测试User
		List<TestEntity> listTest = userResponse.getTest(id);
		listTest.forEach(a->System.out.println(a));
		String name = listTest.get(0).getName();
		String xb = listTest.get(0).getXb();
		List<String> ll = new ArrayList<String>();
		ll.add(name);
		ll.add(xb);
		System.out.println(ll);


		//测试mst
		List<Map<?,?>> listMap = mstService.getMst();
		//code_mst表取值
		Map<Category,Map<String,String>> codeMstMap = (Map<Category, Map<String, String>>) listMap.get(0);
		//kyu_blu_mst取值
//		Map<Category,Map<String,KyuBluMst>> kyuBluMstMap = (Map<Category, Map<String, KyuBluMst>>) listMap.get(1);
		Map<String,String> m1 = codeMstMap.get(Category.CHENGSHI);
		String s1 = m1.get("01");
		Map<String,String> m2 = codeMstMap.get(Category.GONGSI);
		String s2 = m2.get("01");
		Map<String,String> m3 = codeMstMap.get(Category.FANGSHI);
		String s3 = m3.get("01");
		List<String> liststr = new ArrayList<String>();
		liststr.add(s1);
		liststr.add(s2);
		liststr.add(s3);
		System.out.println(liststr);


		//测试命名规则变换
		String camel = CaseUtils.camelToSnake("TestDemo");
		String snake = CaseUtils.snakeToCamel("test_dame");
		System.out.println(camel);
		System.out.println(snake);
		System.out.println("----------------------------------");

		//测试ConvertUtils.java中的方法
		System.out.println("->|"+ConvertUtils.toBlank(null)+"|<-");
		System.out.println(ConvertUtils.toNull(""));

		List<String> list = new ArrayList<>();
		list.add("a");
		list.add(null);
		list.add("b");
		list.add("a");
		list.add(null);
		list.add("c");
		System.out.println(list);
		list.forEach(ls->System.out.println(ls));

		List<String> b = list.stream()
				.map(xy -> xy)
				.filter(Objects::nonNull)
				.collect(Collectors.toList());
		System.out.println(b);

		System.out.println(list.contains("a"));
		System.out.println(list.size());
		System.out.println(ConvertUtils.toUniq(list));
		System.out.println(list.size());

		Calendar calendar = Calendar.getInstance();
		Date time = calendar.getTime();
		String format = "YYYY/MM/dd";
		System.out.println(ConvertUtils.parseDateToString(time, format));

		int num = 100;
		System.out.println(ConvertUtils.toString(num).getClass().getName());

		//
	}
}
