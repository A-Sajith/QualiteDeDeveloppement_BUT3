package r5a08.example.project;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class userGreatingTest {
    @Test
    public void when_titi_provied_should_return_correct_gretting() {
        //Arrange


        //Act

        String expected = "Bonjour titi";
        String actual = userGreating.formatGreating("titi");

        //Assert
        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void when_toto_provied_should_return_correct_gretting() {
        //Arrange


        //Act

        String expected = "Bonjour toto";
        String actual = userGreating.formatGreating("toto");

        //Assert
        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void when_name_is_empty_return_incorrect_gretting() {

        //Arrange
        //Act
        String expected = "Bonjour toto";
        String actual = userGreating.formatGreating("");

        //Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void when_name_is_len10_return_incorrect_gretting() {

        //Arrange
        //Act
        String expected = "Bonjour 12345678911";
        String actual = userGreating.formatGreating("12345678911");

        //Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void when_name_has_special_character_return_incorrect_gretting() {

        //Arrange


        //Act
        String expected = "Bonjour sajith";
        String actual = userGreating.formatGreating("sajith");

        //Assert
        Assertions.assertEquals(expected, actual);
    }
}

