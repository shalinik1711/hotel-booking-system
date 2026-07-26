package hotel.booking.hotelmanage.repository;

import hotel.booking.hotelmanage.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}
