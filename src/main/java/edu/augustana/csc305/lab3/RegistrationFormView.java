package edu.augustana.csc305.lab3;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class RegistrationFormView extends GridPane {
    final TextField firstNameField = new TextField();
    final TextField lastNameField = new TextField();

    public RegistrationFormView() {
        Label firstName = new Label("First Name");
        firstName.setPadding(new Insets(0, 0, 5, 5));
        add(firstName, 0, 0);
        add(firstNameField, 1, 0);

        Label lastName = new Label("Last Name");
        lastName.setPadding(new Insets(10, 0, 5, 5));
        add(lastName, 0, 1);
        add(lastNameField, 1, 1);
    }

    public TextField getFirstNameField() {
        return firstNameField;
    }

    public TextField getLastNameField() {
        return lastNameField;
    }
}
