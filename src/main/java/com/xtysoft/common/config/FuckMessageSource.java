package com.xtysoft.common.config;

import lombok.extern.slf4j.Slf4j;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

@Slf4j
public class FuckMessageSource {

    // 用于存储每个请求的语言信息
    private static ThreadLocal<Locale> currentLocale = ThreadLocal.withInitial(() -> Locale.US);
    // 使用 HashMap 存储不同语言的消息
    private static Map<String, Properties> messagesMap = new HashMap<>();

    static {
        // 默认加载英语
        loadMessages(Locale.US);
    }

    // 根据当前线程的 Locale 加载对应的语言文件
    public static void loadMessages(Locale locale) {
        String languageKey = locale.getLanguage() + "_" + locale.getCountry();
        if (!messagesMap.containsKey(languageKey)) {
            // 如果缓存中没有该语言的消息文件，则加载
            String fileName = "messages/messages_" + locale.getLanguage() + "_" + locale.getCountry() + ".properties";
            try  {
                InputStream input = FuckMessageSource.class.getClassLoader().getResourceAsStream(fileName);

                Properties properties = new Properties();
                if (input != null) {
                    InputStreamReader reader = new InputStreamReader(input, StandardCharsets.UTF_8);

                    properties.load(reader);
                    messagesMap.put(languageKey, properties);  // 缓存加载的语言文件
                } else {
                    // 如果没有找到该语言文件，默认加载英语
                    fileName = "messages/messages_en_US.properties";
                    input = FuckMessageSource.class.getClassLoader().getResourceAsStream(fileName);
                    if (input != null) {
                        properties.load(input);
                        messagesMap.put("en_US", properties);  // 缓存默认英语文件
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    // 获取当前请求的消息
    public static String getMessage(String code) {
        // 获取当前线程的语言
        Locale locale = currentLocale.get();
        loadMessages(locale);
        String locateString = locale.getLanguage() + "_" + locale.getCountry();
        Properties properties = messagesMap.get(locateString);

        if (properties != null) {
            return properties.getProperty(code, "未取得消息:" + code); // 返回对应的消息，若找不到则返回 code
        }
        return "未找到模版["+locateString+"]且未取得消息:" +code; // 如果找不到，返回代码本身
    }

    // 根据请求头设置语言
    public static void setLocaleFromHeader(String languageHeader) {
        Locale locale = getLocaleFromHeader(languageHeader);
        currentLocale.set(locale); // 设置当前线程的 Locale
    }

    // 从请求头解析 Locale
    private static Locale getLocaleFromHeader(String languageHeader) {
        if (languageHeader != null && !languageHeader.isEmpty()) {
            // 分割多个语言选项，按逗号分隔
            String[] parts = languageHeader.split(",");
            for (String part : parts) {
                // 去掉优先级参数，如 q=0.9
                String langPart = part.split(";")[0].trim();
                // 检查格式是否为 "language-country" 或 "language"
                String[] langCountry = langPart.split("-");
                if (langCountry.length == 2) {
                    // 返回对应的 Locale 对象，正确的格式是 language, country
                    return new Locale(langCountry[0], langCountry[1]);
                } else if (langCountry.length == 1) {
                    // 如果只有语言部分，地区使用默认值
                    return new Locale(langCountry[0]);
                }
            }
        }
        return Locale.US; // 默认使用美国英语
    }


}
