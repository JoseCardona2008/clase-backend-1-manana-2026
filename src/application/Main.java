
package application;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static final int CURRENT_YEAR = 2026;

    public static void  main(String[] args) {

        // Definicion de constantes
        final String GREETING_MESSAGE = "!Hola, bienvenido/a";

        //Crea un arreglo que almacene los nombres de los 5 estudiantes
     String[] studentName = {"Ana", "Luis", "Maria", "Carlos", "Sofia"};

        //Crear un arreglo que ayude a almacenar las edades de los 5 estudiantes

        int[] birthYears = {2000, 1990, 2003, 2007, 2008};

        //Lista de edades

        List<Integer> agesList = new ArrayList<>();

        //Saludar bienvenida
        showMenssage(GREETING_MESSAGE);
        showMenssage("-----------------------------");

        //llenar la lista de edades a partir de los años de nacimiento
        agesList = fillAgesList(birthYears);

        //Mostrar los nombres de los estudiantes junto con sus edades
        for (int i = 0; i < studentName.length; i++){
            showMenssage(studentName[i] + " tiene " + agesList.get(i) + " años.");
        }
    }

    //Crear un metodo para mensaje
    public static void showMenssage(String message) {
        System.out.println(message);
    }

    //Crear un metodo para calcular edad
    public static  int calculateAge(int birthYear){
        return CURRENT_YEAR - birthYear;

    }

    //Crear un metodo para llenar el arreglo de edades a partir de los años de nacimiento
    public static List<Integer> fillAgesList(int[] birthYears){
        List<Integer> ages = new ArrayList<>();
        for (int birthYear : birthYears) {
            ages.add(calculateAge(birthYear));
        }
        return ages;
    }

}
