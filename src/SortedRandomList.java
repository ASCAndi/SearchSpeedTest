import java.util.*;

public class SortedRandomList {

    // Maximale Anzahl verschiedener Werte (0 bis 99.999)
    private static final int MAX_VALUES = 100000;

    public ArrayList<Integer> listeErzeugen(int groesse, int suchwert) {

        // Schutz vor ungültigen Größen
        if (groesse > MAX_VALUES) {
            throw new IllegalArgumentException(
                    "Fehler: Die Listengröße darf maximal " + MAX_VALUES + " sein."
            );
        }
        if (groesse < 1) {
            throw new IllegalArgumentException(
                    "Fehler: Die Listengröße muss mindestens 1 sein."
            );
        }

        ArrayList<Integer> liste = new ArrayList<>();
        Random rand = new Random();

        // Set nutzen, um doppelte Zahlen zu vermeiden
        Set<Integer> uniqueNumbers = new HashSet<>();

        // Zufallszahlen sammeln
        while (uniqueNumbers.size() < groesse) {
            uniqueNumbers.add(rand.nextInt(MAX_VALUES));
        }

        // Sicherstellen, dass der Suchwert enthalten ist
        if (!uniqueNumbers.contains(suchwert)) {

            // Ein beliebiges Element entfernen, um Platz zu schaffen
            Iterator<Integer> it = uniqueNumbers.iterator();
            if (it.hasNext()) {
                it.next();
                it.remove();
            }

            uniqueNumbers.add(suchwert);
        }

        // In ArrayList übernehmen und sortieren
        liste.addAll(uniqueNumbers);
        Collections.sort(liste);

        return liste;
    }
}
