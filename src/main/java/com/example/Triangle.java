package com.example;

public class Triangle {
    private double base;
    private double height;
    private double area;

    public Triangle() {
        this.base = 0;
        this.height = 0;
        this.area = 0;
    }

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
        this.area = base * height / 2;
    }

    void calculateArea() {
        this.area = base * height / 2;
    }

    public boolean isValidNumber(){
        if (this.base <= 0 || this.height <= 0){
            return false;
        }
        return true;
    }

    public double getBase() {
        return base;
    }
    public double getHeight() {
        return height;
    }
    public double getArea() {
        return area;
    }
    public void setBase(double base) {
        this.base = base;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public void setArea(double area) {
        this.area = area;
    }
    
    
}
