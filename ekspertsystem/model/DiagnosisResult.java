package ekspertsystem.model;

public class DiagnosisResult {
    private final Disease disease;
    private final double confidenceScore;
    private final String method;
    private final String explanation;

    public DiagnosisResult(Disease disease, double confidenceScore, String method, String explanation) {
        this.disease = disease;
        this.confidenceScore = confidenceScore;
        this.method = method;
        this.explanation = explanation;
    }

    public Disease getDisease() { return disease; }
    public double getConfidenceScore() { return confidenceScore; }
    public String getMethod() { return method; }
    public String getExplanation() { return explanation; }

    public String getConfidencePercent() {
        return String.format("%.1f%%", confidenceScore * 100);
    }
}