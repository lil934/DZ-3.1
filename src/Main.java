import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Степени двойки до N Ввод: N (N ≥ 1). Вывести: 1 2 4 8 ... пока число ≤ N.
        // Подсказка: for (long x = 1; x <= N; x *= 2).
        Scanner sc = new Scanner(System.in);
/*
        int N = sc.nextInt();
        for (long x = 1; x <= N; x *= 2) {
            System.out.print(x + " ");
        }
*/
     //   Сумма цифр числа Ввод: неотрицательное целое n. Вывести: сумму его цифр.
        //   Подсказка: for (; n > 0; n /= 10) sum += n % 10; (обработайте n==0 отдельно).
/*
        int n = sc.nextInt();
        long sum;
        if (n == 0) {
            System.out.println("Введите целое число больше 0 ");
        }
        System.exit(0);
        for (sum = 0; n > 0; n /= 10) {
            sum += n % 10;
        }
        System.out.println("Сумма цифр числа" + " = " + sum);
        */

 // Разворот числа Ввод: одно число n. Вывести: n в обратном порядке.
/*      int n = sc.nextInt();
        int revers = 0;
        while (n != 0) {
            int cloneN = n % 10;
            revers = cloneN + (revers * 10);
            n = n / 10;
        }
        System.out.println(revers);
        */

 //Проверка числа на простоту Ввод: n (n ≥ 2). Вывести: YES, если простое, иначе NO.
        // Подсказка: проверять делители до i*i ≤ n (один for).

        //так и не поняла как сделать через for
/*      int n = sc.nextInt();
        boolean flag = false;
        int i = 2;
        while (i < n) {
            if (n % i == 0) {
                flag = true;
                break;
            }
            i++ ;
        } System.out.println( flag ? ("Число непростое, оно делится на "+i) : " Число простое");*/

        int n = sc.nextInt();
        boolean isSimple = true;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                isSimple = false;
                break;
            }
        }

        System.out.println(isSimple ? "YES" : "NO");

//Арифметическая прогрессия Ввод: a, d, n. Вывести: первые n членов прогрессии: a, a+d, a+2d, ....
// Подсказка: печатайте с пробелом, заканчивайте переводом строки.

        int a = sc.nextInt();
        int d = sc.nextInt();
        int n = sc.nextInt();
        int x = 0;
        for (int i = 0; i <= n; i++) {
            x = a + (i * d);
            System.out.print(x + " ");
        }

    }
}