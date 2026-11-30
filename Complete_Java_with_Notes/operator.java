// =================== ARITHMETIC OPERATORS ====================
// =========================== Code ============================
// public class operator {
//     public static void main(String[] args) {

//         int firstNumber = 5;
//         int secondNumber = 10;

//         int addition = firstNumber + secondNumber;
//         System.out.println(addition);                   // 15

//         int subtraction = firstNumber - secondNumber;
//         System.out.println(subtraction);                // -5

//         int multiplication = firstNumber * secondNumber;
//         System.out.println(multiplication);             // 50

//         int division = secondNumber / firstNumber;
//         System.out.println(division);                   // 2

//         int modulus = secondNumber % firstNumber;
//         System.out.println(modulus);                    // 0

//     }
// }



// =============================================================
// =================== ASSIGNMENT OPERATORS ====================
// ========================== Syntax ===========================
// variable operator= value
//             OR
// variable = variable operator value

// ============================ Code ===========================
// public class operator {
//     public static void main(String[] args) {
//         int firstNumber = 5;

//         firstNumber += 2;
//         // Same as: firstNumber = firstNumber + 2
//         System.out.println(firstNumber);                // 7

//         firstNumber -= 2;
//         // Same as: firstNumber = firstNumber - 2
//         System.out.println(firstNumber);                // 5

//         firstNumber *= 2;
//         // Same as: firstNumber = firstNumber * 2
//         System.out.println(firstNumber);                // 10

//         firstNumber /= 2;
//         // Same as: firstNumber = firstNumber / 2
//         System.out.println(firstNumber);                // 5

//         firstNumber %= 2;
//         // Same as: firstNumber = firstNumber % 2
//         System.out.println(firstNumber);                // 1
//     }
// }

// ================= Bitwise & Shift Assignment ================
// =========================== Code ============================
// public class operator {
//     public static void main(String[] args) {
        
//         int firstNumber = 5;

//         firstNumber &= 3;
//         // Same as: firstNumber = firstNumber & 3;
//         System.out.println(firstNumber);                // 1

//         firstNumber |= 6;
//         // Same as: firstNumber = firstNumber | 6;
//         System.out.println(firstNumber);                // 7

//         firstNumber ^= 3;
//         // Same as: firstNumber = firstNumber ^ 3
//         System.out.println(firstNumber);                // 4

//         firstNumber <<= 2;
//         // Same as: firstNumber = firstNumber << 2
//         System.out.println(firstNumber);                // 16

//         firstNumber >>= 1;
//         // Same as: firstNumber = firstNumber >> 1
//         System.out.println(firstNumber);                // 8

//         firstNumber >>>= 1;
//         // Same as: firstNumber = firstNumber >>> 1
//         System.out.println(firstNumber);                // 4
//     }
// }



// =============================================================
// ====================== UNARY OPERATORS ======================
// =========================== Code ============================
// public class operator {
//     public static void main(String[] args) {
    
//         int firstNumber = 5;

//         // Unary Plus (+)
//         System.out.println(firstNumber);                // 5

//         // Unary Minus (-)
//         System.out.println(-firstNumber);               // -5

//         // Prefix Increment (++a)
//         System.out.println(++firstNumber);              // 6
//         System.out.println(firstNumber);                // 6

//         // Postfix Increment (a++)
//         System.out.println(firstNumber++);              // 6
//         System.out.println(firstNumber);                // 7

//         // Prefix Decrement (--a)
//         System.out.println(--firstNumber);              // 6
//         System.out.println(firstNumber);                // 6

//         // Postfix Decrement (a--)
//         System.out.println(firstNumber--);              // 6
//         System.out.println(firstNumber);                // 5

//         // Logical Complement / NOT (!)
//         boolean isJavaFun = true;
//         System.out.println(!isJavaFun);                 // false
//     }
// }



// =============================================================
// =================== RELATIONAL OPERATORS ====================
// ============================ Code ===========================
// public class operator {
//     public static void main(String[] args) {
        
//         byte firstNumber = 5;
//         byte secondNumber = 10;

//         // Equal to (==)
//         System.out.println(firstNumber == secondNumber);   //false

//         // Not Equal to (!=)
//         System.out.println(firstNumber != secondNumber);   // true

//         // Greater than (>)
//         System.out.println(firstNumber > secondNumber);   // false

//         // Less than (<)
//         System.out.println(firstNumber < secondNumber);    // true

//         // Greater than or Equal to (>=)
//         System.out.println(firstNumber >= secondNumber);  // false

//         // Less than or Equal to (<=)
//         System.out.println(firstNumber <= secondNumber);   //true
//     }
// }



// =============================================================
// ===================== BITWISE OPERATORS =====================
// =========================== Code ============================
public class operator {
    public static void main(String[] args) {
        
        byte firstNumber = 2;
        byte secondNumber = 3;

        // Bitwise AND (&)
        System.out.println(firstNumber & secondNumber);     // 2

        // Bitwise OR (|)
        System.out.println(firstNumber | secondNumber);     // 3

        // Bitwise XOR (^)
        System.out.println(firstNumber ^ secondNumber);     // 1

        // Bitwise NOT (~)
        System.out.println(~firstNumber);                   // -3
        System.out.println(~secondNumber);                  // -4
    }
}