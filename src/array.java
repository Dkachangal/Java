import java.sql.SQLOutput;

public class array {
    public static void main(String [] args) {
        int [] a;
        int b[] = {1, 2, 3};
        // For Each Loop
        for (int x: b) {
            System.out.println(x);
        }
        System.out.println();
        // For Loop
        for (int i=0; i<3; i++) {
            System.out.println(b[i]);
        }
        System.out.println();
        // While Loop
        int i=0;
        while (i<3) {
            System.out.println(b[i]);
            i++;
        }
        System.out.println();
        // Do-While Loop
        int m=0;
        do {
            System.out.println(b[m]);
            m++;
        } while (m<3);
        System.out.println();

    }
}
