import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String party = "";

        System.out.print("Choose your party affiliation: (D) Democrat (R) Republican or (I) Independent: ");
        party = in.nextLine().toUpperCase(); // Normalize input

        if (party.equals("R")) {
            System.out.println("Party affiliation: Republican. You get an Elephant.");
        } else if (party.equals("D")) {
            System.out.println("Party affiliation: Democrat. You get a Donkey.");
        } else if (party.equals("I")) {
            System.out.println("Party affiliation: Independent. You get a Person.");
        } else {
            System.out.println("I don't know what party this is: " + party);
        }

        in.close();
    }
}