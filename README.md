# 智能家居控制系统（SmartHome）

《软件设计模式》实验四——设计模式综合实训项目。使用 Java 控制台程序模拟智能家居的完整控制过程：设备统一管理、初始化与维护、第三方设备接入、房间与设备组、场景模式、状态监测与通知、自动化规则与联动控制，并实现了四项扩展功能（场景模式复用、设备功能动态增强、多种设备控制方式、控制策略切换）。

## 环境要求

- JDK 8 及以上（开发与验证环境为 JDK 25）
- 无需第三方依赖，纯 Java SE 即可编译运行

## 目录结构

```
src/com/smarthome/
  core/        公共接口与事件类型（DeviceComponent、Command、Observer、Event 等）
  device/      设备族：灯具、空调、智能电视、电动窗帘、排风扇、传感器、门锁、报警器
  manager/     设备工厂与中央设备管理器（单例）
  adapter/     第三方灯具、空调适配器
  thirdparty/  模拟的第三方厂商设备（外部接口，保持原样）
  decorator/   灯具颜色调节、亮度渐变装饰器
  group/       房间与设备组（组合模式）
  command/     命令与命令调用者
  scene/       场景、场景管理器、内置场景
  control/     语音指令解析、智能家居外观类
  event/       事件中心、用户客户端、报警器观察者
  automation/  规则条件、动作、规则引擎、烟雾处置策略
  demo/        各模块演示类与综合演示入口 Main
```

## 编译与运行

在项目根目录（本文件所在目录）执行：

```bash
# 编译
javac -encoding UTF-8 -d out $(find src -name "*.java")

# 运行综合演示
java -cp out com.smarthome.demo.Main

# 运行单个模块演示
java -cp out com.smarthome.demo.DeviceDemo
java -cp out com.smarthome.demo.AccessGroupDemo
java -cp out com.smarthome.demo.SceneDemo
java -cp out com.smarthome.demo.AutomationDemo
```

Windows 下如果没有 `find` 命令，可使用：

```bat
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -d out @sources.txt
java -cp out com.smarthome.demo.Main
```

## 演示场景

`Main` 依次演示 11 个场景：

1. 设备初始化与统一管理（模板方法、工厂方法、单例）
2. 第三方设备接入（适配器）
3. 房间与设备组统一控制（组合）
4. 场景模式切换（命令）
5. 场景复用（原型）
6. 设备功能动态增强（装饰器）
7. 设备状态监测与通知（观察者）
8. 自动化规则与联动控制（策略、命令、建造者）
9. 烟雾联动与处置策略切换（策略）
10. 语音指令控制（命令、外观）
11. 综合联动与命令撤销（命令）

## 设计模式应用

| 模式 | 应用位置 |
|---|---|
| 单例 | `CentralDeviceManager` |
| 工厂方法 | `DeviceFactory` 及十个具体设备工厂 |
| 模板方法 | `SmartDevice.init()` 固定“自检→注册→激活”流程 |
| 适配器 | `ThirdPartyLightAdapter`、`ThirdPartyAcAdapter` |
| 装饰器 | `ColorDecorator`、`BrightnessFadeDecorator` |
| 组合 | `DeviceGroup`、`Room` |
| 命令 | `Command` 及开关、设值、宏命令，`CommandInvoker` |
| 原型 | `Scene.clone()` 与 `SceneManager.cloneScene()` |
| 观察者 | `EventCenter` 与 `UserClient`、`AlarmObserver`、`AutomationEngine` |
| 策略 | `Condition` 条件实现、`SmokeStrategy` 处置策略 |
| 建造者 | `RuleBuilder` |
| 外观 | `SmartHomeFacade` |
