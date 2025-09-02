package com.xtysoft.common.utils;


import javax.servlet.http.HttpServletRequest;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class ClientIPUtils {
    // 将 IPv4 地址转换为 int
    public static int ipToInt(String ip) {
        try {
            InetAddress inetAddress = InetAddress.getByName(ip);
            byte[] ipBytes = inetAddress.getAddress();
            int result = 0;
            for (int i = 0; i < ipBytes.length; i++) {
                result |= (ipBytes[i] & 0xFF) << (24 - (i * 8));
            }
            return result;
        } catch (UnknownHostException e) {
            e.printStackTrace();
            return 0;  // 返回默认值，表示无法解析
        }
    }

    // 将 int 转换为 IPv4 地址
    public static String intToIp(int ipInt) {
        StringBuilder sb = new StringBuilder();
        sb.append((ipInt >> 24) & 0xFF).append(".")
                .append((ipInt >> 16) & 0xFF).append(".")
                .append((ipInt >> 8) & 0xFF).append(".")
                .append(ipInt & 0xFF);
        return sb.toString();
    }
    public static int getFirstClientIP(String xForwardedForHeader) {
        if (xForwardedForHeader != null && !xForwardedForHeader.isEmpty()) {
            String[] ips = xForwardedForHeader.split(",");
            String firstIp = ips[0].trim();  // 获取第一个 IP 地址并去除空格
            return ipToInt(firstIp);  // 转换为 int
        }
        return 0;  // 如果没有获取到 IP，返回默认值
    }
    public static String getClientIP(HttpServletRequest request) {
        String clientIP = request.getHeader("X-Forwarded-For");
        if (clientIP == null || clientIP.isEmpty() || "unknown".equalsIgnoreCase(clientIP)) {
            clientIP = request.getHeader("Proxy-Client-IP");
        }
        if (clientIP == null || clientIP.isEmpty() || "unknown".equalsIgnoreCase(clientIP)) {
            clientIP = request.getHeader("WL-Proxy-Client-IP");
        }
        if (clientIP == null || clientIP.isEmpty() || "unknown".equalsIgnoreCase(clientIP)) {
            clientIP = request.getRemoteAddr();
        }
        // 如果是多层代理，`X-Forwarded-For` 会包含多个IP，取第一个
        if (clientIP != null && clientIP.contains(",")) {
            clientIP = clientIP.split(",")[0];
        }
        // 禁用IPv6，只返回IPv4地址
        if (clientIP != null && clientIP.contains(":")) {
            // 如果是IPv6地址，尝试获取IPv4地址
            clientIP = extractIPv4FromHeaders(request);
        }
        return clientIP;
    }

    // 尝试从请求头中提取IPv4地址
    private static String extractIPv4FromHeaders(HttpServletRequest request) {
        String clientIP = request.getHeader("X-Forwarded-For");
        if (clientIP != null) {
            String[] ips = clientIP.split(",");
            for (String ip : ips) {
                if (!ip.contains(":")) {  // 排除IPv6地址
                    return ip.trim();
                }
            }
        }
        return null;  // 如果找不到IPv4地址，返回null或默认地址
    }

}
