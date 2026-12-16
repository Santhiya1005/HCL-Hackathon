
# NotificationLab - Spring Core Concepts

## Project Description
NotificationLab is a Spring Boot application developed to demonstrate core Spring Framework concepts such as Inversion of Control (IoC), Dependency Injection, Bean Configuration, Bean Scopes, and Bean Lifecycle.

The application supports Email and SMS notifications using a common interface and demonstrates how Spring manages objects through its IoC container.

## Technologies Used
- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Core
- Jakarta Annotations

## Project Structure

```text
NotificationLab/
├── src/main/java/com/notification/
│   ├── NotificationLabApplication.java
│   ├── sender/
│   │   ├── NotificationSender.java
│   │   ├── EmailNotificationSender.java
│   │   └── SmsNotificationSender.java
│   ├── service/
│   │   └── NotificationService.java
│   ├── config/
│   │   └── AppConfig.java
│   └── scope/
│       ├── SingletonBean.java
│       └── PrototypeBean.java
└── pom.xml
```

## Concepts Implemented

### 1. Inversion of Control (IoC)
Spring IoC container manages object creation, configuration, and dependencies instead of creating objects manually.

### 2. Dependency Injection
Constructor injection is used in NotificationService to inject NotificationSender implementations.

### 3. Spring Annotations
- `@Component` - Registers a class as a Spring bean.
- `@Service` - Marks the service layer component.
- `@Primary` - Specifies the default bean when multiple implementations exist.
- `@Qualifier` - Selects a specific bean by name.
- `@Configuration` - Defines a configuration class.
- `@Bean` - Registers an object manually in the Spring container.

### 4. Bean Scopes

**Singleton**
- Only one instance is created per Spring IoC container.
- The same instance is returned for every retrieval.

**Prototype**
- A new instance is created whenever the bean is requested from the container.

`System.identityHashCode()` is used to compare object identities.

### 5. Bean Lifecycle
Bean initialization and destruction can be demonstrated using:
- `@PostConstruct` - Executes after bean initialization.
- `@PreDestroy` - Executes before bean destruction.

## Application Features
- Email notification implementation.
- SMS notification implementation.
- Constructor-based dependency injection.
- Default implementation selection using `@Primary`.
- Specific implementation selection using `@Qualifier`.
- Manual bean registration using `@Bean`.
- Singleton and Prototype scope demonstration.
- Object identity comparison.

## How to Run

### Prerequisites
- Java 21 or later
- Maven
- IntelliJ IDEA or any Java IDE

### Steps

1. Clone the repository or download the project.
2. Open the project in IntelliJ IDEA.
3. Load the Maven dependencies.
4. Run `NotificationLabApplication.java`.

Alternatively, execute:

```bash
mvn spring-boot:run
```

## Expected Output

```text
===== NOTIFICATION TEST =====
Email Notification: Your order has been confirmed!
SMS Notification: Your order has been shipped!

===== BEAN CONFIGURATION =====
Application Name: NotificationLab

===== SINGLETON SCOPE =====
Singleton Object HashCode: 12345678
Singleton Object HashCode: 12345678
Same Instance: true

===== PROTOTYPE SCOPE =====
Prototype Bean Created
Prototype Bean Created
Prototype Object HashCode: 23456789
Prototype Object HashCode: 34567890
Same Instance: false
```

*Note: Object hash codes vary between executions.*

## Learning Outcomes
- Understand the Spring IoC container and ApplicationContext.
- Implement constructor-based dependency injection.
- Manage multiple implementations using @Primary and @Qualifier.
- Configure Spring beans using annotations and Java configuration.
- Understand Singleton and Prototype bean scopes.
- Explore Spring bean lifecycle management.

## Author
Santhiya S
