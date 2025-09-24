package r5a08.example.project;

public class UserGreating {

    public static String formatGreating(String name) {
        if(name.isEmpty() || name.length()>10 || name.matches(".*[^a-zA-Z0-9].*")) {
            throw new UserGreatingFailureException("Ne doit pas etre vide, le nom ne doit pas depasser len 10 et pas de caractere speciaux");
        }
        return "Bonjour " + name;
    }
}
