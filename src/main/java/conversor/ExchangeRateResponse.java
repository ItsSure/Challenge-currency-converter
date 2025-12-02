package main.java.conversor;

public record ExchangeRateResponse(
                String base_code,
                String target_code,
                double conversion_rate,
                double conversion_result) {
}
