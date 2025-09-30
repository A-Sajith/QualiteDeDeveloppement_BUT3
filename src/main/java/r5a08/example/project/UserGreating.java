package r5a08.example.project;

import java.util.regex.Pattern;

public class userGreating {

    private static int MAX_LENGTH_OF_NAME=10;

    private void checkNameIsEmpty(String name)
            throws UserGreetingFailureException {
        if (name.isEmpty()) {
            throw new UserGreetingFailureException("Le nom n'est pas correcte");
        }
    }

    private  void checkNameIsTooLong(String name) {
        if (name.length()>MAX_LENGTH_OF_NAME) {
            throw new UserGreetingFailureException("Le nom est trop long");
        }

    }

    private void checkNameContainsSpecialCharacters(String name) {
        if (!Pattern.matches("^[a-zA-Z]+$", name)) {
            throw new UserGreetingFailureException("Le nom possède des caractères spéciaux");
        }
    }

    public String formatGreating(String name){

        checkNameIsEmpty(name);
        checkNameIsTooLong(name);
        checkNameContainsSpecialCharacters(name);

        return "Bonjour, " + name;

    }

}
