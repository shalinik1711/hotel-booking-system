package hotel.booking.hotelmanage.dto.response;
/*No validations in response package or class -because
 these responses(i.e BookingResponse, HotelResponse, RoomResponse) will sent from Server to the client, not received from the client.
 */

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class HotelResponse {

    private Long id;

    private String name;

    private String location;

    private String description;

}
