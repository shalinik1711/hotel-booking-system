package hotel.booking.hotelmanage.mapper;

import hotel.booking.hotelmanage.dto.response.BookingResponse;
import hotel.booking.hotelmanage.entity.Booking;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    BookingResponse toResponse(Booking booking);
}

/*  we don't map BookingRequest directly to Booking.
 A BookingRequest only contains IDs (roomId) and dates, while a Booking entity needs actual User and Room objects.
 Those objects must be fetched from the database in the service layer.

 */