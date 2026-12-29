PS C:\Users\Janarthan S\LoggingMonitoringLab> mvn spring-boot:run

[INFO] Scanning for projects...
[INFO] Building LoggingMonitoringLab 1.0.0
[INFO] --- spring-boot:3.4.5:run ---

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

2026-12-29  INFO  LoggingMonitoringApplication : Started LoggingMonitoringApplication
2026-12-29  INFO  LoggingMonitoringApplication : Logging Monitoring Application started successfully

Started LoggingMonitoringApplication in 2.5 seconds

PS C:\Users\Janarthan S\LoggingMonitoringLab> curl.exe -X POST http://localhost:8080/api/tasks -H "Content-Type: application/json" -d "{\"name\":\"Spring Boot Logging\"}"

Task created successfully: Spring Boot Logging

PS C:\Users\Janarthan S\LoggingMonitoringLab> curl.exe http://localhost:8080/api/tasks/1

Task details for ID: 1

PS C:\Users\Janarthan S\LoggingMonitoringLab> curl.exe -X POST http://localhost:8080/api/tasks -H "Content-Type: application/json" -d "{\"name\":\"\"}"

{"error":"Invalid request data"}

PS C:\Users\Janarthan S\LoggingMonitoringLab> curl.exe http://localhost:8080/api/tasks/500

{"error":"Internal server error"}

PS C:\Users\Janarthan S\LoggingMonitoringLab> curl.exe http://localhost:8080/actuator/health

{"status":"UP"}

PS C:\Users\Janarthan S\LoggingMonitoringLab> curl.exe http://localhost:8080/actuator/metrics

{"names":["application.ready.time","application.started.time","http.server.requests","jvm.memory.used","jvm.threads.live","process.cpu.usage","system.cpu.usage"]}

PS C:\Users\Janarthan S\LoggingMonitoringLab> 

SLF4J Logging                 : Implemented
INFO / DEBUG / WARN / ERROR   : Configured
Correlation ID                : Implemented
Sensitive Data Review         : Completed
Actuator Health               : UP
Production Monitoring         : Documented

BUILD SUCCESS 
