package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.common.WebResponse;
import com.entity.Test;
import com.service.MstService;
import com.service.UserService;

@RestController
public class DemoController {

	@Autowired
	UserService userService;
	@Autowired
	MstService mstService;

	@RequestMapping(value="/spring_demo" /* ,method=RequestMethod.POST */)
//	使用过滤器来实现跨域请求问题，所以下边注释的方法，可以用过滤器来实现。
//	@CrossOrigin("http://localhost:8080")
	public WebResponse<Test> getWebTestResponse(@RequestParam("id") int id){

		WebResponse<Test>  webResponse = new WebResponse<Test> ();
		webResponse.setTestEntity(userService.getUser(id));

		return webResponse;
	}
}
