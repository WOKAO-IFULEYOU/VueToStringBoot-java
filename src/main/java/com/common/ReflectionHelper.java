package com.common;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import com.model.Message;


/**
 *
 * リフレクションヘルパークラス。
 *
 * @author saitok540
 * @version 1.00 2018/06/29
 *
 */
@Component
public class ReflectionHelper {

	/** getter呼び出し用接頭語 */
	private static final String METHOD_NAME_PARTS_GET = "get";
	/** setter呼び出し用接頭語 */
	private static final String METHOD_NAME_PARTS_SET = "set";
	/** 新規追加時用作成日 */
	private static final String FIELD_NAME_CREATE_DATE = "createDate";
	/** 新規追加時用作成者 */
	private static final String FIELD_NAME_CREATE_USER = "createUser";
	/** 新規追加時用更新日 */
	private static final String FIELD_NAME_UPDATE_DATE = "updateDate";
	/** 新規追加時用更新者 */
	private static final String FIELD_NAME_UPDATE_USER = "updateUser";

	/**
	 *
	 * trn系のEntityからhisのEntityを生成する
	 *
	 */
	public <T> T buildHis(T hisObj, Object trnObj, Map<String, Object> updMap, List<String> cols) {
		cols.forEach(col -> {
			try {
				String cameled = CaseUtils.snakeToCamel(col);
				Class<?> hisClass = hisObj.getClass();
				List<String> fieldNames = getFieldNames(hisClass);
				Field hisField = fieldNames.contains(cameled) ? hisClass.getDeclaredField(cameled)
						: hisClass.getSuperclass().getDeclaredField(cameled);
				hisField.setAccessible(true);
				if (updMap.containsKey(col)) {
					hisField.set(hisObj, updMap.get(col));
					return;
				}
				Field trnField = fieldNames.contains(cameled) ? trnObj.getClass().getDeclaredField(cameled)
						: trnObj.getClass().getSuperclass().getDeclaredField(cameled);
				trnField.setAccessible(true);
				hisField.set(hisObj, trnField.get(trnObj));
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		});

		return hisObj;
	}

	public <T> T buildByMap(T target, Map<String, Object> editedMap) {
		editedMap.forEach((key, value) -> {
			try {
				String cameled = CaseUtils.snakeToCamel(key);
				Class<?> targetClass = target.getClass();
				List<String> fieldNames = getFieldNames(targetClass);
				Field targetField = fieldNames.contains(cameled) ? targetClass.getDeclaredField(cameled)
						: targetClass.getSuperclass().getDeclaredField(cameled);
				targetField.setAccessible(true);
				if (editedMap.containsKey(key)) {
					targetField.set(target, value);
				}
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		});
		return target;
	}

	/**
	 *
	 * StringでNull項目があるDtoを空文字に変換し再構築
	 *
	 */
	public <T> T buildNullToEmpty(T dto) {
		if (dto == null) {
			return null;
		}
		for (Field field : ArrayUtils.addAll(dto.getClass().getDeclaredFields(),
				dto.getClass().getSuperclass().getDeclaredFields())) {
			if (!field.getType().isAssignableFrom(String.class)) {
				continue;
			}
			field.setAccessible(true);
			try {
				String value = (String)field.get(dto);
				if (Objects.isNull(value)) {
					field.set(dto, "");
				}
			} catch (IllegalArgumentException | IllegalAccessException e) {
				throw new RuntimeException(e);
			}
		}
		return dto;
	}

	/**
	 *
	 * Stringで空文字項目があるDtoをNullに変換し再構築
	 *
	 */
	public <T> T buildEmptyToNull(T dto) {
		if (dto == null) {
			return null;
		}
		for (Field field : ArrayUtils.addAll(dto.getClass().getDeclaredFields(),
				dto.getClass().getSuperclass().getDeclaredFields())) {
			if (!field.getType().isAssignableFrom(String.class)) {
				continue;
			}
			field.setAccessible(true);
			try {
				String value = (String)field.get(dto);
				if (StringUtils.isEmpty(value)) {
					field.set(dto, null);
				}
			} catch (IllegalArgumentException | IllegalAccessException e) {
				throw new RuntimeException(e);
			}
		}
		return dto;
	}

	/**
	 *
	 * 各エンティティクラス名から、対応するカラムリストを取得する。
	 *
	 * @param entityTblClassName テーブルクラス名
	 * @return columnNames カラム名リスト
	 */
	public List<String> getColumnNames(String entityTblClassName) {
		Class<?> clazz;
		try {
			clazz = Class.forName(entityTblClassName);
		} catch (ClassNotFoundException e) {
			throw new RuntimeException(e);
		}
		return getFieldNamesIncludeSuper(clazz).stream().map(name -> CaseUtils.camelToSnake(name))
				.collect(Collectors.toList());
	}

	private List<String> getFieldNamesIncludeSuper(Class<?> clazz) {
		List<String> result = new ArrayList<>();
		boolean superClassFlg = true;
		do {
			result.addAll(Stream.of(clazz.getDeclaredFields())
					.map(Field::getName)
					.collect(Collectors.toList()));
			if (Objects.nonNull(clazz.getSuperclass())) {
				clazz = clazz.getSuperclass();
			} else {
				superClassFlg = false;
			}
		} while (superClassFlg);
		return result;
	}

	private List<String> getFieldNames(Class<?> clazz) {
		return Stream.of(clazz.getDeclaredFields())
				.map(Field::getName)
				.collect(Collectors.toList());
	}

	/**
	 * エンティティのリストをPKでマッピング、<br />
	 * NULL以外のもののみ移送<br />
	 * ※注意：自動生成のEntityリストのみ対象とすること
	 *
	 * @param source コピー元
	 * @param target コピー先
	 */
	public void copyEntityList(List<?> source, List<?> target) {
		copyEntityList(source, target, null);
	}

	/**
	 * エンティティのリストをPKでマッピング、<br />
	 * NULL以外のもののみ移送<br />
	 * ※注意：自動生成のEntityリストのみ対象とすること
	 *
	 * @param source コピー元
	 * @param target コピー先
	 * @param nullCopyFilelds nullの場合もコピーするフィールド。空の場合null項目はスルー
	 */
	public void copyEntityList(List<?> source, List<?> target, List<String> nullCopyFilelds) {
		try {
			// どちらかが空なら何もしない
			if (CollectionUtils.isEmpty(source) || CollectionUtils.isEmpty(target)) {
				return;
			}

			// スーパークラスのフィールド取得
			Field[] superField = source.get(0).getClass().getSuperclass().getDeclaredFields();

			// コピー先単位でループ
			for (Object targetObj : target) {

				// コピー元はマッピングして取得
				Object sourceObj = sourceMapping(superField, targetObj, source);
				// 一致するものが無かった場合、何もしない
				if (sourceObj == null) {
					continue;
				}

				// 全項目移送
				for (Field field : targetObj.getClass().getDeclaredFields()) {
					// ゲッター名
					String getterName = createGetter(field.getName());
					// セッター名
					String setterName = createSetter(field.getName());

					// コピー元の値取得
					Object sourceVal = sourceObj.getClass().getMethod(getterName).invoke(sourceObj);

					// 日付型は何もしない
					if (field.getType() == Date.class) {
						continue;
					}

					// nullCopyFileldsが空かつコピー元の値がNULLの場合スキップ
					if (sourceVal == null && CollectionUtils.isEmpty(nullCopyFilelds)) {
						continue;
					}
					// nullCopyFileldsに非存在かつコピー元の値がNULLの場合スキップ
					if (sourceVal == null && !nullCopyFilelds.contains(field.getName())) {
						continue;
					}

					// コピー元⇒コピー先
					targetObj.getClass().getMethod(setterName, field.getType()).invoke(targetObj, sourceVal);
				}

			}
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			// 発生しない想定
			throw new ApplicationException(new Message("E_UI_SP9002"));
		}
	}

	/**
	 * エンティティのリストから、マッピング不可のものを除外<br />
	 * targetからsourceに非存在、targetに存在のものを除外したリストを返却<br />
	 * ※注意：自動生成のEntityリストのみ対象とすること
	 *
	 * @param source
	 * @param target
	 */
	@SuppressWarnings("unchecked")
	public void exclusionEntityList(List source, List target) {
		try {
			// targetが空なら何もしない
			if (CollectionUtils.isEmpty(target)) {
				return;
			}
			// sourceが空ならtarget全削除
			if (CollectionUtils.isEmpty(source)) {
				target.clear();
				return;
			}

			// スーパークラスのフィールド取得
			Field[] superField = target.get(0).getClass().getSuperclass().getDeclaredFields();

			// target単位でループ
			Iterator iterator = target.iterator();
			while (iterator.hasNext()) {

				// コピー元はマッピングして取得
				Object sourceObj = sourceMapping(superField, iterator.next(), source);
				// 一致するものが無かった場合要素削除
				if (sourceObj == null) {
					iterator.remove();
				}
			}
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			// 発生しない想定
			throw new ApplicationException(new Message("E_UI_SP9002"));
		}
	}

	/**
	 * スーパークラスのフィールドでコピー先、コピー元をマッピング
	 *
	 * @param superField スーパークラスのフィールド
	 * @param targetObj コピー先のObject
	 * @param source コピー元のList(Entityのリスト)
	 * @return マッピングできたObject
	 * @throws NoSuchMethodException
	 * @throws IllegalAccessException
	 * @throws InvocationTargetException
	 */
	private Object sourceMapping(Field[] superField, Object targetObj, List<?> source)
			throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		// コピー元でループ
		for (Object sourceObj : source) {

			// 完全一致か制御するフラグ
			boolean match = true;

			// スーパークラスのフィールドでループ
			for (Field field : superField) {
				String fieldName = field.getName();
				// フィールド名よりゲッター名取得
				String getterName = createGetter(fieldName);

				// 値取得
				Object targetValue = targetObj.getClass().getMethod(getterName).invoke(targetObj);
				Object sourceValue = sourceObj.getClass().getMethod(getterName).invoke(sourceObj);
				// 比較
				if (targetValue == null || sourceValue == null || !targetValue.equals(sourceValue)) {
					// 不一致が一つでもあればフラグ変更、繰り返し中断
					match = false;
					break;
				}
			}

			// PK項目が全て一致していたら返却
			if (match) {
				return sourceObj;
			}

		}

		return null;
	}

	/**
	 * オブジェクトのディープコピー返却<br />
	 *
	 * @param source コピー元
	 * @return target
	 */
	public Object deepCopy(Object source) {
		Object target = null;
		try {
			// nullなら何もしない
			if (source == null) {
				return null;
			}

			// コピー元
			Class sourceClass = source.getClass();

			// コピー先
			target = sourceClass.newInstance();

			// 全フィールド取得
			ArrayList<Field> fields = new ArrayList<>();
			fields.addAll(Arrays.asList(sourceClass.getDeclaredFields()));
			if (sourceClass.getSuperclass() != null) {
				fields.addAll(Arrays.asList(sourceClass.getSuperclass().getDeclaredFields()));
			}

			// 全フィールドでループ
			for (Field field : fields) {
				// ゲッター名
				String getterName = createGetter(field.getName());
				// セッター名
				String setterName = createSetter(field.getName());

				// コピー元の値取得
				Object value = sourceClass.getMethod(getterName).invoke(source);

				// コピー元の値がNULLの場合スキップ
				if (value == null) {
					continue;
				}
				// コピー元⇒コピー先
				target.getClass().getMethod(setterName, value.getClass()).invoke(target, value);
			}
		} catch (InstantiationException | NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			// 発生しない想定
			throw new ApplicationException(new Message("E_UI_SP9002"));
		}
		return target;
	}

	/**
	 * モデルを<フィールド名：値(文字列型)>のMapに変換する。
	 *
	 * @param obj モデル
	 * @return Map<フィールド名：値>
	 */
	public Map<String, String> modelToMap(Object obj) {
		Map<String, String> result = new HashMap<>();
		if (obj == null) {
			return result;
		}
		try {
			// 全フィールドを取得、繰り返し
			Field[] fields = obj.getClass().getDeclaredFields();
			for (Field field : fields) {
				// ゲッター名
				String getterName = createGetter(field.getName());

				// key名
				String keyName = field.getName();

				// 値
				String strVal = null;
				Object objVal = obj.getClass().getMethod(getterName).invoke(obj);
				if (objVal != null) {
					// フィールドの型によって分岐
					if (field.getType().isAssignableFrom(String.class)) {
						strVal = (String)objVal;
					} else if (field.getType().isAssignableFrom(Integer.class)) {
						Integer intVal = (Integer)objVal;
						strVal = intVal.toString();
					} else if (field.getType().isAssignableFrom(BigDecimal.class)) {
						BigDecimal decimalVal = (BigDecimal)objVal;
						strVal = decimalVal.toString();
					}
				}
				// 結果に格納
				result.put(keyName, strVal);
			}
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			// 発生しない想定
			throw new ApplicationException(new Message("E_UI_SP9002"));
		}
		return result;
	}

	/**
	 * モデルのリストを<フィールド名：値(文字列型)>のMapのリストに変換する。
	 *
	 * @param list リスト
	 * @return List<Map<フィールド名：値>>
	 */
	public List<Map<String, String>> modelToMapList(List<?> list) {
		if (CollectionUtils.isEmpty(list)) {
			return Collections.emptyList();
		}

		return list.stream().map(model -> modelToMap(model))
				.collect(Collectors.toList());
	}

	/**
	 * ゲッター名取得
	 *
	 * @param fieldName 項目名
	 * @return ゲッター名
	 */
	public String createGetter(String fieldName) {
		// NULLもしくは空時は何もしない(発生しない想定)
		if (StringUtils.isEmpty(fieldName)) {
			return fieldName;
		}

		// フィールド名よりセッター名取得
		Pattern p = Pattern.compile("^.[A-Z]");
		// 先頭2文字めが小文字大文字のとき、なにもしない
		if (!p.matcher(fieldName).find()) {
			fieldName = fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
		}
		return METHOD_NAME_PARTS_GET + fieldName;
	}

	/**
	 * セッター名取得
	 *
	 * @param fieldName 項目名
	 * @return セッター名
	 */
	public String createSetter(String fieldName) {
		// NULLもしくは空時は何もしない(発生しない想定)
		if (StringUtils.isEmpty(fieldName)) {
			return fieldName;
		}

		// フィールド名よりセッター名取得
		Pattern p = Pattern.compile("^.[A-Z]");
		// 先頭2文字めが小文字大文字のとき、なにもしない
		if (!p.matcher(fieldName).find()) {
			fieldName = fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
		}
		return METHOD_NAME_PARTS_SET + fieldName;
	}

	/**
	 * 既存レコードなし、新規レコード作成時の更新用レコード作成
	 *
	 * @param source コピー元
	 * @param target コピー先
	 * @param user 作成・更新ユーザ
	 * @return 更新用レコード
	 */
	@SuppressWarnings("unchecked")
	public void createEntityList(List source, List target, String user) {
		try {
			if (CollectionUtils.isEmpty(source)) {
				return;
			}
			// スーパークラスのフィールド取得
			Field[] superField = source.get(0).getClass().getSuperclass().getDeclaredFields();

			// コピー元単位でループ
			for (Object sourceObj : source) {

				// コピー元はマッピングして取得
				Object targetObj = sourceMapping(superField, sourceObj, target);
				// 一致するものがあった場合、何もしない
				if (targetObj != null) {
					continue;
				}
				// 全項目移送
				for (Field field : sourceObj.getClass().getDeclaredFields()) {
					// フィールド名
					String fieldName = field.getName();
					// メソッド名
					String getterName = createGetter(fieldName);
					// セッター名
					String setterName = createSetter(fieldName);

					// コピー元の値取得
					Object sourceVal = sourceObj.getClass().getMethod(getterName).invoke(sourceObj);

					// コピー元の値がNULLの場合スキップ
					// ※固定値は別
					if (sourceVal == null) {
						if (FIELD_NAME_CREATE_DATE.equals(fieldName) || FIELD_NAME_UPDATE_DATE.equals(fieldName)) {
							// 作成・更新日
							sourceVal = new Date();
						} else if (FIELD_NAME_CREATE_USER.equals(fieldName) || FIELD_NAME_UPDATE_USER.equals(fieldName)) {
							// 作成・更新者
							sourceVal = user;
						} else {
							// その他
							continue;
						}
					}

					// コピー元⇒コピー先
					sourceObj.getClass().getMethod(setterName, sourceVal.getClass()).invoke(sourceObj, sourceVal);

				}
				target.add(sourceObj);
			}
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			// 発生しない想定
			throw new ApplicationException(new Message("E_UI_SP9002"));
		}
	}

	/**
	 * フィールド名を全て取得、リストで返却する。<br />
	 * RequiredFieldの設定値含むかたちで返却
	 *
	 * @param obj
	 * @return fieldNames フィールド名一覧
	 */
	public List<String> getFieldNamesWithRequired(Class clazz) {
		// 返却値
		List<String> fieldNames = new ArrayList<>();

		Field[] fields = ArrayUtils.addAll(clazz.getDeclaredFields(),
				clazz.getSuperclass().getDeclaredFields());

		for (Field field : fields) {
			// フィールド名をリストに追加
			fieldNames.add(field.getName());

			// RequiredField付与時は設定値も追加
			RequiredField requiredField = field.getAnnotation(RequiredField.class);
			if (requiredField != null) {
				fieldNames.add(CaseUtils.snakeToCamel(requiredField.value()));
			}
		}
		return fieldNames;
	}
}
