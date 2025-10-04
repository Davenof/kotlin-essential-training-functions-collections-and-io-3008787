fun main() {
// Data Types: Char
val aChar: Char = 'a'
val aNumericChar: Char = '1'
val newLineChar: Char = '\n'
val tabChar: Char = '\t'
val dollarChar: Char = '$'
val backslashChar: Char = '\\'

// Char Concatenation
//val concat1 = 'a' + 'b' // Won't compile, use strings instead
//val concat2: = 'ab' // Won't compile, use strings instead

// Data Types: String
val aString: String = "Hello, Kotlin!"

// Raw String (Multi-line String)
val multiLineString: String = """
    This is a 
        multi-line
      string in Kotlin.
""" 
val stringWithEscape: String = "This is a string with a newline character:\nSee?"
val stringWithTab: String = "This is a string with a tab character:\tSee"

//println(multiLineString)

// Using pipes and trimMargin() to clean up multi-line strings
val multiLineStringTrim: String = """
    |This is a 
        |multi-line
      |string in Kotlin.
""".trimMargin()

//println(multiLineStringTrim)

// Custom margin prefix
val multiLineStringCustomMargin: String = """
    >>This is a 
        multi-line
      >>string in Kotlin.
""".trimMargin(">>")

//println(multiLineStringCustomMargin)

// Using trimIndent() to remove common leading whitespace
val multiLine = """
        This is line one.
            This is line two, indented.
        This is line three.
    """.trimIndent()

//println(multiLine)

// String concatenation
val concatString = "Hello, " + "World!"  // Prints "Hello, World!"
var concatNumberString = "The answer is: " + 42  // Prints "The answer is: 42"
//println(concatNumberString)
concatNumberString = "New answer is: " + 100  // Strings are immutable, this creates a new string 
//println(concatNumberString)

//String templates | same as string interpolation
val name = "Kotlin"
val number = 10

println("Hello, $name!") // This is both a string template and string interpolation (Prints: Hello, Kotlin!)
println("The length of your name is ${name.length}") // Prints: The length of your name is 6
println("The length of your name is ${name.length + 6}") // Prints: The length of your name is 12 (adds 6 to the length)
println("Next number is ${number + 1}") // Prints: Next number is 11 (adds 1 to number)
println("Number: ${5 + number}") // Prints: Number: 15 (adds 5 to number)

// String functions
val blankString = "  "
val emptyString = ""
println("Is blankString empty? ${blankString.isEmpty()}") // false
println("Is blankString empty? ${blankString.isNotEmpty()}") // false
println("Is blankString blank? ${blankString.isBlank()}") // true
println("Is blankString blank? ${blankString.isNotBlank()}") // true
println("Is emptyString empty? ${emptyString.isEmpty()}") // true
println("Is emptyString empty? ${emptyString.isNotEmpty()}") // true
println("Is emptyString blank? ${emptyString.isBlank()}") // true 
println("Is emptyString blank? ${emptyString.isNotBlank()}") // true 
println("Is name blank? ${name.isBlank()}") // false
println("Is name empty? ${name.isEmpty()}") // false
println("Is name not empty? ${name.isNotEmpty()}") // true
println("Is name not blank? ${name.isNotBlank()}") // true

// More String functions
println(concatString.contains("World")) // Prints: true
println(concatString.contains("world")) // Prints: false (case-sensitive)
println(concatString.lowercase())       // Prints: hello, world!
println(concatString.uppercase())       // Prints: HELLO, WORLD!
println(concatString.replace("World", "Kotlin")) // Prints: Hello, Kotlin!

}

/*
NOTES:
- Char represents a single character and is enclosed in single quotes ('a', '1', '\n').
- String represents a sequence of characters and is enclosed in double quotes ("Hello")..
- Use triple quotes (""") for multi-line strings, also know as raw strings.
- Escape sequences like \n (newline), \t (tab), \$ (dollar sign), and \\ (backslash) are used to include special characters in strings.
- Char concatenation is not allowed; use Strings for combining characters.
- Strings are immutable; any modification creates a new String. Variables can point to new string objects, but each string object stays unchanged.
*/  