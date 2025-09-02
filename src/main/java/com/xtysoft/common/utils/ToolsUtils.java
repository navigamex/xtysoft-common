/**
 * @包名称 com.sagacloud.common
 * @文件名 ToolsUtil.java
 * @创建者 wanghailong
 * @邮箱 wanghailong@persagy.com
 * @修改描述
 */

package com.xtysoft.common.utils;


import org.springframework.util.DigestUtils;

import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;


public class ToolsUtils {
    // 返回项-缺少必填项

    public static Integer rand(int min, int max) {
        return min + (int) (Math.random() * (max + 1 - min));
    }

    public static String getHostName() {
        try {
            InetAddress addr = InetAddress.getLocalHost();
//			String ip = addr.getHostAddress().toString(); //获取本机ip
//			String ip = addr.getHostName().toString(); //获取本机ip
            return addr.getHostAddress().toString();
        } catch (Exception e) {
            return "";
        }
    }

    public static String Now(Date date) {
        if (Objects.isNull(date)) {
            date = new Date();
        }
        SimpleDateFormat sdf      = new SimpleDateFormat("yyyy-MM-dd HH:00:00");
        Calendar         calendar = Calendar.getInstance();
        calendar.setTime(date);
        return sdf.format(calendar.getTime());

    }
    public static long Now() {
        return  System.currentTimeMillis() / 1000;

    }

    public static boolean inArray(Object[] list, Object field) {
        for (Object o : list) {
            if (o.equals(field)) {
                return true;
            }
        }
        return false;
    }


    public static String md5(String str) {
        return DigestUtils.md5DigestAsHex(str.getBytes());
    }

    public static boolean checkIDCard(String idCard) {
        String regex = "^[1-9]\\d{5}(18|19|([2]\\d))\\d{2}((0[1-9])|(10|11|12))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$";
        return idCard.matches(regex);

    }

    /**
     * 校验密码
     * @param password
     * @param coin
     */
    public static void checkWalletPassword(String password, String coin) {
        //hashmap 声明时写入 btc 为 26ee05819d94aa940a480d6ba9421502 eth 为 26ee05819d94aa940a480d6ba9421503

        //从map取出币, 如果是空抛出异常是空
//        throw  new BusinessException(ErrorCodeEnum.CURRENT_COIN_PASSWORD_IS_EMPTY);
        //如果密码不对抛出异常 对输入的密码进行md5 然后 进行校验
//        if md5(password).equals(xxxx)
//        throw  new BusinessException(ErrorCodeEnum.CURRENT_COIN_PASSWORD_ERROR);
    }


}
