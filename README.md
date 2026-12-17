# Roll For Sandwich

Can't decide what to eat? Roll for it. `RollForSandwich` is a Java component that
builds a random sandwich from five categories (bread, protein, cheese, wild card,
and sauce), describes it, and gives it a not-so-serious rating out of 10.

It was designed and built by Cassie Yuan for the Ohio State software sequence
portfolio project, and it follows the OSU component discipline.

## Example

```java
RollForSandwich sandwich = new RollForSandwich1();
sandwich.rollAll();
System.out.println(sandwich.fullSandwich());
System.out.println(sandwich.rateSandwich());
```

```text
Your sandwich has Focaccia bread, Pepperoni protein, Cheese curds cheese, Doritos as a wild card, and Mayo sauce.
Rating: 1/10: Not great.
```

## Design

```text
Standard
   ↑
RollForSandwichKernel      (interface: kernel methods)
   ↑
RollForSandwich            (interface: secondary methods)
   ↑
RollForSandwichSecondary   (abstract class)
   ↑
RollForSandwich1           (kernel implementation)
```

| Type      | Methods                                                              |
| --------- | -------------------------------------------------------------------- |
| Kernel    | `rollCategory`, `eatsWhole`, `isComplete`, a getter and setter for each category |
| Secondary | `rollAll`, `fullSandwich`, `rateSandwich`                            |
| Standard  | `clear`, `newInstance`, `transferFrom`                               |
| Object    | `toString`, `equals`, `hashCode`                                     |

## Project Layout

- `src/components/rollforsandwich`: the component
- `src/RollForSandwichDemo.java`: asks if you want to roll, then rolls and rates
  random sandwiches until you get one you want to eat
- `src/RollForSandwichBuilder.java`: lets you choose each ingredient yourself
- `src/RollForSandwichMain.java` and `src/RollForSandwichProofOfConcept.java`: the
  original proof of concept
- `test/components/rollforsandwich`: the JUnit tests
- [`doc`](doc/README.md): the design write-up for each part of the project

## Running It

1. Install a JDK and the recommended VSCode extensions.
2. Put `components.jar`, `junit-4.13.2.jar`, and `hamcrest-core-1.3.jar` in `lib`.
   Jars are ignored by git, so a new clone will not have them. The
   [components jar is available from OSU][components-jar].
3. Open the project folder in VSCode, then run `RollForSandwichDemo` or
   `RollForSandwichBuilder`. The tests run from the Testing tab.

See the [changelog](CHANGELOG.md) for the project history and the
[license](LICENSE) for terms of use.

[components-jar]: https://cse22x1.engineering.osu.edu/common/components.jar
