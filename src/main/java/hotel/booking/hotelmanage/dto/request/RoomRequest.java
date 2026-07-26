package hotel.booking.hotelmanage.dto.request;

import hotel.booking.hotelmanage.entity.enums.RoomType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class RoomRequest {

    @NotBlank
    private Long hotelId;

    @NotBlank
    private String roomNumber;

    @NotNull
    private RoomType type;

    @Positive
    private BigDecimal pricePerNight;

    private Boolean isAvailable;
}
