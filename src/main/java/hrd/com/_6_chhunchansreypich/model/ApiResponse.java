package hrd.com._6_chhunchansreypich.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse<T>{
    private Boolean success;
    private String message;
    private String status;
    private T payload;
    private LocalDateTime timestamp = LocalDateTime.now();
}
