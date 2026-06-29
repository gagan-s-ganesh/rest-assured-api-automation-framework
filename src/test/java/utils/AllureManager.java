package utils;

import io.qameta.allure.Attachment;

public class AllureManager {

    @Attachment(value = "Request Body", type = "application/json")
    public static String request(String json) {
        return json;
    }

    @Attachment(value = "Response Body", type = "application/json")
    public static String response(String json) {
        return json;
    }

    @Attachment(value = "Status Code", type = "text/plain")
    public static String statusCode(String status) {
        return status;
    }

    @Attachment(value = "Test Data", type = "text/plain")
    public static String testData(String data) {
        return data;
    }
}