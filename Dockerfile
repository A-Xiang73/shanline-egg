# 基础Java8环境，适配RuoYi后端
FROM openjdk:8-jdk
# 你的后端Jar包在 RuoYi-Vue/target 下面，路径要对大小写！
COPY RuoYi-Vue/target/*.jar /app.jar
# 启动后端服务
ENTRYPOINT ["java","-jar","/app.jar"]
# 暴露后端端口
EXPOSE 8080