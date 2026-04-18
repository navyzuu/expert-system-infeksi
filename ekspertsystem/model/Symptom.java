package ekspertsystem.model;

public enum Symptom {
    // Influenza
    DEMAM_RINGAN("Demam ringan (37.5–39°C, menggigil ringan)"),
    BATUK_KERING("Batuk kering (>3x/jam, dahak ringan)"),
    PILEK("Pilek (hidung tersumbat, berair, bersin berulang)"),
    SAKIT_TENGGOROKAN("Sakit tenggorokan (nyeri saat menelan, faring kemerahan)"),

    // Demam Berdarah
    DEMAM_TINGGI("Demam tinggi mendadak (>39°C, naik turun 2–7 hari)"),
    NYERI_SENDI("Nyeri sendi/otot/tulang"),
    RUAM_KULIT("Ruam kulit (bintik merah, tidak hilang saat ditekan, torniket positif)"),
    MUAL_MUNTAH("Mual/muntah (>2x/hari, nafsu makan turun)"),

    // Diabetes
    SERING_HAUS("Sering haus (minum >3 liter/hari)"),
    SERING_BAK("Sering buang air kecil (>8x/hari, terutama malam)"),
    MUDAH_LELAH("Mudah lelah (energi cepat habis, gula darah >200 mg/dL)"),
    LUKA_SULIT_SEMBUH("Luka sulit sembuh (infeksi berulang, >2 minggu)"),

    // Hipertensi
    SAKIT_KEPALA("Sakit kepala (pagi hari, berdenyut di belakang kepala)"),
    PUSING("Pusing (berputar, ringan saat berubah posisi)"),
    PENGLIHATAN_KABUR("Penglihatan kabur (gangguan visual, retina menyempit)"),
    TEKANAN_DARAH_TINGGI("Tekanan darah tinggi (≥140/90 mmHg, detak jantung meningkat)"),
    MIMISAN("Mimisan (perdarahan dari hidung)");

    private final String displayName;

    Symptom(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}