import java.util.*;
import java.util.logging.Handler;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {

    public static boolean isRunningTest = false;

    public static final String testParty = "FITTY";

    private static Election handler;

    private static void debugger(){
        int i = 0;
    }

    public static void main(String[] args) throws FileNotFoundException {
        handler = new Election();

        System.out.println("1. feladat: Voksok: ✅");
        System.out.println();

        handler.readFile("files/voksok.txt");
        System.out.println("2. feladat: adatok tárolva: ✅");
        System.out.println();

        System.out.println("3. feladat: " + handler.getSzavazatok().size() + " polgár szavazott: ✅" );
        System.out.println();

        Scanner in = new Scanner(System.in);
        System.out.println("4. feladat: Kérek egy induló szervezetet: ");
        String szervezet = isRunningTest ? testParty : in.nextLine();
        int countF = handler.countF(szervezet);
        System.out.println(szervezet + " " + countF + " szavatot kapott");

        debugger();
    }
}