package hotel.booking.hotelmanage.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import hotel.booking.hotelmanage.repository.HotelRepository;
import hotel.booking.hotelmanage.mapper.HotelMapper;
import hotel.booking.hotelmanage.dto.request.HotelRequest;
import hotel.booking.hotelmanage.dto.response.HotelResponse;
import hotel.booking.hotelmanage.entity.Hotel;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class HotelService {
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;
    public HotelResponse createHotel(HotelRequest request) {
        Hotel hotel = hotelMapper.toEntity(request);
        hotel.setCreatedAt(LocalDateTime.now());
        Hotel savedHotel = hotelRepository.save(hotel);

        return hotelMapper.toResponse(savedHotel);
    }
}
