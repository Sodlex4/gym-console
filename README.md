# Digital Gym Console v0.1

A plain-Java console app for a gym — built to apply **Phase 0, Section 1 (items 1–16)** of the Java Big Tech Roadmap as a working program, not just syntax exercises.

Part of the **Digital Engineers** study group's learning path. Runs with nothing but the JDK — no Maven, no Spring, no IDE.

## Why this exists

```
cli-gym-backend-bash (bash)     <- earlier CLI experiment
        ↓
★ gym-console v0.1 (plain Java) <- THIS: Section 1 made real ★
        ↓
java-journey (OOP lessons)      <- Section 2 (items 17-30)
        ↓
gym-backend (Spring Boot)       <- Phase 2 / M3 destination
```

It is the missing middle step between bash scripts and the Spring Boot gym backend.

## Requirements

- Java 21+ (`javac` and `java` on PATH)

## Run

```bash
javac Main.java
java Main
```

## Menu

| # | Action | Section 1 concept |
|---|---|---|
| 1 | Add member | phone as `String`, money as `long` cents, `Math.round`, local scope |
| 2 | Display all | `StringBuilder`, `String.format`, loop-scoped `int i` |
| 3 | Exit | `while` + controller room |
| 4 | Search by name | `.equals()` (never `==`), method `return`, `-1` sentinel |
| 5 | Edit fee | pass-by-value field edit through a shared box |
| 6 | Pass-by-value demo | `show(x)` vs `brokenApply` vs `editBox` side by side |

## Acceptance tests (predict → run → explain)

1. Add **Steve / 0717730195 / 2500.10** → display must show `KES 2500.10`, **not** `2500.09`
2. Add two members with the same name → search finds the first (`.equals()` works)
3. Edit a fee → display shows the new value (field edit persists)
4. Search for a missing name → `No member named ...` (`-1` sentinel)
5. Display 3+ members → columns line up (`String.format` padding)
6. Option 6 → `a` stays `10`, `fee` stays `250010`, `box[0]` becomes `99900`

## Break it on purpose (the group method)

| Change | What breaks | Lesson |
|---|---|---|
| `.equals` → `==` in `findMember` | search fails | items 11–14 |
| `Math.round(feeKes * 100)` → `(long)(feeKes * 100)` | `2500.10` → `2500.09` | item 5 |
| Delete `sc.nextLine()` after `nextInt()`/`nextDouble()` | empty name / skipped input | input buffer |
| `feesCents[i] = cents` → `cents = 0` in `applyFee` | edit stops working | items 15–16 |

Full line-by-line teaching notes: [`NOTES.md`](NOTES.md).

---

**No more turning back.**
