# ベースイメージとしてJava 17がインストールされたものを使用
FROM public.ecr.aws/amazoncorretto/amazoncorretto:17-alpine-jdk

# JARファイル名（プロジェクトに合わせて変更してください）
ARG JAR_FILE=build/libs/planet-0.0.1-SNAPSHOT.jar

# コンテナ内の作業ディレクトリ
WORKDIR /app

COPY . .

RUN ./gradlew bootJar --no-daemon

CMD ["java", "-jar", "build/libs/planet-0.0.1-SNAPSHOT.jar"]

EXPOSE 8080
