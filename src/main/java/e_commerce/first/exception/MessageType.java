package e_commerce.first.exception;

import lombok.Getter;

@Getter
public enum MessageType {



    // Record Exception-lar
    NO_RECORD_EXIST("1001", "Qeyd tapılmadı"),

    // User Exception-lar
    USER_NOT_FOUND("1002", "İstifadəçi tapılmadı"),
    USERNAME_ALREADY_EXISTS("1003", "Bu username artıq istifadə olunur"),
    EMAIL_ALREADY_EXISTS("1004", "Bu email artıq qeydiyyatdan keçib"),
    UNAUTHORIZED("1004", "Bu əməliyyat üçün icazəniz yoxdur"),


    // Product
    PRODUCT_NOT_FOUND("2001", "Məhsul tapılmadı"),
    PRODUCT_ALREADY_EXISTS("2002", "Bu məhsul artıq mövcuddur"),
    PRODUCT_OUT_OF_STOCK("2003", "Məhsul stokda yoxdur"),
    INSUFFICIENT_STOCK("2004", "Kifayət qədər stok yoxdur"),

    // Category
    CATEGORY_NOT_FOUND("3001", "Kateqoriya tapılmadı"),
    CATEGORY_ALREADY_EXISTS("3002", "Bu kateqoriya artıq mövcuddur"),

    // Order
    ORDER_NOT_FOUND("4001", "Sifariş tapılmadı"),
    ORDER_CANNOT_BE_CANCELLED("4002", "Bu sifariş ləğv edilə bilməz"),
    ORDER_ALREADY_CANCELLED("4003", "Bu sifariş artıq ləğv edilib"),

    // Cart
    CART_ITEM_NOT_FOUND("5001", "Səbətdə məhsul tapılmadı"),
    CART_IS_EMPTY("5002", "Səbət boşdur"),

    // Payment
    PAYMENT_NOT_FOUND("6001", "Ödəniş tapılmadı"),
    PAYMENT_FAILED("6002", "Ödəniş uğursuz oldu"),
    PAYMENT_ALREADY_DONE("6003", "Bu sifariş artıq ödənilib"),

    // Address
    ADDRESS_NOT_FOUND("7001", "Ünvan tapılmadı"),

    // Review
    REVIEW_NOT_FOUND("8001", "Rəy tapılmadı"),
    REVIEW_ALREADY_EXISTS("8002", "Bu məhsula artıq rəy yazmısınız"),

    // Authentication Exception-lar
    INVALID_CREDENTIALS("9001", "Username və ya şifrə səhvdir"),
    INVALID_TOKEN("9002", "Token keçərsizdir"),
    TOKEN_EXPIRED("9003", "Token-in vaxtı keçib"),
    INVALID_REFRESH_TOKEN("9004", "Refresh token keçərsizdir"),

    // Validation Exception-lar
    VALIDATION_ERROR("3001", "Validasiya xətası"),
    REQUIRED_FIELD_MISSING("3002", "Tələb olunan sahə boşdur"),

    // General Exception-lar
    GENERAL_EXCEPTION("9999", "Ümumi problem var"),
    INTERNAL_SERVER_ERROR("9998", "Server xətası");

    private String message;

    private  String code;

    MessageType(String code, String message){
        this.code = code;
        this.message = message;
    }


}
