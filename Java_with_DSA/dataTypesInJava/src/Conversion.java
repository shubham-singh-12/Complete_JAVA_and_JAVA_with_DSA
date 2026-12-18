// ========================== TYPE CONVERSION ==========================
// ======================== IMPLICIT CONVERSION ========================
// =============================== Code ================================
//public class Conversion {
//    static void main(String[] args) {
//
//        byte num = 127;                     // small type (1 byte)
//        long num_2 = num;                   // stored into a bigger type (8 bytes), no error
//
//        System.out.println(num_2);          // 127
//    }
//}

// ======================== EXPLICIT CONVERSION ========================
// ============================== Syntax ===============================
//smallerDataType variableName = (smallerDataType) (biggerValue);

// ======================= Error without casting =======================
//public class Conversion {
//    static void main(String[] args) {
//
//        long num_1 = 123456789L;
//        int num_2 = num_1;          // ❌ ERROR: long cannot be converted to int
//
//        System.out.println(num_2);
//        // Compile-time error: incompatible types, possible lossy conversion from long to int
//    }
//}

// ==================== Fixed with an explicit cast ====================
public class Conversion {
    static void main(String[] args) {

        long num_1 = 123456789L;
        int num_2 = (int) (num_1);

        System.out.println(num_2);              // 123456789
    }
}