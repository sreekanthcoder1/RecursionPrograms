public class PrintingNumber {
    String name ="sreekanth";

    void name1(String name){
        System.out.println(name);
        name1(name);

    }

    public static void main(String[] args) {
        PrintingNumber printingNumber = new PrintingNumber();
        printingNumber.name1(printingNumber.name);





    }
}
