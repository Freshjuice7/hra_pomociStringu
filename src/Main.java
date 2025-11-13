import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> seznamMest = new ArrayList<>();
        //seznamMest.add("Krung Thep Maha Nakhon Amon Rattanakosin Mahinthara Yuthaya Mahadilok Phop Noppharat Ratchathani Burirom Udomratchaniwet Mahasathan Amon Piman Awatan Sathit Sakkathattiya Witsanukam Prasit");
        seznamMest.add("Brno");
        seznamMest.add("Praha");
        seznamMest.add("Plzeň");
        seznamMest.add("Bratislava");
        seznamMest.add("Praha");
        seznamMest.add("Olomouc");
        seznamMest.add("Beroun");

        String mesto = seznamMest.get((int) (Math.random() * seznamMest.size()));
        //String mesto = seznamMest.get(0);
        String zamichane = zamichej(mesto);

        Scanner sc = new Scanner(System.in);
        System.out.println("Uhádni město: " + zamichane);
        System.out.print("Tvůj tip: ");
        String tip = sc.nextLine();

        if (tip.equalsIgnoreCase(mesto)) {
            System.out.println("Správně! 👏");
        } else {
            System.out.println("Špatně. Správná odpověď je: " + mesto);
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
