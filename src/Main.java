import java.util.ArrayList;
import java.util.Scanner;

public class Main {


    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bitte geben Sie die Größe der Liste ein: ");
        int groesse = scanner.nextInt();

        System.out.print("Bitte geben Sie die gesuchte Zahl ein: ");
        int suchwert = scanner.nextInt();

        SortedRandomList neu = new SortedRandomList();
        ArrayList<Integer> liste = neu.listeErzeugen(groesse, suchwert);

        // Start der linearen Suche
        SearchSpeedTest.SearchResult linear = SearchSpeedTest.linearSearch(liste, suchwert);
        // Start der binären Suche
        SearchSpeedTest.SearchResult binary = SearchSpeedTest.binarySearch(liste, suchwert);

        System.out.println("\n-------------------------------------------------------------");
        System.out.println("| Algorithmus     | Dauer (ns)     | Gefunden (Index)       |");
        System.out.println("-------------------------------------------------------------");

        System.out.printf("| %-15s | %-13d | %-23s |\n",
                "Lineare Suche",
                linear.dauer,
                (linear.index == -1 ? "Nein" : String.valueOf(linear.index)));

        System.out.printf("| %-15s | %-13d | %-23s |\n",
                "Binäre Suche",
                binary.dauer,
                (binary.index == -1 ? "Nein" : String.valueOf(binary.index)));




    }




}