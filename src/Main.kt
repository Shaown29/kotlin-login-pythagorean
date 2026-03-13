fun main() {

    showHeader()

    while (true) {

        println("LOGIN SECTION")
        println("----------------------------------")

        print("Enter Username (6 letters only): ")
        val username = readlnOrNull()

        print("Enter Password (must contain SWUSTCST): ")
        val password = readlnOrNull()

        if (username != null && password != null &&
            username.length == 6 &&
            username.all { it.isLetter() } &&
            password.contains("SWUSTCST")) {

            println("\nLogin Successful")
            println("----------------------------------")

            println("PYTHAGOREAN CHECK")
            println("----------------------------------")

            val a = readNumber("Enter number 1: ")
            val b = readNumber("Enter number 2: ")
            val c = readNumber("Enter number 3: ")

            if (a <= 0 || b <= 0 || c <= 0) {

                println("\nInvalid Input: Numbers must be positive and cannot be zero or negative.\n")
                println("Restarting Program...\n")

            } else {

                println("\nProcessing...\n")

                if (isPythagorean(a, b, c)) {
                    println("Result: These numbers ARE Pythagorean.")
                } else {
                    println("Result: These numbers are NOT Pythagorean.")
                }

                break
            }

        } else {

            println("\nLogin Failed")
            println("Reason:")
            println("- Username must be exactly 6 letters (no numbers)")
            println("- Password must contain SWUSTCST\n")
            println("Restarting Program...\n")

        }

    }

    showFooter()
}

fun showHeader() {
    println("========================================")
    println("        SIMPLE LOGIN VERIFICATION       ")
    println("        Software Quality Assignment     ")
    println("========================================\n")
}

fun showFooter() {
    println("\n========================================")
    println("            Program Finished            ")
    println("========================================")
}

fun readNumber(message: String): Int {
    print(message)
    return readlnOrNull()?.toIntOrNull() ?: 0
}

fun isPythagorean(a: Int, b: Int, c: Int): Boolean {
    return (a*a + b*b == c*c) ||
            (a*a + c*c == b*b) ||
            (b*b + c*c == a*a)
}