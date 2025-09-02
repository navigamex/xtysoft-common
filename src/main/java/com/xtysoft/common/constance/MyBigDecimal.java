package com.xtysoft.common.constance;

import java.math.BigDecimal;

public class MyBigDecimal extends BigDecimal {


    // 构造函数，继承 BigDecimal
    public MyBigDecimal(String val) {
        super(val);
    }

    public static MyBigDecimal fromBigDecimal(BigDecimal value) {
        return new MyBigDecimal(value.toString());

    }

    // 比较当前对象是否小于传入的 MyBigDecimal 对象
    public boolean lt(MyBigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) < 0;
    }

    // 比较当前对象是否大于传入的 MyBigDecimal 对象
    public boolean gt(MyBigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) > 0;
    }

    // 比较当前对象是否等于传入的 MyBigDecimal 对象
    public boolean eq(MyBigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) == 0;
    }

    // 比较当前对象是否小于或等于传入的 MyBigDecimal 对象
    public boolean le(MyBigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) <= 0;
    }

    // 比较当前对象是否大于或等于传入的 MyBigDecimal 对象
    public boolean ge(MyBigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) >= 0;
    }

    // 比较当前对象是否小于传入的 BigDecimal 对象
    public boolean ltBigDecimal(BigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) < 0;
    }

    // 比较当前对象是否大于传入的 BigDecimal 对象
    public boolean gtBigDecimal(BigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) > 0;
    }

    // 比较当前对象是否等于传入的 BigDecimal 对象
    public boolean eqBigDecimal(BigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) == 0;
    }

    // 比较当前对象是否小于或等于传入的 BigDecimal 对象
    public boolean leBigDecimal(BigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) <= 0;
    }

    // 比较当前对象是否大于或等于传入的 BigDecimal 对象
    public boolean geBigDecimal(BigDecimal other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) >= 0;
    }

    public static void main(String[] args) {
        MyBigDecimal num1 = new MyBigDecimal("12345");
        MyBigDecimal num2 = new MyBigDecimal("67890");
        BigDecimal bigNum = new BigDecimal("50000");

        // MyBigDecimal 同类比较
        System.out.println("num1 lt num2: " + num1.lt(num2));  // true
        System.out.println("num1 gt num2: " + num1.gt(num2));  // false
        System.out.println("num1 eq num2: " + num1.eq(num2));  // false
        System.out.println("num1 le num2: " + num1.le(num2));  // true
        System.out.println("num1 ge num2: " + num1.ge(num2));  // false

        // MyBigDecimal 与 BigDecimal 比较
        System.out.println("num1 lt bigNum: " + num1.ltBigDecimal(bigNum));  // true
        System.out.println("num1 gt bigNum: " + num1.gtBigDecimal(bigNum));  // false
        System.out.println("num1 eq bigNum: " + num1.eqBigDecimal(bigNum));  // false
        System.out.println("num1 le bigNum: " + num1.leBigDecimal(bigNum));  // true
        System.out.println("num1 ge bigNum: " + num1.geBigDecimal(bigNum));  // false
    }
}
