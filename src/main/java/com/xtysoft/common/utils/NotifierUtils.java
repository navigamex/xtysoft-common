package com.xtysoft.common.utils;

import com.alibaba.fastjson.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class NotifierUtils {

    public static void sendDingWalletMessage(  String message) {
        String webhookUrl = "https://oapi.dingtalk.com/robot/send?access_token=cd8818f272e81fb3aaefff79ce00d4c433a8557453fab9525056fd4248e56953";
        try {
            URL url = new URL(webhookUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            connection.setDoOutput(true);
// 获取当前时间并格式化为标准格式
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

// 将时间戳加到消息前
            String messageWithTimestamp = "[" + timestamp + "] " + message;
            // 创建消息 JSON
            JSONObject json = new JSONObject();
            json.put("msgtype", "text");
            JSONObject text = new JSONObject();
            text.put("content", messageWithTimestamp);
            json.put("text", text);

            // 发送请求
            OutputStream outputStream = connection.getOutputStream();
            outputStream.write(json.toJSONString().getBytes("UTF-8"));
            outputStream.close();

            // 获取响应
            int responseCode = connection.getResponseCode();
            if (responseCode == 200) {
                System.out.println("消息发送成功！");
            } else {
                System.out.println("消息发送失败，响应码：" + responseCode);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
