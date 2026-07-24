import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SpeedRule implements Rule {
    private final Map<VehicleType, Double> speedLimits = new HashMap<>();
    private final double fee;

    public SpeedRule(double defaultFee) {
        this.fee = defaultFee;
        speedLimits.put(VehicleType.TRUCK, 60.0);
        speedLimits.put(VehicleType.PRIVATE, 80.0);
    }

    public SpeedRule() {
        this(300.0);
    }

    @Override
    public String getRuleName() {
        return "Speed Limit Rule";
    }

    @Override
    public Optional<Violation> evaluate(Observation obs) {
        Double maxAllowed = speedLimits.get(obs.carType());
        if (maxAllowed != null && obs.speed() > maxAllowed) {
            String desc = String.format("speed of %d exceeded max allowed %d",
                    (long) obs.speed(), (long) (double) maxAllowed);
            return Optional.of(new Violation(desc, fee));
        }
        return Optional.empty();
    }
}
