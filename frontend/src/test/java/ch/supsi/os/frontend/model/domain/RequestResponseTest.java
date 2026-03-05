package ch.supsi.os.frontend.model.domain;

import ch.supsi.os.frontend.model.impl.domain.RequestResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RequestResponseTest {

    @Test
    void testConstructorAndGetters_SuccessTrue() {
        RequestResponse response = new RequestResponse(true, "someArgs");
        assertTrue(response.isSuccess());
        assertEquals("someArgs", response.getArgs());
    }

    @Test
    void testConstructorAndGetters_SuccessFalse() {
        RequestResponse response = new RequestResponse(false, null);
        assertFalse(response.isSuccess());
        assertNull(response.getArgs());
    }
}
