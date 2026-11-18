FROM maven:3.9.9-amazoncorretto-21-debian

RUN apt-get update \
    && apt-get install -y --no-install-recommends chromium chromium-driver \
    && rm -rf /var/lib/apt/lists/*

ENV CHROME_BINARY=/usr/bin/chromium \
    HEADLESS=true \
    BASE_URL=https://www.saucedemo.com/ \
    SE_OFFLINE=true

RUN useradd --create-home tester
WORKDIR /app
RUN chown tester:tester /app
USER tester

# Resolve dependencies in their own layer so code changes don't re-download them
COPY --chown=tester:tester pom.xml .
RUN mvn -B -q org.apache.maven.plugins:maven-dependency-plugin:3.11.0:go-offline

COPY --chown=tester:tester src ./src
RUN mvn -B -q test-compile

ENTRYPOINT ["mvn", "-B"]
CMD ["test"]
