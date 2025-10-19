1. Spring Initializr로 프로젝트 생성
   - Model Context Protocol Server
   - Spring Web
2. Spring AI Version을 1.1.0-M1으로 변경
   - 현재 1.0.3버전에서는 Streamable HTTP를 지원안함
   ```kotlin
   // build.gradle.kts
   extra["springAiVersion"] = "1.1.0-M1"
   ```
3. application.yml 설정
   ```yaml
   #application.yml
   spring:
    ai:
      mcp:
         server:
            protocol: STREAMABLE
            enabled: true
   ```
4. Tool 작성
   ```kotlin
   //MyTool.kt
   class MyTool {
      private val weathers = arrayOf("Sunny","Rainy","Cloudy")
      @Tool
      fun getWeather(location:String) = weathers.random()
   }
   ```
5. Tool을 Bean으로 등록
   ```kotlin
   @Configuration
   class McpConfig {
       @Bean
       fun myTools(): ToolCallbackProvider = MethodToolCallbackProvider.builder().toolObjects(MyTool()).build()
   }
   ```
6. claude_desktop_config.json 수정
   ![이미지](https://ibb.co/G4FnDb9m)
   ```json
   {
      "mcpServers": {
         "spring-ai-mcp-weather": {
            "command": "npx",
            "args": ["-y", "mcp-remote", "http://localhost:8080/mcp", "--allow-http"]
         }
      }
   }
   
   ```
7. SpringBoot 실행 후 Claude Desktop 재시작