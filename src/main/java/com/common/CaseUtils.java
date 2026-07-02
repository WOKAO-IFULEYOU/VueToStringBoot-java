package com.common;

import org.apache.commons.lang3.StringUtils;

/**
 * 命名规则的变换
 * @author ousa
 *
 */
public class CaseUtils {

	/**
	 * キャメルケース → スネークケース
	 * 驼峰->下划线
	 * TestDemo -> test_demo
	 * @param camel
	 * @return
	 */
	public static String camelToSnake(String camel){
		if(StringUtils.isEmpty(camel)) {
			return camel;
		}
		StringBuilder sb = new StringBuilder(camel.length() + camel.length());
		for(int i = 0;i<camel.length();i++) {
			char c = camel.charAt(i);
			if(Character.isUpperCase(c)) {
				sb.append(sb.length()!=0?'_':"")
				.append(Character.toLowerCase(c));
			}else {
				sb.append(Character.toLowerCase(c));
			}
		}
		return sb.toString();
	}

	/**
	 * スネークケース → キャメルケース
	 * 下划线->驼峰
	 * test_dame -> testDame
	 * @param camel
	 * @return
	 */
	public static String snakeToCamel(String snake){
		if(StringUtils.isEmpty(snake)) {
			return snake;
		}
		StringBuilder sb = new StringBuilder(snake.length() + snake.length());
		for(int i = 0;i<snake.length();i++) {
			char c = snake.charAt(i);
			if(c=='_') {
				sb.append((i+1)<snake.length()?Character.toUpperCase(snake.charAt(++i)):"");
			}else {
				sb.append(Character.toLowerCase(c));
			}
		}
		return sb.toString();
	}
}
