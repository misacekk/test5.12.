/*
public class Parkoviste {
    private int pocetMist = 30;
    private final int KAPACITA = 30;

    // synchronizace – aby vlákna nelezla do metody naráz
    public synchronized void vjezd(int pocet) {
        if (pocet > pocetMist) {
            System.out.println("Není dostatek volných míst na parkovišti.");
            return;
        }
        pocetMist -= pocet;
        System.out.println("Vjelo " + pocet + " aut, volných míst zbývá " + pocetMist + ".");
    }

    public synchronized void vyjezd(int pocet) {
        if (pocetMist + pocet > KAPACITA) {
            throw new IllegalArgumentException("Počet volných míst by překročil kapacitu parkoviště!");
        }
        pocetMist += pocet;
        System.out.println("Vyjelo " + pocet + " aut, volných míst je nyní " + pocetMist + ".");
    }

    public int getPocetMist() {
        return pocetMist;
    }
}
 */
public class Parkoviste {
    private int pocetMist = 20;
    private final int max = 30;

    public void vjezd(int pocet) {
        if (pocet > pocetMist) {
            System.out.println("Není dostatek volných míst");
        } else {
            pocetMist -= pocet;
            System.out.println("Vjelo " + pocet + " aut, volných míst zbývá " + pocetMist + ".");
        }
    }

    public void vyjezd(int pocet) {
        if (pocetMist + pocet > max) {
            throw new IllegalArgumentException("Překročil jsi kapacitu parkoviště");
        } else {
            pocetMist += pocet;
            System.out.println("Vyjelo " + pocet + " aut, volných míst je nyní " + pocetMist + ".");
        }
    }

    public int getPocetMist() {
        return pocetMist;
    }
}