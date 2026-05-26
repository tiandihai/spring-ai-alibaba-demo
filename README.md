# spring-ai-alibaba-demo

一个基于 [Spring AI Alibaba](https://github.com/alibaba/spring-ai-alibaba) 的最小可运行示例，演示如何用 Spring Boot 调用阿里云百炼 (DashScope) 的通义千问 (Qwen) 模型。

## 技术栈

- Java 17
- Spring Boot 3.4.x
- Spring AI Alibaba `1.0.0.3` (DashScope starter)

## 准备工作

1. 在 [阿里云百炼控制台](https://bailian.console.aliyun.com/) 申请一个 API Key。
2. 设置环境变量：

   ```bash
   export AI_DASHSCOPE_API_KEY=sk-xxxxxxxxxxxxxxxxxxxxxxxx
   ```

## 启动

```bash
mvn spring-boot:run
```

> 国内构建慢可在 `~/.m2/settings.xml` 配置阿里云镜像：
> `https://maven.aliyun.com/repository/public`

服务默认监听 `http://localhost:8080`。

## 接口示例

### 1. 同步对话

```bash
curl "http://localhost:8080/ai/chat?message=用一句话介绍 Spring AI Alibaba"
```

### 2. 流式对话 (SSE)

```bash
curl -N "http://localhost:8080/ai/chat/stream?message=写一首关于春天的短诗"
```

### 3. 带 system prompt 的角色扮演

```bash
curl "http://localhost:8080/ai/chat/joke?topic=DevOps"
```

## 切换模型

修改 `src/main/resources/application.yml`：

```yaml
spring:
  ai:
    dashscope:
      chat:
        options:
          model: qwen-max     # qwen-max / qwen-plus / qwen-turbo / qwen-long ...
          temperature: 0.7
```

## 项目结构

```
spring-ai-alibaba-demo/
├── pom.xml
├── README.md
└── src/main/
    ├── java/com/example/springaialibabademo/
    │   ├── SpringAiAlibabaDemoApplication.java
    │   └── controller/ChatController.java
    └── resources/application.yml
```
