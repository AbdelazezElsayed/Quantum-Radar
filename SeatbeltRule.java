import java.util.Optional;

public class SeatbeltRule implements Rule {
    private final double fee;

    public SeatbeltRule(double fee) {
        this.fee = fee;
    }

    public SeatbeltRule() {
        this(100.0);
    }

    @Override
    public String getRuleName() {
        return "Seatbelt Rule";
    }

    @Override
    public Optional<Violation> evaluate(Observation obs) {
        if (!obs.seatbeltFastened()) {
            return Optional.of(new Violation("Seatbelt not fastned", fee));
        }
        return Optional.empty();
    }
}
