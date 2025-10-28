package com.pluralsight;

public class Vehicle extends Asset{
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired, originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }
    @Override
    public double getValue() {
        double milesAdjust;
        if(getOdometer()>100000 &&
                (!getMakeModel().contains("Honda") ||
                 !getMakeModel().contains("Toyota"))) {
            milesAdjust = 0.25;}
        else milesAdjust = 0;

        if (year<=3) return getOriginalCost()*(1-0.03*year-milesAdjust);
        else if (year<=6) return getOriginalCost()*(1-0.06*year-milesAdjust);
        else if (year<=8) return getOriginalCost()*(1-0.08*year-milesAdjust);
        else return getOriginalCost()-10000*(1-milesAdjust);
    }
}
