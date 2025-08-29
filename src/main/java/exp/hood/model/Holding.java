package exp.hood.model;

public class Holding {
    private String equitySymbol;
    private double gain;
    private double totalInvestment;
    private double quantity;
    private double curPrice;
    private double avgPrice;
    private double returnInPercentage;
    private double currentValue;

    public String getEquitySymbol() {
        return equitySymbol;
    }

    public void setEquitySymbol(String equitySymbol) {
        this.equitySymbol = equitySymbol;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getCurPrice() {
        return curPrice;
    }

    public void setCurPrice(double curPrice) {
        this.curPrice = curPrice;
    }

    @Override
    public String toString() {
        return equitySymbol + "," + quantity + "," + avgPrice + "," + curPrice + "," + totalInvestment + "," + currentValue + ", " + gain + "," + returnInPercentage;
    }

    public double getAvgPrice() {
        return avgPrice;
    }

    public void setAvgPrice(double avgPrice) {
        this.avgPrice = avgPrice;
    }



    public double getGain() {
        return gain;
    }

    public void setGain(double gain) {
        this.gain = gain;
    }



    public double getReturnInPercentage() {
        return returnInPercentage;
    }

    public void setReturnInPercentage(double returnInPercentage) {
        this.returnInPercentage = returnInPercentage;
    }



    public double getTotalInvestment() {
        return totalInvestment;
    }

    public void setTotalInvestment(double totalInvestment) {
        this.totalInvestment = totalInvestment;
    }

    public double getCurrentValue() {
        return currentValue;
    }

    public void setCurrentValue(double currentValue) {
        this.currentValue = currentValue;
    }



}
