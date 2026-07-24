import java.time.LocalDateTime;

public record Observation(
    String plateNumber,
    LocalDateTime date,
    VehicleType carType,
    double speed,
    boolean seatbeltFastened
) {}
