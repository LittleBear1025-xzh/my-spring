# PROJECT KNOWLEDGE BASE

**Generated:** 2026-03-27 23:20:55 CST
**Commit:** ee8df94
**Branch:** main

## OVERVIEW
Teaching repo for a handwritten Mini-Spring framework. The repo keeps two independent Maven modules: `version1/` is broader and more experimental; `version2/` is a cleaner second edition centered on XML-driven IoC/AOP.

## STRUCTURE
```text
mini-spring/
├── README.md      # tutorial/marketing-style overview, not module API reference
├── version1/      # richer feature set: tx, web MVC, cloud, boot autoconfigure
└── version2/      # cleaner second edition: beans/core/context/aop/web
```

## WHERE TO LOOK
| Task | Location | Notes |
|------|----------|-------|
| Understand repo split | `version1/`, `version2/` | No root `pom.xml`; run Maven inside module dirs |
| Read the cleaner implementation | `version2/src/main/java/com/minispring` | Better entry point for IoC/AOP study |
| Read the broader feature set | `version1/src/main/java/com/kama/minispring` | Adds tx/cloud/web/boot modules |
| XML container flow | `version2/src/main/java/com/minispring/beans/factory/xml` | Reader, document loader, namespace handling |
| Bean factory internals | `version1/.../beans/factory/support`, `version2/.../beans/factory/support` | `DefaultListableBeanFactory` is central in both versions |
| Application context lifecycle | `version1/.../context/support`, `version2/.../context/support` | `AbstractApplicationContext` is the lifecycle hub |
| AOP proxy flow | `version1/.../aop`, `version2/.../aop/framework` | `ProxyFactory` is the navigation anchor |
| Test XML/resources | `version2/src/test/resources` | `spring.xml`, `bean-definitions.xml`, `context-namespace.xml` |
| Logging setup | `version1/src/main/resources/logback.xml` | Version1 has explicit runtime logging config |

## CONVENTIONS
- Java 17 + Maven in both modules.
- UTF-8 source encoding in both module `pom.xml` files.
- JUnit 5 is standard; `version1` also carries JUnit 4 compatibility.
- Package prefix differs by module: `com.kama.minispring` in `version1`, `com.minispring` in `version2`.
- `version2` keeps most configuration examples under `src/test/resources`; test XML is part of the learning surface, not just fixtures.
- `version1` uses Aliyun Maven mirrors in `pom.xml`; `version2` uses direct dependencies without the extra mirror block.

## ANTI-PATTERNS (THIS PROJECT)
- Do not run module commands from repo root and assume aggregation; there is no root Maven reactor.
- Do not treat `target/` as source of truth; this repo checks in generated classes, jars, and surefire reports under both modules.
- Do not assume `version1` and `version2` share package names or identical architecture details; compare by responsibility, not package path.

## UNIQUE STYLES
- Root `README.md` explains the project as a tutorial/product page; implementation detail lives in module code and module README files.
- `version2/README.md` is a staged implementation map and aligns well with module boundaries.
- Version1 is feature-broader (`boot`, `cloud`, `tx`, `web`); Version2 is concept-cleaner (`beans`, `core`, `context`, `aop`).

## COMMANDS
```bash
# version1
(cd version1 && mvn test)

# version2
(cd version2 && mvn test)

# package a module
(cd version1 && mvn package)
(cd version2 && mvn package)
```

## NOTES
- Best default reading order: `version2` first, then `version1` for extended features.
- Important architecture hotspots: both modules center on `DefaultListableBeanFactory`, `AbstractApplicationContext`, and `ProxyFactory`.
- Resource-driven behavior matters more in `version2`: `META-INF/spring.handlers`, XML definitions, and test properties are part of the main story.
