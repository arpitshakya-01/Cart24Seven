package EasyCart.Backend;
import EasyCart.Backend.exception.GlobalExceptionHandler;
import EasyCart.Backend.exception.ProductNotFoundException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class GlobalExceptionHandlerTest {
 private final GlobalExceptionHandler handler = new GlobalExceptionHandler();
 @Test void productNotFoundResponseHasExpectedShape() {
  var response = handler.handleProductException(new ProductNotFoundException("Product 5 was not found."));
  assertEquals(404, response.getStatusCode().value()); assertTrue(response.getBody().containsKey("timestamp"));
  assertEquals(404, response.getBody().get("status")); assertEquals("Product Not Found", response.getBody().get("error"));
  assertEquals("Product 5 was not found.", response.getBody().get("message"));
 }
 @Test void unexpectedErrorsReturnGenericServerErrorPayload() {
  var response = handler.handleException(new IllegalStateException("internal detail"));
  assertEquals(500, response.getStatusCode().value()); assertEquals("Internal Server Error", response.getBody().get("error"));
  assertFalse(response.getBody().containsKey("stackTrace"));
 }
}
