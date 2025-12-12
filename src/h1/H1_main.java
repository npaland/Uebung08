package h1;

public class H1_main {
    public static void main(String[] args) {

        //testen der shorten Methode
        Bruch b1 = new Bruch(25, 5);
        System.out.print("Original: " + b1.toString());
        b1.shorten();
        System.out.println(" -> Gekürzt: " + b1.toString());

        Bruch b2 = new Bruch(8, 12);
        System.out.print("Original: " + b2.toString());
        b2.shorten();
        System.out.println(" -> Gekürzt: " + b2.toString());

        Bruch b3 = new Bruch(4, 3);
        System.out.print("Original: " + b3.toString());
        b3.shorten();
        System.out.println(" -> Gekürzt: " + b3.toString());

        //testen der hasSameValueAs Methode
        System.out.println();
        Bruch b4 = new Bruch(5, 3);
        Bruch b5 = new Bruch(15, 9);
        Bruch b6 = new Bruch(1, 2);

        boolean sindGleich = b4.hasSameValueAs(b5);
        System.out.println("Ist 5/3 wertgleich mit 15/9?: " + sindGleich);
        System.out.println("Ist 5/3 wertgleich mit 1/2?: " + b4.hasSameValueAs(b6));
    }
}
