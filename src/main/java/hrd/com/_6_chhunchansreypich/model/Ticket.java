package hrd.com._6_chhunchansreypich.model;

import hrd.com._6_chhunchansreypich.enums.PaymentStatus;
import hrd.com._6_chhunchansreypich.enums.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {
    private Integer ticketId;
    private String passengerName;
    private LocalDate travelDate;
    private String sourceStation;
    private String destinationStation;
    private Double price;
    private PaymentStatus paymentStatus;
    private TicketStatus ticketStatus;
    private String seatNumber;
}
