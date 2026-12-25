package com.deepak.user_management_system.exception;

import com.deepak.user_management_system.dto.ApiError;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import javax.security.auth.login.CredentialExpiredException;
import java.util.Map;
import java.util.stream.Collectors;

    @RestControllerAdvice
    public class GlobalExceptionHandler {

        private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

        @ExceptionHandler({
                UsernameNotFoundException.class,
                BadCredentialsException.class,
                CredentialExpiredException.class,
                DisabledException.class
        })
        public ResponseEntity<ApiError> handleAuthException(Exception e, HttpServletRequest request){

            logger.info("Exception: {}", e.getClass().getName());
            var apiError = ApiError.of(HttpStatus.BAD_REQUEST.value(), "Bad Request", e.getMessage(), request.getRequestURI());
            return ResponseEntity.badRequest().body(apiError);
        }


        // 404 - Resource Not Found
        @ExceptionHandler(ResourceNotFoundException.class)
        public ProblemDetail handleResourceNotFound(
                ResourceNotFoundException ex) {

            logger.warn("Resource not found: {}", ex.getMessage());

            ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                    HttpStatus.NOT_FOUND,
                    ex.getMessage()
            );

            problem.setTitle("Resource Not Found");

            return problem;
        }

        // 400 - Validation Errors
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ProblemDetail handleValidationException(MethodArgumentNotValidException ex) {

            Map<String, String> errors = ex.getBindingResult()
                    .getFieldErrors()
                    .stream()
                    .collect(Collectors.toMap(
                            error -> error.getField(),
                            error -> error.getDefaultMessage() == null
                                    ? "Invalid value"
                                    : error.getDefaultMessage(),
                            (existing, replacement) -> existing
                    ));

            logger.warn("Request validation failed: {}", errors);

            ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                    HttpStatus.BAD_REQUEST,
                    "One or more request fields are invalid."
            );

            problem.setTitle("Validation Failed");
            problem.setProperty("errors", errors);

            return problem;
        }

        // 400 - Invalid Path Variable or Request Parameter
        @ExceptionHandler(MethodArgumentTypeMismatchException.class)
        public ProblemDetail handleTypeMismatch(
                MethodArgumentTypeMismatchException ex) {

            logger.warn("Invalid parameter: {}", ex.getName());

            ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                    HttpStatus.BAD_REQUEST,
                    "Invalid value provided for parameter: " + ex.getName()
            );

            problem.setTitle("Invalid Parameter");

            return problem;
        }

        // 409 - Database Constraint Violation
        @ExceptionHandler(DataIntegrityViolationException.class)
        public ProblemDetail handleDataIntegrityViolation(
                DataIntegrityViolationException ex) {

            logger.error("Database constraint violation", ex);

            ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                    HttpStatus.CONFLICT,
                    "The request conflicts with existing data."
            );

            problem.setTitle("Data Conflict");

            return problem;
        }

        // 500 - Unexpected Exception
        @ExceptionHandler(Exception.class)
        public ProblemDetail handleGlobalException(Exception ex) {

            logger.error("Unexpected application error", ex);

            ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "An unexpected error occurred. Please try again later."
            );

            problem.setTitle("Internal Server Error");

            return problem;
        }


}
