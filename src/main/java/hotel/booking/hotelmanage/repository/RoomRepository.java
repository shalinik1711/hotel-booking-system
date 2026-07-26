package hotel.booking.hotelmanage.repository;

import hotel.booking.hotelmanage.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotel_Id(Long hotelId);

    List<Room> findByHotel_IdAndIsAvailable(Long hotelId, boolean isAvailable);

}
