# Employee Management System

A console application to manage employee records, built with core Java and the Collections Framework. Built phase by phase as a learning project, and it will grow into a Spring Boot + MySQL application.

## Features

- Add, view, update and delete employees
- Employee IDs are unique, duplicates are refused
- View employees sorted by salary or by name
- View employees above a minimum salary
- Print names of employees above a minimum salary
- Total salary and average salary
- Highest paid employee
- Count of employees per role
- Search employees by name (ignores capital letters)
- Handles wrong input (letters instead of numbers) without crashing

## Concepts used

- `LinkedHashMap` (employees stored by id, in the order added)
- `ArrayList` (temporary sorted copies)
- `Comparator` for sorting
- `removeIf`
- Streams: `filter`, `map`, `mapToDouble`, `sum`, `average`, `max`, `groupingBy`
- `try/catch` for input errors
- Encapsulation: private fields, getters, setters, `toString`

## How to run

1. Open the project folder in VS Code or any Java IDE.
2. Run `Main.java`.
3. Choose an option from the menu.

## Progress

- Phase 1: Console app with Collections (done)
- Phase 2: Streams (done)

## Next

- Phase 3: Spring Boot + MySQL (REST APIs, JPA)
- Phase 4: Spring Security (login and roles)