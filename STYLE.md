# 项目风格指南

## Java

### 分层领域模型规约：

- DO（Data Object）：此对象与数据库表结构一一对应，通过 DAO 层向上传输数据源对象。
- DTO（Data Transfer Object）：数据传输对象，Service 或 Manager 向外传输的对象。
- BO（Business Object）：业务对象，由 Service 层输出的封装业务逻辑的对象。
- AO（Application Object）：应用对象，在 Web 层与 Service 层之间抽象的复用对象模型，极为贴
  近展示层，复用度不高。
- VO（View Object）：显示层对象，通常是 Web 向模板渲染引擎层传输的对象。
- Query：数据查询对象，各层接收上层的查询请求。注意超过 2 个参数的查询封装，禁止使用 Map 类
  来传输。

## Git 提交格式

建议遵循约定式提交（Conventional Commits）规范。

以下是约定式提交规范中常用的提交前缀：

- `feat`：新功能（feature），表示添加了新的功能或特性。
- `fix`：错误修复（bug fix），表示修复了代码中的错误或问题。
- `docs`：文档（documentation）更新，表示对项目的文档进行了修改或补充。
- `style`：代码风格（code style）更新，表示对代码格式进行了调整，如空格、格式化、缺少分号等，不影响代码运行。
- `refactor`： 代码重构（refactoring），表示对代码进行了重构，既不是新增功能，也不是修复bug。
- `perf`：性能优化（performance optimization），表示对代码进行了性能优化，提高了运行效率。
- `test`：增加测试（test），表示添加了新的测试用例或修改了现有测试用例。
- `chore`：杂项（chore）的提交，例如构建过程或工具配置的更改。
- `revert`：回滚之前的提交，表示撤销了之前的某次提交。
- `ci`：持续集成相关文件更改，表示对持续集成配置或脚本进行了修改。
- `config`：配置文件更改，表示对项目的配置文件进行了修改。
- `build`：构建系统或者外部依赖项的更新，表示对构建系统或外部依赖项进行了更新。
- `release`: 发布新版本。
- `workflow`: 工作流相关文件修改。