package hrd.com._6_chhunchansreypich.model;

import com.fasterxml.jackson.annotation.JsonInclude;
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

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T>{
    private Boolean success;
    private String message;
    private String status;
    private T payload;
    private LocalDateTime timestamp = LocalDateTime.now();
}
