package com.sian.mm;

public class Phase {

    private double cushion;
    private double capital;

    private double maxTP;
    private double maxSL;

    private double maxDailyTp;
    private double maxDailySL;

    private double summary;

    private double maxDrawDown;

    private String summaryString="";

    private int posCount = 0;

    private double dailySL;

    private double dailyTP;

    private int dayCount=1;

    private PhaseStatus phaseStatus = PhaseStatus.IN_PROCESS;

    public PhaseStatus addPos(Pos pos){
        if (pos.isSuccessful()){
            summary += pos.getRatio()* pos.getRisk();
            dailyTP += pos.getRatio()* pos.getRisk();
            summaryString = summaryString + "T";
        }else {
            summary -= pos.getRisk();
            dailySL += pos.getRisk();
            if (maxDrawDown>summary)
                maxDrawDown = summary;


            summaryString = summaryString + "S";
            if (dailySL>=maxDailySL){
                summaryString = summaryString + " = ";
                dailySL = 0;
                dailyTP = 0;
                dayCount++;
            }
            if (dailyTP>=maxDailyTp){
                summaryString = summaryString + " = ";
                dailyTP = 0;
                dailySL = 0;
                dayCount++;
            }

        }

        posCount ++;

        if (summary>= maxTP) this.phaseStatus =  PhaseStatus.PASSED;
        if (-summary>= maxSL) this.phaseStatus = PhaseStatus.FAILED;
        return phaseStatus;
    }



    public double getCushion() {
        return cushion;
    }

    public Phase setCushion(double cushion) {
        this.cushion = cushion;
        return this;
    }

    public double getCapital() {
        return capital;
    }

    public Phase setCapital(double capital) {
        this.capital = capital;
        return this;
    }

    public int getDayCount() {
        return dayCount;
    }

    public double getMaxTP() {
        return maxTP;
    }

    public Phase setMaxTP(double maxTP) {
        this.maxTP = maxTP;
        return this;
    }

    public double getMaxSL() {
        return maxSL;
    }

    public Phase setMaxSL(double maxSL) {
        this.maxSL = maxSL;
        return this;
    }

    public double getSummary() {
        return summary;
    }

    public int getPosCount() {
        return posCount;
    }

    public double getMaxDrawDown() {
        return maxDrawDown;
    }

    public String getSummaryString() {
        return summaryString;
    }

    public PhaseStatus getPhaseStatus() {
        return phaseStatus;
    }

    public double getMaxDailyTp() {
        return maxDailyTp;
    }

    public Phase setMaxDailyTp(double maxDailyTp) {
        this.maxDailyTp = maxDailyTp;
        return this;
    }

    public double getMaxDailySL() {
        return maxDailySL;
    }

    public Phase setMaxDailySL(double maxDailySL) {
        this.maxDailySL = maxDailySL;
        return this;
    }

    public double getDailySL() {
        return dailySL;
    }

    public Phase setDailySL(double dailySL) {
        this.dailySL = dailySL;
        return this;
    }

    public double getDailyTP() {
        return dailyTP;
    }

    public Phase setDailyTP(double dailyTP) {
        this.dailyTP = dailyTP;
        return this;
    }

    @Override
    public String toString() {
        return "Phase{" +
                "cushion=" + cushion +
                ", capital=" + capital +
                ", maxTP=" + maxTP +
                ", maxSL=" + maxSL +
                ", summary=" + summary +
                '}';
    }
}
