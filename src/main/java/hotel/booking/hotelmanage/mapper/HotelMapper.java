package hotel.booking.hotelmanage.mapper;

import hotel.booking.hotelmanage.dto.request.HotelRequest;
import hotel.booking.hotelmanage.dto.response.HotelResponse;
import hotel.booking.hotelmanage.entity.Hotel;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")

public interface HotelMapper {

    Hotel toEntity(HotelRequest request);

    HotelResponse toResponse(Hotel hotel);
}
