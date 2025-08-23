import org.example.CalculateVac;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

public class TestCalculateVac {



    @ParameterizedTest
    @CsvSource({
            "3, 10_000, 3_000, 20_000",
            "2, 100_000, 60_000, 150_000"
    })
    public void testWithCsvParam( int exp, int salary, int expenses, int threshold ){


        CalculateVac calcVac = new CalculateVac();
        int act = calcVac.calculate( salary, expenses, threshold );

        Assertions.assertEquals( exp, act );
    }

    @ParameterizedTest
    @CsvFileSource( files = "src/test/java/resources/params.csv")
    public void testWithFileCsvParam( int exp, int salary, int expenses, int threshold ){

        CalculateVac calcVac = new CalculateVac();
        int act = calcVac.calculate( salary, expenses, threshold );

        Assertions.assertEquals( exp, act );
    }

}
