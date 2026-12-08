package com.example.steganographyapp.utils;

import javafx.scene.image.Image;

import java.time.LocalDate;

public class InputValidator {

    public ValidationResult validateEncodeInputs(Image image, String text, String algorithm, LocalDate startDate, LocalDate endDate) {
        ValidationResult result = new ValidationResult();

        // Image validation
        if (image == null || isDefaultImage(image)) {
            result.addError("image", "Image is required");
        }

        // Text validation
        if (text == null || text.isEmpty()) {
            result.addError("text", "Text is required");
        }

        // Algorithm validation
        if (algorithm == null || algorithm.isEmpty()) {
            result.addError("algorithm", "Algorithm is required");
        }

        // Start Date validation
        if (startDate == null) {
            result.addError("startDate", "Start date is required");
        }

        // End Date validation
        if (endDate == null) {
            result.addError("endDate", "End date is required");
        }

        return result;
    }

    private boolean isDefaultImage(Image img) {
        String defaultUrl = "/com/example/steganographyapp/Images/UploadImage.png";
        return img.getUrl().contains(defaultUrl);
    }

    public static class ValidationResult {
        private boolean isValid = true;
        private java.util.Map<String, String> errors = new java.util.HashMap<>();

        public boolean isValid() {
            return isValid;
        }

        public java.util.Map<String, String> getErrors() {
            return errors;
        }

        public boolean hasError(String field) {
            return errors.containsKey(field);
        }

        public String getError(String field) {
            return errors.get(field);
        }

        private void addError(String field, String message) {
            this.isValid = false;
            this.errors.put(field, message);
        }
    }
}
