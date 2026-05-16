package domain.state;

public class InvalidStateTransitionException extends RuntimeException {

    public InvalidStateTransitionException(String message) {
        super(message);
    }

    public InvalidStateTransitionException(String fromState, String toState) {
        super("Invalid state transition from " + fromState + " to " + toState);
    }

}
