package com.sian.mm;

import java.security.SecureRandom;

public class Manager {

    public Phase phase1;
    public boolean showDetails = true;

    public double capital;
    double maxRatio;
    double minRatio;
    double cushionPercent;
    double numberOfSl;
    int winRate;
    public Manager(double capital, double maxRatio, double minRatio, double cushionPercent, double numberOfSl,int winRate) {
        this.capital = capital;
        this.maxRatio = maxRatio;
        this.minRatio = minRatio;
        this.cushionPercent = cushionPercent;
        this.numberOfSl = numberOfSl;
        this.winRate = winRate;
    }

    public void run(){
        phase1 = new Phase();

        double cushion = capital * cushionPercent;
        double risk = cushion / numberOfSl;


        SecureRandom random = new SecureRandom();

        phase1.setCapital(capital)
                .setCushion(cushion)
                .setMaxSL(cushion)
                .setMaxTP(cushion)
                .setMaxDailyTp(risk*8)
                .setMaxDailySL(risk*5);

        if (showDetails) {
            System.out.println(phase1);
            System.out.println();
        }


        while (true){
            boolean status =(1+ random.nextInt(100))<winRate;
            double ratio = random.nextDouble()*(maxRatio - minRatio) + minRatio;
            Pos pos = new Pos(status, risk,ratio);
            PhaseStatus phaseStatus = phase1.addPos(pos);
            if (showDetails) {
                System.out.println(pos);
                System.out.printf("\t\t\t\t %f \n", phase1.getSummary());
            }

            if (phaseStatus != PhaseStatus.IN_PROCESS){
                break;
            }
        }

    }


}
