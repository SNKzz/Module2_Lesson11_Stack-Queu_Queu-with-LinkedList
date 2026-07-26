public class App {
    public static void main(String[] args) throws Exception {
        MyLinkedListQueu queu = new MyLinkedListQueu();
        queu.enqueu(10);
        queu.enqueu(20);
        queu.dequeu();
        queu.dequeu();

        queu.enqueu(30);
        queu.enqueu(40);

        System.out.println("- Dequeu item is: " +queu.dequeu().key);
    }
}
