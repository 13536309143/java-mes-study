# 第 2 周 · 练习代码

**第 02 周　2026.12.14-2026.12.20**

[学生、枚举与匿名类](learn/src/) · [跨包访问](packages/src/com/b/AccessDemo.java) · [抽象类](packages/src/com/itheima/test1/Test.java) · [字段与重写](packages/src/com/itheima/test2/Test.java)

[本周目录](../2-study-notes/week-02-java-notes.md) · [运行记录](../2-study-notes/week-02-java-notes.md#checks) · [完整代码](../4-complete-code/README.md)

源码根目录是 `learn/src` 和 `packages/src`。下列命令在本目录的 PowerShell 执行。

```powershell
$files = (Get-ChildItem -Recurse -Filter *.java).FullName
javac --release 21 -encoding UTF-8 -d build/practice $files
java -cp build/practice com.b.AccessDemo
```
