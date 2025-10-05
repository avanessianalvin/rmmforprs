package com.sian.mm;

public class Pos {

    private static int idCounter = 1;
    private int id;
    private boolean successful;

    private double ratio;

    private double risk;

    public int getId() {
        return id;
    }

    public Pos(boolean successful, double risk, double ratio) {
        this.id = idCounter++;
        this.successful = successful;
        this.risk = risk;
        this.ratio = ratio;
    }

    public Pos setId(int id) {
        this.id = id;
        return this;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public Pos setSuccessful(boolean successful) {
        this.successful = successful;
        return this;
    }

    public double getRatio() {
        return ratio;
    }

    public Pos setRatio(double ratio) {
        this.ratio = ratio;
        return this;
    }

    public double getRisk() {
        return risk;
    }

    public Pos setRisk(double risk) {
        this.risk = risk;
        return this;
    }

    @Override
    public String toString() {
        return "Pos{" +
                "id=" + id + ",  " +
                ( successful?"TP":"SL") +
                ", ratio=" + ratio +
                '}';
    }
}
