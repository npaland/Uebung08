package h2;

public class H2_main {
    public static void main(String[] args) {
        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        System.out.println("Liste erstellt:");
        printList(myList);

        //insertAfter testen
        System.out.println("\nFühre insertAfter(45, 4) aus:");
        boolean inserted = myList.insertAfter(45, 4);
        System.out.println("Eingefügt?: " + inserted);
        printList(myList);

        //findFirst testen
        System.out.println("\nGesucht: erstes (45) der Liste");
        Node found = myList.findFirst(45);
        if (found != null) {
            System.out.println("Gefunden: " + found.value);
            if (found.next != null) {
                System.out.println("Nachfolger ist: " + found.next.value);
            } else {
                System.out.println("\n45 nicht gefunden.");
            }
        }

        //delete testen
        System.out.println("\nLösche 45:");
        boolean deleted = myList.delete(45);
        System.out.println("Gelöscht?: " + deleted);
        printList(myList);

    }
    public static void printList(SimpleList list) {
        Node current = list.getFirst();
        while (current != null) {
            System.out.print(current.getValue());

            if (current.getNext() != null) {
                System.out.print(" -> ");
            }
            current = current.getNext();
        }
        System.out.println();
    }
}
