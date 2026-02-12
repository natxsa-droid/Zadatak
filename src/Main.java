import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner unos = new Scanner(System.in);

        System.out.print("Unesi iznos:");

        String uneseno = unos.nextLine();
        int preostalo = Integer.parseInt(uneseno);

        int[] vrijednosti = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        String[] nazivi = {"500€", "200€", "100€", "50€", "20€", "10€", "5€", "2€", "1€"};

        System.out.println("Vraća se:");

        for (int i = 0; i < vrijednosti.length; i++) {


            if (preostalo >= vrijednosti[i]) {
                int kolicina = preostalo / vrijednosti[i];
                preostalo = preostalo % vrijednosti[i];

                System.out.println(nazivi[i] + ": " + kolicina );
            }
        }

        unos.close();
    }
}
