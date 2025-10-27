import java.util.Arrays;

public class main {
    public static void main(String[] args) {
        System.out.println("estudiante: Juan Astudillo");
        System.out.println("metodo insercion");

        Integer[] numeros = {10, 0, -5, 5, 15, 2};
        System.out.println("arreglo de numeros original");
        insertionsort.printArray(numeros);

        insertionsort.sortAsc(numeros);
        System.out.println("ordenado ascendente");
        insertionsort.printArray(numeros);

        insertionsort.sortDesc(numeros);
        System.out.println("ordenado descendente");
        insertionsort.printArray(numeros);
        System.out.println("-----------------------------------");
        String[] nombres = {"Pedro", "Ana", "Maria", "Luis", "Juan"};
        System.out.println("array de nombres original");
        insertionsort.printArray(nombres);

        insertionsort.sortAsc(nombres);
        System.out.println("ordenado por nombre");
        insertionsort.printArray(nombres);
        System.out.println("-----------------------------------");

        persona[] personas = {
            new persona("Pedro", 30),
            new persona("Ana", 25),
            new persona("Maria", 28)
        };

        System.out.println("array de personas original");
        for (persona p : personas) System.out.println(p);

        persona[] personasPorNombre = Arrays.copyOf(personas, personas.length);
        Arrays.sort(personasPorNombre, (a, b) -> a.getNombre().compareTo(b.getNombre()));

        System.out.println("ordenado por nombres de personas");
        for (persona p : personasPorNombre) System.out.println(p);

        persona[] personasPorEdad = Arrays.copyOf(personas, personas.length);
        Arrays.sort(personasPorEdad, (a, b) -> Integer.compare(a.getEdad(), b.getEdad()));

        System.out.println("ordenado por edad de personas");
        for (persona p : personasPorEdad) System.out.println(p);
    }
}
