package specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseSpecs {
    private static final String API_KEY = System.getProperty("REQRES_API_KEY");

    static {
        if (API_KEY == null || API_KEY.isBlank()) {
            throw new RuntimeException("REQRES_API_KEY is not set! Add VM option -DREQRES_API_KEY=... ");
        }
    }
    public static RequestSpecification requestSpec = new RequestSpecBuilder()
            .setBaseUri("https://reqres.in")
            .setBasePath("/api")
            .addHeader("x-api-key", API_KEY)
            .setAccept(ContentType.JSON)
            .setContentType(ContentType.JSON)
            .build();
}
