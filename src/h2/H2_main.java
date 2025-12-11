package h2;

public class H2_main {

    public static void main(String[] args) {
       
        SimpleList myList = new SimpleList();
        System.out.println("Erstellte Liste (leer).");

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);
        
        System.out.println("\n--- Aktualisierte Liste ---");
        System.out.println("Aktuelle Werte: " + myList); 
        
        boolean inserted = myList.insertAfter(45, 4);
        System.out.println("\n--- insertAfter(45, 4) ---");
        System.out.println("Einfügen erfolgreich: " + inserted);
        System.out.println("Aktuelle Werte: " + myList); 

        Node foundNode = myList.findFirst(45);
        System.out.println("\n--- findFirst(45) ---");
        System.out.println("Gefundener Wert: " + (foundNode != null ? foundNode.value : "null"));

        boolean deleted = myList.delete(45);
        System.out.println("\n--- delete(45) ---");
        System.out.println("Löschen erfolgreich: " + deleted);
        System.out.println("Aktuelle Werte: " + myList);

        System.out.println("\n--- Weitere Methoden-Tests ---");
        System.out.println("Erster Wert: " + (myList.getFirst() != null ? myList.getFirst().value : "Liste leer")); 
        System.out.println("Letzter Wert: " + (myList.getLast() != null ? myList.getLast().value : "Liste leer")); 
    }
}