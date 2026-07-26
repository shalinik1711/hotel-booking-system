package hotel.booking.hotelmanage.dto.response;
/*No validations in response package or class -because
these responses(i.e BookingResponse, HotelResponse, RoomResponse) will sent from Server to the client, not received from the client.
        */

import hotel.booking.hotelmanage.entity.enums.RoomType;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RoomResponse {

    private Long id;

    private Long hotelId;

    private RoomType type;

    private BigDecimal pricePerNight;

    private Boolean isAvailable;
}
