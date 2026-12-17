# 学习仓库工具

从仓库根目录执行以下命令。Python 脚本使用 3.10 或更新版本，Java 示例使用 JDK 21。

```powershell
python week-01_2026.12.7-2026.12.13/3-practice-code/tools/check-repo.py
powershell -NoProfile -ExecutionPolicy Bypass -File .\week-01_2026.12.7-2026.12.13\3-practice-code\tools\run-week01.ps1
```

检查脚本核对周次、目录、Word 原稿、占位文件和整理笔记链接。第 1 周和第 2 周的个人笔记只保留各自的原始 Word。后续周未放入原稿时，只保留零字节 `.gitkeep`，添加原稿时移除它。

需要新建周目录时，将以下命令中的 17 换成对应周次。脚本只创建缺少的目录、占位文件和首页入口，保留已有笔记。

```powershell
python week-01_2026.12.7-2026.12.13/3-practice-code/tools/prepare-week.py --week 17
```

[返回首页](../../../README.md)
