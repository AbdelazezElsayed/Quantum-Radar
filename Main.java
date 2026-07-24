import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Fawry Quantum Radar System (QuRadar) ===\n");

        QuRadar radar = new QuRadar();
        radar.addRule(new SeatbeltRule(100.0));
        radar.addRule(new SpeedRule(300.0));

        System.out.println("--- Processing Physical Radar Observations ---\n");

        Observation obs1 = new Observation("ABC1234", LocalDateTime.now(), VehicleType.PRIVATE, 94, false);
        Observation obs2 = new Observation("TRK5678", LocalDateTime.now(), VehicleType.TRUCK, 75, true);
        Observation obs3 = new Observation("XYZ9999", LocalDateTime.now(), VehicleType.PRIVATE, 70, true);

        radar.processObservation(obs1).ifPresent(System.out::print);
        System.out.println();
        radar.processObservation(obs2).ifPresent(System.out::print);
        System.out.println();
        radar.processObservation(obs3).ifPresent(System.out::print);

        System.out.println("--- All Fines (Plate Number with Total Amount) ---");
        for (String fineSummary : radar.getAllPossibleFines()) {
            System.out.println("- " + fineSummary);
        }

        System.out.println("\n--- Violated Rules Count ---");
        radar.getViolatedRulesWithCount().forEach((ruleName, count) ->
                System.out.println("- " + ruleName + ": " + count + " violation(s)")
        );

        System.out.println("\n--- Demonstrating System Extensibility (Adding New Custom Rule) ---");
        radar.addRule(new Rule() {
            @Override
            public String getRuleName() {
                return "Bus Speed Rule";
            }

            @Override
            public java.util.Optional<Violation> evaluate(Observation obs) {
                if (obs.carType() == VehicleType.BUS && obs.speed() > 90) {
                    String desc = String.format("speed of %d exceeded max allowed 90", (long) obs.speed());
                    return java.util.Optional.of(new Violation(desc, 400.0));
                }
                return java.util.Optional.empty();
            }
        });

        Observation obs4 = new Observation("BUS1010", LocalDateTime.now(), VehicleType.BUS, 98, true);
        radar.processObservation(obs4).ifPresent(System.out::print);
    }
}
