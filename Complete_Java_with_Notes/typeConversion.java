// ==================== IMPLICIT CONVERSION =====================
// ============================ Code ============================
// public class typeConversion {
//     public static void main(String[] args) {

//         byte b = 24;
//         int i;                  // Declared only, not defined

//         i = b;                  // Works without any extra syntax

//         System.out.println(i);              // 24
//     }
// }

// =============================================================
// ======================== CHAR TO INT ========================
// =========================== Code ============================
// public class typeConversion {
//     public static void main(String[] args) {

//         char myCharacter = 'a';
//         int myInteger;

//         myInteger = myCharacter;            // No Casting Needed

//         System.out.println(myInteger);              // 97
//     }
// }

// =============================================================
// ==================== EXPLICIT CONVERSION ====================
// =========================== Code ============================
// public class typeConversion {
//     public static void main(String[] args) {

//         int integerNumber = 300;
//         byte byteNumber;

//         byteNumber = integerNumber;     // Type mismatch: cannot convert from int to byte

//         System.out.println(byteNumber);
//     }
// }

// =============================================================
// ======================== FIX: CASTING =======================
// =========================== Syntax ==========================
// public class typeConversion {
//     public static void main(String[] args) {

//         int integerNumber = 300;
//         byte byteNumber;

//         // ❌ WRONG
//         // byteNumber = integerNumber

//         // ✅ CORRECT
//         byteNumber = (byte) integerNumber;

//         System.out.println(byteNumber);             // 44
//     }
// }

// =============================================================
// =================== TRUNCATING CONVERSION ===================
// =========================== Code ============================
// public class typeConversion {
//     public static void main(String[] args) {

//         float myFloat = 16.25f;
//         int myInteger;

//         // ❌ Type mismatch: cannot convert from float to int
//         // myInteger = myFloat;

//         // ✅ CORRECT
//         myInteger = (int) myFloat;
//         System.out.println(myInteger);              // 16
//     }
// }

// =============================================================
// ================== CODE FOR ALL CONVERSION ==================
// ==================== IMPLICIT CONVERSION ====================
// =========================== Code ============================
// public class typeConversion {
//     public static void main(String[] args) {

//         // ===================== byte TO int ===================
//         byte byteNumber = 24;
//         int firstInteger = byteNumber;
//         System.out.println(firstInteger);              // 24

//         // =====================================================
//         // ==================== char TO int ====================
//         char myCharacter = 'a';

//         // Implicit (widening) conversion
//         int secondInteger = myCharacter;
//         System.out.println(secondInteger);          // 97
//     }
// }

// =============================================================
// ==================== EXPLICIT CONVERSION ====================
// =========================== Code ============================
// public class typeConversion {
//     public static void main(String[] args) {

//         // ==================== int to byte ====================
//         int integerNumber = 24;

//         // ❌ Type mismatch: cannot convert from int to byte
//         // byte byteNumber = integerNumber;

//         // ✅ CORRECT (Explicit Casting)
//         byte byteNumber = (byte) integerNumber;
//         System.out.println(byteNumber);                 // 24

//         // =====================================================
//         int secondInteger = 300;

//         // 300 is out of byte range
//         byte secondByte = (byte) secondInteger;
//         System.out.println(secondByte);                 // 44
//         System.out.println(300 % 256);                  // 44
//     }
// }

// =============================================================
// =================== TRUNCATING CONVERSION ===================
// =========================== code ============================
// public class typeConversion {
//     public static void main(String[] args) {

//         // ==================== float to int ===================
//         float floatingNumber = 15.678f;

//         // ❌ Type mismatch: cannot convert from float to int
//         // int integerNumber = floatingNumber;

//         // ✅ CORRECT (Explicit Casting)
//         int integerNumber = (int) floatingNumber;
//         System.out.println(integerNumber);              // 15
//     }
// }

// =============================================================
// ==================== BOOLEAN CONVERSION =====================
// =========================== Code ============================
// public class typeConversion {
//     public static void main(String[] args) {

//         boolean booleanNumber = false;

//         // ❌ ERROR: Type mismatch: Cannot convert from boolean to int
//         int firstInteger = booleanNumber;

//         // ❌ ERROR: Cannot cast from boolean to int
//         int secondInteger = (int) booleanNumber
//     }
// }

// =============================================================
// ====================== TYPE PROMOTION =======================
// =========================== Code ============================
// public class typeConversion {
//     public static void main(String[] args) {

//         byte byteNumber = 50;

//         // ❌ ERROR: Type mismatch: cannot convert from int to byte
//         byteNumber = byteNumber * 2;
//     }
// }



// ============================= FIX ===========================
// =========================== Code ============================
// public class typeConversion {
//     public static void main(String[] args) {
        
//         byte byteNumber = 50;

//         // Brackets needed
//         byteNumber = (byte) (byteNumber * 2);

//         System.out.println(byteNumber);                 // 100
//     }
// }


// =============================================================
// =============== CODE DEMONSTRATING PROMOTION ================
// =========================== Code ============================
public class typeConversion {
    public static void main(String[] args) {
        
        byte byteNumber = 10;
        char character = 'a';
        short shortNumber = 100;
        int integerNumber = 1000;
        float floatingNumber = 2.5f;
        double doubleNumber = 0.5;

        // float * byte => float
        System.out.println("float * byte = " + (floatingNumber * byteNumber));          // 25.0

        // int / char => int
        System.out.println("int / char = " + (integerNumber / character));              // 10

        // double * short => double
        System.out.println("double * short = " + (doubleNumber * shortNumber));         // 50.0

        double result = (floatingNumber * byteNumber) + (integerNumber / character) - (doubleNumber * shortNumber);

        System.out.println("Result = " + result);                                       // -15.0
    }
}