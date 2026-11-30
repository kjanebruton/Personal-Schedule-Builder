# Personal-Schedule-Builder
A personal schedule builder that will sort assignments and commitments into a daily time blocked schedule.

## The Problem
I am trying to solve time management and balance my schedule. I have clubs, classes, exams, and assignments, and struggle to figure out when to start working/studying. I am trying to figure out how to build a study plan that fits into my schedule.

## How It Works
A Java command line tool that takes an input of my classes, clubs, exams, and due dates; it then runs the data through various methods to produce a daily schedule telling me what to work on and when, based on what time I have available and estimated time needed for assignments and studying.

## Tech Stack
Language: Java
External tools: IntelliJ IDEA

## Setup
1: Make sure you have a java compiler and Git downloaded
2: Clone my repo in terminal
git clone https://github.com/kjanebruton/Personal-Schedule-Builder 
cd Personal-Schedule-Builder
3: Compile
javac -d out src/*.java
4: Run program 
java -cp out Main

## Usage
Type in correct input for assignments, classes, etc. If input is correct, program will output a schedule

EX: What classes do you have?:
[CS 193]
When does it start?:
[630]
How many hours is it?:
[1]
What homework do you have?:
[Calc HW 19]
How many hours will it take?:
[2]
(input for other classes, homework, etc)

Here is your schedule for the week!:
Monday
12: Do Calc HW 19
12:30: Do Calc HW 19
1: Do Calc HW 19
.
.
6:30: Go to CS 193
7:00: Go to CS 193
7:30: Go to CS 193

## Roadmap
•	 [X] Build schedule with user input
•	 [] Design “pretty” layout
•	 [X] Build big overview calendar
Planned to make HTML, but couldnt within time framee
##DEMO
https://drive.google.com/file/d/1UGJaQRZqN0-X9xqwNilalzFjNIdbkdtB/view?usp=drivesdk
## Author
Kiera Bruton 
https://github.com/kjanebruton
