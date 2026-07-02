package com.response;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.common.Category;
import com.common.Consts;
import com.entity.KyuBluMst;
import com.entity.KyuBluMstExample;
import com.mapper.KyuBluMstMapper;

/**
 * kyu_blu_mst表用Repository
 * map做成
 * @author ousa
 *
 */
@Repository
public class KyuBluMstRepository {
	@Autowired
	KyuBluMstMapper kyuBluMstMapper;

	/**
	 * kyu_blu_mst用map做成
	 * @param cates
	 * @return
	 */
	public Map<Category,Map<String,KyuBluMst>> getKyuBluMstMap(List<Category> cates){
		List<KyuBluMst> kyuBluMstList = getKyuBluMstList(cates);
		Map<Category,Map<String,KyuBluMst>> codeMap = new HashMap<>();
		for(Category category : cates) {
			Map<String,KyuBluMst> st = new HashMap<>();
			//取得的数据形式整形
			for(KyuBluMst cm : kyuBluMstList) {
				if(category.getCode().equals(cm.getCategoryCd())) {
					st.put(cm.getKey1(),cm);
				}
			}
			codeMap.put(category, st);
		}
		return codeMap;
	}
	public List<KyuBluMst> getKyuBluMstList(List<Category> cates){
		List<String> cacds = getCodes(cates);
		KyuBluMstExample param = new KyuBluMstExample();
		param.createCriteria()
		.andCategoryCdIn(cacds)
		.andDeleteFlgEqualTo(Consts.DeleteFlg.ON);

		List<KyuBluMst> codemst = kyuBluMstMapper.selectByExample(param);
		return codemst;
	}
	private List<String> getCodes(List<Category> cates){
		return cates.stream()
				.map(Category::getCode)
				.collect(Collectors.toList());
	}
}
