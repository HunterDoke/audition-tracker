# audition-tracker

A command line tool that tracks time spent practicing certain categories of a drum corps audition.

## The Problem

There are many different parts to a drum corps audition, 
and it's difficult to not prioritize one over another too much. 
I created this program because I myself am trying out for a drum corps, 
and I want a way to keep track of my progress.

## How It Works

The audition tracker allows a user to track their time spent practicing an audition
across four separate categories. The user selects one of the categories and adds
an amount of time in hours and minutes that they spent practicing that day. The
data can then export to a file, which the program can read the next time it is opened.

![System diagram](AuditionTrackerFlowchartRevised.drawio.png)

## Tech Stack

- **Language:** Java
- **External Tools:** Scanner, FileReader, FileWriter

## Setup

**Prerequisite:** Must have JDK 25+ installed.

Clone the repository:
```bash
git clone https://github.com/HunterDoke/audition-tracker
cd audition-tracker
```

Compile the program from the terminal:
```bash
mkdir -p out
javac -d out src/Main.java
```

## Usage

Run the program:
```bash
java -cp out Main
```

Navigate the tracker using the text on-screen. For example:

## Roadmap

- [ ] Multiple users/accounts
- [ ] Track dates of specific practice sessions
- [ ] Ability to add/change categories

## Author

Hunter Doke, [github.com/HunterDoke](github.com/HunterDoke)
