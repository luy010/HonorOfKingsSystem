# Honor of Kings Information Management System

基于 Java 的王者荣耀信息管理系统，支持玩家、英雄、装备、战队、比赛记录的管理和查询。

## 功能特性

### 用户系统
- 登录认证（管理员/玩家）
- 角色权限控制

### 查询功能
- **玩家查询** - 按姓名搜索玩家信息
- **战队概览** - 查看战队成员、平均等级、胜率
- **英雄详情** - 查看英雄信息和兼容装备
- **装备统计** - 装备使用次数排名
- **比赛历史** - 玩家/战队比赛记录
- **英雄选取率** - 英雄被选取的频率统计
- **排行榜** - Top 10 玩家排行榜（胜率主排序，等级次排序）

### 管理功能（管理员）
- **玩家管理** - 增删改查玩家信息
- **英雄管理** - 增删改查英雄信息
- **装备管理** - 增删改查装备信息
- **数据持久化** - CSV 文件存储

## 技术栈

- **Java** - 核心编程语言
- **OOP** - 面向对象设计（继承、多态、封装）
- **Collections Framework** - HashMap, ArrayList
- **File I/O** - CSV 数据持久化
- **Git** - 版本控制

## 项目结构

```
HonorOfKingsSystem/
├── src/
│   ├── model/              # 数据模型
│   │   ├── Person.java     # 抽象基类
│   │   ├── Player.java     # 玩家类
│   │   ├── Admin.java      # 管理员类
│   │   ├── Hero.java       # 英雄类
│   │   ├── HeroType.java   # 英雄类型枚举
│   │   ├── Equipment.java  # 装备类
│   │   ├── Team.java       # 战队类
│   │   ├── MatchRecord.java # 比赛记录类
│   │   └── MatchResult.java # 比赛结果枚举
│   ├── service/            # 业务逻辑
│   │   ├── GameDataManager.java
│   │   ├── AuthenticationService.java
│   │   ├── SearchService.java
│   │   ├── RankingService.java
│   │   └── FileStorageService.java
│   ├── ui/                 # 用户界面
│   │   └── ConsoleMenu.java
│   ├── util/               # 工具类
│   │   └── DataInitializer.java
│   └── Main.java           # 程序入口
├── data/                   # 数据存储目录
├── docs/                   # 文档
├── ai/                     # AI 开发记录
└── plan.md                 # 项目计划
```

## 快速开始

### 编译和运行

```bash
# 编译
javac -encoding UTF-8 -d . src/model/*.java src/service/*.java src/util/*.java src/ui/*.java src/Main.java

# 运行
java Main
```

### 默认登录账号

**管理员：**
- 用户名：admin
- 密码：admin123

**玩家测试账号：**
- 用户名：P01-P10
- 密码：pwd1-pwd10

## 核心类设计

### Person (抽象基类)
- `id`, `name`, `password`, `role`
- 抽象方法 `login(String inputPassword)`

### Player (继承 Person)
- `level`, `winRate`, `ownedHeroes`

### Hero
- `heroId`, `heroName`, `type`, `baseATK`, `compatibleEquipment`

### Equipment
- `equipId`, `equipName`, `usageCount`, `bonusATK`

### Team
- `teamId`, `members`, `totalMatches`, `winRate`

### MatchRecord
- `matchId`, `teamA`, `teamB`, `date`, `result`, `heroPicks`

## 排行榜规则

**主排序键：** 胜率（降序）
**次排序键：** 等级（降序）

当两位玩家胜率相同时，等级高的玩家排名更靠前。

## 开发文档

- [项目计划](./plan.md) - 详细的项目规划和设计文档
- [测试用例](./docs/test-cases.md) - 完整的测试记录
- [AI 开发记录](./ai/) - Prompts、Agent Log、Review、Reflection

## Git 提交规范

- `[AI-Architect]` - 架构设计
- `[AI-Implementation]` - 代码实现
- `[AI-Review]` - 代码审查
- `[Human]` - 人工修改
- `[Feature]` - 新功能
- `[Fix]` - 修复
- `[Docs]` - 文档更新

## 许可证

本项目为课程作业项目。
