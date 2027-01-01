// =========================== LOOPS ===========================
// ================== Why do we need Loops ? ===================
// ================ Print numbers from 1 to 10 =================
// =========================== Way 1 ===========================
// public class Loops {
// public static void main(String[] args) {

// System.out.println(1); // 1
// System.out.println(2); // 2
// System.out.println(3); // 3
// System.out.println(4); // 4
// System.out.println(5); // 5
// System.out.println(6); // 6
// System.out.println(7); // 7
// System.out.println(8); // 8
// System.out.println(9); // 9
// System.out.println(10); // 10
// }
// }

// =========================== Way 2 ===========================
// public class Loops {
// public static void main(String[] args) {

// int i = 1;
// System.out.println(i); // 1
// i++;

// System.out.println(i); // 2
// i++;

// System.out.println(i); // 3
// i++;

// System.out.println(i); // 4
// i++;

// System.out.println(i); // 5
// i++;

// System.out.println(i); // 6
// i++;

// System.out.println(i); // 7
// i++;

// System.out.println(i); // 8
// i++;

// System.out.println(i); // 9
// i++;

// System.out.println(i); // 10
// }
// }

// =============================================================
// ======================== WHILE LOOP =========================
// ========================== Syntax ===========================
// while (expression) {
// // do something
// // Increment / Decrement
// }

// =============================================================
// ========================== Example ==========================
// public class Loops {
// public static void main(String[] args) {

// int i = 1;

// while (i <= 10) {
// System.out.println(i); // 1 2 3 4 5 6 7 8 9 10
// i++;
// }
// }
// }

// =============================================================
// ======================= INFINITE LOOP =======================
// =============================================================
// ==================== Code (no increment) ====================
// public class Loops {
// public static void main(String[] args) {

// int i = 1;

// while (i <= 10) {
// System.out.println(i); // 1 1 1 1 1 1... and so on
// }
// }
// }

// ======================== Curly Braces =======================
// public class Loops {
// public static void main(String[] args) {

// int i = 1;

// while (i <= 10)
// System.out.println(i);
// i++;
// }
// }

// =============================================================
// ================== Reverse Loop (10 to 1) ===================
// public class Loops {
// public static void main(String[] args) {

// int i = 10;

// while (i >= 1) {
// System.out.println(i); // 10 9 8 7 6 5 4 3 2 1
// i--;
// }
// }
// }

// ======== Using ++ inside the Condition (common Trap) ========
// public class Loops {
// public static void main(String[] args) {

// int i = 1;

// while (i++ <= 10) {
// System.out.println(i); // 2 3 4 5 6 7 8 9 10 11
// }
// }
// }

// ============================ Fix ============================
// public class Loops {
// public static void main(String[] args) {

// int i = 0;

// while (i++ < 10) {
// System.out.println(i); // 1 2 3 4 5 6 7 8 9 10
// }
// }
// }

// =============================================================
// ======================= DO-WHILE LOOP =======================
// ========================== Syntax ===========================
// do {
// // Do Something
// } while (expression);

// ========================== Example ==========================
// public class Loops {
// public static void main(String[] args) {

// int i = 1;

// do {
// System.out.println(i); // 1 2 3 4 5 6 7 8 9 10
// i++;
// } while (i <= 10);
// }
// }

// ===================== Proof with i = 11 =====================
// public class Loops {
// public static void main(String[] args) {

// int i = 11;

// // while Loop
// while (i <= 10) {
// System.out.println(i); // No OUTPUT
// i++;
// }

// // do-while Loop
// do {
// System.out.println(i); // 11
// i++;
// } while (i <= 10);
// }
// }

// =============================================================
// ========================= FOR LOOP ==========================
// ========================== Syntax ===========================
// for (initialization; condition; update) {
// // do something
// }

// ========================== Example ==========================
// ======================= Print 1 to 10 =======================
// public class Loops {
// public static void main(String[] args) {

// for (int i = 1; i <= 10; i++) {
// System.out.println(i); // 1 2 3 4 5 6 7 8 9 10
// }
// }
// }

// ====================== Reverse for Loop =====================
// public class Loops {
// public static void main(String[] args) {

// for (int i = 10; i >= 1; i--) {
// System.out.println(i); // 10 9 8 7 6 5 4 3 2 1
// }
// }
// }

// =============================================================
// ==================== VARIATIONS IN LOOPS ====================
// ====================== Empty Loop Body ======================
// public class Loops {
// public static void main(String[] args) {

// int i = 5;

// while (i < 10) {
// // Nothing here
// }

// System.out.println("Hello"); // Never Reached
// }
// }

// ===================== Infinite for Loops ====================
// ============================ Code ===========================
// public class Loops {
// public static void main(String[] args) {

// for (; ;) {
// // Prints Hello forever
// System.out.println("hello");
// }
// }
// }

// ============== Comma-Separated Variable in for ==============
// ========================== Syntax ===========================
// public class Loops {
// public static void main(String[] args) {

// for (int i = 1, j = 1; condition; i++, j += 2) {
// // Do something
// }
// }
// }

// ========================== Example ==========================
// public class Loops {
// public static void main(String[] args) {

// for (int i = 1, j = 1; i <= 5; i++, j += 2) {
// System.out.println(i * j); // 1 6 15 28 45
// }
// }
// }

// ================== Use 3 or more Variables ==================
// public class Loops {
// public static void main(String[] args) {

// for (int i = 1, j = 1, k = 1; i <= 10; i++, j+= 2, k *= 2) {
// // Do Something
// }
// }
// }

// ============ Multiple Condition Cannot use Comma ============
// public class Loops {
// public static void main(String[] args) {

// for (int i = 1, j = 1; i <= 10, j <= 5; ...) {
// // Do Something
// }
// }
// }

// public class Loops {
// public static void main(String[] args) {

// for (int i = 1, j = 1; i <= 10 && j <= 5; i++, j += 2) {
// System.out.println(i * j); // 1 6 15
// }
// }
// }

// ================ Any Boolean Condition Works ================
// public class Loops {
// public static void main(String[] args) {

// boolean b = true;

// for (int i = 1; b == true; i++) {
// // Some code

// if (someCondition) {
// b = false; // the loop stops at the next check
// }
// }
// }
// }

// =============================================================
// ======================= NESTED LOOPS ========================
// ========================== Syntax ===========================
// for (int i = 1; i <= 5; i++) { // Outer Loop
// for (int j = 1; j <= 5; j++) { // Inner Loop
// // Do Something
// }
// }

// =============================================================
// ============= PATTERN PINTING WITH NESTED LOOPS =============
// =================== Right-Angled Triangle ===================
// public class Loops {
// public static void main(String[] args) {

// // 5 rows
// for (int i = 1; i <= 5; i++) {
// // i stars in row i
// for (int j = 1; j <= i ; j++) {
// // Print: stays on the same line
// System.out.print("* ");
// }
// // move to the next line
// System.out.println();
// }
// }
// }

// =============================================================
// =============== THE BREAK STATEMENT IN LOOPS ================
// ========================== Example ==========================
// public class Loops {
// public static void main(String[] args) {

// for (int i = 1; i <= 10; i++) {
// System.out.println(i); // 1 2 3 4 5 6
// if (i > 5) {
// break;
// }
// }
// }
// }

// ====================== Why use break ? ======================
// public class Loops {
// public static void main(String[] args) {

// boolean b = false;

// for (int i = 1; i <= 10; i++) {
// // So Something

// if (b == true) {
// break; // Exit whenever b become true, for any reasom
// }
// }
// }
// }

// ================= Check if a number is prime ================
// public class Loops {
// public static void main(String[] args) {

// int p = 9;
// int i;

// for (i = 2; i < p; i++) {
// if (p % i == 0) {
// System.out.println("Number is not prime");
// break;
// }
// }

// if (i == p) {
// System.out.println("Number is Prime");
// }
// }
// }

// =============================================================
// ================== THE CONTINUE STATEMENT ===================
// =============================================================
// ============= Print only odd numbers (1 to 10) ==============
// ===================== Way 1: using if =======================
// public class Loops {
// public static void main(String[] args) {

// for (int i = 1; i <= 10; i++) {
// if (i % 2 != 0) {
// System.out.println(i); // 1 3 5 7 9
// }
// }
// }
// }

// =================== Way 2: using continue ===================
// public class Loops {
// public static void main(String[] args) {

// for (int i = 1; i <= 10; i++) {
// if (i % 2 == 0) {
// continue;
// }
// System.out.println(i); // 1 3 5 7 9
// }
// }
// }

// =============================================================
// ============ break AND continue IN NESTED LOOPS =============
// =============================================================
// ============= Example: break in the inner loop ==============
// public class Loops {
// public static void main(String[] args) {

// for (int i = 1; i <= 10; i++) {
// for (int j = 1; j <= i; j++) {
// System.out.print("* ");
// if (j >= 5) {
// break;
// }
// }
// System.out.println();
// }
// }
// }

/*
 * OUTPUT:
 * 
 * *
 * * *
 * * * *
 * * * * *
 * * * * *
 * * * * *
 * * * * *
 * * * * *
 * * * * *
 */

// =============================================================
// ====================== LABELS IN JAVA =======================
// =============================================================
// ========================== Syntax ===========================
// public class Loops {
//     public static void main(String[] args) {

//         labelName: for (....) {
//             ....
//             break labelName;            // or: continue labelName;
//         }
//     }
// }

// =============================================================
// ========= Break the outer loop from the inner loop ==========
// public class Loops {
//     public static void main(String[] args) {

//         outer: for (int i = 1; i <= 10; i++) {
//             inner: for (int j = 1; j <= i; j++) {
//                 System.out.print("* ");
//                 if (j >= 5) {
//                     break outer;            // exits BOTH loops
//                 }
//             }
//             System.out.println();
//         }
//     }
// }

/*
OUTPUT

 * 
 * *
 * * *
 * * * *
 * * * * *
 */

// =============================================================
// ================== CODE BLOCKS WITH LABELS ==================
// =============================================================
// =========================== Code ============================
// public class Loops {
// public static void main(String[] args) {

// first: {
// second: {
// third: {
// System.out.println("Hello"); // Hello
// // Jumps out to the end of the block named "first"
// break first;
// }
// }
// }
// }
// }