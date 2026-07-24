import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class QuRadar {
    private final List<Rule> rules = new ArrayList<>();
    private final List<Fine> fines = new ArrayList<>();
    private final Map<String, Integer> ruleViolationCounts = new LinkedHashMap<>();

    public QuRadar addRule(Rule rule) {
        rules.add(rule);
        ruleViolationCounts.putIfAbsent(rule.getRuleName(), 0);
        return this;
    }

    public Optional<Fine> processObservation(Observation observation) {
        List<Violation> detectedViolations = new ArrayList<>();

        for (Rule rule : rules) {
            Optional<Violation> violationOpt = rule.evaluate(observation);
            if (violationOpt.isPresent()) {
                detectedViolations.add(violationOpt.get());
                ruleViolationCounts.put(rule.getRuleName(),
                        ruleViolationCounts.getOrDefault(rule.getRuleName(), 0) + 1);
            }
        }

        if (!detectedViolations.isEmpty()) {
            Fine fine = new Fine(observation.plateNumber(), detectedViolations);
            fines.add(fine);
            return Optional.of(fine);
        }

        return Optional.empty();
    }

    public List<String> getAllPossibleFines() {
        List<String> result = new ArrayList<>();
        Map<String, Double> totalsPerPlate = new LinkedHashMap<>();

        for (Fine fine : fines) {
            totalsPerPlate.put(fine.plateNumber(),
                    totalsPerPlate.getOrDefault(fine.plateNumber(), 0.0) + fine.getTotalAmount());
        }

        for (Map.Entry<String, Double> entry : totalsPerPlate.entrySet()) {
            result.add(entry.getKey() + " with total amount " + (long) (double) entry.getValue() + " EGP");
        }
        return result;
    }

    public List<Fine> getAllFines() {
        return Collections.unmodifiableList(fines);
    }

    public Map<String, Integer> getViolatedRulesWithCount() {
        return new LinkedHashMap<>(ruleViolationCounts);
    }
}
