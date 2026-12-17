---
id: W02-C17-RAW
title: "查找、截取、替换与清理文本"
status: 已有记录
---

# 查找、截取、替换与清理文本 · 原文

[12.14.docx](../12.14.docx)　P2188～P2558 · [查看勘误与程序](../../2-study-notes/week-02-java-notes.md#ch12)

正文含空段计数，摘录略去空行。表格按行展开。原文中的解释与代码均保留供核对。

```text
P2188 | String 的截取方法 substring
P2190 | 方法说明
P2191 | substring(int beginIndex)从 beginIndex 一直截取到末尾​
P2192 | substring(int beginIndex, int endIndex)截取 [beginIndex, endIndex) —— 包左不包右​
P2195 | 两个重载方法
P2196 | 方法
P2198 | 说明
P2201 | substring(int beginIndex)
P2203 | 从 beginIndex 一直截取到末尾​
P2206 | substring(int beginIndex, int endIndex)
P2208 | 截取 [beginIndex, endIndex) —— 包左不包右​
P2209 | 图中 "abcdefg".substring(1,5) → "bcde"​ ✅
P2210 | 下标:  0   1   2   3   4   5   6
P2211 | 字符:  a   b   c   d   e   f   g
P2212 |                   ↑-----------↑
P2213 |               begin=1      end=5（不含）
P2214 | 结果: "bcde"
P2215 | 记忆口诀：包头不包尾（和 nextInt(bound)、for(i=0;i<n) 一样，Java 里凡是范围基本都是左闭右开）。
P2216 | 个数算法：endIndex - beginIndex = 截取的字符个数。这里 5-1 = 4 个字符。
P2219 | 需求：只保留用户名的第一个字符，后面用三个 * 代替
P2220 | String username = "zhangsan";
P2222 | // 取第一个字符 + "***"
P2223 | String result = username.substring(0, 1) + "***";
P2224 | System.out.println(result);      // z***
P2225 | 脱敏效果对照：
P2226 | 原用户名
P2228 | 处理后
P2231 | zhangsan
P2233 | z***
P2236 | lisi
P2238 | l***
P2241 | 张三丰
P2243 | 张***
P2244 | ⚠️ 注意不是 substring(0)：substring(0) 会从 0 截到末尾，等于原串。必须写 substring(0, 1) 才只拿第一个字符。
P2245 | 图里注释写的是"三个 *"，所以是 ***；如果做手机号/身份证脱敏，一般是保留前3后4，用 substring(0,3) + "****" + substring(7)。
P2247 | 1：越界会抛异常（笔试高频）
P2248 | String str = "abcdefg";     // 长度 7，合法下标 0~6
P2250 | str.substring(0, 8);       // ❌ StringIndexOutOfBoundsException
P2251 | str.substring(9);          // ❌ StringIndexOutOfBoundsException
P2252 | str.substring(-1);         // ❌ StringIndexOutOfBoundsException
P2253 | 边界规则：
P2254 | beginIndex 必须 >= 0 且 <= length
P2255 | endIndex 必须 <= length
P2256 | beginIndex > endIndex 也抛异常
P2257 | 坑 2：substring(3,3) 不会报错，返回 ""
P2258 | "abcdefg".substring(3, 3);   // ""（空串，长度0）
P2259 | 因为"从 3 截到 3，中间没字符"—— 这是合法的，返回空字符串而不是 null。
P2260 | 坑 3：String 不可变，原串永远不变 ✅
P2261 | 图中注释这句写得非常好：
P2262 | 字符串本身一旦创建之后，是无法发现改变的，截取的时候不会影响调用者的字符串，只有返回值才是截取之后的结果
P2263 | String str = "abcdefg";
P2264 | String res = str.substring(1, 5);
P2266 | System.out.println(res);   // bcde  ← 新对象
P2267 | System.out.println(str);   // abcdefg ← 原串纹丝不动
P2268 | 📌 所以一定要接返回值，写了 str.substring(1,5); 而不赋值，等于白写 —— 这是新手最常犯的错。
P2269 | 坑 4：JDK 7u6 前后的内存差异（面试加分项）
P2270 | 版本
P2272 | 实现
P2275 | JDK 6 及以前
P2277 | 截取后的字符串共享原 char[]，只是改了 offset 和 count → 大串截一小段，大数组无法回收，内存泄漏风险​
P2280 | JDK 7u6 起
P2282 | 每次 substring 都新建数组复制内容 → 安全，但略耗内存
P2284 | String 的"查询类"方法（contains / startsWith / endsWith / indexOf / lastIndexOf）
P2287 | 一、逐条核对（假设 str = "abcdefabc.txt"）
P2288 | 从图中 indexOf("abc") = 0、endsWith(".txt") = true 可以推出原串是 abcdefabc.txt（长度 13）：
P2289 | 下标: 0  1  2  3  4  5  6  7  8  9  10 11 12
P2290 | 字符: a  b  c  d  e  f  a  b  c  .  t  x  t
P2291 | 代码
P2293 | 结果
P2295 | 说明
P2298 | str.contains("abc")
P2300 | ✅ true
P2302 | 串里有 "abc"（下标 0 处）
P2305 | str.contains("Add")
P2307 | ❌ false
P2309 | 区分大小写，a ≠ A
P2312 | str.startsWith("bc")
P2314 | ❌ false
P2316 | 开头是 a，不是 bc
P2319 | str.startsWith("bc", 1)
P2321 | ✅ true
P2323 | 从下标 1​ 开始看，正好是 bc
P2326 | str.endsWith(".txt")
P2328 | ✅ true
P2330 | 结尾确实是 .txt
P2333 | str.indexOf(97)
P2335 | 0
P2337 | 97 是 'a' 的 ASCII，第一次出现在下标 0
P2340 | str.lastIndexOf(97)
P2342 | 6
P2344 | 最后一次出现在下标 6
P2347 | str.indexOf("A")
P2349 | -1
P2351 | 找不到 → 返回 -1（不是抛异常！）
P2352 | 二、三个易错点（图里没展开，但必考）
P2353 | ⚠️ 1. indexOf 找不到返回 -1，不是报错
P2354 | int i = str.indexOf("A");    // -1
P2355 | 👉 所以判断"是否包含"时，别写 indexOf("x") > 0，要写：
P2356 | if (str.indexOf("x") >= 0)   // ✅ 正确：下标 0 也算"找到了"
P2357 | if (str.indexOf("x") != -1)  // ✅ 也行
P2358 | if (str.indexOf("x") > 0)    // ❌ 错：会漏掉刚好在下标 0 的情况
P2359 | 这个 >0 vs >=0 的坑，挂人率极高。
P2360 | ⚠️ 2. indexOf(97) 传的是 int 字符编码
P2361 | str.indexOf(97);      // 0  ← 97 被当成字符 'a'
P2362 | str.indexOf('a');     // 0  ← 写法更清晰，推荐
P2363 | str.indexOf("a");     // 0  ← 传字符串也行（重载）
P2364 | indexOf 有 4 个重载：
P2365 | int indexOf(int ch)                  // 按字符编码查
P2366 | int indexOf(int ch, int fromIndex)   // 从指定位置开始查字符
P2367 | int indexOf(String str)              // 查子串
P2368 | int indexOf(String str, int fromIndex)
P2369 | lastIndexOf 同样有 4 个对应重载，只是从尾部往前找。
P2370 | ⚠️ 3. startsWith 的第二个参数是"起始下标"
P2371 | str.startsWith("bc", 1);    // true  ← 从下标1开始比对
P2372 | str.startsWith("bc", 2);    // false ← 从下标2开始是 "cd"
P2373 | 注意：endsWith 没有带下标参数的版本，只能从末尾比。
P2374 | 三、图里没提、但同样常用的
P2375 | // 1. isEmpty / isBlank（JDK 11+）
P2376 | "".isEmpty();        // true
P2377 | "  ".isEmpty();      // false ← 空格不算空
P2378 | "  ".isBlank();      // true  ← JDK 11 新增，忽略空白
P2380 | // 2. contains 只能查字符串，查字符要用 indexOf
P2381 | str.contains('a');          // ❌ 编译错误，参数必须是 CharSequence
P2382 | str.indexOf('a') >= 0;      // ✅ 查字符这么写
P2384 | // 3. regionMatches —— 忽略大小写的区域比较
P2385 | "Hello".regionMatches(true, 0, "hello", 0, 5);   // true
P2387 | // 4. matches —— 正则全匹配（判断是否"符合格式"）
P2388 | "13812345678".matches("\\d{11}");    // true
P2390 | // ① 判断文件类型（图中注释的场景）
P2391 | String filename = "report.txt";
P2392 | if (filename.endsWith(".txt")) { ... }
P2393 | if (filename.endsWith(".jpg") || filename.endsWith(".png")) { ... }
P2395 | // ② 判断协议 / 路径
P2396 | String url = "https://www.xxx.com";
P2397 | url.startsWith("https://");     // true
P2399 | // ③ 敏感词过滤
P2400 | if (msg.contains("脏话")) { System.out.println("包含敏感词"); }
P2402 | // ④ 提取文件扩展名（startsWith + lastIndexOf 经典组合）
P2403 | int dot = filename.lastIndexOf('.');
P2404 | String ext = (dot >= 0 && dot < filename.length() - 1)
P2405 |            ? filename.substring(dot + 1) : "无扩展名";   // "txt"
P2407 | // ⑤ 统计某字符出现次数
P2408 | int count = 0, idx = -1;
P2409 | while ((idx = str.indexOf('a', idx + 1)) != -1) count++;
P2412 | contains(字符串)      → 是否包含，区分大小写，参数不能是 char
P2413 | startsWith(s) / startsWith(s, 下标)  → 从头 / 从指定位置比对
P2414 | endsWith(s)           → 从末尾比对，无下标版本
P2415 | indexOf(...)          → 第一次出现的下标，找不到返回 -1
P2416 | lastIndexOf(...)      → 最后一次出现的下标，找不到返回 -1
P2418 | ⚠️ 判断找到：>= 0 或 != -1，别写 > 0
P2419 | ⚠️ indexOf(97) == indexOf('a')，传的是编码
P2420 | ⚠️ contains 只收字符串，查字符用 indexOf != -1
P2421 | 💡 万能规律：凡"查下标"，找不到一律 -1
P2424 | String 的"转换类"方法：toCharArray() / toUpperCase() / toLowerCase() / trim()
P2426 | str = "abcdeafg"
P2427 | 代码结果说明
P2428 | "abc".toCharArray()['a','b','c']字符串 → 字符数组​
P2429 | "abcdeafg".toCharArray()['a','b','c','d','e','a','f','g']长度 8，a 出现 2 次
P2430 | str.toUpperCase()ABCDEAFG全转大写
P2431 | str.toLowerCase()abcdeafg全转小写（本来就小写，看着没变）
P2432 | " a b c ".trim()"a b c"只去首尾空格，中间的不动
P2434 | 三个必知的坑 ⚠️
P2435 | 坑 1：trim() 只能去掉首尾，中间的空格一个不动
P2436 | " a b c ".trim()     →  "a b c"      // 中间两个空格还在
P2437 | "a b c".replace(" ","")  →  "abc"    // 想要全去空格，用 replace
P2438 | 图里的输出 "a b c" 正好印证了这点。
P2439 | 坑 2：trim() 去的是"≤   "（ASCII 32 及以下的空白），中文全角空格去不掉
P2440 | String s = "\u3000你好\u3000";   // 全角空格（中文输入法敲的）
P2441 | s.trim().length();     // 仍是 5 ← ❌ 没去掉
P2442 | 👉 实战中（尤其是 Web 表单输入）这是大坑。JDK 11+ 有更好的替代：
P2443 | "  abc  ".strip();        // JDK 11+，能识别 Unicode 空白，全角空格也能去
P2444 | "  abc  ".stripTrailing();
P2445 | "  abc  ".stripLeading();
P2446 | 方法
P2448 | 去什么
P2450 | 版本
P2453 | trim()
P2455 | ASCII ≤ 32 的空白
P2457 | 1.0+
P2460 | strip()
P2462 | 所有 Unicode 空白（推荐）
P2464 | JDK 11+​
P2467 | replace(" ","")
P2469 | 所有半角空格（含中间）
P2471 | 1.5+
P2472 | 坑 3：转换方法都返回新对象，原串不变
P2473 | 和 substring 一样，String 不可变：
P2474 | String str = "abcdeafg";
P2475 | str.toUpperCase();
P2476 | System.out.println(str);        // abcdeafg ← 原串没变！
P2478 | str = str.toUpperCase();        // ✅ 必须接返回值
P2479 | System.out.println(str);        // ABCDEAFG
P2480 | 图里用的是 String upperCase = str.toUpperCase();，写法正确 ✅。
P2482 | 典型用途：统计字符个数
P2483 | // 统计大写、小写、数字各多少个（经典笔试题）
P2484 | int upper = 0, lower = 0, digit = 0;
P2485 | for (char c : str.toCharArray()) {
P2486 |     if (Character.isUpperCase(c)) upper++;
P2487 |     else if (Character.isLowerCase(c)) lower++;
P2488 |     else if (Character.isDigit(c)) digit++;
P2489 | }
P2490 | 💡 Character.isUpperCase/isLowerCase/isDigit 比手写 c >= 'A' && c <= 'Z' 更严谨（能正确处理各种语言字符）。
P2491 | 反向操作：char[] → String，用 new String(char[]) —— 正好接上前面学的构造方法。
P2492 | char[] chs = {'a','b','c'};
P2493 | String s = new String(chs);        // 数组 → 字符串
P2494 | char[] back = s.toCharArray();     // 字符串 → 数组
P2495 | 四、实战：登录注册里的经典用法
P2496 | 图里注释写了"登录注册"，正好串起来：
P2497 | // 忽略大小写 + 去空格的登录校验
P2498 | String inputUser = "  ZhangSan  ";
P2499 | String inputPwd  = "AbC123";
P2501 | inputUser = inputUser.trim();                  // 去首尾空格
P2502 | boolean ok = "zhangsan".equalsIgnoreCase(inputUser)   // 忽略大小写
P2503 |           && "abc123".equals(inputPwd.toLowerCase());
P2505 | // 验证码比对（典型忽略大小写场景）
P2506 | if (!"a7Kd".equalsIgnoreCase(inputCode)) {
P2507 |     System.out.println("验证码错误");
P2508 | }
P2509 | 常见组合拳：
P2510 | 手机号 = 输入.trim().replace(" ", "");     // 去空格 + 去掉中间分隔空格
P2511 | 邮箱  = 输入.trim().toLowerCase();         // 邮箱域名不区分大小写
P2512 | 五、易错速记
P2513 | 陷阱
P2515 | 正解
P2518 | toUpperCase() 会改原串？
P2520 | ❌ 返回新串，必须接返回值
P2523 | trim() 能去中间空格？
P2525 | ❌ 只去首尾；全去用 replace(" ","")
P2528 | trim() 能去全角空格？
P2530 | ❌ 不能；JDK 11+ 用 strip()
P2533 | toUpperCase() 只首字母？
P2535 | ❌ 全部大写；首字母单独处理要 substring 拼
P2538 | toCharArray() 返回什么？
P2540 | 新的 char[]，改数组不影响原串
P2543 | 判断字符类型手写范围？
P2545 | 用 Character.isDigit/isLetter 更安全
P2546 | 六、速记卡
P2547 | 转换类三兄弟：
P2548 |   toCharArray()     → 字符串 → char[]
P2549 |   toUpperCase/Lower → 大小写互转（返回新串）
P2550 |   trim()            → 去首尾空白（中间不动）
P2551 |       └ JDK11+ 用 strip() 更强（支持全角空格）
P2553 | ⚠️ 全部返回新对象，原串永远不变
P2554 | 💡 遍历字符：toCharArray() + 增强for
P2555 | 💡 全去空格：replace(" ", "")
P2558 | StringBuilder
```
