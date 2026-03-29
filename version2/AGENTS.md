# VERSION2 KNOWLEDGE BASE

## OVERVIEW
`version2` is the cleaner second-edition module: XML-driven IoC/AOP with clearer boundaries around `beans`, `core`, `context`, and `aop`.

## STRUCTURE
```text
version2/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/minispring/
    │   ├── beans/
    │   ├── core/
    │   ├── context/
    │   ├── aop/
    │   ├── web/
    │   └── util/
    ├── main/resources/META-INF/spring.handlers
    └── test/resources/
        ├── spring.xml
        ├── bean-definitions.xml
        ├── context-namespace.xml
        ├── application.properties
        └── META-INF/spring.handlers
```

## WHERE TO LOOK
| Task | Location | Notes |
|------|----------|-------|
| Start reading the container | `src/main/java/com/minispring/context/support/AbstractApplicationContext.java` | Refresh lifecycle hub |
| Bean definitions and bean factory | `src/main/java/com/minispring/beans` | Most code is here; start at `factory/support` |
| XML parsing / namespace handling | `src/main/java/com/minispring/beans/factory/xml` | `XmlBeanDefinitionReader`, `DefaultBeanDefinitionDocumentReader`, `ContextNamespaceHandler` |
| Core infra | `src/main/java/com/minispring/core` | `io`, `env`, `convert` subdomains |
| AOP proxy creation | `src/main/java/com/minispring/aop/framework/ProxyFactory.java` | JDK vs CGLIB split |
| Web scopes | `src/main/java/com/minispring/web/context/request` | `RequestScope`, `SessionScope` only |
| Runnable XML examples | `src/test/resources` | Main learning fixtures, not incidental test data |

## CONVENTIONS
- Package prefix is `com.minispring`.
- Java 17, UTF-8, JUnit 5, dom4j, cglib, aspectjweaver, logback-classic.
- `version2/README.md` is a useful capability map and roughly matches actual package boundaries.
- XML + test resources are first-class documentation: `spring.xml`, `bean-definitions.xml`, `context-namespace.xml`, and `application.properties` explain feature coverage.
- `META-INF/spring.handlers` maps the custom context namespace to `ContextNamespaceHandler`.

## ANTI-PATTERNS
- Do not assume `context:property-placeholder` or `context:component-scan` are Spring-complete; this module is a teaching implementation.
- Do not skip `src/test/resources`; many XML and namespace conventions are only visible there.
- Do not over-index on `web/`; Version2's real weight is in `beans`, `core`, `context`, and `aop`.

## NOTES
- Highest-density domains: `beans`, `core`, `aop`, then `context`.
- Key hotspots: `beans/factory/support/DefaultListableBeanFactory.java`, `context/support/AbstractApplicationContext.java`, `beans/factory/xml/XmlBeanDefinitionReader.java`, `beans/factory/xml/DefaultBeanDefinitionDocumentReader.java`, `aop/framework/ProxyFactory.java`.
- Command: `(cd version2 && mvn test)`.
