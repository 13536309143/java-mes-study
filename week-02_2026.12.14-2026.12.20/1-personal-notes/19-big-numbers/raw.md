---
id: W02-C24-RAW
title: "大整数与十进制精确计算"
status: 已有记录
---

# 大整数与十进制精确计算 · 原文

[12.14.docx](../12.14.docx)　P3139～P3214 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch19)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P3139 | BigInteger 和 BigDecimal
P3140 | 这集主要解决两个问题。
P3141 | 整数太大，超过了 long 的范围怎么办？
P3142 | 小数计算出现精度误差怎么办？
P3143 | 1. BigInteger 大整数
P3144 | 当数字超过 long 类型能够表示的范围时，可以使用 BigInteger。
P3145 | import java.math.BigInteger;
P3147 | BigInteger a = new BigInteger("999999999999999999999999");
P3148 | BigInteger b = new BigInteger("100");
P3150 | BigInteger result = a.add(b);
P3152 | System.out.println(result);
P3154 | 常用方法：
P3155 | 方法
P3156 | 作用
P3157 | add()
P3158 | 加法
P3159 | subtract()
P3160 | 减法
P3161 | multiply()
P3162 | 乘法
P3163 | divide()
P3164 | 除法
P3165 | divideAndRemainder()
P3166 | 获取商和余数
P3167 | pow()
P3168 | 次幂
P3169 | max()
P3170 | 最大值
P3171 | min()
P3172 | 最小值
P3173 | 注意，BigInteger 是不可变对象，计算之后需要接收返回结果。
P3174 | a = a.add(b);
P3176 | 2. BigDecimal 高精度小数
P3177 | 先看一个经典问题。
P3178 | System.out.println(0.1 + 0.2);
P3180 | 输出：
P3181 | 0.30000000000000004
P3183 | 原因是计算机使用二进制存储浮点数，部分十进制小数无法精确表示。
P3184 | 使用 BigDecimal 可以解决这个问题。
P3185 | import java.math.BigDecimal;
P3187 | BigDecimal a = new BigDecimal("0.1");
P3188 | BigDecimal b = new BigDecimal("0.2");
P3190 | System.out.println(a.add(b)); // 0.3
P3192 | 特别注意创建对象的方式。
P3193 | new BigDecimal(0.1);        // 不推荐
P3194 | new BigDecimal("0.1");      // 推荐
P3195 | BigDecimal.valueOf(0.1);    // 常用
P3197 | 3. 除法和四舍五入
P3198 | BigDecimal a = new BigDecimal("10");
P3199 | BigDecimal b = new BigDecimal("3");
P3201 | BigDecimal result = a.divide(b, 2, RoundingMode.HALF_UP);
P3203 | System.out.println(result); // 3.33
P3205 | 这里的 2 表示保留两位小数，HALF_UP 表示按四舍五入规则处理。
P3206 | 以后做商城、支付、工资计算等涉及金额的项目时，经常会用到 BigDecimal。
```
