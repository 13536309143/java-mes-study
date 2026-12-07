# Git 日常小抄

在仓库根目录执行：

```powershell
git status
git diff
git add exercises/week-01 docs/weekly/week-01.md
git diff --cached
git commit -m "study: practice week 01 input and loops"
git log --oneline -5
```

一次提交围绕一个能解释的改动。提交前检查暂存内容；不要提交本地密码、日志、运行数据和编译结果。
每周通过验收后提交可运行版本；第 4、8、12、16 周验收通过后再创建相应版本标签。
当前只初始化本地 Git 仓库，不配置远程或推送。
