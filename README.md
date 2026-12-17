# Phone Book (Java, Binary Search Tree)

A console phone book application in Java. Contacts are stored in a custom generic binary search tree that I implemented from scratch, so lookups, inserts, and deletes stay fast and the contacts always print in alphabetical order.

## Features

* Add a contact with a name and phone number
* Search for a contact by name
* Delete a contact by name
* View the whole phone book in sorted order
* Input checks: phone numbers must be digits only and at least 7 long, and duplicate names are rejected
* Clear error messages through a custom exception class

## How it works

* `BinarySearchTree<T>`: a generic tree for any type that implements `Comparable`, with insert, search, delete, and in order traversal. Delete handles all three cases: a leaf node, a node with one child, and a node with two children (replaced by its in order successor).
* `PhoneBook`: wraps the tree behind a `PhoneBookInterface` and keeps a running count of contacts.
* `Person`: holds a name and number and compares contacts by name.
* `Menu`: the console menu that handles user input and catches bad input.

## Run it

1. Install a JDK (version 11 or newer).
2. Compile: `javac src/*.java`
3. Run: `java -cp src Menu`

## What I learned

* How recursion drives tree operations, and why deleting a node with two children needs the in order successor
* Writing generic classes with bounded types
* Separating an interface from its implementation and handling errors with custom exceptions

Built for CMPSCI 182 (Data Structures) at College of the Canyons.
