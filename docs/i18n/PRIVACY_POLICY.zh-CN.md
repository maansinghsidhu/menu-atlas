# 隐私政策 — MenuAtlas

**生效日期：** 2026 年 12 月 27 日  
**开发者：** Northfield Software LTD (马尼·辛格 / Maani Singh)  
**地址：** 89 Queens Head Road, Birmingham, UK  
**联系邮箱：** maanindersinghsidhu@gmail.com  
**在线网址：** https://maansinghsidhu.github.io/northfield-software-ltd/privacy-policy.html#menu-atlas

## 1. 离线优先与极简数据收集
MenuAtlas 旨在为食物过敏安全提供 100% 离线支持。过敏原档案、扫描的菜品分析结果及保存的餐厅日志均使用 Android Room 和 DataStore 本地存储在您的设备上。

- **无广告或分析追踪器：** MenuAtlas 不包含任何第三方广告 SDK 或行为追踪器。
- **无需强制注册：** 您绝不需要创建账号或登录即可使用离线主厨卡片或离线菜单扫描。

## 2. 相机与设备端 OCR
当您授予 `CAMERA` 权限时，MenuAtlas 会使用 CameraX 和设备端 ML Kit 文本识别来提取餐厅菜单文本。相机画面仅在内存中处理，在离线扫描期间绝不会传输或存储在外部服务器上。

## 3. 可选 Pro 功能（Gemini 人工智能与云同步）
- **Gemini 2.5 Flash 菜单解码器 (Pro)：** 仅当您显式点击*使用 Gemini 2.5 Flash 解码*时，选定的菜单照片或文本才会通过 TLS 安全发送至 Google Firebase AI Logic，以返回菜品解释和过敏原警示。
- **可选云同步：** 仅当您在设置中显式使用 Google Credential Manager 登录时，您的过敏原档案、最近扫描和菜品日志才会同步至您私有的、租户隔离的 Cloud Firestore 账号（`users/{uid}/records/...`）。您可以随时退出登录或删除已同步的数据。
- **Google Play Billing：** 订阅和终身买断直接由 Google Play 处理。Northfield Software LTD 绝不接收或存储您的支付卡详细信息。

## 4. 数据导出与删除
您可以通过脱敏 CSV 备份导出或导入档案，或者直接在应用中删除日志条目。如需请求删除可选的云同步记录，请联系 `maanindersinghsidhu@gmail.com`。

## 5. 医疗免责声明
MenuAtlas 仅作为辅助沟通和菜单阅读工具。如果您患有严重或危及生命的过敏症，在就餐前请务必与餐厅后厨工作人员直接确认配料。
