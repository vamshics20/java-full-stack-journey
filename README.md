# ☕ Java Full Stack Journey

My daily learning log on the way to becoming a **Java Full Stack Developer with AI**, from Core Java to deployed full stack and AI apps.

**Started:** 15 Nov 2026 · **Target:** job-ready by May 2027

## 🗺️ Roadmap

| Phase | Dates | Topics | Status |
|---|---|---|---|
| 1 | 15 Nov – 18 Dec 2026 | Core Java basics: operators, input, conditions, loops, methods, arrays, Strings, Git | 🟢 In progress |
| 2 | 19 Dec 2026 – 21 Jan 2027 | OOP, exceptions, collections, lambdas, streams | ⚪ Upcoming |
| 3 | 22 Jan – 22 Feb 2027 | SQL (MySQL), JDBC, Maven, Git, DSA fundamentals | ⚪ Upcoming |
| 4 | 23 Feb – 22 Mar 2027 | Spring Boot, REST APIs, Spring Data JPA, JWT security, testing | ⚪ Upcoming |
| 5 | 23 Mar – 20 Apr 2027 | HTML, CSS, JavaScript, React, deployment, Docker | ⚪ Upcoming |
| 6 | 21 Apr – 15 May 2027 | Spring AI, RAG, AI project, interview prep | ⚪ Upcoming |

## 📁 Structure

Code is organised by week. Each file is one practice program.

| Folder | Dates | Contents |
|---|---|---|
| `week-01/` | 15 – 22 Nov 2026 | Days 1–6: first programs, variables, operators, casting, Scanner |
| `week-02/` | 23 – 28 Nov 2026 | Days 7–11: if/else, nested if, ternary, switch, logic practice, Mini Project 1 |
| `week-03/` | 30 Nov 2026 – | Day 12+: for loop, loop patterns, loop + if |

## 📝 Progress log

| Week | Dates | What I learned |
|---|---|---|
| 1 | 15 – 22 Nov 2026 | How Java works, variables and data types, all operators, type casting, Scanner input |
| 2 | 23 – 28 Nov 2026 | if / else-if, nested if, ternary, switch, logic building, Mini Project 1 (Smart Utility App) |
| 3 | 30 Nov 2026 – | for loop, tracing, print / sum / count patterns, loop + if (in progress; 1–3 Dec = internal exams, Java revision only) |

---

## Week 1

### Day 1 — 15 Nov 2026: How Java works

**Learned**
- How Java runs: `.java` source → `javac` compiler → `.class` bytecode → JVM → output
- JDK vs JRE vs JVM (the JDK contains the JRE; the JRE contains the JVM plus the standard libraries)
- Structure of a Java program: class, `public static void main(String[] args)`, statements
- Installed JDK 25 and IntelliJ IDEA on macOS (Apple Silicon)

**Practised**
- Compiled and ran programs from the Terminal (`javac`, `java`) and in IntelliJ
- `System.out.println` vs `System.out.print`
- Read and fixed compiler errors: `';' expected`, `cannot find symbol`, `unclosed string literal`

**Programs:** Hello, Vamshi, ProfileCard

### Day 2 — 18 Nov 2026: Variables and data types

**Learned**
- Declaring, using and reassigning variables; code runs top to bottom
- The 8 primitive types: byte, short, int, long, float, double, char, boolean; `String` is a class
- Literal rules: char uses single quotes, String double quotes, long needs `L`, float needs `f`
- camelCase naming; float vs double precision

**Programs:** Box, Mydetails

### Day 3 — 19 Nov 2026: Arithmetic operators

**Learned**
- `+ - * / %`; integer division drops decimals (17 / 5 = 3)
- `%` gives the remainder: even/odd with `n % 2 == 0`, `n % 10` = last digit, `n / 10` removes it
- `+` after text joins instead of adding (`"Total: " + 4 + 6` → `Total: 46`)
- Doubles can't store every decimal exactly, so never compare doubles with `==`

**Programs:** Calculator, EvenOdd

### Day 4 — 20 Nov 2026: Comparison, logical, ++/-- and shorthand

- `==` vs `.equals()`, `&&` `||` `!`, short-circuit evaluation
- Pre vs post increment (locked-box method), `+= -= *= /= %=`
- **Programs:** Operators, Eligibility, Counter, ATM, Marks, MarksTotal, DaySplit, ComparisonOperators, LogicalOperators

### Day 5 — 21 Nov 2026: Type casting

- Widening (automatic) vs narrowing (manual `(type)`), char ↔ int codes
- Fixing integer division with `(double) a / b`
- **Programs:** CastPractice, Digits, DigitBreak, Even, Rectangle, SimpleInterest, TempConvert, TimeConvert

### Sunday revision — 22 Nov 2026

- Full Days 1–5 revision: 80+ predict-the-output questions and logic drills
- Story → table → code method for word problems

### Day 6 — 22 Nov 2026: User input with Scanner

- `import java.util.Scanner;` and `new Scanner(System.in)`
- `nextInt()`, `nextDouble()`, `next()`, `nextLine()`, `nextBoolean()`, `next().charAt(0)`
- The `nextLine()` trap after reading numbers, and how to avoid it
- `print` for prompts, `println` for results
- **Programs:** Hey, BioData

---

## Week 2

### Day 7 — 23 Nov 2026: if / else / else-if

- `if` runs a block only when the condition is true; `if-else` picks one of two
- else-if chains run top to bottom and only the first true block runs, so the strictest condition goes first
- Traps: `;` right after `if (...)`, `=` vs `==`, Strings need `.equals()`
- Code for one branch goes inside its `{ }`; code for everyone goes after the closing `}`
- Test both branches and boundary values (0, 100, 90, 75, 50)
- **Programs:** If, VoteCheck, EvenOdd2, Grade, ShopBill, NumberCheck, Ticket, Bonus, ElectricityBill

### Day 8 — 24 Nov 2026: Nested if, ternary operator, leap year

- Nested if: the inner check runs only when the outer check is true
- Ternary: `String result = (num % 2 == 0) ? "EVEN" : "ODD";`
- Leap year: `(year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)`

| Program | Concept |
|---|---|
| Largest3.java | `&&` with if / else-if / else |
| LeapYear.java | combined conditions with `&&` and `\|\|` |
| LeapYearBonus.java | leap year check in one ternary line |
| StudentReport.java | grade from average + PASS/FAIL with a ternary and `\|\|` |

**Key lessons:** one answer needs one chain (not separate ifs); always test edge cases (1900 and 2000).

### Day 9 — 25 Nov 2026: switch statement

- switch compares one variable with exact values and jumps to the matching case
- `break` stops the switch; without it, code falls through into the next cases
- `default` runs when no case matches; grouped cases share one block
- switch works only with exact values (int, char, String), not ranges like `>=`

| Program | Concept |
|---|---|
| Weekdays.java | basic switch with default |
| SwitchCalculator.java | switch on char + if/else inside a case |
| VowelCheck.java | grouped char cases (small and capital letters) |
| MonthDays.java | grouped cases + leap year check inside case 2 |

Also practised: **MobileRecharge.java**, **LibraryFee.java** (slab-style logic warm-ups).

**Key lessons:** a missing `break` caused fall-through in MonthDays; `'E'` and `'e'` are different chars; `sc.close()` goes outside the switch.

### Day 10 — 26 Nov 2026: Logic practice

| Program | Logic skill |
|---|---|
| CinemaTicket.java | boundaries: "under 5" → `< 5`, "60+" → `>= 60` |
| BankInterest.java | slab rate + senior bonus as a separate if |
| BusTicket1.java | minimum fare checked last ("limits last") |
| LibraryFee1.java | two-rate late fee: first 5 days + extra days |
| Quadrant.java | strictest condition first (ORIGIN), then axes, then quadrants |
| CharType.java | char ranges: `ch >= 'A' && ch <= 'Z'` |
| MiddleNumber.java | "between" checks for every possible order |

**Key lessons**
- Translate English to Java carefully: under = `<`, at least = `>=`
- In an else-if chain, don't repeat earlier checks (it creates gaps)
- Two different questions need two separate ifs
- Solve by hand first, then compare the output with the hand-solved table

### Day 11 — 27 Nov 2026: Mini Project 1 – Smart Utility App

A console menu app that combines everything from Days 1–10. → `week-02/SmartCalculatorApp.java`

| Option | Feature | Concepts |
|---|---|---|
| 1 | Calculator | if/else-if, divide-by-zero check (nested if) |
| 2 | Grade Checker | invalid-input check, grade ranges (strictest first) |
| 3 | Leap Year Checker | `(... && ...) \|\| (...)` |
| 4 | Even or Odd | ternary operator |
| 5 | Triangle Type | validity check, then equilateral / isosceles / scalene |

Also practised: **TriangleType.java**, **ElectricitySlab.java** (slab-wise bill).

**Learned:** build the skeleton first (menu + switch), then add one feature at a time; one Scanner for the whole program; `break` at the end of each case; `sc.close()` outside the switch.

### Weekend logic day — 28 Nov 2026

| Program | Logic skill |
|---|---|
| Largest4.java | champion method: `largest = a`, then each number challenges `largest` |
| Smallest4.java | champion method with `<` |
| ProfitLoss.java | 3 cases (profit / loss / none), positive loss, % with `(double)` |
| IncomeTax.java | slab tax: fixed part + extra part, upper-limit checks, `long` |
| DayAfterN.java | `% 7` cycle, then 0 → 7 fix, switch for the day name |
| TimeDifference.java | convert to one unit (minutes), subtract, then `/` and `%` back |

**Key lessons**
- Champion method: compare every new value with the current best, not with its neighbour
- Test with the answer in different positions (first, middle, last)
- Slab problems: subtract the starting point of the slab you are in
- `%` gives the same number if it is smaller than the divisor (3 % 7 = 3)
- Hard time/unit problems: convert everything into one unit first

---

## Week 3

### Day 12 — 30 Nov 2026: for loop

**Learned**
- Shape: `for (start; condition; update) { body }`
- Order: start runs **once** → then check → body → update → check again… until the check is false
- The first round uses the start value, because the update comes after the body
- A value is printed only if it passes the check first (the "extra" last value is never printed)
- Three zones: **before** the loop (runs once), **inside** (every round), **after** (once)

**Three loop patterns**

| Pattern | Before the loop | Inside the loop | After the loop |
|---|---|---|---|
| Print | — | `System.out.println(i)` | — |
| Sum | `int sum = 0;` | `sum = sum + i;` | print `sum` |
| Count | `int count = 0;` | `count = count + 1;` | print `count` |

**Loop + if (the gate):** the loop brings numbers one by one; the `if` inside checks each one. The gate checks `i` (it changes every round), and `n` only sets where the loop stops.

| Program | Concept |
|---|---|
| PrintN.java | print 1 to N (user input in the condition) |
| Table.java | multiplication table with `+` text joining |
| SumN.java | sum pattern: 1 + 2 + … + N |
| EvenSum.java | sum + gate (`i % 2 == 0`) |
| CountDiv3.java | count pattern + gate (`i % 3 == 0`) |
| FizzCheck.java | gate with `&&`: divisible by both 3 and 5 |
| ReverseClass.java | counting down (`i--`) + odd gate (`i % 2 != 0`) |

**Key lessons**
- Before coding, ask: many lines or one answer? Do I need a box (sum/count) or not? Which numbers pass the gate?
- Trace on paper (i | check | output) before running
- A char in a calculation becomes its code (`'*'` = 42), so join text with Strings like `" x "`

---

📫 [GitHub](https://github.com/vamshics20)
