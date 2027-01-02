// Here, 'package JavaOperators' is used just because we create a folder inside src folder, it doesn't harm / affect our code
package JavaOperators;

// =============================== Example ===============================
//public class Operators {
//    static void main(String[] args) {
//
//        int solvedWeek_1 = 40;
//        int solvedWeek_2 = 35;
//
////        + is the operator, it performs addition
//        int totalSolved = solvedWeek_1 + solvedWeek_2;
//    }
//}

// ======================================================================
// ======================== ARITHMETIC OPERATORS ========================
// ======================================================================
// ============================== Example ===============================
//public class Operators {
//    static void main(String[] args) {
//
//        int firstNumber = 25;
//        int secondNumber = 15;
//
//        int addition = firstNumber + secondNumber;
//        int subtraction = firstNumber - secondNumber;
//        int multiplication = firstNumber * secondNumber;
//        int division = firstNumber / secondNumber;
//        int modulus = firstNumber % secondNumber;
//
//        System.out.println(addition);                   // 40
//        System.out.println(subtraction);                // 10
//        System.out.println(multiplication);             // 735
//        System.out.println(division);                   // 1
//        System.out.println(modulus);                    // 10
//    }
//}

// ========================== Integer Division ==========================
// ============================== Example ===============================
//public class Operators {
//    static void main(String[] args) {
//
//        int a = 5;
//        int b = 2;
//
//        System.out.println(a / b);                      // 2
//        System.out.println((double) a / b);             // 2.5
//    }
//}

// ======================================================================
// ======================== RELATIONAL OPERATORS ========================
// ======================================================================
// ============================== Example ===============================
//public class Operators {
//    static void main(String[] args) {
//
//        int firstNumber = 45;
//        int secondNumber = 50;
//
//        System.out.println(firstNumber == secondNumber);        // false
//        System.out.println(firstNumber != secondNumber);        // true
//        System.out.println(firstNumber > secondNumber);         // false
//        System.out.println(firstNumber < secondNumber);         // true
//        System.out.println(firstNumber >= secondNumber);        // false
//        System.out.println(firstNumber <= secondNumber);        // true
//    }
//}

// ======================================================================
// ========================= LOGICAL OPERATORS ==========================
// ======================================================================
// ============================== Example ===============================
//public class Operators {
//    static void main(String[] args) {
//
////        LOGICAL AND (&&)
//        System.out.println(true && true);               // true
//        System.out.println(true && false);              // false
//        System.out.println(false && true);              // false
//        System.out.println(false && false);             // false
//
////        LOGICAL OR (||)
//        System.out.println(true || true);               // true
//        System.out.println(true || false);              // true
//        System.out.println(false || true);              // true
//        System.out.println(false || false);             // false
//
////        LOGICAL NOT (!)
//        System.out.println(!true);                      // false
//        System.out.println(!false);                     // true
//    }
//}

// ======================================================================
// ======================== ASSIGNMENT OPERATORS ========================
// ======================================================================
// ============================== Example ===============================
//public class Operators {
//    static void main(String[] args) {
//
//        int userNumber = 100;
//
//        userNumber += 20;
//        System.out.println(userNumber);             // 120
//
//        userNumber -= 10;
//        System.out.println(userNumber);             // 110
//
//        userNumber *= 2;
//        System.out.println(userNumber);             // 220
//
//        userNumber /= 4;
//        System.out.println(userNumber);             // 55
//
//        userNumber %= 30;
//        System.out.println(userNumber);             // 25
//    }
//}

// =====================================================================
// ========================== UNARY OPERATORS ==========================
// =====================================================================
// ==================== Unary Plus and Unary Minus =====================
// ============================== Example ==============================
//public class Operators {
//    static void main(String[] args) {
//
//        int a = 5;
//
////        Unary Plus (+)
//        int b = +a;
//        System.out.println(b);          // 5
//
////        Unary Minus (-)
//        int c = -a;
//        System.out.println(c);          // -5
//    }
//}

// ====================== Increment and Decrement ======================
// ============================== Example ==============================
//public class Operators {
//    static void main(String[] args) {
//
////        Pre-Increment
//        int a = 10;
//        System.out.println(++a);            // 11
//
////        Post-Increment
//        int b = 10;
//        System.out.println(b++);            // 10
//
////        Pre-Decrement
//        int c = 10;
//        System.out.println(--c);            // 9
//
////        Post-Decrement
//        int d = 10;
//        System.out.println(d--);            // 10
//    }
//}

// ==================== Prefix and Postfix Together ====================
// ============================== Example ==============================
//public class Operators {
//    static void main(String[] args) {
//
//        int activeUsers = 100;
//
//        int prefix = ++activeUsers;
//        int postfix = activeUsers++;
//
//        System.out.println(prefix);             // 101
//        System.out.println(postfix);            // 101
//        System.out.println(activeUsers);        // 102
//    }
//}

// =====================================================================
// ========================= BITWISE OPERATORS =========================
// =====================================================================
// ============================== Example ==============================
//public class Operators {
//    static void main(String[] args) {
//
//        int x = 6;          // Binary: 00000110
//        int y = 3;          // Binary: 00000011
//
////        Bitwise Complement (~)
//        System.out.println(~x);                 // -7
//        System.out.println(~y);                 // -4
//
////        Bitwise AND (&)
//        System.out.println(x & y);              // 2
////        Bitwise OR (|)
//        System.out.println(x | y);              // 7
////        Bitwise XOR (^)
//        System.out.println(x ^ y);              // 5
//
////        Left Shift (<<)
//        System.out.println(x << 1);             // 12
//        System.out.println(y << 1);             // 6
//
////        Right Shift (>>)
//        System.out.println(x >> 1);             // 3
//        System.out.println(y >> 1);             // 1
//    }
//}

// =====================================================================
// ========================= TERNARY OPERATOR ==========================
// =====================================================================
// ============================== Example ==============================
//public class Operators {
//    static void main(String[] args) {
//
//        int solvedProblems = 300;
//
//        String userLevel = (solvedProblems >= 300) ? "Advanced" : "Intermediate";
//
//        System.out.println(userLevel);          // Advanced
//    }
//}

// =====================================================================
// ======================== INSTANCEOF OPERATOR ========================
// =====================================================================
// ============================== Example ==============================
//public class Operators {
//    static void main(String[] args) {
//
//        String track = "Java with DSA";
//
//        boolean result = track instanceof String;
//        System.out.println(result);                 // true
//    }
//}

// =====================================================================
// ======================== OPERATOR PRECEDENCE ========================
// =====================================================================
// ============================== Example ==============================
public class Operators {
    static void main(String[] args) {

        int result = 10 + 5 * 2;                // Follow BODMAS
        System.out.println(result);             // 20
    }
}