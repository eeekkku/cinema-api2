package patterns;

import model.RegularTicket;
import model.StudentTicket;
import model.Ticket;

public class TicketFactory {

    public static Ticket createTicket(String type, int sessionId, int seatNumber, String customerName) {
        return switch (type.toUpperCase()) {
            case "STUDENT" -> new StudentTicket(sessionId, seatNumber, customerName);
            case "REGULAR" -> new RegularTicket(sessionId, seatNumber, customerName);
            default -> throw new IllegalArgumentException("Unknown ticket type: " + type);
        };
    }
}

