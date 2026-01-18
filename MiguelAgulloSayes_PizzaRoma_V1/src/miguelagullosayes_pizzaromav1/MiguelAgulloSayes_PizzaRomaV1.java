package miguelagullosayes_pizzaromav1;

import java.util.Scanner;

/**
 *
 * @author Charly Cimino Aprendé más Java en mi canal:
 * https://www.youtube.com/c/CharlyCimino Encontrá más código en mi repo de
 * GitHub: https://github.com/CharlyCimino
 */
public class MiguelAgulloSayes_PizzaRomaV1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        String nom, dir, tel, tam, tamm, desc;
        boolean gran = false, med = false, peq = false, cupon = false;
        int ing, cant, precioing, precioPizza, precioTotal=0, tiempoest=0, porc = 0;;
        double pgdesc=0.0, preciofinal=0;
        char tami, disc;

        Scanner sc = new Scanner(System.in);
        
        
        
        
         System.out.println(" _ __   _ ___________ _");
        System.out.println("| '   \\| |_   /_  / _` |");
        System.out.println("|  |_) | | / / / / (_| |");
        System.out.println("| ·__/ |__/___/___\\__,_|");
        System.out.println("| |");
        System.out.println("|_|  | 👨‍🍳 🍕 «««  ROMA  »»» 🍕 👩‍🍳 |");
        System.out.println("========================================");
        System.out.println("");
System.out.println("¡Bienvenido a PizzaRoma! Por favor, indique su nombre completo: ");
        nom = sc.nextLine();
        System.out.println("Ingrese su dirección de domicilio: ");
        dir = sc.nextLine();
        System.out.println("Ingrese su número de teléfono: ");
        tel = sc.nextLine();

        System.out.println("Indique de que tamaño la desea, puede ser G, M  o P");
        do {
            tam = sc.nextLine();
            tamm = tam.toLowerCase();
            tami = tamm.charAt(0); 

            if (tami == 'g') {
                gran = true; 
            } else if (tami == 'm') {
                med = true;
            } else if (tami == 'p') {
                peq = true;
            } else {
                System.out.println("Indique un tamaño correcto."); 
            }
        } while (!(tami == 'g' || tami == 'm' || tami == 'p'));

        System.out.print("Indique cuantos ingredientes extra quiere:  (Máximo 3)");
        do {
            ing = sc.nextInt();
            if (ing == 0) {
                System.out.println("No desea ingredientes extra.");
            }
            if (ing >= 1 && ing <= 3) {
                System.out.println("Desea " + ing + " ingredientes.");
            } else {
                System.out.println("Debe introducir una cantidad válida");
            }

        } while (!(ing >= 0 && ing <= 3));

        System.out.print("Cuantas pizzas desea? (Máximo 20)");

        do {
            cant = sc.nextInt();
            if (cant < 1) {
                System.out.println("Para realizar el pedido mínimo debe ser 1");
            }
            if (cant > 20) {
                System.out.println("¡Ha escogido demasiadas pizzas!");
            } else {
                System.out.println("OK!, usted desea: " + cant + " pizzas");
            }

        } while (cant < 1 || cant > 20);
        sc.nextLine(); 
        System.out.print("Dispone de un cupon de descuento? SI o NO: ");
        do {
            desc = sc.nextLine();
            if (desc.equalsIgnoreCase("SI")) {
                cupon = true;
                System.out.println("Cupon aplicado");
                break;
            } else if (desc.equalsIgnoreCase("NO")) {
                cupon = false;
                System.out.println("No ha escogido cupon");
                break;
            } else {
                System.out.println("Debe indicar si desea o no cupon (SI o NO)");
            }
        } while (true);

        if (tami == 'g') {
            precioing = ing * 3;
            precioPizza = precioing + 12;
            precioTotal = precioPizza * cant;
            if (cupon == true) {
                pgdesc = precioTotal * .20;
                preciofinal = precioTotal - pgdesc;
                
            } else if (cupon == false) {
                preciofinal=precioTotal;
            }
        } else if (tami == 'm') {
            precioing = ing * 2;
            precioPizza = precioing + 8;
            precioTotal = precioPizza * cant;
            if (cupon == true) {
                pgdesc = precioTotal * .10;
                preciofinal = precioTotal - pgdesc;
            } else if (cupon == false) {
                preciofinal=precioTotal;
            }
        } else if (tami == 'p') {
            precioing = ing * 1;
            precioPizza = precioing + 5;
            precioTotal = precioPizza * cant;
            if (cupon == true) {
                pgdesc = precioTotal * .05;
                preciofinal = precioTotal - pgdesc;
                
            } else if (cupon == false) {
                preciofinal=precioTotal;
            }
        }
            tiempoest = 15 + cant*5;
        
         System.out.println(" _ __   _ ___________ _");
        System.out.println("| '   \\| |_   /_  / _` |");
        System.out.println("|  |_) | | / / / / (_| |");
        System.out.println("| ·__/ |__/___/___\\__,_|");
        System.out.println("| |");
        System.out.println("|_|  | 👨‍🍳 🍕 «««  ROMA  »»» 🍕 👩‍🍳 |");
        System.out.println("========================================");
        System.out.println("");


        System.out.println("Nombre del cliente: " + nom);
        System.out.println("Dirección: " + dir);
        System.out.println("Teléfono: " + tel);
        System.out.println("");
        System.out.println("Tamaño de la pizza G - M - P: " + Character.toUpperCase(tami));
        System.out.println("Ingredientes extra (Máximo3): " + ing);
        System.out.println("Numero de pizzas (Máximo 20): " + cant);
        System.out.println("¿Cupón aplicado?" + (cupon == true? "SI":"NO"));
        System.out.println("");
         System.out.println();
        System.out.println("PizzaRoma");
        System.out.println("-------------------------------------------------");
        System.out.println("CLIENTE");
        System.out.println("-------------------------------------------------");
        System.out.println(nom);
        System.out.println(dir);
        System.out.println(tel);
        System.out.println("-------------------------------------------------");
        System.out.println("Pedido");
        System.out.println("-------------------------------------------------");
        
        String tamanofinal;
        if (tami == 'g') {
            tamanofinal = "grande";
        } else if (tami == 'm') {
            tamanofinal = "mediano";
        } else {
            tamanofinal = "pequeño";
        }
        
        if (cant == 1) {
            System.out.println(cant + " Pizza Tamaño " + tamanofinal);
        } else {
            System.out.println(cant + " Pizzas Tamaño " + tamanofinal);
        }
        
        System.out.println("Número de ingredientes extra: " + ing);
        System.out.println("Precio: " + precioTotal + ".0€");
        
        if (cupon) {
            
            if (tami == 'g'){
                porc = 20;
            }
            else if (tami == 'm'){
                porc = 10;
            }
            else{
                porc = 5;
            }
            
            System.out.println("Descuento: " + porc + "% -> " + pgdesc + "€");
        } else {
            System.out.println("Descuento: NO");
        }
        
        System.out.println("Precio final: " + preciofinal + "€");
        System.out.println("Tiempo estimado de entrega: " + tiempoest + " minutos ⏰");


    }

}
