import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VerifyStateTest {
    private VerifyState verifyState;

    @BeforeEach
    public void setup(){
        verifyState = new VerifyState();
    }

    @Test
    public void testThatWhenIGetAState_GeopoliticalZoneIsReturned(){
        String state = "Gombe";
        String geopoliticalZone = verifyState.check(state);
        assertEquals("NORTHEAST",geopoliticalZone);
    }

    @Test
    public void testThatWhenIGetAnInvalidState_ErrorIsThrown(){
        String state = "Alabama";

        try {
            verifyState.check(state);
        }catch (Exception ex){
            assertEquals("State Not Found", ex.getMessage());
        }
    }

}