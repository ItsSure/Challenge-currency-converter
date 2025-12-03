package main.java.conversor;

public class ExchangeRateResponse {
    private String result;
    private String error_type;
    private String base_code;
    private String target_code;
    private Double conversion_rate;
    private Double conversion_result;

    public boolean isSuccess() {
        return "success".equals(result);
    }

    public String getErrorMessage() {
        if (isSuccess()) {
            return null;
        }

        if ("invalid-key".equals(error_type)) {
            return "API Key inválida. Por favor, verifica tu clave.";
        }
        return "Error de API: " + error_type;
    }

    public String getBaseCode() {
        return base_code;
    }

    public String getTargetCode() {
        return target_code;
    }

    public Double getConversionRate() {
        return conversion_rate;
    }

    public Double getConversionResult() {
        return conversion_result;
    }

    public String getErrorType() {
        return error_type;
    }
}