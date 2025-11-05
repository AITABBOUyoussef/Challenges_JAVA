import java.util.Arrays;
public class DeuxiemePlusGrand {
    public static void main(String[] args) {
        int[] tableau = {4, 9, 1, 8, 3};
//         {10, 5, 20, 15}
        int max = 0;
        int Max2 = 0;
        for (int nombre : tableau) {
            if (nombre > max) {
                Max2 = max;
                max = nombre;
            } else if (nombre > Max2 && nombre != max) {
                Max2 = nombre;
            }
        }
        System.out.println("Le tableau est: " + Arrays.toString(tableau));
            System.out.println("Le deuxième plus grand élément est: " + Max2);
    }
}