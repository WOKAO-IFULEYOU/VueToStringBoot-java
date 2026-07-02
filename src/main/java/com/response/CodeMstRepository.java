package com.response;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.common.Category;
import com.common.Consts;
import com.entity.CodeMst;
import com.entity.CodeMstExample;
import com.mapper.CodeMstMapper;

/**
 * code_mst表用Repository
 * map做成
 * @author ousa
 *
 */
@Repository
public class CodeMstRepository {
	@Autowired
	CodeMstMapper codeMstMapper;

	/**
	 * code_mst用map做成
	 * @param cates
	 * @return
	 */
	public Map<Category,Map<String,String>> getCodeMstMap(List<Category> cates){

		List<CodeMst> codeMstList = getCodeMstList(cates);
		Map<Category,Map<String,String>> codeMap = new HashMap<>();
		for(Category category : cates) {
			Map<String,String> st = new HashMap<>();
			//取得的数据code/名称形式整形
			for(CodeMst cm : codeMstList) {
				if(category.getCode().equals(cm.getCategoryCd())) {
					st.put(cm.getCode(), cm.getCodeName());
				}
			}
			codeMap.put(category, st);
		}
		return codeMap;
	}
	public List<CodeMst> getCodeMstList(List<Category> cates){
		List<String> cacds = getCodes(cates);
		CodeMstExample param = new CodeMstExample();
		param.createCriteria()
		.andCategoryCdIn(cacds)
		.andDeleteFlgEqualTo(Consts.DeleteFlg.ON);

		List<CodeMst> codemst = codeMstMapper.selectByExample(param);
		return codemst;
	}
	private List<String> getCodes(List<Category> cates){
		return cates.stream()
				.map(Category::getCode)
				.collect(Collectors.toList());
	}
}
