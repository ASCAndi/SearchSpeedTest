import java.util.*;

public class SearchSpeedTest
{

    public static class SearchResult
    {
        long dauer;
        int index;

        public SearchResult(long dauer, int index)
        {
            this.dauer = dauer;
            this.index = index;
        }
    }

    // Methode für die lineare Suche
    public static SearchResult linearSearch(ArrayList<Integer> liste, int value)
    {
        int index= -1; // Default -1, nur, wenn die gesuchte Zahl gefunden wurde, wird der index verändert
        long start = System.nanoTime(); // Zeitmessung wird gestartet

        // HIER SOLL DIE LINEARE SUCHE IMPLEMENTIERT WERDEN


        ///////


        long end = System.nanoTime(); // Zeitmessung wird beendet
        return new SearchResult(end - start, index);
    }

    // Methode für die binäre Suche
    public static SearchResult binarySearch(ArrayList<Integer> liste, int value)
    {
        int index = -1;  // Default -1, nur, wenn die gesuchte Zahl gefunden wurde, wird der index verändert
        long start = System.nanoTime(); // Zeitmessung wird gestartet

        // HIER SOLL DIE BINÄRE SUCHE IMPLEMENTIERT WERDEN


        ///////


        long end = System.nanoTime();  // Zeitmessung wird beendet
        return new SearchResult(end - start,index);
    }



}
