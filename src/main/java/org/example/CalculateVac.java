package org.example;

public class CalculateVac {

    public int calculate( int salary, int expenses, int threshold ) {

        int countVacationMonths=0;
        int stash = 0;
        int currentMonth;

        for ( currentMonth = 1; currentMonth <= 12; currentMonth++ ) {

            int currentMoney;
            currentMoney = salary - expenses;

            if ( stash >= threshold ) {
                stash = ( stash - expenses ) / 3;
                countVacationMonths++;
                continue;
            }
            stash += currentMoney;

        }

        return countVacationMonths;
    }
}
