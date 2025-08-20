# BASE Automation (Java + Cucumber + TestNG + Selenium)

## Rodar
```bash
mvn test
# ou
mvn test -Dbrowser=edge
mvn test -Dcucumber.filter.tags="@smoke"
```

## Estrutura
- src/test/resources/features -> features (Gherkin)
- src/test/java/br/com/bseg/steps -> Steps + Hooks
- src/test/java/br/com/bseg/pages -> Page Objects
- src/test/java/br/com/bseg/core  -> Driver/Base
- src/test/java/br/com/bseg/runners -> Runner (TestNG)
