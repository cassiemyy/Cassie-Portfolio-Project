# Part 2: Proof of Concept

**Cassie Yuan** · October 2025

## Choosing a Design

Although I think all 3 designs could be fun, I am going to do the RollForSandwich
component because it seems easy to implement because it would use arrays and
random selection, which would be easier to code than aspects of the other
components, and it overall is the more exciting one. I defined the kernel and
secondary methods and can be used in a main method. I also don't think that the
functionality of the component would get too difficult or have more complex
data structures/logic.

## Code

The proof of concept is a single class that ignores the component layering:

- [`RollForSandwichProofOfConcept.java`](../../src/RollForSandwichProofOfConcept.java):
  the sandwich, with `rollCategory`, `reset`, `isComplete`, `rollAll`,
  `fullSandwich`, and `rateSandwich`
- [`RollForSandwichMain.java`](../../src/RollForSandwichMain.java): a main method
  that rolls, rates, and resets a sandwich
