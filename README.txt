ICT711 Assessment 4 - Enhanced Airline Reservation System

Project topic:
  Airline Reservation System

How to compile the main application:
  javac *.java

How to run:
  java Main

GUI direct run:
  java Main gui

Text-based interface:
  Run java Main, then choose option 1.

Simple test runner without external libraries:
  javac *.java
  java SystemTest

JUnit tests:
  JUnit 4 test cases are provided in the junit_tests folder.
  The JUnit file tests addPassenger(), binarySearchPassengerById(), sortPassengersByNameMergeSort(), and bookFlight().
  To run it in an IDE, add JUnit 4 to the project libraries, then run SystemManagerJUnitTest.

Main Assessment 4 improvements:
- Swing graphical user interface with tabs for passengers, flights and reservations.
- Text-based interface retained and improved.
- Add, update, delete, query/search and sort features available through GUI and TBI.
- Merge Sort for passenger sorting by name and passenger sorting by ID.
- Binary Search for passenger ID lookup after sorting by ID.
- Quick Sort for flight sorting by destination.
- Linear Search for flight ID lookup.
- CSV file handling for passengers, flights and reservations.
- Validation and exception handling for invalid IDs, duplicate records and empty fields.
- JUnit test case file added for at least three core methods.
