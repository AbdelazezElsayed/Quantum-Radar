import java.util.List;

public record Fine(String plateNumber, List<Violation> violations) {
    public double getTotalAmount() {
        return violations.stream().mapToDouble(Violation::fee).sum();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Traffic fine for car ").append(plateNumber).append("\n");
        sb.append("Total amount: ").append((long) getTotalAmount()).append(" EGP\n");
        sb.append("Violations:\n");
        for (Violation v : violations) {
            sb.append("- ").append(v.description()).append(" : ").append((long) v.fee()).append(" EGP\n");
        }
        return sb.toString();
    }
}
