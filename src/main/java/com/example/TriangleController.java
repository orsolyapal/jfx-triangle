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
        TriangleDto triangleDto = getTriangleData();
        boolean isGoodInput = true;

        isGoodInput = isNotEmpty(triangleDto) && isNumber(triangleDto);              

        Triangle triangle = new Triangle();
        if (isGoodInput){
            triangle = new Triangle(
                Double.parseDouble(triangleDto.baseStr), 
                Double.parseDouble(triangleDto.heightStr));
            isGoodInput = triangle.isValidNumber();
        }
        
        if (isGoodInput){                    
             triangle.calculateArea();            
        }
        showResult(isGoodInput, triangle.getArea());
    }   

    private TriangleDto getTriangleData(){
        TriangleDto triangleDto = new TriangleDto();
        triangleDto.baseStr = baseTxtFld.getText();
        triangleDto.heightStr = heightTxtFld.getText();
        return triangleDto;
    }

    private boolean isNotEmpty(TriangleDto triangleDto){
        if (triangleDto.baseStr.isEmpty() || triangleDto.heightStr.isEmpty()){
            return false;
        }
        return true;
    }

    private boolean isNumber(TriangleDto triangleDto){
        if (triangleDto.baseStr.matches("[0-9.]+") && triangleDto.heightStr.matches("[0-9.]+")){
            return true;
        }
        return false;
    }



    private double calculateArea(double base, double height){
        return base * height / 2;
    }
    
    private void showResult(boolean isGoodInput, double area){
        if (isGoodInput){
            areaTxtFld.setText(Double.toString(area));
        } else {
            System.err.println("Please enter a value for base and height");
            showInputError();
        }
    }

    private void showInputError(){
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Error");
        alert.setHeaderText("Invalid Input");
        alert.setContentText("Please enter a valid number for base and height");
        alert.initOwner(App.currentStage);
        alert.show();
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
