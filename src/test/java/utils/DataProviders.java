package utils;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "bookingData")
    public static Object[][] bookingData() throws IOException {

        return ExcelUtil.getBookingData("CreateBooking");

    }

}