// NUMERIC DATA TYPE

fun main () {
    // Signed Numeric Types
    val myLong: Long = 0L // 64-bit signed integer
    val myDouble: Double = 0.0 // 64-bit floating point
    val myInt: Int = 0 // 32-bit signed integer
    val myFloat: Float = 0.0F // 32-bit floating point
    val myShort: Short = 0 // 16-bit signed integer
    val myByte: Byte = 0 // 8-bit signed integer

    // Unsigned Numeric Types
    val myUnsignedInt: UInt = 0u // 32-bit unsigned integer
    val myUnsignedLong: ULong = 0uL // 64-bit unsigned integer

    // Numeric Type Conversion
    println(10.5.toInt()) // Converts Double to Int, resulting in 10
    //println(10.9.toFloat()) // Converts Double to Float, resulting in 10.9F
    //println(5.toULong()) // Converts Int to ULong, resulting in 5uL

    // Using Int (signed)
    //val temperature: Int = -5
    //println("Temperature: $temperature") // Output: Temperature: -5

    // Using UInt (unsigned)
    // Uncomment the next two lines to see the error
    // val temperatureUnsigned: UInt = -5
    // println("Temperature (unsigned): $temperatureUnsigned")
}


/*
NOTES:
- Numeric literals in Kotlin are Int by default for whole numbers, and Double by default for decimals.
- The suffix (L or F) tells the compiler to treat the literal as a Long or Float, matching your variable’s type.
- If you omit the suffix, you may get a type mismatch error, because 1234 is an Int and 3.14 is a Double by default. The suffix ensures the literal matches the declared type.
- For example, by default, integer values that fit within 32 bits will have an inferred type of Int. The same applies to other types
- Signed types can store both negative and positive numbers, while unsigned types can only store zero and positive numbers.
*/