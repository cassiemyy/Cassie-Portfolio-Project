# Part 4: Abstract Class

**Cassie Yuan** · November 2025

## Code

[`RollForSandwichSecondary.java`](../../src/components/rollforsandwich/RollForSandwichSecondary.java)
implements the secondary methods using only kernel methods:

- `rollAll`: rolls each category with `rollCategory` and stores it with the
  setters
- `fullSandwich`: builds the description from the getters
- `rateSandwich`: checks `isComplete` first, then gives a random rating out of 10
- `toString`, `equals`, and `hashCode`: compare and describe sandwiches by their
  five categories
