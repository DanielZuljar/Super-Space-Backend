# SUPER SPACE API

## Config

### Application Properties
To use the project add an application.properties file in the resources directory.

```properties

spring.application.name=super-space-api
spring.datasource.url=jdbc:postgresql://localhost:5432/super_space_reservation
spring.datasource.username=postgres
spring.datasource.password=postgres


spring.datasource.hikari.maximum-pool-size=1
spring.datasource.hikari.minimum-idle=1
spring.datasource.hikari.max-lifetime=20000
spring.datasource.hikari.connection-timeout=30000
spring.datasource.hikari.idle-timeout=10000

# The SQL dialect makes Hibernate generate better SQL for the chosen database
spring.jpa.properties.hibernate.dialect = org.hibernate.dialect.PostgreSQLDialect

# Hibernate ddl auto (create, create-drop, validate, update)
spring.jpa.hibernate.ddl-auto = create-drop

server.error.include-message=always

server.port=8080
server.servlet.context-path=/api
jwt.secret=supersecretduckspasswordtokens11**
jwt.expiration=3600000
```