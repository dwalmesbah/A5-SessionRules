import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** BR-05 Session length: a session lasts 30 to 120 minutes, both ends allowed. Error: INVALID_DURATION. */
class SessionRulesBr05Test {

    @Test
    void duration29Minutes_isRejected() {
        // Arrange
        SessionRules rules = new SessionRules();

        // Act
        RuleViolationException error = assertThrows(RuleViolationException.class,
                () -> rules.validateDuration(29));

        // Assert
        assertEquals("INVALID_DURATION", error.getCode());
    }

    @Test
    void duration121Minutes_isRejected() {
        // Arrange
        SessionRules rules = new SessionRules();

        // Act
        RuleViolationException error = assertThrows(RuleViolationException.class,
                () -> rules.validateDuration(121));

        // Assert
        assertEquals("INVALID_DURATION", error.getCode());
    }

    @Test
    void duration30Minutes_isAccepted() {
        // Arrange
        SessionRules rules = new SessionRules();

        // Act + Assert
        assertDoesNotThrow(() -> rules.validateDuration(30));
    }

    @Test
    void duration120Minutes_isAccepted() {
        // Arrange
        SessionRules rules = new SessionRules();

        // Act + Assert
        assertDoesNotThrow(() -> rules.validateDuration(120));
    }
}
