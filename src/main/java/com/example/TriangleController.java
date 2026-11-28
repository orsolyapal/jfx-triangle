package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class TriangleController {

    @FXML
    private Button aboutBtn;

    @FXML
    private Button deleteBtn;

    @FXML
    private Button exitBtn;

    @FXML
    private TextField areaTxtFld;

    @FXML
    private TextField baseTxtFld;
    
    @FXML
    private TextField heightTxtFld;

    @FXML
    private Label titleLbl;

    @FXML
    void onClickAboutBtn(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText("Triangle Area Calculator");
        alert.setContentText("Triangle \nVersion 1.0 \n"+
        "Copyright © 2026, Pál Orsolya\n"+
        " Pál Orsolya\nLicense: MIT License");
        alert.initOwner(App.currentStage);
        alert.showAndWait();
    }

    @FXML
    void onClickCalcBtn(ActionEvent event) {
        String baseStr = baseTxtFld.getText();  
        String heightStr = heightTxtFld.getText();
        boolean isGoodInput = true;

        if (baseStr.isEmpty() || heightStr.isEmpty()){
            isGoodInput = false;
        }

        if (!baseStr.matches("[0-9.]+") || !heightStr.matches("[0-9.]+")){
            isGoodInput = false;
        }

        double base = 0;
        double height = 0;
        if (isGoodInput){
            base = Double.parseDouble(baseStr);
            height = Double.parseDouble(heightStr);

            if (base <=0 || height <=0){
                isGoodInput = false;
            }
        }
        
        if (!isGoodInput){
            System.err.println("Please enter a value for base and height");
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText("Missing Input");
            alert.setContentText("Please enter a value for base and height");
            alert.initOwner(App.currentStage);
            alert.show();
        } else {           
            double area = base * height/2;
            //areaTxtFld.setText(String.valueOf(area));
            areaTxtFld.setText(Double.toString(area));
        }
    }   

    @FXML
    void onClickDeleteBtn(ActionEvent event) {
        baseTxtFld.setText("");
        heightTxtFld.setText("");
        areaTxtFld.setText(""); 
    }

    @FXML
    void onClickExitBtn(ActionEvent event) {
        Platform.exit();
    }

}
