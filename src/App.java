import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

    Scanner input = new Scanner(System.in);

    System.out.println("Registrera en elev");
    System.out.print("Ange Namn: ");
    String Namn = input.nextLine();

    System.out.print("Ange personnummer: ");
    String personnummer = input.nextLine();

    System.out.print("Ange email: ");
    String Email = input.nextLine();

    System.out.print("Ange mobilnummer: ");
    String Mobilnummer = input.nextLine();

    System.out.print("Ange klass: ");
    String Klass = input.nextLine();

    System.out.print("Ange program: ");
    String Program = input.nextLine();

    Elev elev1 = new Elev(namn, personnummer, email, mobilnummer, klass, program);

    System.out.println(" Eleven är registerad ");
    elev1.skrivUtInfo();
    input.close();
    }
}
