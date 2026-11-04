# Dustbound — CS 4374/5374 Team 11 (Fall 2026)

Java console-based card collecting and Supply Cache opening game. This repository starter follows the Sprint 1 SDD's three subsystems: Card Model, Cache Economy, and UI.

## Requirements
- JDK 17+
- Apache Maven 3.9+

## Run the starter
```bash
mvn clean test
mvn exec:java
```

The starter prints a welcome message. **It is not yet a playable game.** Methods marked `TODO` intentionally throw `UnsupportedOperationException` until implemented and tested in Sprint 2.

## Source layout
- `src/main/java/edu/utep/dustbound/model` — Card hierarchy, Rarity, CardPool
- `src/main/java/edu/utep/dustbound/economy` — Cache, Player, Collection, Scrap exception
- `src/main/java/edu/utep/dustbound/ui` — UI interface and console implementation
- `src/test/java` — JUnit 5 tests
- `assets` — future card data files
- `docs` — SDD, SCM, review checklists, test plan, sprint report

## Sprint 2 work
1. Resolve SDD review issues (card identity, rarity weights, cache price, sell-back fraction, unused card methods).
2. Demonstrate PPP, Design by Contract, and Test-first with at least one contract each.
3. Implement the designed Increment 1 console game and write unit, integration, and system tests.
4. Review pull requests with coding standards and review checklists.

## Git workflow
Create a feature branch from the team's current integration branch, push, and open a pull request. Follow the team's repository protection and review rules. Do not push directly to `main` without team agreement.
