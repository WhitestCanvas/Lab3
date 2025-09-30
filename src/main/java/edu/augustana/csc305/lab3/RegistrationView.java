package edu.augustana.csc305.lab3;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

public class RegistrationView extends BorderPane {

    private final Button registerButton = new Button("Register");
    private final RegistrationFormView formView = new RegistrationFormView();

    public RegistrationView() {
        setBottom(buildButtonBox());
        setCenter(formView);
        this.setPadding(new Insets(10, 0, 10, 0));
    }

    private HBox buildButtonBox() {
        HBox buttonBox = new HBox(this.registerButton);
        buttonBox.setAlignment(Pos.CENTER);
        return buttonBox;
    }

    public TextField getFirstNameField() {
        return formView.getFirstNameField();
    }

    public TextField getLastNameField() {
        return formView.getLastNameField();
    }
}
