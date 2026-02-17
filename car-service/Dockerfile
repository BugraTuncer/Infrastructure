# 1. AŞAMA: Derleme (Builder) 
# Kodumuzu derlemek için ağır olan Maven imajını kullanıyoruz.
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
# Bağımlılıkları ve kaynak kodu kopyala
COPY backend/pom.xml .
COPY backend/src ./src
# Kodu derle ve .jar dosyası oluştur (Testleri şimdilik atlıyoruz)
RUN mvn clean package -DskipTests

# 2. AŞAMA: Çalıştırma (Runtime)
# Çalıştırmak için sadece JRE (Java Runtime Environment) içeren çok hafif bir imaj kullanıyoruz.
FROM eclipse-temurin:17-jre
WORKDIR /app
# 1. Aşamada üretilen .jar dosyasını bu hafif imaja kopyala
COPY --from=builder /app/target/*.jar app.jar

# Uygulamayı ayağa kaldır
ENTRYPOINT ["java", "-jar", "app.jar"]