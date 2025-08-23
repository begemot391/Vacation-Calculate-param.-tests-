package org.example;

public class CalculateVac {

    public int calculate( int salary, int expenses, int threshold ) {

        int countVacationMonths=0;
        int stash = 0;

        for ( int i = 0; i < 12; i++ ) {


            if ( stash >= threshold ) {
                stash = ( stash - expenses ) / 3;
                countVacationMonths++;
            } else {
                stash += salary;
                stash -= expenses;

            }
            
        }

        return countVacationMonths;
    }
}
