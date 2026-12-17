# Part 5: Kernel Implementation

**Cassie Yuan** · November 2025

## Representation

Representation: I will use five private String fields:

- bread
- protein
- cheese
- wildCard
- sauce

Convention: None of the fields can be null but they can be empty strings if that
part is missing.

Correspondence: The sandwich is exactly represented by the five fields: bread,
protein, cheese, wildCard, sauce.

## Code

[`RollForSandwich1.java`](../../src/components/rollforsandwich/RollForSandwich1.java)
implements the kernel and Standard methods on this representation.
