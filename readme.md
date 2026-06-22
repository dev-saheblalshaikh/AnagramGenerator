# Anagram Generator

A Java-based command line application that generates possible anagrams from a user-provided word, validates them against an online dictionary API, and fetches word definitions.

## Features

- Generate all possible word combinations (3-5 letters)
- Recursive permutation generation
- Multithreaded word validation
- Online dictionary API integration
- Fetch English word definitions
- Alphabetically sorted valid words
- Real-time discovered word display

## Tech Stack

- Java
- Core Java Collections Framework
- Java Multithreading (ExecutorService)
- HTTPURLConnection
- Dictionary API

## Project Architecture

```text
Main.java
   ↓
AnagramGenerator.java
   ↓
Generate permutations
   ↓
OnlineWordValidator.java
   ↓
Validate words through API
   ↓
WordDefinition.java
   ↓
Display definitions
```

## How It Works

### Step 1: User enters a word

Example:

```text
stone
```

### Step 2: Generate permutations

Example generated combinations:

```text
sto
son
tone
ones
note
```

### Step 3: Validate against dictionary API

Using:

https://dictionaryapi.dev/

### Step 4: Fetch definitions

Example output:

```text
Found #1 → note
Found #2 → tone
Found #3 → ones
```

### Step 5: Display results

```text
note (noun): a brief written record

tone (noun): sound quality
```

## Installation

Clone repository

```bash
git clone https://github.com/yourusername/anagram-generator.git
```

Compile

```bash
javac *.java
```

Run

```bash
java Main
```

## Future Improvements

- GUI version using JavaFX
- Better JSON parsing using Gson/Jackson
- Maven build support
- Save results to file
- Dictionary caching
- Better error handling

## Concepts Demonstrated

- Recursion
- Backtracking
- Multithreading
- API Integration
- HTTP Requests
- OOP Principles
- Collections Framework
- Concurrency

