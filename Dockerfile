# ============================================================================
# Stage 1: Build - compila e empacota o JAR
# ============================================================================
FROM gradle:8.10-jdk21 AS build

WORKDIR /app

# Copia arquivos de build primeiro (cache de dependências)
COPY build.gradle settings.gradle ./
COPY gradle ./gradle 2>/dev/null || true

# Baixa dependências
RUN gradle dependencies --no-daemon || true

# Copia o código fonte
COPY src ./src

# Builda o JAR (sem rodar testes pra acelerar; CI já testa)
RUN gradle bootJar --no-daemon -x test


# ============================================================================
# Stage 2: Runtime - imagem enxuta com só o JRE
# ============================================================================
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Cria usuário não-root pra segurança
RUN addgroup -S app && adduser -S app -G app

# Copia o JAR buildado no stage anterior
COPY --from=build /app/build/libs/coffeeshop-api.jar app.jar

# Permissões
RUN chown -R app:app /app
USER app

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=3s --start-period=40s \
    CMD wget --no-verbose --tries=1 --spider http://localhost:8080/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
