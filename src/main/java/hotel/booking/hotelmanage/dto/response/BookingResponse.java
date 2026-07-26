package hotel.booking.hotelmanage.dto.response;

/*No validations in response package or class -because
 these responses(i.e BookingResponse, HotelResponse, RoomResponse) will sent from Server to the client, not received from the client.
 */
import hotel.booking.hotelmanage.entity.enums.BookingStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class BookingResponse {

    private Long id;

    private Long userId;

    private Long roomId;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    private BookingStatus status;

}
