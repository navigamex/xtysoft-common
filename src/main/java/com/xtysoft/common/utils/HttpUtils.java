package com.xtysoft.common.utils;
import lombok.extern.log4j.Log4j2;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

@Log4j2
public class HttpUtils {



    /***
     * @param url
     * @param param
     * @return 发送返回响应
     * @throws IOException
     */
    public static String Post(String url, String param) throws IOException {

        CloseableHttpClient httpClient = HttpClients.createDefault();

        HttpPost httpPost = new HttpPost(url);
        httpPost.addHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");

        StringEntity stringEntity = new StringEntity(param, "utf-8");
        httpPost.setEntity(stringEntity);
        String result = null;
        HttpResponse response = httpClient.execute(httpPost);
        result = EntityUtils.toString(response.getEntity(), "utf-8");
        return result;
    }
    public static String Post(String url, String param, String contentType) throws IOException {

        CloseableHttpClient httpClient = HttpClients.createDefault();

        HttpPost httpPost = new HttpPost(url);
        httpPost.addHeader("Content-Type", contentType);

        StringEntity stringEntity = new StringEntity(param, "utf-8");
        httpPost.setEntity(stringEntity);
        String result = null;
        HttpResponse response = httpClient.execute(httpPost);
        result = EntityUtils.toString(response.getEntity(), "utf-8");
        return result;
    }

    /**
     * 向指定URL发送GET方法的请求
     *
     * @param url   发送请求的URL
     * @param param 请求参数，请求参数应该是 name1=value1&name2=value2 的形式。
     * @return URL 所代表远程资源的响应结果
     */
    public static String get(String url, String param) {
        StringBuilder result = new StringBuilder();

        BufferedReader bufferedReader = null;
        try {
            String urlNameString = url + "?" +  param;
            urlNameString = convertEncoding(urlNameString, "UTF-8", "GBK");
//            String urlNameString = url + "?" + URLEncoder.encode(param, "UTF-8");;
//            String urlNameString = url + "?" + URLEncoder.encode(param, "GBK");;
            log.info("get 请求 {}",urlNameString);
            URL realURL = new URL(urlNameString);
            // 打开和URL之间的连接
            URLConnection connection = realURL.openConnection();
            // 设置通用请求属性
            connection.setRequestProperty("accept", "*/*");
            connection.setRequestProperty("connection", "Keep-Alive");
            connection.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
            // 建立实际的连接
            connection.connect();
            // 获取所有的响应头字段
            Map<String, List<String>> map = connection.getHeaderFields();
            // 遍历所有的响应头字段
            for (String key : map.keySet()) {
                System.out.println(key + "--->" + map.get(key));
            }
            // 定义 BufferedReader输入流来读取URL的响应
            bufferedReader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String line = null;
            while ((line = bufferedReader.readLine()) != null) {
                result.append(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally { // 使用finally块来关闭输入流
            try {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result.toString();
    }
    public static String convertEncoding (String src,String srcCharset,String destCharet)
            throws UnsupportedEncodingException {
        byte[] bts = src.getBytes(destCharet);
        return new String(bts, destCharet);
    }
}
