package hotel.booking.hotelmanage.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class BookingRequest {

   @NotNull /* client must provide roomId, check_in & check_out_date
               otherwise Spring will throw an 400 Bad request*/
   private Long roomId;

   @NotNull
   @Future  /*Users can't book for a past date */
   private LocalDate checkInDate;

   @NotNull
   @Future
   private LocalDate checkOutDate;
}
