Petri Lab

## 1. What the program does

Petri Lab simulates bacteria living in a Petri dish. Each tick, living microbes spend energy depending on their size, and those with no energy left die. A microbe with 80 energy or more divides if the dish has a free slot. The demo puts Albina, Bob, Tiny, Anna and Big into Dish A and runs 8 ticks: Bob divides and Big dies.

![Class diagram](docs/classes.png)

## 2. How to compile and run

You need JDK 11 or newer. In the project folder:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

**The first ticks**

![First ticks](docs/screenshots/Main1.png)

**The final report**

![Final report](docs/screenshots/Main2.png)

**Tests: 10 passed, 0 failed**

![Tests](docs/screenshots/Tests.png)

## 4. Questions

**Why is there no setter for species, energy and generation?**
Species is `final` because a microbe cannot become another species. Energy changes only by eating, living and dividing, so other code cannot set any value it likes. Generation is assigned only when a daughter is born.

**Why does `tick()` save `before`, if a daughter could not divide in her first tick anyway?**
`count` grows while the division loop is running. `before` fixes the list of microbes that take part in this tick, so newborns are left out because of the loop itself, not because of their low energy. If the division rules change later, `tick()` will still be correct.

**A bug I met and how I fixed it**
When the dish was full, a microbe still divided: it lost half of its energy, but `add()` returned `false` and the daughter disappeared. I added `count < slots.length` to the condition of the division loop, so `divide()` is called only when there is a free slot.

## 5. AI use

Tool: I used AI to help me with the syntax of my code, to avoid small mistakes and corrected errors in the README text.