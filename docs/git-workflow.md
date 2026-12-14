# 记录与同步

所有命令在仓库根目录执行。

## 保存一章笔记

```powershell
git status
git diff
git add week-01/notes/01-first-program
git diff --cached
git commit -m "notes: organize W01-C01 Java environment"
```

如果同时更新了目录、复盘或进度，也将对应文件加入暂存。一次提交围绕一个能解释的改动。

## 同步 GitHub

```powershell
git pull --ff-only
git push origin main
```

工作区有修改时先提交或妥善保存。遇到分叉或冲突，先检查远程与本地差异，保留双方内容；不使用强制推送覆盖历史。
AI 只有在本人明确要求提交或同步时执行对应操作；一次上传授权不代表今后自动发布所有新笔记。

## 公开内容范围

`week-NN/notes/` 下原文与整理稿都会进入公开仓库。私有原文、账号配置、环境备份保存在 `.local/`。
提交前检查暂存内容，不上传密码、令牌、真实生产数据、个人聊天记录或整本受版权保护的教材。
`.gitignore` 只能忽略未跟踪文件，已经提交的敏感内容需要单独处理。

每周通过验收后保留可运行版本；第 4、8、12、16 周验收通过后再创建版本标签，不能因为笔记整理完就发布完成标签。
