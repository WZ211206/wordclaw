# 词爪 WordClaw

**[Android APK](https://github.com/WZ211206/wordclaw/raw/refs/heads/main/dist/WordClaw.apk)** · **[Windows 安装程序](https://github.com/WZ211206/wordclaw/raw/refs/heads/main/dist/WordClaw-Setup.exe)** · [校验值](dist/SHA256SUMS.txt)

把六级单词做成一台抓娃娃机。每局 5 个词，选对就抓走一只，最后拼出单词还能解锁皇冠款。

**[下载项目 ZIP](https://github.com/WZ211206/wordclaw/archive/refs/heads/main.zip)** · 解压后用浏览器打开 `index.html`。无需登录、安装依赖或配置 API 密钥。

![词爪游戏界面](preview.png)

## 来试一局

- 在 **fragile** 下面点「脆弱的」，机械爪就把对应的玩偶抓起来。忘了可以点「提示」，没有倒计时。
- 如果误选「顽固的」，游戏会同时显示 **fragile** 和 **stubborn**。最多隔两题，屏幕会给你「脆弱的」，让你找回 **fragile**。
- 最后一关优先挑本局错词。按顺序点 `fr`、`ag`、`il`、`e`，看看你抓到了哪只皇冠玩偶。
- 图鉴里有 12 只普通款和 12 只皇冠款。也可以点「换个玩法」单练中译英、英译中、错词或到期词。

电脑上可按数字键选择对应答案或字母块，在答题反馈页按空格继续。

## 怎么复习

本局补答正确后，错词仍会留在错词本里，10 分钟后到期。下一次独立答对才会移出。连续答对的复习间隔依次为 1、3、7、14、30 天。普通局会优先带入最多两个到期词，剩余位置优先给新词，新词不足时会再补入到期词或旧词。

内置六级乱序词表共 5,651 条记录，按拼写合并为 3,991 个词。多义词轮换出题，点「词库」可以搜索中英文、查看完整释义和部分搭配。音标覆盖 3,964 个词，2,883 个词带有短语。

## 换成自己的词表

打开「词库 → 导入 TXT」，选 UTF-8 文本文件。每行写一个单词和中文释义，中间用制表符或空格隔开。

```text
fragile 脆弱的
hesitate 犹豫
vivid 生动的
```

文件最大 2 MB，需包含 3 至 12,000 个不同单词和至少三种不同中文释义。内置词库与导入词库分开存档。再次导入会替换上一份自定义词库，请保留原始 TXT。

## 运行与隐私

界面、插画、词库和练习逻辑都在 `index.html`。核心玩法可离线运行。朗读调用设备的 Web Speech API，是否可用、是否联网取决于浏览器和语音包。游戏不设账号或后台，进度保存在当前浏览器的本地存储中。换浏览器、移动文件、使用无痕模式或清除浏览数据都可能导致原进度不可用。

也可在项目目录运行 `python -m http.server 8000`，然后打开 `http://localhost:8000`。静态托管时将 `index.html` 放在网站根目录即可。

## 词库鸣谢

- 六级乱序词表及部分短语源自 [KyleBing/english-vocabulary](https://github.com/KyleBing/english-vocabulary)，采用 BSD 3-Clause 许可。[蚕食单词](https://kylebing.github.io/vocabulary/#/) 是原作者提供的学习页面。词爪对重复拼写做了合并，筛选并补充了部分短语。
- 音标数据来自 [skywind3000/ECDICT](https://github.com/skywind3000/ECDICT)，采用 MIT 许可。

原始许可与数据版本见 [THIRD_PARTY_NOTICES.txt](THIRD_PARTY_NOTICES.txt)，也已嵌入游戏「玩法说明」中。再分发时请保留相应声明。

## 安装与校验

- Android 9 及以上，建议更新系统 WebView。安装 APK 时请确认来源和文件摘要。应用未声明网络权限。
- Windows 10 / 11 使用当前用户安装。打开桌面快捷方式，由 Edge 应用窗口或默认浏览器运行本地页面。安装程序未使用商业代码签名。也可解压项目，用浏览器打开 index.html。
- iPhone / iPad 和 Mac 支持安装为 Web App。通过 HTTPS 在 Safari 中访问项目首页，选「分享 → 添加到主屏幕」或 Mac 上的「文件 → 添加到程序坞」。首次从图标打开时请联网，让页面完成离线缓存。仅预览 GitHub 源码或打开下载的 HTML 无法安装为 Web App。
- 数据保存在当前应用或浏览器。独立安装、换浏览器或删除应用后存档可能不互通。服务工作线程只缓存本项目页面和图标。
- 已做浏览器交互、APK 签名和文件校验，尚未用 Android、iOS、Windows 真机验证安装。

### 自己打包

安卓构建需要 JDK 17 或 21、Android SDK 35、Build Tools 35.0.0 和 Python 3。设置 ANDROID_HOME，使用自己保存在仓库外的 PKCS12 密钥库和单独的密码文件，密钥与密钥库密码相同。运行 `KEYSTORE=/path/key.p12 PASS_FILE=/path/password.txt bash build.sh`。也可通过 ECJ_JAR 指定 Eclipse Java 编译器。自行签名无法直接覆盖不同签名的安装包。

Windows 安装程序使用 NSIS 3 编译，运行 `makensis windows/setup.nsi`。安装包放在 dist 目录。重新发布前请更新 sw.js 的 version，并对 APK 和 EXE 重新生成 SHA256SUMS.txt。
