// MUTABLE VS IMMUTABLE VARIABLES

fun main() {
    // val myFirstVar = true
    var myFirstVar = true

    println(myFirstVar)

    myFirstVar = false 
    println(myFirstVar)

    println(myFirstVar == true)
    println(myFirstVar == false)
}

/* 
NOTES
Kotlin favours immutability by default" 

- val: Immutable (read-only). Once assigned, its value cannot be changed. Example: val x = 5
- var: Mutable. Its value can be changed after assignment. Example: var y = 10; y = 20

Why?
- Immutability (val) prevents accidental changes, making code easier to reason about and less error-prone.
- Mutability (var) is allowed when you need to update the value.

Kotlin’s design encourages you to use val unless you have a specific reason to use var.
*/