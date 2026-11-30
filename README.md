# personal-book-tracker
A Java command line application for organizing books, tracking reading progress, and rating completed books

## The Problem

I enjoy reading, but it's hard to keep track of the books I've finished, the ones I'm currently reading, and the ones I want to read next. Keeping a separate list or spreadsheet by hand gets out of date quickly. This project gives me one place to add, view, update, and remove books, track each book's reading status, and rate the books I finish. Everything is saved to a CSV file automatically, so the list is still there the next time I open the program.

## How It Works

![System diagram](docs/system-diagram.png)

- **`Main`** shows a text menu, reads the user's choices with `Scanner`, and checks the input (no blank titles, no commas, numbers must be in range).
- The reading list is kept in an **`ArrayList<Book>`** while the program runs.
- **`Book`** stores a title, author, reading status, and rating. **`ReadingStatus`** is an enum with three options: Want to Read, Currently Reading, and Finished. Only finished books can be rated (1–5).
- **`BookStorage`** loads the list from `data/books.csv` with `BufferedReader`/`FileReader` when the program starts, and saves it with `FileWriter` after every menu action. If the file is missing, the program starts with an empty list. Lines it can't read are skipped.

## Tech Stack

- **Language:** Java (JDK 17 or newer)
- **Libraries:** Java standard library only: `ArrayList`, `Scanner`, `FileWriter`, `BufferedReader`, `FileReader`
- **Data storage:** CSV file (`data/books.csv`)
- **Tools:** IntelliJ IDEA, Git, GitHub

## Setup

1. Install a JDK, version 17. Check that it works:
   ```bash
   java -version
   ```
2. Clone the repository and go into it:
   ```bash
   git clone https://github.com/shriya-machanpalli/personal-book-tracker.git
   cd personal-book-tracker
   ```
3. Compile and run from the project folder:
   ```bash
   javac -d out src/*.java
   java -cp out Main
   ```

**In IntelliJ:** open the project folder, open `src/Main.java`, and click the green ▶ next to `public class Main`.

## Example

```
=== Personal Book Tracker ===
Loaded 0 book(s).

----- Menu -----
1. Add a book
2. View all books
3. Remove a book
4. Edit a book's title or author
5. Update reading status
6. Rate a finished book
7. Search by title or author
0. Exit
Choose an option: 1

Title: The Hunger Games
Author: Suzanne Collins
Added: "The Hunger Games" by Suzanne Collins - Want to Read

Choose an option: 5

1. "The Hunger Games" by Suzanne Collins - Want to Read
Which book do you want to update? (0 to cancel): 1
  1. Want to Read
  2. Currently Reading
  3. Finished
New status: 3
Updated: "The Hunger Games" by Suzanne Collins - Finished (not rated)

Choose an option: 6

1. "The Hunger Games" by Suzanne Collins - Finished (not rated)
Which book do you want to rate? (0 to cancel): 1
Rating (1-5): seven
"seven" isn't a number. Please try again.
Rating (1-5): 5
Rated: "The Hunger Games" by Suzanne Collins - Finished (5/5)

Choose an option: 7

Search for: suzanne
Found 1 book(s):
1. "The Hunger Games" by Suzanne Collins - Finished (5/5)

Choose an option: 0

Goodbye, happy reading!
```

`data/books.csv` afterwards:
```
title,author,status,rating
The Hunger Games,Suzanne Collins,FINISHED,5
```

## Roadmap

**MVP**
- [x] Set up GitHub repository and Java project
- [x] Create the Book class
- [x] Add and view books
- [x] Remove books
- [x] Edit book details
- [x] Update reading status
- [x] Rate finished books
- [x] Save books to a CSV file
- [x] Input validation
- [x] Finalize project and documentation

**Schedule feature**
- [x] Search books by title or author (built on the `feature/search` branch and merged through pull request #1)

**Coming next**
- [ ] Track page progress for books I'm currently reading
- [ ] Sort the list by title, author, or rating
- [ ] Reading statistics (books finished, average rating)

## Demo

[Video walkthrough](VIDEO-LINK)