import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Howdy this is recepcion cosmica!");

        //1 arraylist del 20 a 50
        ArrayList<Integer> array2050;
        System.out.println("1: arraylist del 20 a 50");

         array2050 = newArray2050();

        System.out.println("Created array: " +array2050);

        ArrayList<String> santJordi = newSantJordiArray();
        System.out.println(santJordi);


        System.out.println("Recepción Cósmica");
        ArrayList<String> crewRecepcion = new ArrayList<>(5);

        crewRecepcion.add("jimmy J Jackson Jr");
        crewRecepcion.add("WJP");
        crewRecepcion.add("MD");
        crewRecepcion.add("Kimmel");
        crewRecepcion.add("Dave Baker");

        System.out.println("Crew size: " +  crewRecepcion.size());
        System.out.println(crewRecepcion);

        // crew2 and 3 chicken out
        System.out.println("crewmates 2 and 3 chicken out:");
        crewRecepcion.remove(2);
        crewRecepcion.add(2,"Karl");
        crewRecepcion.set(3, "Z");

        System.out.println("5th crew requests a swap!");
        crewRecepcion.set(4, "New 5th");


        System.out.println("updated crew"+ crewRecepcion);

        sc.close();
    }

    private static ArrayList<String> newSantJordiArray() {
        ArrayList<String> newSantJordiArray = new ArrayList<>();
        boolean salir= false;

        while (!salir){
            System.out.println("Nombre un elemento de Sant Jordi");
            String userElement = sc.nextLine();
            if (userElement.equalsIgnoreCase("salir")){
                salir = true;
            }
            else {
                newSantJordiArray.add(userElement);
            }


        }

        System.out.println(newSantJordiArray);  // prints out once usr types salir
        return newSantJordiArray;

    }




    private static ArrayList newArray2050() {
        ArrayList<Integer> updatedArray2050 = new ArrayList<>();

        for (int i = 20; i <= 50 ; i++) {
            updatedArray2050.add(i);
            //System.out.print(i +", ");

        }
        //System.out.println("Created array: " + updatedArray2050);

        return  updatedArray2050;
    }

}
