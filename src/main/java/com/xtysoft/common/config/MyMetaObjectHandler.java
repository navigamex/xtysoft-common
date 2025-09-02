package com.xtysoft.common.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;


@Component
@Slf4j
public class MyMetaObjectHandler implements MetaObjectHandler {


	private static final ArrayList<String> insertFillFieldList = new ArrayList<String>() {{
		add("createdAt");
	}};
	private static final ArrayList<String> updateFillFieldList = new ArrayList<String>() {{
 		add("updatedAt");
	}};





	@Override
	public void insertFill(MetaObject metaObject) {
		// 检查 "createdAt" 字段是否已存在，如果不存在则设置当前时间
//		if (metaObject.hasSetter("createdAt")) {
//			metaObject.setValue("createdAt", LocalDateTime.now());
//		}
//
//// 检查 "updatedAt" 字段是否已存在，如果不存在则设置当前时间
//		if (metaObject.hasSetter("updatedAt")) {
//			metaObject.setValue("updatedAt", LocalDateTime.now());
//		}

		this.strictInsertFill(metaObject, "createdAt", LocalDateTime.class, LocalDateTime.now());
		this.strictInsertFill(metaObject, "updatedAt", LocalDateTime.class, LocalDateTime.now());

//		HashMap<String, Object> fillValueMap = getFillValueMap();  // 获取填充值的映射
//
//		insertFillFieldList.forEach(field -> {
//			if (metaObject.hasSetter(field)) {
//				Object value = fillValueMap.get(field);  // 获取对应字段的填充值
//				if (value != null) {
//					if (value instanceof String) {
//						strictInsertFill(metaObject, field, String.class, (String) value);
//					} else if (value instanceof Integer) {
//						strictInsertFill(metaObject, field, Integer.class, (Integer) value);
//					} else if (value instanceof LocalDateTime) {
//						strictInsertFill(metaObject, field, LocalDateTime.class, (LocalDateTime) value);
//					}
//				}
//			}
//		});
	}
	private HashMap<String, Object> getFillValueMap() {
		HashMap<String, Object> fillValue = new HashMap<String, Object>() {{
			put("createdAt", LocalDateTime.now());  // 使用 LocalDateTime 类型
			put("updatedAt", LocalDateTime.now());  // 使用 LocalDateTime 类型
			put("deleted", 0);  // 使用 Integer 类型
		}};
		return fillValue;
	}


	@Override
	public void updateFill(MetaObject metaObject) {
		this.strictInsertFill(metaObject, "createdAt", LocalDateTime.class, LocalDateTime.now());
		this.strictInsertFill(metaObject, "updatedAt", LocalDateTime.class, LocalDateTime.now());

//		HashMap<String, Class<?>> fillType = new HashMap<>();//  如果需要其它类型的支持 加进来并在循环中加判断
//		HashMap<String, Object> fillValueMap = getFillValueMap();  // 获取填充值的映射
//		updateFillFieldList.forEach(field -> {
//			Object value = fillValueMap.get(field);  // 获取对应字段的填充值
//
//			if (value instanceof String) {
//				strictInsertFill(metaObject, field, String.class, (String) value);
//			} else if (value instanceof Integer) {
//				strictInsertFill(metaObject, field, Integer.class, (Integer) value);
//			} else if (value instanceof LocalDateTime) {
//				strictInsertFill(metaObject, field, LocalDateTime.class, (LocalDateTime) value);
//			}
//		});


	}

}
