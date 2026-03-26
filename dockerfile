FROM openjdk:27-ea-jdk
ADD target/studentelatsicdockerdemo.jar studentelatsicdockerdemo.jar
ENTRYPOINT ["java", "-jar", "/studentelatsicdockerdemo.jar"]
