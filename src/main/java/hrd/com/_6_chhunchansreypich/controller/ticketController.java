package hrd.com._6_chhunchansreypich.controller;

import hrd.com._6_chhunchansreypich.enums.TicketStatus;
import hrd.com._6_chhunchansreypich.model.ApiResponse;
import hrd.com._6_chhunchansreypich.model.Ticket;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets/")
public class ticketController {
    private List<Ticket> ticket = new ArrayList<>();

    private Integer nextId = 1;
    private Integer generateId(){
        return nextId++;
    }

    @PostMapping
    public ApiResponse<Ticket> createTicket(@RequestBody Ticket t){
        t.setTicketId(generateId());
        ticket.add(t);

        return ApiResponse.<Ticket>builder()
                .success(true)
                .message("Ticket created successfully")
                .status("200 OK")
                .payload(t)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @GetMapping
    public ApiResponse<List<Ticket>> getAllTickets(){
        ApiResponse<List<Ticket>> response = new ApiResponse<>();

        return ApiResponse.<List<Ticket>>builder()
                .success(true)
                .message("Tickets retieved successfully")
                .status("200 OK")
                .payload(ticket)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @GetMapping("{id}")
    public ApiResponse<Ticket> getTicketById(@PathVariable Integer id){
        for(Ticket t : ticket){
            if (t.getTicketId().equals(id)){
                return ApiResponse.<Ticket>builder()
                        .success(true)
                        .message("Ticket was found")
                        .status("200 OK")
                        .payload(t)
                        .timestamp(LocalDateTime.now())
                        .build();
            }
        }
        return ApiResponse.<Ticket>builder()
                .success(false)
                .message("No tickets found by given ID.")
                .status(" 404 NOT_FOUND")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @PutMapping("{id}")
    public ApiResponse<Ticket> updateTicket(@PathVariable Integer id, @RequestBody Ticket request){
        for (Ticket ticket1 : ticket){
            if (ticket1.getTicketId().equals(id)){
                ticket1.setPassengerName(request.getPassengerName());
                ticket1.setTravelDate(request.getTravelDate());
                ticket1.setSourceStation(request.getSourceStation());
                ticket1.setDestinationStation(request.getDestinationStation());
                ticket1.setPrice(request.getPrice());
                ticket1.setPaymentStatus(request.getPaymentStatus());
                ticket1.setTicketStatus(request.getTicketStatus());
                ticket1.setSeatNumber(request.getSeatNumber());

                return ApiResponse.<Ticket>builder()
                        .success(true)
                        .message("Ticket updated successfully")
                        .status("200 OK")
                        .payload(ticket1)
                        .timestamp(LocalDateTime.now())
                        .build();
            }
        }
        return ApiResponse.<Ticket>builder()
                .success(false)
                .message("Ticket not found by given ID.")
                .status(" 404 NOT_FOUND")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @DeleteMapping("{id}")
    public ApiResponse<Ticket> deleteTicketById(@PathVariable Integer id){
        boolean removed = ticket.removeIf(ticket1 -> ticket1.getTicketId().equals(id));

        if (removed){
            return ApiResponse.<Ticket>builder()
                    .success(true)
                    .message("Ticket deleted successfully")
                    .status("200 OK")
                    .timestamp(LocalDateTime.now())
                    .build();
        }
        
        return ApiResponse.<Ticket>builder()
                .success(false)
                .message("Ticket not found")
                .status(" 404 NOT_FOUND")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @GetMapping("search")
    public ApiResponse<List<Ticket>> searchTicketByName(
            @RequestParam(required = false) String name){

        List<Ticket> result = new ArrayList<>();

        for (Ticket t : ticket){
            boolean matchName = (name == null) || t.getPassengerName().equalsIgnoreCase(name);
            if (matchName){
                result.add(t);
            }
        }
        if(result.isEmpty()){
            return ApiResponse.<List<Ticket>>builder()
                    .success(true)
                    .message("No tickets found for the given passenger name")
                    .status("200 OK")
                    .payload(null)
                    .timestamp(LocalDateTime.now())
                    .build();
        }
        return ApiResponse.<List<Ticket>>builder()
                .success(true)
                .message("Tickets fetched successfully")
                .status("200 OK")
                .payload(result)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @GetMapping("filter")
    public ApiResponse<List<Ticket>> fitlerTicket(
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) LocalDate travelDate
            ){
        List<Ticket> result = new ArrayList<>();

        for (Ticket t : ticket){
            boolean matchStatus = (status == null) || t.getTicketStatus()== status;

            boolean matchTravelDate = (travelDate == null) || t.getTravelDate().equals(travelDate);

            if(matchStatus && matchTravelDate){
                result.add(t);
            }
        }

        if (result.isEmpty()){
            return ApiResponse.<List<Ticket>>builder()
                    .success(true)
                    .message("No tickets found for the given passenger name")
                    .status("200 OK")
                    .payload(new ArrayList<>())
                    .timestamp(LocalDateTime.now())
                    .build();
        }
        return ApiResponse.<List<Ticket>>builder()
                .success(true)
                .message("Tickets fetched successfully")
                .status("200 OK")
                .payload(result)
                .timestamp(LocalDateTime.now())
                .build();
    }

}
