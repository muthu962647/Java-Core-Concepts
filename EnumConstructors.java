package com.example.muthu.quiz_app.Excercices;

enum EnumConstructors {

    EARTH(3245),
    MERCURY(4325),
    VENUS(6458);

    private final double distanceFromSum;

    EnumConstructors(double distanceFromSum){
        this.distanceFromSum = distanceFromSum;
    }

    public double getDistanceFromSum(){
        return this.distanceFromSum;
    }

}
