package com.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.common.Category;
import com.entity.KyuBluMst;
import com.response.CodeMstRepository;
import com.response.KyuBluMstRepository;

@Service
public class MstService {

	@Autowired
	CodeMstRepository codeMstRepository;
	@Autowired
	KyuBluMstRepository kyuBluMstRepository;

	//code_mst取得结果list
	private static final List<Category> CATEGORY = Arrays.asList(Category.CHENGSHI,Category.GONGSI,Category.FANGSHI);
	//dyu_blu_mst取得结果list
	private static final List<Category> KYUBLU = Arrays.asList(Category.GUOJIA,Category.MINGSHENG);

	/**
	 * 从mst表中取值，利用取得的值进行逻辑处理
	 */
	public List<Map<?,?>> getMst() {
		//mst情报取得
		//code_mst表取值
		Map<Category,Map<String,String>> codeMstMap = codeMstRepository.getCodeMstMap(CATEGORY);
		//kyu_blu_mst取值
		Map<Category,Map<String,KyuBluMst>> kyuBluMstMap = kyuBluMstRepository.getKyuBluMstMap(KYUBLU);

		//逻辑代码
		List<Map<?,?>> listMap = new ArrayList<Map<?,?>>();
		listMap.add(codeMstMap);
		listMap.add(kyuBluMstMap);
		return listMap;
	}
}
