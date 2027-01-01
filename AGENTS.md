# AGENTS.md

Guidance for AI coding agents working in this repository. For human-oriented information see `readme.adoc` and the
user manual (`manual/`).

## Project overview

jQAssistant is a QA tool that scans software artifacts (Java bytecode, Maven POMs, XML, JSON, YAML, ...) into a Neo4j
graph and then executes rules (concepts, constraints, groups written in Cypher) against that graph.

This repository is a multi-module Maven build containing the core framework (`core/*`), the bundled plugins
(`plugin/*`), the two distributions (`cli/*`, `maven`), `bom`, `distribution-specification` and the documentation
(`manual`, `arc42`). Responsibilities and dependencies of all modules are described in the architecture documentation,
section 5 "Building Block View" (`arc42/src/docs/asciidoc/src/05_building_block_view.adoc`); read it to find the right
module for a change.

Modules separate their packages into `api` / `spi` / `impl` (e.g. `com.buschmais.jqassistant.core.analysis.{api,spi,impl}`).
Keep public contracts in `api`/`spi`; do not let `api` depend on `impl` (arc42 8.11).

## Build and test

Prerequisites: JDK 17 (recommended) or 25, Maven 3.8+. Snapshot dependencies are resolved from the Sonatype OSS
snapshot repository (see `readme.adoc`).

```shell
# Compile and run unit tests (*Test)
mvn verify

# Also run integration tests (*IT) and Maven Invoker tests (src/it) – slow, 30+ minutes for the full build
mvn verify -PIT

# Build/test a single module and the modules it depends on
mvn verify -pl plugin/java -am

# Run a single integration test in a module
mvn verify -PIT -pl plugin/java -Dit.test=LambdaMethodIT -Dtest=NoSuchTest -Dsurefire.failIfNoSpecifiedTests=false

# Run the Maven Invoker tests for Maven 4 (4.1.0 POMs, encrypted passwords, goal "mcp"; partly excluded from -PIT, requires a Maven 4 installation)
mvn verify -Pmaven4-IT -Dmaven4.home=/path/to/maven4 -pl maven
```

- Neo4j 5.x is the only supported Neo4j version; it is selected by profile `neo4jv5`, which is activated by JDK 17+
  (arc42 TC-2, ADR 9.8.2).
- The compiler target is Java 17 (`maven.compiler.release`). Do not use language features or APIs newer than Java 17 outside of
  modules that are explicitly built for newer JDKs (arc42 TC-1).
- The Maven plugin (`maven`) and the Maven scanner plugin (`plugin/maven`) are built against the Maven 4 API
  (`maven-api.version`); `maven.version` is the minimum Maven version for building this project (enforcer).
- Prefer running the narrowest build that covers a change (`-pl ... -am`); only run the full `-PIT` build when
  changes affect several modules or distributions.
- Checkstyle (`jqa-code-style.xml` from `jqassistant-build`) runs during the build and covers test sources too – a
  violation fails the build (arc42 CO-2).
- The build analyzes itself with jQAssistant (`.jqassistant.yml`, rules in `jqassistant/`, arc42 CO-3). A baseline
  (`jqassistant/jqassistant-baseline.xml`) is active; do not extend the baseline to silence new violations – fix
  them instead unless explicitly told otherwise.

## Code conventions

The underlying concepts are described in arc42 section 8 "Cross-cutting Concepts"
(`arc42/src/docs/asciidoc/src/08_concepts.adoc`); the rules below are the checklist for changes.

- Formatting: follow `.editorconfig` (UTF-8, LF, 4 spaces for Java/XML, final newline) and the IDE settings from
  [jqassistant-build/ide](https://github.com/jQAssistant/jqassistant-build/tree/main/ide). Import order: `java.*`,
  `javax.*`, then `com.buschmais.*`, then other third-party packages, static imports last – match surrounding files.
- Lombok is used (`@Getter`, `@RequiredArgsConstructor`, `@Slf4j`, `@Builder`, ...) (arc42 8.11).
- Configuration (arc42 8.5): SmallRye `@ConfigMapping` interfaces (prefix `jqassistant.*`). Every new property needs a
  `@Description`, a `@WithDefault` or `Optional<>`, and documentation in the manual.
- Graph model (arc42 8.1): descriptors are XO interfaces (`*Descriptor`, `@Label`, `@Relation`, `@Property`). Register
  new descriptor types in the `<model>` section of the plugin's `META-INF/jqassistant-plugin.xml`.
- Always specify charsets explicitly when reading/writing files or streams (arc42 8.11).
- Keep backward compatibility of public APIs, SPIs, rule IDs, graph labels/relations and configuration properties;
  deprecate first (`@ToBeRemovedInVersion`) and call it out (arc42 8.9, OC-4, OC-5).
- Logging: SLF4J following ADR 9.1.1; no `System.out`/`System.err` outside the CLI (arc42 8.8).

## Plugins and rules

Plugin concept and rule model: arc42 8.2 and 8.3.

- Rules live in `src/main/resources/META-INF/jqassistant-rules/` as XML (or YAML), declared in the plugin descriptor.
  Rule IDs are namespaced by plugin (e.g. `java:TestMethod`, `junit5:TestClass`, `maven:*`).
- Cypher must be valid for Neo4j 5.x. Expensive concepts that write large numbers of relations use
  `CALL { ... } IN TRANSACTIONS` (see `java-classpath.xml`, arc42 8.6).
- Every new or changed concept/constraint needs an integration test and documentation (rule descriptions are rendered
  into the manual).

## Testing

- Test infrastructure overview: arc42 8.10.
- Unit tests: `*Test`, JUnit Jupiter (JUnit 6) and Mockito.
- Use AssertJ (`org.assertj.core.api.Assertions.assertThat`) for all assertions. Do not write new assertions with
  Hamcrest or JUnit `Assertions`.
- Existing tests using Hamcrest are to be migrated: when touching such a test class, rewrite all of its assertions to
  AssertJ and remove the Hamcrest imports. Replace Hamcrest matchers (e.g. `MethodDescriptorMatcher`) with AssertJ
  equivalents (e.g. extracting properties or custom `Condition`s).
- Integration tests: `*IT`, extending `AbstractPluginIT` (or a plugin-specific subclass such as
  `AbstractJavaPluginIT`). Typical pattern: `scanClasses(...)` / scan test resources, `applyConcept(...)` or
  `validateConstraint(...)`, then query the store inside `store.beginTransaction()` / `store.commitTransaction()`.
- Test data classes for the Java plugin live under `.../test/set/...`.
- Maven plugin behaviour is tested with Maven Invoker projects under `maven/src/it/`; CLI behaviour in `cli/test`.
- Add a regression test for every bug fix.

## Documentation

- User documentation is AsciiDoc: `manual/src/main/asciidoc`, plus per-plugin docs in `plugin/*/src/main/asciidoc`.
- Document new configuration properties, rules, scanner features and labels/relations in the corresponding AsciiDoc.
- Release notes are generated by release-drafter from PR titles/labels (arc42 CO-5); the `release-notes.adoc` files are
  historical.

## Architecture documentation (arc42)

The architecture is documented following the [arc42](https://arc42.org) template in
`arc42/src/docs/asciidoc` (entry point `index.adoc`, one file per section in `src/`, PlantUML diagrams in `plantuml/`).
Read the relevant sections before changing the architecture, and keep the documentation in sync with the code.

### When to check the documentation

After implementing a change, check whether it affects the architecture documentation. If it does, list the affected
sections and propose concrete updates in your summary (or apply them as part of the change, see below).

| Change                                                                       | Sections to check                                     |
|------------------------------------------------------------------------------|-------------------------------------------------------|
| New/removed functional capability, task or Maven goal                        | 1.1 Requirements, 3 Context, 5 Building Blocks        |
| New/removed module, plugin or module dependency                              | 5 Building Blocks (incl. diagrams `05_*.puml`)        |
| New external system, protocol, file location or port                         | 3.2 Technical Context, 7 Deployment                   |
| Change of Java/Neo4j/Maven baseline, license or release process              | 2 Constraints, 7.3 Distribution Artifacts, 9.8.1      |
| Changed flow of bootstrap, scan, analysis, reporting or Maven reactor handling | 6 Runtime View (incl. diagrams `06_*.puml`)          |
| Changes to graph model mapping, plugin mechanism, rule model, configuration, transactions, error handling, logging | 8 Cross-cutting Concepts |
| Decision with long-term impact (technology, framework, API/format, compatibility) | 9 Architecture Decisions (new ADR)               |
| New or resolved risk, new deprecation (`@ToBeRemovedInVersion`) or removal   | 11 Risks and Technical Debts                          |
| New domain term                                                              | 12 Glossary                                           |

Pure bug fixes, refactorings without structural impact and dependency bumps usually need no update.

### How to update

- Apply factual updates directly as part of the change (e.g. module tables, interface lists, runtime steps, config
  keys, file locations). Verify every statement against the code; do not document intended behavior as fact.
- Do not change goals, priorities or commitments on your own: quality goals (1.2), stakeholders (1.3), quality
  scenarios and measures (10), risk ratings (11) and new or changed ADRs (9) are proposed to the user first.
- Keep the cross-reference IDs consistent: requirements `R-n` (1.1), quality goals `QG n` (1.2), constraints `TC-n`,
  `OC-n`, `CO-n` (2), quality scenarios `QS-n` (10), risks `TR-n` and debts `TD-n` (11). Do not renumber existing IDs;
  append new ones.
- ADRs: each decision consists of a topic file `09_architecture_decisions/09_NN_<topic>.adoc` and the record in
  `09_architecture_decisions/09_NN_<topic>/09_NN_<title>.adoc` (Status, Context, Decision, Consequences), included
  from `09_architecture_decisions.adoc` inside `ifndef::confluence[]` (the Confluence publisher derives the page tree
  from the folder structure). Add new ADRs to the overview table in `09_architecture_decisions.adoc`. Superseded ADRs
  are marked as such, not deleted.
- Diagrams are PlantUML files in `arc42/src/docs/asciidoc/plantuml/`, named after their section (`05_core.puml`),
  and included via `[plantuml,<name>]` without a format; the format is set by the `plantuml-format` attribute in
  `arc42/pom.xml` (SVG for HTML, PNG for Confluence). In PlantUML labels `~` is an escape character, write `{user.home}`
  instead of `~`.
- Section 11.3/11.4 are generated from jQAssistant's own analysis results (`include::jQAssistant:...[]`); do not
  replace these includes with static content.
- Build the documentation with `mvn verify -pl arc42` (HTML output in `arc42/target/generated-docs`). The build fails
  on AsciiDoc warnings. Do not publish to Confluence (no `-Dconfluence.convertOnly=false`, no Confluence credentials).

## Git and pull requests

- Branch from `master` (bug fixes for older lines go to `bugfix/*`, the next major version is developed on
  `release/*`, e.g. `release/3.0`). Branch names usually start with the issue
  number, e.g. `1392-custom-assert-method`.
- Commit messages and PR titles reference the GitHub issue: `#<issue> <imperative summary>` (arc42 CO-5).
- Commits created by AI agents end with a `Co-Authored-By:` trailer naming the agent (e.g.
  `Co-Authored-By: Claude <noreply@anthropic.com>`); PR descriptions created by AI agents state that they were generated.
- For non-trivial changes an issue should exist before a PR is opened.
- Do not bump dependency versions as part of unrelated changes (Dependabot handles version bumps); never change the
  parent `jqassistant-build` version or project version unless asked (arc42 CO-1).
- Do not commit build output (`target/`) or IDE files.
    
## Scope

- Work only inside this repository. Do not read, create or modify files outside the repository root.
- Exception: reading dependency sources/POMs in the local Maven repository (`~/.m2/repository`) is fine.
- Do not touch global configuration (`~/.m2/settings.xml`, `~/.gitconfig`, shell profiles, IDE settings).
- If a task seems to require changes outside the repository, stop and ask.

## What not to do

- Do not run `mvn deploy`, `mvn release:*` or anything publishing artifacts.
- Do not reformat whole files or reorder imports in code you are not otherwise changing.
- Do not add new third-party dependencies without a clear need; manage versions via properties in the root `pom.xml`.
