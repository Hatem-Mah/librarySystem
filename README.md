# Library System assingment

this is a simple libary managment mini project and i did some modifcations to make design better and also solid pricibles more respected.

## what was changed

- `Book` class was turned to abstract class so we dont create generic random book object by mistake.
- `BookInterface` now has more methods like `getTitle` and `isAvailable` and borrow/return returns boolean now.
- remove print statements from book classes logic, so logic is not mixed with output too much.
- `EBook` and `PhysicalBook` no longer repeating same borrow code, they use base class behavior.
- `HistoricalBook` has special rule, only premium user can borrow it (override `canBorrow`).
- `LibraryService` now stores `BookInterface` list not concrete `Book`, this is better abstraction.
- fixed singleton in `LibraryService` with `getInstance()` and private constructor.
- `borrowBook` and `returnBook` in service now return text message result, then `Main` prints them.
- `Main` was changed to include some scenarios to test borrow/return and premium rule.
- extra validation added for empty/null book title and empty/null user name.
- in `LibraryService`, `addBook` now checks duplicate title so same book title is not added 2 times.
- `addBook` now also returns msg so we can see if add succeded or not.
- added `removeBook` in service, and it blocks deleting book if that book still borrowed.
- added `listBooks` in service to show all books and if each one is Available or Borrowed.
- `findBook` now also handles bad title input in safer way.
- `Main` got more test lines for duplicate add, listing books, remove test before/after return.

## why this is better

- less duplicated code
- easier to add new book types later
- class responcibility is cleaner
- more close to OOP and SOLID 
- safer against bad input
- little more like real libary behavior (duplicate check + remove rules + list status)

## run project

from root folder run:

```bash
javac src/*.java
java -cp src Main
```

## quick function test

current main already does tests:
- borrow normal book
- try borrow same book again (should fail)
- return it
- try historical book with non premium (fail)
- try historical book with premium (works)
- borrow and return ebook
- try add duplicate title (fail)
- print books status before and after operations
- try removing borrowed book (fail), then return then remove (works)

thats it, maybe later we can add user input menu but for now this is enough for assignment i think.
