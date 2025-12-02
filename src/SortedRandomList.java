import java.util.*;

public class SortedRandomList {


    public ArrayList<Integer> listeErzeugen(int groesse) {
        ArrayList<Integer> liste = new ArrayList<>();
        Random rand = new Random();

        // Set nutzen, um doppelte Zahlen zu vermeiden
        Set<Integer> uniqueNumbers = new HashSet<>();

        // Solange bis wir 500 verschiedene Zahlen haben
        while (uniqueNumbers.size() < groesse) {
            uniqueNumbers.add(rand.nextInt(100000)); // Bereich: 0 - 9999
        }

        // Zahlen in die ArrayList übernehmen
        liste.addAll(uniqueNumbers);

        // Sortieren
        Collections.sort(liste);

        return liste;
    }
}
