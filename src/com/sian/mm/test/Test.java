package com.sian.mm.test;

import com.sian.mm.*;

public class Test {
    public static void main(String[] args) {
        double capital = 50000;
        double maxRatio = 5;
        double minRatio = 1;
        double cushionPercent = 8; // 2 = 2%
        double poseRisk = .25; // .1 = .1%
        
        cushionPercent = cushionPercent / 100;
        double numberOfSl = 100 * cushionPercent/poseRisk;
        int winRate = 40;

        double maxDd = 0;
        int maxDays = 0;

        int loops = 1000;
        int passedCount = 0;
        int failedCount = 0;

        int[] days = new int[loops];
        double[] maxdds = new double[loops];

        for (int i = 0; i < loops; i++) {
            Manager manager = new Manager(capital,maxRatio,minRatio,cushionPercent,numberOfSl,winRate);
            manager.showDetails = false;
            manager.run();
            Phase phase1 = manager.phase1;
            String posStatus = StringCompressor.compress(phase1.getSummaryString());

            double maxDrawdownP = 100 * phase1.getMaxDrawDown()/capital;
            double summaryP = 100 * phase1.getSummary()/capital;

            System.out.printf("%s - #%d positions, Max DD: %.2f%% , TP: %.2f%%    %d days,  %s    ----  %s%n", phase1.getPhaseStatus(), phase1.getPosCount(), maxDrawdownP, summaryP, phase1.getDayCount(), "", posStatus);

            maxdds[i] = maxDrawdownP;
            days[i] = phase1.getDayCount();
            if (maxDrawdownP<maxDd){
                maxDd = maxDrawdownP;
            }

            if (phase1.getDayCount()>maxDays){
                maxDays=phase1.getDayCount();
            }
            if (phase1.getPhaseStatus()== PhaseStatus.FAILED) failedCount++;
            if (phase1.getPhaseStatus()== PhaseStatus.PASSED) passedCount++;
        }

        System.out.printf("%nPassed: %d, Failed: %d,  Avg Max DD: %.2f%% , Avg Days: %.1f", passedCount, failedCount, MyMath.average(maxdds),MyMath.average(days));

    }
}
