# VERSION1 KNOWLEDGE BASE

## OVERVIEW
`version1` is the broader module: classic IoC/AOP plus transaction, web MVC, cloud, and boot-style auto-configuration experiments.

## STRUCTURE
```text
version1/
├── pom.xml
└── src/
    ├── main/java/com/kama/minispring/
    │   ├── beans/
    │   ├── aop/
    │   ├── context/
    │   ├── web/
    │   ├── tx/
    │   ├── cloud/
    │   └── boot/
    ├── main/resources/logback.xml
    └── test/
```

## WHERE TO LOOK
| Task | Location | Notes |
|------|----------|-------|
| Bean lifecycle / DI | `src/main/java/com/kama/minispring/beans` | Largest package; `DefaultListableBeanFactory` is the hub |
| AOP internals | `src/main/java/com/kama/minispring/aop` | JDK/CGLIB proxy path lives here |
| Context + events + annotation support | `src/main/java/com/kama/minispring/context` | Includes `annotation/`, `event/`, `support/` |
| Web MVC flow | `src/main/java/com/kama/minispring/web` | `DispatcherServlet`, handler mapping, view resolution |
| Transactions | `src/main/java/com/kama/minispring/tx` | `AbstractPlatformTransactionManager` is central |
| Cloud features | `src/main/java/com/kama/minispring/cloud` | Registry, load balancer, circuit breaker |
| Auto-configuration | `src/main/java/com/kama/minispring/boot` | `AutoConfigurationLoader` + test `spring.factories` |
| Test resources | `src/test/resources` | i18n properties, `META-INF/spring.factories`, `test.txt` |

## CONVENTIONS
- Package prefix is always `com.kama.minispring`.
- Java 17, UTF-8, JUnit 5 + Mockito; JUnit 4 compatibility is also present.
- Aliyun Maven mirror is explicitly configured in `pom.xml`.
- Logging config is only explicit here: `src/main/resources/logback.xml` sets DEBUG for `com.kama.minispring`.

## ANTI-PATTERNS
- Do not ignore `src/test/resources/META-INF/spring.factories`; it is part of the boot-style test path.
- Do not read only `beans/` and assume that covers the module; `tx/`, `web/`, `cloud/`, and `boot/` are substantial, separate domains.
- Do not use `target/` files for navigation unless you specifically need build artifacts or prior surefire output.

## NOTES
- Highest-density domains: `beans`, `aop`, `context`.
- Key hotspots: `beans/factory/support/DefaultListableBeanFactory.java`, `context/support/AbstractApplicationContext.java`, `aop/ProxyFactory.java`, `web/servlet/DispatcherServlet.java`, `tx/AbstractPlatformTransactionManager.java`.
- Command: `(cd version1 && mvn test)`.
