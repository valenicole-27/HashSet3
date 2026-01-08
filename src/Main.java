import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Set<String> insieme = creaHashSet();
        System.out.println("Set iniziale: " + insieme);

        String elementoDaEliminare = "2";
        System.out.println("Elemento da eliminare: " + elementoDaEliminare);

        Iterator<String> iterator = insieme.iterator();
        while (iterator.hasNext()) {
            String elemento = iterator.next();
            if (elemento.equals(elementoDaEliminare)) {
                iterator.remove();
            }
        }

        System.out.println("Set dopo eliminazione: " + insieme);

        insieme.clear();

        System.out.println("Set svuotato: " + insieme);
        System.out.println("Il Set è vuoto? " + insieme.isEmpty());
    }

    public static Set<String> creaHashSet() {
        return new HashSet<>(Arrays.asList("1", "2", "3"));
    }
}