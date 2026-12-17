# Part 1: Component Brainstorming

**Cassie Yuan** · September 2025

## About Me

I hope to pursue a career in data analytics combined with my interest in public
health and biomedical informatics. I like going to the gym, reading,
baking/cooking, going out to eat, collaging, and hanging out with friends.

## Component Designs

### Design 1: MusicQueue

**Description**: The purpose is to model a simple queue-based music playlist
where songs can be added, removed, or played in order. The kernel would focus on
basic queue operations, and the secondary methods would have more advanced
functions like skip or shuffle.

**Kernel Methods**:

- `void enqueue(String song)`: adds a song to the end of the queue
- `String dequeue()`: removes and reports the song at the front of the queue
- `boolean isEmpty()`: reports if the queue is empty

**Secondary Methods**:

- `void skip()`: removes the current song and plays the next song
- `void shuffle()`: randomizes order of songs in queue
- `void repeatCurrent()`: adds the current song back into the queue
- `int size()`: gives how many songs are currently in queue

**Additional Considerations**:

- *Would it be mutable?* Yes because songs can be added, removed, and
  rearranged.
- *Would it rely on any internal classes?* No because it would just use standard
  storage for strings like a list or array.
- *Would it need any enums or constants?* It might need a constant for a maximum
  queue size.
- *Can the secondary methods be implemented with the kernel methods?* Yes you
  could. An example is that `skip()` could be implemented by calling `dequeue()`
  on the current song.

### Design 2: RollForSandwich

**Description**: This component is a sandwich generator that builds sandwiches
randomly by "rolling dice" to select bread, protein, cheese, toppings, flair and
sauce. The kernel would provide simple roll and reset functionality, and the
secondary interface would allow rerolls, swaps, and summarize the sandwich.

**Kernel Methods**:

- `String rollCategory(String[] options)`: randomly selects one item from a given
  set of options
- `void reset()`: clears the current sandwich build
- `boolean isComplete()`: reports when all categories have been filled

**Secondary Methods**:

- `void rerollCategory(String category)`: rerolls one aspect of the sandwich
- `void randomizeAll()`: re-rolls every category at once
- `String fullSandwich()`: reports the completed sandwich as a string
- `int ingredientCount()`: reports how many categories have been filled so far

**Additional Considerations**:

- *Would it be mutable?* Yes, since the sandwich can be rerolled and replaced.
- *Would it rely on any internal classes?* It doesn't need them but it might
  need an array for an ingredient list.
- *Would it need any enums or constants?* Probably constants for ingredient
  categories like bread, meat, sauce.
- *Can the secondary methods be implemented with the kernel methods?* Yes. You
  could use `rollCategory` for `rerollCategory` because it just calls it again
  for one ingredient slot, but it could exclude rerolling the same thing again.

### Design 3: WorkoutTracker

**Description**: The purpose of the component is to model a simple workout log
where the user can track exercises, sets, and reps. The kernel will give the
ability to add and log exercises and the secondary interface will build on this
to summarize and do statistics.

**Kernel Methods**:

- `void addExercise(String name)`: adds a new exercise to the workout
- `void logSet(String exercise, int reps)`: logs a set of reps for an exercise
- `int getTotalSets(String exercise)`: reports the number of sets completed for
  a specific exercise

**Secondary Methods**:

- `int totalReps(String exercise)`: reports the total reps logged for one
  exercise
- `String summary()`: reports all exercises and their total sets and reps in
  text format
- `void removeExercise(String name)`: removes an exercise and its data
- `int totalExercises()`: reports how many different exercises are in the
  workout

**Additional Considerations**:

- *Would it be mutable?* Yes because you can add or remove exercises.
- *Would it rely on any internal classes?* Maybe a map to pair an exercise to its
  number of sets or reps.
- *Would it need any enums or constants?* It could be for maximum number of
  exercises.
- *Can the secondary methods be implemented with the kernel methods?* Yes,
  `totalReps` could be built by the sum of all sets that are logged with the
  `logSet` method.
