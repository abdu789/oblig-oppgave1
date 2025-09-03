public class Oblig1 {

    // Metode som returnerer antall personer i gruppa
    public static int gruppeMedlemmer() {
        int antallPersoner = 4; // Endre til antall personer i gruppa
        return antallPersoner;
    }

    // main-metoden
    public static void main(String[] args) {
        int medlemmer = gruppeMedlemmer();
        System.out.println("Antall personer i gruppa: " + medlemmer);
    }
}
