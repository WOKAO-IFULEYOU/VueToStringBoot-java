package com.common;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.util.CollectionUtils;

import com.model.Message;

/**
 * 变换用Utils类
 * @author ousa
 *
 */
public class ConvertUtils {
	/**
	 * null 转 空字符串
	 */
	public static String toBlank(String str) {
		if(StringUtils.isEmpty(str)) {
			return "";
		}
		return str;
	}
	/**
	 * 空字符串 转 null
	 */
	public static String toNull(String str) {
		if(StringUtils.isEmpty(str)) {
			return null;
		}
		return str;
	}
	/**
	 * 字符串的List的null排除，排除重复
	 */
	public static List<String> toUniq(List<String> list){
		return list.stream()
				.filter(Objects :: nonNull)
				.distinct()
				.collect(Collectors.toList());
	}
	/**
	 * 日期 转 字符串
	 * 把date型转换成指定形式的字符串
	 */
	public static String parseDateToString(Date date, String format) {
		if(date == null) {
			return "";
		}
		return new SimpleDateFormat(format).format(date);
	}
	/**
	 * 数值 转换 字符串
	 */
	public static String toString(Integer num) {
		if(num == null) {
			return "";
		}
		return num.toString();
	}
	/**
	 * list对象项目重复要素删除
	 */
	public static <T> Predicate <T> distinctBykey(Function<? super T,?> kdyExtractor){
		final Set<Object> seen = new HashSet<>();
		return t -> seen.add(kdyExtractor.apply(t));
	}

	/**
	 * 文字列の日付をDate型に変換
	 *
	 * @param date 文字列の日付
	 * @parma dateFormat の形式
	 * @return Date型の日付
	 */
	public static Date formatDate(String date, DateFormat dateFormat) {

		// Date型変換
		Date formatDate;
		try {
			formatDate = DateUtils.parseDate(date, dateFormat.getCode());
		} catch (ParseException e) {
			throw new ApplicationException(new Message("E_UI_SP9002"));
		}

		return formatDate;
	}

	/**
	 * リストをしきい値毎に分割する
	 * @param list 分割対象のリスト
	 * @param splitNum しきい値
	 * @return splitList 分割後のリスト
	 */
	public static <T> List<List<T>> listSplit(List<T> list , int splitNum){
		if (CollectionUtils.isEmpty(list) || 0 > splitNum) {
			return Collections.emptyList();
		}

		List<List<T>> splitList = new ArrayList<>();
		List<T> valList = new ArrayList<>();
		int totalCount = 1;
		int count = 1;
		for (T val : list) {
			totalCount++;
			count++;
			valList.add(val);
			if (count > splitNum || totalCount > list.size()) {
				splitList.add(valList);
				valList = new ArrayList<>();
				count = 1;
			}
		}
		return splitList;
	}
}
