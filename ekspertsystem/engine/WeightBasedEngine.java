package ekspertsystem.engine;

import ekspertsystem.model.Disease;
import ekspertsystem.model.DiagnosisResult;
import ekspertsystem.model.Symptom;

import java.util.*;

// Mesin Berbasis Bobot
public class WeightBasedEngine {

    // Bobot: gejala -> map penyakit -> bobot (0.0 sampai 1.0)
    private final Map<Symptom, Map<Disease, Double>> weightMatrix;

    public WeightBasedEngine() {
        weightMatrix = new HashMap<>();
        initWeights();
    }

    private void initWeights() {
        // Gejala Influenza   
        setWeight(Symptom.DEMAM_RINGAN,         Disease.INFLUENZA, 0.9, Disease.DEMAM_BERDARAH, 0.2);
        setWeight(Symptom.BATUK_KERING,         Disease.INFLUENZA, 0.9);
        setWeight(Symptom.PILEK,                Disease.INFLUENZA, 0.9);
        setWeight(Symptom.SAKIT_TENGGOROKAN,    Disease.INFLUENZA, 0.8);

        // Gejala Demam Berdarah
        setWeight(Symptom.DEMAM_TINGGI,         Disease.DEMAM_BERDARAH, 0.9, Disease.INFLUENZA, 0.1);
        setWeight(Symptom.NYERI_SENDI,          Disease.DEMAM_BERDARAH, 0.85);
        setWeight(Symptom.RUAM_KULIT,           Disease.DEMAM_BERDARAH, 0.95);
        setWeight(Symptom.MUAL_MUNTAH,          Disease.DEMAM_BERDARAH, 0.75, Disease.DIABETES, 0.1);

        // Gejala Diabetes
        setWeight(Symptom.SERING_HAUS,          Disease.DIABETES, 0.9);
        setWeight(Symptom.SERING_BAK,           Disease.DIABETES, 0.85);
        setWeight(Symptom.MUDAH_LELAH,          Disease.DIABETES, 0.7, Disease.HIPERTENSI, 0.2);
        setWeight(Symptom.LUKA_SULIT_SEMBUH,    Disease.DIABETES, 0.95);

        // Gejala Hipertensi
        setWeight(Symptom.SAKIT_KEPALA,         Disease.HIPERTENSI, 0.8, Disease.INFLUENZA, 0.2);
        setWeight(Symptom.PUSING,               Disease.HIPERTENSI, 0.75, Disease.DIABETES, 0.1);
        setWeight(Symptom.PENGLIHATAN_KABUR,    Disease.HIPERTENSI, 0.85);
        setWeight(Symptom.TEKANAN_DARAH_TINGGI, Disease.HIPERTENSI, 0.95);
        setWeight(Symptom.MIMISAN,              Disease.HIPERTENSI, 0.7);
    }

    // Bantuan: atur bobot untuk gejala ke beberapa penyakit
    private void setWeight(Symptom symptom, Object... pairs) {
        Map<Disease, Double> map = weightMatrix.computeIfAbsent(symptom, k -> new HashMap<>());
        for (int i = 0; i < pairs.length; i += 2) {
            map.put((Disease) pairs[i], (Double) pairs[i + 1]);
        }
    }

    public DiagnosisResult diagnose(Set<Symptom> selectedSymptoms) {
        // Skor maksimum yang mungkin untuk setiap penyakit
        Map<Disease, Double> maxScores = new HashMap<>();
        Map<Disease, Double> achievedScores = new HashMap<>();

        for (Disease d : new Disease[]{Disease.INFLUENZA, Disease.DEMAM_BERDARAH, Disease.DIABETES, Disease.HIPERTENSI}) {
            maxScores.put(d, 0.0);
            achievedScores.put(d, 0.0);
        }

        // Akumulasi bobot untuk semua gejala di matriks
        for (Map.Entry<Symptom, Map<Disease, Double>> entry : weightMatrix.entrySet()) {
            Symptom symptom = entry.getKey();
            for (Map.Entry<Disease, Double> dEntry : entry.getValue().entrySet()) {
                Disease disease = dEntry.getKey();
                double weight = dEntry.getValue();
                maxScores.merge(disease, weight, Double::sum);
                if (selectedSymptoms.contains(symptom)) {
                    achievedScores.merge(disease, weight, Double::sum);
                }
            }
        }

        // Normalisasi skor
        StringBuilder explanation = new StringBuilder();
        explanation.append("=== WEIGHT-BASED DIAGNOSIS ===\n\n");

        Disease bestDisease = null;
        double bestScore = 0.15; // minimum threshold

        for (Disease d : new Disease[]{Disease.INFLUENZA, Disease.DEMAM_BERDARAH, Disease.DIABETES, Disease.HIPERTENSI}) {
            double max = maxScores.getOrDefault(d, 1.0);
            double achieved = achievedScores.getOrDefault(d, 0.0);
            double normalized = max > 0 ? achieved / max : 0;

            explanation.append(String.format("  %-20s: Skor %.3f / %.3f = %.1f%%\n",
                d.getName(), achieved, max, normalized * 100));

            if (normalized > bestScore) {
                bestScore = normalized;
                bestDisease = d;
            }
        }

        explanation.append("\n");

        if (bestDisease == null) {
            explanation.append("Bobot tidak mencapai threshold minimum (15%).\n");
            explanation.append("Hasil: Tidak dapat mendiagnosa.");
            return new DiagnosisResult(Disease.TIDAK_TERDIAGNOSA, 0, "Weight-Based", explanation.toString());
        }

        explanation.append(String.format("Penyakit dengan skor tertinggi: %s (%.1f%%)\n", 
            bestDisease.getName(), bestScore * 100));
        explanation.append(String.format("Hasil: %s (Confidence: %.1f%%)", bestDisease.getName(), bestScore * 100));

        return new DiagnosisResult(bestDisease, bestScore, "Weight-Based", explanation.toString());
    }
}