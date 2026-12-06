package EasyCart.Backend;

import EasyCart.Backend.config.AdminBootstrap;
import EasyCart.Backend.service.ProductPricingInitializer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(properties = "spring.sql.init.mode=never")
@TestPropertySource(properties = "app.jwt.secret=review-2-test-secret-with-at-least-32-bytes-long")
class EasycartBackendApplicationTests {
    @Autowired ApplicationContext context;
    @MockBean AdminBootstrap adminBootstrap;
    @MockBean ProductPricingInitializer productPricingInitializer;
    @MockBean(name = "expandProductDescription") ApplicationRunner productDescriptionMigration;
    @MockBean(name = "productModerationColumns") ApplicationRunner productModerationMigration;

    @Test
    void contextLoadsWithoutConnectingToMySql() {
        assertNotNull(context.getBean(EasycartBackendApplication.class));
    }
}
