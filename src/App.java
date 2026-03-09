public class App {
    public static void main(String[] args) throws Exception {
        
        System.out.println("--- Skolprogrammet startar ---");

        // 1. Skapa en array av basklass-typen Anställd (Polymorfism)
        Personal[] personal = new Personal[2];

        personal[0] = new Principal("Alice", 35000, "Ulfberht Gymnasiet");
        personal[1] = new Teacher("Bob", 30000,"Metallkunskap");

        Teacher lärare = (Teacher)personal[1];
        lärare.add_klass();
        lärare.add_klass();
        System.out.println("\n--- Dagens arbetsuppgifter ---");

        // 3. Loopa genom listan och anropa polymorfa metoder
        for (Personal anställd : personal) {

            // utförArbete() är polymorf: Den anropar Utvecklarens eller Säljarens unika version
            anställd.arbeta();
            // getMånadslön() är ärvd och fungerar för alla
            System.out.println(anställd.namn + " (Lön: " + anställd.getMånadslön() + " kr)");
            System.out.println("----------------------------------------");
        }
    }

}