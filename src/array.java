import java.sql.SQLOutput;

public class array {
    public static void main(String [] args) {
        int [] a;
        int b[] = {1, 2, 3};
        for (int x: b) {
            System.out.println(x);
        }
        System.out.println();
        for (int i=0; i<3; i++) {
            System.out.println(b[i]);
        }

    }
}
