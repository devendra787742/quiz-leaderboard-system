# Quiz Leaderboard System

## 📌 Overview

This project implements a backend system that fetches quiz data from an API, removes duplicate entries, calculates participant scores, and generates a leaderboard.

## 🚀 Features

* API polling (10 times with delay)
* Duplicate handling using (roundId + participant)
* Score aggregation
* Leaderboard sorting (descending)
* Total score calculation
* API submission

## 🛠️ Tech Stack

* Java
* Gson (for JSON parsing)

## ▶️ How to Run

1. Compile:
   javac -cp ".;gson-2.10.1.jar" src/*.java

2. Run:
   java -cp ".;gson-2.10.1.jar;src" Main

## 📊 Output

* Sorted leaderboard
* Total score
* API submission response

## 👤 Author

Devendra Singh
