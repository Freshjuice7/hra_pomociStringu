import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> seznamMest = new ArrayList<>();
        //seznamMest.add("Krung Thep Maha Nakhon Amon Rattanakosin Mahinthara Yuthaya Mahadilok Phop Noppharat Ratchathani Burirom Udomratchaniwet Mahasathan Amon Piman Awatan Sathit Sakkathattiya Witsanukam Prasit");
        seznamMest.add("brno");
        seznamMest.add("praha");
        seznamMest.add("plzen");
        seznamMest.add("bratislava");
        seznamMest.add("praha");
        seznamMest.add("olomouc");
        seznamMest.add("beroun");

        String mestoNove = seznamMest.get((int) (Math.random() * seznamMest.size()));
        String zamichane = zamichej(mestoNove);
        //String mesto = seznamMest.get(0);


        Scanner sc = new Scanner(System.in);
        System.out.println("Uhádni město: " + zamichane);
        System.out.print("Tvůj tip: ");
        String tip = sc.nextLine();

        if (tip.equalsIgnoreCase(mestoNove)) {
            System.out.println("Správně! :D");
        } else {
            System.out.println("Špatně. Správná odpověď je: " + mestoNove);
        }

        sc.close();
    }

    public static String zamichej(String text) {

        char[] znaky = text.toCharArray();
        Random rand = new Random();

        for (int i = 0; i < znaky.length; i++) {
            int j = rand.nextInt(znaky.length);
            char temp = znaky[i];
            znaky[i] = znaky[j];
            znaky[j] = temp;
        }


        return new String(znaky);
    }
}
