package com.xtysoft.common.constance;

import java.math.BigInteger;

public class MyBigInteger extends BigInteger {


    // 构造函数，继承 BigInteger
    public MyBigInteger(String val) {
        super(val);
    }

    public static MyBigInteger fromBiginteger(BigInteger value) {
        return new MyBigInteger(value.toString());

    }

    // 比较当前对象是否小于传入的 MyBigInteger 对象
    public boolean lt(MyBigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) < 0;
    }

    // 比较当前对象是否大于传入的 MyBigInteger 对象
    public boolean gt(MyBigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) > 0;
    }

    // 比较当前对象是否等于传入的 MyBigInteger 对象
    public boolean eq(MyBigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) == 0;
    }

    // 比较当前对象是否小于或等于传入的 MyBigInteger 对象
    public boolean le(MyBigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) <= 0;
    }

    // 比较当前对象是否大于或等于传入的 MyBigInteger 对象
    public boolean ge(MyBigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) >= 0;
    }

    // 比较当前对象是否小于传入的 BigInteger 对象
    public boolean ltBigInteger(BigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) < 0;
    }

    // 比较当前对象是否大于传入的 BigInteger 对象
    public boolean gtBigInteger(BigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) > 0;
    }

    // 比较当前对象是否等于传入的 BigInteger 对象
    public boolean eqBigInteger(BigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) == 0;
    }

    // 比较当前对象是否小于或等于传入的 BigInteger 对象
    public boolean leBigInteger(BigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) <= 0;
    }

    // 比较当前对象是否大于或等于传入的 BigInteger 对象
    public boolean geBigInteger(BigInteger other) {
        if (other == null) throw new IllegalArgumentException("Argument cannot be null");
        return this.compareTo(other) >= 0;
    }

    public static void main(String[] args) {
        MyBigInteger num1 = new MyBigInteger("12345");
        MyBigInteger num2 = new MyBigInteger("67890");
        BigInteger bigNum = new BigInteger("50000");

        // MyBigInteger 同类比较
        System.out.println("num1 lt num2: " + num1.lt(num2));  // true
        System.out.println("num1 gt num2: " + num1.gt(num2));  // false
        System.out.println("num1 eq num2: " + num1.eq(num2));  // false
        System.out.println("num1 le num2: " + num1.le(num2));  // true
        System.out.println("num1 ge num2: " + num1.ge(num2));  // false

        // MyBigInteger 与 BigInteger 比较
        System.out.println("num1 lt bigNum: " + num1.ltBigInteger(bigNum));  // true
        System.out.println("num1 gt bigNum: " + num1.gtBigInteger(bigNum));  // false
        System.out.println("num1 eq bigNum: " + num1.eqBigInteger(bigNum));  // false
        System.out.println("num1 le bigNum: " + num1.leBigInteger(bigNum));  // true
        System.out.println("num1 ge bigNum: " + num1.geBigInteger(bigNum));  // false
    }
}
