# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## [Unreleased]

## 2026.12.17

### Added

- Combined the work from every branch into one complete project
- Added tests for rollCategory, rateSandwich, toString, equals, hashCode, and
incomplete sandwiches
- Added a project README

### Updated

- Trimmed the design docs down to my own work, without the course instructions
- Fixed style warnings and added missing author tags in the code
- Moved the component into the components.rollforsandwich package and the tests
into the test folder
- Renamed the proof of concept to RollForSandwichProofOfConcept so it does not
clash with the RollForSandwich interface
- Changed fullSandwich to say "no" or "nothing" for components that are not
selected
- Changed RollForSandwichBuilder to ask again when an answer is blank
- Changed RollForSandwichDemo to ask before each roll
- Updated the getter and setter contracts to use "" for no selection, matching the
convention

### Fixed

- Fixed a typo that stopped RollForSandwich1 from compiling
- Fixed the RollForSandwichTest file name so the tests run

## 2025.12.10

### Added

- Designed test suite for RollForSandwich component
- Designed two different use cases for RollForSandwich component

### Updated

- Changed design to include test cases and demonstrations
- RollForSandwich documentation

## 2025.12.08

### Updated

- Added convention and correspondence
- Adjusted using feedback
- Added createNewRep() helper

## 2025.11.21

### Added

- Designed kernel implementation for RollForSandwich component
- Includes all kernel and standard methods
- Representation invariant: bread, protein, cheese, wildCard, and sauce never null
- Abstraction function where the sandwich is represented by these 5 parts

### Updated

- Changed design to include a kernel implementation with clear, equals, and hashCode methods

## 2025.11.06

### Added

- Created the abstract class for RollForSandwich component
- Added rollAll, fullSandwich, rateSandwich, and toString.

### Updated

- Connect the abstract class to kernel

## 2025.10.22

### Added

- Designed kernel and enhanced interfaces for RollForSandwich component
- Kernel interface includes method to roll one category, eat the whole sandwich/clear
all ingredients, and check if the sandwich is complete (all components are filled).
- Enhanced interface added methods that roll all categories at once, prints out the
full sandwich, and randomly rates the sandwich.

### Updated

- Method contracts: @ensures, @updates, @clears
- Javadoc comments

## 2025.10.09

### Added

- Designed a proof of concept for RollForSandwich component

### Updated

- Changed design to include rollCategory, reset, isComplete, rollAll, fullSandwich,
and rateSandwich

## 2025.09.18

### Added

- Brainstormed 3 possible components to design
1. MusicQueue - queue based music playlist
2. RollForSandwich - random sandwich generator
3. WorkoutTracker - track and log exercises
