/*
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Parkoviste park = new Parkoviste();
        Random rnd = new Random();
        Scanner sc = new Scanner(System.in);

        // ------------------ 1. VLÁKNO – příjezd (UBÍRÁ místa) ------------------
        Thread prijizdejici = new Thread(() -> {// několikrát simuluje
            int pocet = rnd.nextInt(5) + 1;
            park.vjezd(pocet);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Chyba ve vlákně příjezdu.");
            }
        });

        // ------------------ 2. VLÁKNO – odjezd (PŘIDÁVÁ místa) ------------------
        Thread odjizdejici = new Thread(() -> {
            int pocet = rnd.nextInt(5) + 1;

            park.vyjezd(pocet);

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Chyba ve vlákně odjezdu.");
            }
        });

        // ------------------ 3. VLÁKNO – uživatel ------------------
        Thread uzivatel = new Thread(() -> {
            try {
                System.out.print("Kolik aut má vjet na parkoviště? ");
                int pocetVjezdu = readSafeInt(sc);

                park.vjezd(pocetVjezdu);

                System.out.print("Kolik aut má vyjet z parkoviště? ");
                int pocetVyjezdu = readSafeInt(sc);

                try {
                    park.vyjezd(pocetVyjezdu);
                } catch (Exception e) {
                    System.out.println("Chyba: " + e.getMessage());
                }

            } catch (Exception e) {
                System.out.println("Nastala chyba při práci s uživatelem.");
            }
        });

        prijizdejici.setName("prijizdejici");
        odjizdejici.setName("odjizdejici");
        uzivatel.setName("uzivatel");

        prijizdejici.setUncaughtExceptionHandler((t, e) ->
                System.out.println("Chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
        );

        odjizdejici.setUncaughtExceptionHandler((t, e) ->
                System.out.println("Chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
        );

        uzivatel.setUncaughtExceptionHandler((t, e) ->
                System.out.println("Chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
        );

        // ------------------ START vláken ------------------
        prijizdejici.start();
        odjizdejici.start();
        uzivatel.start();

        // počkáme, až skončí
        try {
            prijizdejici.join();
            odjizdejici.join();
            uzivatel.join();
        } catch (InterruptedException e) {
            System.out.println("Chyba při čekání na vlákna.");
        }

        // ------------------ VÝSLEDNÝ STAV ------------------
        System.out.println("\nAktuální počet volných míst na parkovišti: " + park.getPocetMist());
    }

    // Bezpečné čtení celého čísla
    private static int readSafeInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Zadejte prosím platné číslo: ");
            }
        }
    }
}

 */
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Parkoviste parkoviste = new Parkoviste();
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        Thread odebrani = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                int pocet = random.nextInt(5) + 1;
                parkoviste.vyjezd(pocet);
                try { Thread.sleep(1000); } catch (Exception ignored) {}
            }
        });

        Thread pridani = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                int pocet = random.nextInt(5) + 1;
                parkoviste.vjezd(pocet);
                try { Thread.sleep(2000); } catch (Exception ignored) {}
            }
        });

        Thread zadani = new Thread(() -> {
            System.out.println("Kolik má aut přijet?");
            int prijet = sc.nextInt();

            System.out.println("Kolik má aut vyjet?");
            int vyjet = sc.nextInt();

            parkoviste.vjezd(prijet);
            parkoviste.vyjezd(vyjet);
        });

        odebrani.start();
        odebrani.setUncaughtExceptionHandler((t, e) ->
                System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
        );
        pridani.start();
        pridani.setUncaughtExceptionHandler((t, e) ->
                System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
        );
        zadani.start();
        zadani.setUncaughtExceptionHandler((t, e) ->
                System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
        );

        odebrani.join();
        pridani.join();
        zadani.join();

        System.out.println("Počet volných míst: " + parkoviste.getPocetMist());
    }
}

/*
dolu a do zavorky vzdy ruzne
private static Thread vytvorVlakno(Auto auto) {
        return new Thread(() -> {
            for (int i = 1; i <= auto.getX(); i++) {
                auto.x();
                System.out.println(x);
            }
        });
    }*/
