public class PrintNumbers {


    static void callingResursion(int n) {
        if (n < 1) {
            return;
        }
            System.out.println(n);
        callingResursion(n-1);

        }
    public static void main(String[] args) {
      callingResursion(3);

    }
}
