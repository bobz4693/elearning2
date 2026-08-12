package co.istad.hom.elearning.exception;

public record FiledErrorResponse(
        String filed,
        String reason
) {
}
