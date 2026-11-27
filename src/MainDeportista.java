import java.util.Arrays;

public class MainDeportista {
    public static void main() {
        Futbolista[] futbolistas = {
                new Futbolista("Lucía", 12),
                new Futbolista("Carlos", 8),
                new Futbolista("Ana", 15)
        };

        Arrays.sort(futbolistas);
        System.out.println("=== FUTBOLISTAS ORDENADOS ===");
        System.out.println(Arrays.toString(futbolistas));

        Exportable[] exportables = {
                new Futbolista("Lucía", 12),
                new Ciclista("Pablo", 250),
                new Futbolista("Carlos", 8),
                new Ciclista("Marta", 180)
        };

        System.out.println("\n=== EXPORTACIÓN ===");

        for (Exportable e: exportables){
            System.out.println(e.exportar());
        }
    }
}
