package e_commerce.first.exception;

public class BaseException extends RuntimeException {
    BaseException(){}
    public BaseException(ErrorMessage errorMessage) {
        super(errorMessage.prepareErrorMessage());
    }
}
