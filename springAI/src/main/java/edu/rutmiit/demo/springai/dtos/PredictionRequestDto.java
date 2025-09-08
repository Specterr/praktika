package edu.rutmiit.demo.springai.dtos;

public class PredictionRequestDto {
    private String Pclass;
    private String Sex;

    private double Fare;
    private double Age;

    public PredictionRequestDto() {}

    public String getPclass() {
        return Pclass;
    }

    public void setPclass(String pclass) {
        Pclass = pclass;
    }

    public String getSex() {
        return Sex;
    }

    public void setSex(String sex) {
        Sex = sex;
    }

    public double getFare() {
        return Fare;
    }

    public void setFare(double fare) {
        Fare = fare;
    }

    public double getAge() {
        return Age;
    }

    public void setAge(double age) {
        Age = age;
    }

    @Override
    public String toString() {
        return "PredictionRequestDto{" +
                "Pclass='" + Pclass + '\'' +
                ", Sex='" + Sex + '\'' +
                ", Fare='" + Fare + '\'' +
                ", Age=" + Age +
                '}';
    }
}