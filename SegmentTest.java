class Segment {
    private int extr1;
    private int extr2;

    public Segment(int a, int b) {
        this.extr1 = a;
        this.extr2 = b;
    }
    public int getExtr1() { return extr1; }
    public int getExtr2() { return extr2; }
    public void setExtr1(int a) { extr1 = a; }
    public void setExtr2(int b) { extr2 = b; }
    public int longueur() {
        return Math.abs(extr2 - extr1);
    }
    public boolean contient(int p) {
        int min = Math.min(extr1, extr2);
        int max = Math.max(extr1, extr2);
        return (p >= min && p <= max);
    }
    public String toString() {
        int min = Math.min(extr1, extr2);
        int max = Math.max(extr1, extr2);
        return "segment (" + min + ", " + max + ")";
    }
}

public class SegmentTest {
    public static void main(String[] args) {
        int a, b, p;
        if (args.length >= 3) {
            try {
                a = Integer.parseInt(args[0]);
                b = Integer.parseInt(args[1]);
                p = Integer.parseInt(args[2]);
            } catch (NumberFormatException e) {
                System.out.println("Arguments invalides : fournir trois entiers.");
                return;
            }
        } else {
            a = -35;
            b = 44;
            p = 0;
            System.out.println("Pas d'arguments fournis -> valeurs par défaut utilisées.");
        }

        Segment s = new Segment(a, b);
        System.out.println("Segment créé : " + s.toString());
        System.out.println("Longueur du segment : " + s.longueur());

        if (s.contient(p))
            System.out.println("Le point " + p + " appartient au segment.");
        else
            System.out.println("Le point " + p + " n'appartient pas au segment.");
        Segment s2 = new Segment(10, 2);
        System.out.println("Exemple s2 (ordre inversé) : " + s2);
        System.out.println("Longueur s2 : " + s2.longueur());
        System.out.println("Contient 5 ? " + s2.contient(5));
    }
}

