package hotel.booking.hotelmanage.mapper;

import hotel.booking.hotelmanage.dto.request.RoomRequest;
import hotel.booking.hotelmanage.dto.response.RoomResponse;
import hotel.booking.hotelmanage.entity.Room;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    Room toEntity(RoomRequest request);

    RoomResponse toResponse(Room room);
}
