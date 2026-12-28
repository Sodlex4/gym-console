# NOTES — how Section 1 lives inside `Main.java`

Companion handout for the Digital Engineers group. Read alongside `Main.java`.

## The 3 rooms (the backend pattern)

```
main()          CONTROLLER  — reads menu choice, dispatches
addMember /     SERVICE     — validates input, converts money, applies rules
findMember /
applyFee
names[]
phones[]        DATA        — class-scope fields, alive for the whole program
feesCents[]
```

Every call from `main` into a helper = **a new scope + a copy** (pass-by-value).

## Item-by-item map

| Roadmap item | Line / method | What to ask the group |
|---|---|---|
| 1 — primitives | `int choice`, `static int count`, `long[] feesCents` | Why `long` for money and `int` for choice? |
| 1 — phone = `String` | `String[] phones` | What happens to `0717730195` if it's a number? (octal + leading zero lost) |
| 4 — promotion | `Math.round(feeKes * 100)` | `feeKes * 100` is `double`; why can't we assign it straight to `long`? |
| 5 — floating point | `formatCents`, `Math.round` | Why `2500.10 * 100` needs `Math.round`, not `(long)` cast |
| 6–7 — Strings | `name`, `phone`, `target` | Why `.trim()`? Are Strings mutable? |
| 8 — StringBuilder | `displayAll()` | Why not `table += row` in the loop? |
| 9 — String methods | `printMenu`, `formatCents`, `String.format("%-15s")`, `"-".repeat(45)` | What does `%-15s` do? |
| 11–14 — equality | `arr[i].equals(target)` in `findMember` | What would `==` compare here? |
| 15–16 — pass-by-value | `findMember`, `applyFee`, `brokenApply`, `editBox`, `show` | Which calls reach the caller, and why? |
| Scope | locals in `addMember` vs class fields | What dies at `}`? What survives? |

## The 3-question check, run on this program

| Method | 1. Param type | 2. Edit or return? | 3. Touch my box? | Result |
|---|---|---|---|---|
| `findMember(arr, n, target)` | objects + `int` | **returns** `i` / `-1` | reads only | ✅ ideal backend pattern |
| `applyFee(i, cents)` | `int`, `long` | **edits a field** | ✅ yes, wanted | ✅ fee updated |
| `editBox(box, cents)` | `long[]` (object) | **edits field through shared box** | ✅ yes | ✅ `box[0]` changes |
| `brokenApply(cents)` | `long` (primitive) | reassigns parameter | no | ❌ no effect |
| `show(x)` | `int` | reassigns parameter | no | ❌ `a` stays 10 |

**Mantra:** *New room. Copy inside. Work on the copy. Room gone. Only a shared box or a `return` brings anything back.*

## What's next

Section 2 — OOP (items 17–30): turn the parallel arrays into a `Member` class, use `Strategy` for discount rules (see `../java-oop/11-design-patterns/Strategy.java`), and split controller/service/repository into real classes. That is `gym-console v0.2`.
