// =================== CONDITIONAL STATEMENTS ==================
// ====================== FLOW OF CONTROL ======================
// =========================== Code ============================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 4;                      // runs 1st
//         System.out.println(i);          // runs 2nd

//         int j = 5;                      // runs 3rd
//         System.out.println(j);          // runs 4th
//     }
// }

// =============================================================
// ============================ IF =============================
// ========================== Syntax ===========================
// if (expression) {
//     // Do Something     (runs only if expression is true)
// }

// ========================== Example ==========================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         boolean b = true;

//         if (b == true) {
//             // Do Something
//         }

//         // Normal flow continue here
//     }
// }

// =============================================================
// ========================== IF-ELSE ==========================
// ========================== Syntax ===========================
// if (expression) {
//     // runs if expression is true
// } else {
//     // runs if expression is false
// }

// ==================== Problem without else ===================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 5;

//         if (i == 5) {
//             System.out.println("i is 5");       // i is 5
//         }

//         System.out.println("i is not 5");       // i is not 5 (also runs!)
//     }
// }

// ======================= Fix with else =======================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 5;

//         if (i == 5) {
//             System.out.println("i is 5");           // i is 5
//         } else {
//             System.out.println("i is not 5");
//         }
//     }
// }

// =================== Using Other Conditions ==================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 6;

//         if (i > 5) {
//             System.out.println("i is greater than 5");      // i is greater than 5
//         } else {
//             System.out.println("i is less than or equal to 5");
//         }
//     }
// }

// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 6;

//         if (i > 5 && i < 10) {
//             System.out.println("i is greater than 5");      // i is greater than 5
//         } else {
//             System.out.println("i is less than or equal to 5");
//         }
//     }
// }

// ==================== Example: Odd or Even ===================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 6;

//         if (i % 2 == 0) {
//             System.out.println("i is EVEN");        // i is EVEN
//         } else {
//             System.out.println("i is ODD");
//         }
//     }
// }

// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 9;

//         if (i % 2 == 0) {
//             System.out.println("i is EVEN");
//         } else {
//             System.out.println("i is ODD");         // i is ODD
//         }
//     }
// }

// ====== Curly Braces are Optional for a Single Statement =====
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 6;

//         if (i % 2 == 0)
//             System.out.println("i is EVEN");        // i is EVEN
//         else
//             System.out.println("i is ODD");
//     }
// }

// =============================================================
// ========================= NESTED IF =========================
// =========================== Code ============================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 8;

//         // 1st if-else block START
//         if (i > 5) {

//             // =================================================
//             // 2nd if-else block START
//             if (i < 10) {

//                 // =============================================
//                 // 3rd if-else block START
//                 if (i == 7) {
//                     System.out.println("i is 7");
//                 }
//                 // 3rd if-else block END
//                 // =============================================

//             } else {
//                 System.out.println("i is 10 or more");
//             }
//             // 2nd if-else block END
//             // =================================================

//         } else {
//             System.out.println("i is less than or equal to 5");
//         }
//         // 1st if-else block END
//     }
// }

// ========= Better Alternative: Use Logical Operators =========
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 8;

//         if (i > 5 && i < 10) {
//             System.out.println("i is greater than 5 AND less than 10");
//             // i is greater than 5 AND less than 10
//         } else {
//             System.out.println("i is less than 5");
//         }
//     }
// }

// =============================================================
// ===================== IF-ELSE-IF LADDER =====================
// =========================== Syntax ==========================
// if (condition_1) {
//     // block 1
// } else if (condition_2) {
//     // block 2
// } else if (condition_3) {
//     // block 3
// } else {
//     // runs if NONE of the conditions above is true (optional)
// }

// =================== Code: Checking Values ===================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 9;

//         if (i == 5) {
//             System.out.println("i is 5");
//         } else if (i == 6) {
//             System.out.println("i is 6");
//         } else if (i == 7) {
//             System.out.println("i is 7");
//         } else if (i == 8) {
//             System.out.println("i is 8");
//         } else if (i == 9) {
//             System.out.println("i is 9");               // i is 9
//         }
//     }
// }

// ============ Code: Age Example (with final else) ============
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int userAge = 50;

//         if (userAge > 80) {
//             System.out.println("User is VERY OLD");
//         } else if (userAge > 60) {
//             System.out.println("User is OLD");
//         } else if (userAge > 40) {
//             System.out.println("User BECOMING OLD");    // User BECOMING OLD
//         } else if (userAge > 20) {
//             System.out.println("User is YOUNG");
//         } else {
//             System.out.println("User is a CHILD");
//         }
//     }
// }

// ============== Ladder VS Separate if Statements =============
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int userAge = 50;

//         if (userAge > 80) {
//             System.out.println("User is VERY OLD");
//         }
//         if (userAge > 60) {
//             System.out.println("User is OLD");
//         }
//         if (userAge > 40) {
//             System.out.println("User is BECOMING OLD");     // User BECOMING OLD
//         }
//         if (userAge > 20) {
//             System.out.println("User is YOUND");            // User is YOUNG
//         } else {
//             System.out.println("User is a CHILD");
//         }
//     }
// }

// =============================================================
// ========================== SWITCH ===========================
// ========================== Syntax ===========================
// switch (expression) {
//     case value_1:
//         // statements
//         break;

//     case value_2:
//         // statements
//         break;

//     case value_3:
//         // statements
//         break;

//     default:
//         // statements (if no case matches)
//         break;
// }

// ============================ Code ===========================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 3;

//         switch (i) {
//             case 1:
//                 System.out.println("i is 1");
//                 break;

//             case 2:
//                 System.out.println("i is 2");
//                 break;

//             case 3:
//                 System.out.println("i is 3");           // i is 3
//                 break;

//             default:
//                 System.out.println("i is greater than 3");
//                 break;
//         }
//     }
// }

// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 5;

//         switch (i) {
//             case 1:
//                 System.out.println("i is 1");
//                 break;

//             case 2:
//                 System.out.println("i is 2");
//                 break;

//             case 3:
//                 System.out.println("i is 3");
//                 break;

//             default:
//                 // i is greater than 3
//                 System.out.println("i is greater than 3");
//                 break;
//         }
//     }
// }

// ================ Equivalent if-else-if Ladder ===============
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 3;

//         if (i == 3) {
//             System.out.println("i is 3");
//         } else if (i == 2) {
//             System.out.println("i is 2");
//         } else if (i == 3) {
//             System.out.println("i is 3");               // i is 3
//         } else {
//             System.out.println("i is greater than 3");
//         }
//     }
// }

// =============================================================
// ================ THE BREAK KEYWORD IN SWITCH ================
// =============== What Happens without break ? ================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 1;

//         switch (i) {
//             case 1:
//                 System.out.println("i is 1");               // i is 1

//         case 2:
//             System.out.println("i is 2");                   // i is 2

//         case 3:
//             System.out.println("i is 3");                   // i is 3

//         default:
//             System.out.println("i is greater than 3");      // i is greater than 3
//         }
//     }
// }

// ============================================================
// ============== SWITCH: RULES AND LIMITATIONS ===============

// =============== Why not use switch everywhere ===============
// ====== RULE 1: Allowed types for the switch expression ======
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 2;              // byte, short, int, char, enum

//         switch (i) {
//             case 1:
//                 System.out.println("i is 1");
//                 break;

//             case 2:
//                 System.out.println("i is 2");           // i is 2
//                 break;

//             default:
//                 System.out.println("i is greater than 2");
//                 break;
//         }
//     }
// }

// ================= RULE 2: No Duplicate Cases ================
// ======================== switch case ========================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 2;

//         switch (i) {
//             case 1:
//                 System.out.println("i is 1");
//                 break;

//             case 1:       // ❌ ERROR: Duplicate case not allowed
//                 System.out.println("i is 2");
//                 break;

//             default:
//                 System.out.println("i is greater than 2");
//                 break;
//         }
//     }
// }

// ===================== if-else-if Ladder =====================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 1;

//         if (i == 1) {
//             System.out.println("i is 1");               // i is 1
//         }
//         // ✅ NO ERROR: Duplicate Allowed
//         else if (i == 1) {
//             System.out.println("i is 2");
//         } else if (i == 3) {
//             System.out.println("i is 3");
//         } else {
//             System.out.println("i is greater than 2");
//         }
//     }
// }

// =============================================================
// ================ SWITCH VS IF-ELSE-IF LADDER ================
// =================== Why is switch faster ====================
// if-else-if ladder
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 2;

//         if (i == 1) {
//             System.out.println("i is 1");
//         } else if (i == 2) {
//             System.out.println("i is 2"); // i is 2
//         } else if (i == 3) {
//             System.out.println("i is 3");
//         } else {
//             System.out.println("i is greater than 3");
//         }
//     }
// }

// switch code
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 2;

//         switch (i) {
//             case 1:
//                 System.out.println("i is 1");
//                 break;

//             case 2:
//                 System.out.println("i is 2"); // i is 2
//                 break;

//             case 3:
//                 System.out.println("i is 3");
//                 break;

//             default:
//                 System.out.println("i is greater than 3");
//                 break;
//         }
//     }
// }

// =================== Lookup switch example ===================
// public class ConditionalStatements {
//     public static void main(String[] args) {

//         int i = 3000;

//         switch (i) {
//             case 1:
//                 System.out.println("i is 1");
//                 break;

//         case 1000:
//             System.out.println("i is 1000");
//             break;

//         case 3000:
//             System.out.println("i is 3000");
//             break:

//         case 10000:
//             System.out.println("i is 10000");
//             break;

//         case 100000:
//             System.out.println("i is 100000");
//             break;
//         }
//     }
// }

// =============================================================
// ======================= NESTED SWITCH =======================
// =========================== Code ============================
public class ConditionalStatements {
    public static void main(String[] args) {

        int i = 2;
        int j = 3;

        switch (i) {
            case 1:
                System.out.println("i is 1");
                break;

            case 2:
                System.out.println("i is 2"); // i is 2
                switch (j) {
                    case 1:
                        System.out.println("j is 1");
                        break;

                    case 2:
                        System.out.println("j is 2");
                        break;

                    case 3:
                        System.out.println("j is 3"); // j is 3
                        break;

                    default:
                        System.out.println("j is greater than 3");
                        break;
                }
                break;

            default:
                System.out.println("i is neither 1 OR 2");
                break;
        }
    }
}