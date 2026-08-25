package e_commerce.first.handler;

import e_commerce.first.exception.BaseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice                        //
public class GlobalExceptionHandler {

    @ExceptionHandler(value = {BaseException.class})
    public ResponseEntity<ApiError> handlerBaseException(BaseException baseException, WebRequest webRequest){

        return ResponseEntity.badRequest().body(creatApiError(webRequest,baseException.getMessage()));
    }

    // Validation xətalarını tutur (@Valid işlədəndə)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidationException(MethodArgumentNotValidException ex, WebRequest request) {

        // Bütün validation xətalarını toplayır
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(field -> field.getField() + ": " + field.getDefaultMessage())
                .collect(Collectors.toList());

        return ResponseEntity.badRequest().body(creatApiError(request,errors));
    }



    public String getHostName(){
        try{

            return InetAddress.getLocalHost().getHostName();

        }catch (UnknownHostException e){
            System.out.println("xeta oldu!" + e.getMessage());
        }

        return null;
    }

    public <E> ApiError <E> creatApiError(WebRequest webRequest,E message){

        ApiError<E> apiError = new ApiError<>();

        apiError.setStatus(HttpStatus.BAD_REQUEST.value());

        Exception<E> exception = new Exception<>();

        exception.setCreateTime(new Date());

        exception.setPath(webRequest.getDescription(false));

        exception.setHostName(getHostName());

        exception.setMessage(message);

        apiError.setException(exception);

        return apiError;
    }
}
