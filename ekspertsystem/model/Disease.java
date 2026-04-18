package ekspertsystem.model;

public enum Disease {
    INFLUENZA("Influenza", "Infeksi", 
        "Istirahat cukup, minum banyak air, obat penurun demam (paracetamol), hindari aktivitas berat.",
        "#e74c3c"),
    DEMAM_BERDARAH("Demam Berdarah", "Infeksi",
        "Segera ke dokter/RS! Minum banyak air, pantau trombosit, hindari aspirin/ibuprofen.",
        "#c0392b"),
    DIABETES("Diabetes", "Non-Infeksi",
        "Konsultasi dokter, kontrol gula darah, diet sehat rendah gula, olahraga rutin.",
        "#e67e22"),
    HIPERTENSI("Hipertensi", "Non-Infeksi",
        "Kurangi garam, olahraga ringan rutin, hindari stres, konsultasi dokter untuk obat.",
        "#8e44ad"),
    TIDAK_TERDIAGNOSA("Tidak Terdiagnosa", "-",
        "Gejala tidak cukup untuk diagnosis. Silahkan konsultasi dokter.",
        "#7f8c8d");

    private final String name;
    private final String category;
    private final String recommendation;
    private final String colorHex;

    Disease(String name, String category, String recommendation, String colorHex) {
        this.name = name;
        this.category = category;
        this.recommendation = recommendation;
        this.colorHex = colorHex;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getRecommendation() { return recommendation; }
    public String getColorHex() { return colorHex; }
}