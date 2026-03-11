package hrd.com._6_chhunchansreypich.Request;

import hrd.com._6_chhunchansreypich.enums.PaymentStatus;
import hrd.com._6_chhunchansreypich.enums.TicketStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TicketRequest {
    private String passengerName;
    private LocalDate travelDate;
    private String sourceStation;
    private String destinationStation;
    private Double price;
    private PaymentStatus paymentStatus;
    private TicketStatus ticketStatus;
    private String seatNumber;
}
