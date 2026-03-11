package hrd.com._6_chhunchansreypich.controller;

import hrd.com._6_chhunchansreypich.Request.TicketRequest;
import hrd.com._6_chhunchansreypich.enums.PaymentStatus;
import hrd.com._6_chhunchansreypich.enums.TicketStatus;
import hrd.com._6_chhunchansreypich.model.ApiResponse;
import hrd.com._6_chhunchansreypich.model.Ticket;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets/")
public class ticketController {
    private final List<Ticket> ticketList = new ArrayList<>();

    private Integer nextId = 1;
    private Integer generateId(){
        return nextId++;
    }

//    create single ticket
    @PostMapping
    public ResponseEntity<ApiResponse<Ticket>> createTicket(@RequestBody TicketRequest t){
        Ticket ticket = new Ticket();
        ticket.setTicketId(generateId());
        ticket.setPassengerName(t.getPassengerName());
        ticket.setTravelDate(t.getTravelDate());
        ticket.setSourceStation(t.getSourceStation());
        ticket.setDestinationStation(t.getDestinationStation());
        ticket.setPrice(t.getPrice());
        ticket.setPaymentStatus(t.getPaymentStatus());
        ticket.setTicketStatus(t.getTicketStatus());
        ticket.setSeatNumber(t.getSeatNumber());
        ticketList.add(ticket);
    var res = ApiResponse.<Ticket>builder()
        .success(true)
        .message("Ticket created successfully")
        .status("201 CREATED")
        .payload(ticket)
        .timestamp(LocalDateTime.now())
        .build();
        return  ResponseEntity.status(HttpStatus.CREATED).body(res);}

//    create multiple tickets
    @PostMapping("bulk")
    public ResponseEntity<ApiResponse<List<Ticket>>> bulkCreateTicket(@RequestBody List<TicketRequest> t){
        for(TicketRequest ticket : t){
            Ticket ticket1 = new Ticket();
            ticket1.setTicketId(generateId());
            ticket1.setPassengerName(ticket.getPassengerName());
            ticket1.setTravelDate(ticket.getTravelDate());
            ticket1.setSourceStation(ticket.getSourceStation());
            ticket1.setDestinationStation(ticket.getDestinationStation());
            ticket1.setPrice(ticket.getPrice());
            ticket1.setPaymentStatus(ticket.getPaymentStatus());
            ticket1.setTicketStatus(ticket.getTicketStatus());
            ticket1.setSeatNumber(ticket.getSeatNumber());
            ticketList.add(ticket1);
        }
        var res = ApiResponse.<List<Ticket>>builder()
                .success(true)
                .message("Ticket created successfully")
                .status("201 CREATED")
                .payload(ticketList)
                .timestamp(LocalDateTime.now())
                .build();
       return ResponseEntity.status(HttpStatus.OK).body(res);
    }

//    getAll Tickets
    @GetMapping
    public ResponseEntity<ApiResponse<List<Ticket>>> getAllTickets(){
        ApiResponse<List<Ticket>> response = new ApiResponse<>();

        var res = ApiResponse.<List<Ticket>>builder()
                .success(true)
                .message("Tickets retieved successfully")
                .status("200 OK")
                .payload(ticketList)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<Ticket>> getTicketById(@PathVariable Integer id){
        for(Ticket t : ticketList){
            if (t.getTicketId().equals(id)){
                var res = ApiResponse.<Ticket>builder()
                        .success(true)
                        .message("Ticket was found")
                        .status("200 OK")
                        .payload(t)
                        .timestamp(LocalDateTime.now())
                        .build();
                return ResponseEntity.status(HttpStatus.OK).body(res);
            }
        }
        var res = ApiResponse.<Ticket>builder()
                .success(false)
                .message("No tickets found by given ID.")
                .status(" 404 NOT_FOUND")
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res);
    }

    @GetMapping("search")
    public ResponseEntity<ApiResponse<List<Ticket>>> searchTicketByName(
            @RequestParam(required = false) String name){

        List<Ticket> result = new ArrayList<>();

        for (Ticket t : ticketList){
            boolean matchName = (name == null) || t.getPassengerName().equalsIgnoreCase(name);
            if (matchName){
                result.add(t);
            }
        }
        if(result.isEmpty()){
            var res = ApiResponse.<List<Ticket>>builder()
                    .success(true)
                    .message("No tickets found for the given passenger name")
                    .status("404 NOT_FOUND")
                    .payload(null)
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res);
        }
        var res = ApiResponse.<List<Ticket>>builder()
                .success(true)
                .message("Tickets fetched successfully")
                .status("200 OK")
                .payload(result)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }

    @GetMapping("filter")
    public ResponseEntity<ApiResponse<List<Ticket>>> fitlerTicket(
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) LocalDate travelDate
            ){
        List<Ticket> result = new ArrayList<>();

        for (Ticket t : ticketList){
            boolean matchStatus = (status == null) || t.getTicketStatus()== status;

            boolean matchTravelDate = (travelDate == null) || t.getTravelDate().equals(travelDate);

            if(matchStatus && matchTravelDate){
                result.add(t);
            }
        }

        if (result.isEmpty()){
            var res = ApiResponse.<List<Ticket>>builder()
                    .success(true)
                    .message("No tickets found for the given passenger name")
                    .status("404 NOT_FOUND")
                    .payload(new ArrayList<>())
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res);
        }
        var res = ApiResponse.<List<Ticket>>builder()
                .success(true)
                .message("Tickets fetched successfully")
                .status("200 OK")
                .payload(result)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<Ticket>> updateTicketById(@PathVariable Integer id, @RequestBody TicketRequest request){
        for (Ticket ticket1 : ticketList){
            if (ticket1.getTicketId().equals(id)){
                ticket1.setPassengerName(request.getPassengerName());
                ticket1.setTravelDate(request.getTravelDate());
                ticket1.setSourceStation(request.getSourceStation());
                ticket1.setDestinationStation(request.getDestinationStation());
                ticket1.setPrice(request.getPrice());
                ticket1.setPaymentStatus(request.getPaymentStatus());
                ticket1.setTicketStatus(request.getTicketStatus());
                ticket1.setSeatNumber(request.getSeatNumber());

                var res = ApiResponse.<Ticket>builder()
                        .success(true)
                        .message("Ticket updated successfully")
                        .status("200 OK")
                        .payload(ticket1)
                        .timestamp(LocalDateTime.now())
                        .build();
                return ResponseEntity.status(HttpStatus.OK).body(res);
            }
        }
        var res = ApiResponse.<Ticket>builder()
                .success(false)
                .message("Ticket not found by given ID.")
                .status(" 404 NOT_FOUND")
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Ticket>> deleteTicketById(@PathVariable Integer id){
        boolean removed = ticketList.removeIf(ticket1 -> ticket1.getTicketId().equals(id));

        if (removed){
            var res = ApiResponse.<Ticket>builder()
                    .success(true)
                    .message("Ticket deleted successfully")
                    .status("200 OK")
                    .timestamp(LocalDateTime.now())
                    .build();
            return ResponseEntity.status(HttpStatus.OK).body(res);
        }

        var res = ApiResponse.<Ticket>builder()
                .success(false)
                .message("Ticket not found")
                .status(" 404 NOT_FOUND")
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res);
    }

}
