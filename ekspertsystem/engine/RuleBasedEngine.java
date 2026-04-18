package ekspertsystem.engine;

import ekspertsystem.model.Disease;
import ekspertsystem.model.DiagnosisResult;
import ekspertsystem.model.Symptom;

import java.util.Set;
import java.util.ArrayList;
import java.util.List;

/**
 * Sistem Pakar Berbasis Aturan menggunakan aturan IF-THEN.
 * Setiap penyakit memerlukan jumlah minimal gejala yang cocok dari daftar gejalanya.
 */
public class RuleBasedEngine {

    public DiagnosisResult diagnose(Set<Symptom> selectedSymptoms) {
        StringBuilder explanation = new StringBuilder();

        // Aturan 1: Influenza
        int influenzaCount = 0;
        if (selectedSymptoms.contains(Symptom.DEMAM_RINGAN)) influenzaCount++;
        if (selectedSymptoms.contains(Symptom.BATUK_KERING)) influenzaCount++;
        if (selectedSymptoms.contains(Symptom.PILEK)) influenzaCount++;
        if (selectedSymptoms.contains(Symptom.SAKIT_TENGGOROKAN)) influenzaCount++;

        // Aturan 2: Demam Berdarah
        int dbdCount = 0;
        if (selectedSymptoms.contains(Symptom.DEMAM_TINGGI)) dbdCount++;
        if (selectedSymptoms.contains(Symptom.NYERI_SENDI)) dbdCount++;
        if (selectedSymptoms.contains(Symptom.RUAM_KULIT)) dbdCount++;
        if (selectedSymptoms.contains(Symptom.MUAL_MUNTAH)) dbdCount++;

        // Aturan 3: Diabetes
        int diabetesCount = 0;
        if (selectedSymptoms.contains(Symptom.SERING_HAUS)) diabetesCount++;
        if (selectedSymptoms.contains(Symptom.SERING_BAK)) diabetesCount++;
        if (selectedSymptoms.contains(Symptom.MUDAH_LELAH)) diabetesCount++;
        if (selectedSymptoms.contains(Symptom.LUKA_SULIT_SEMBUH)) diabetesCount++;

        // Aturan 4: Hipertensi
        int hipertensiCount = 0;
        if (selectedSymptoms.contains(Symptom.SAKIT_KEPALA)) hipertensiCount++;
        if (selectedSymptoms.contains(Symptom.PUSING)) hipertensiCount++;
        if (selectedSymptoms.contains(Symptom.PENGLIHATAN_KABUR)) hipertensiCount++;
        if (selectedSymptoms.contains(Symptom.TEKANAN_DARAH_TINGGI)) hipertensiCount++;
        if (selectedSymptoms.contains(Symptom.MIMISAN)) hipertensiCount++;

        // Kumpulkan kandidat yang memenuhi ambang minimum (>= 2 gejala cocok)
        List<int[]> candidates = new ArrayList<>();
        candidates.add(new int[]{influenzaCount, 4, 0});     // [count, total, disease_index]
        candidates.add(new int[]{dbdCount, 4, 1});
        candidates.add(new int[]{diabetesCount, 4, 2});
        candidates.add(new int[]{hipertensiCount, 5, 3});

        Disease[] diseases = {Disease.INFLUENZA, Disease.DEMAM_BERDARAH, Disease.DIABETES, Disease.HIPERTENSI};
        String[] names = {"Influenza", "Demam Berdarah", "Diabetes", "Hipertensi"};

        explanation.append("=== RULE-BASED DIAGNOSIS ===\n\n");
        explanation.append(String.format("  Influenza:      %d/4 gejala cocok\n", influenzaCount));
        explanation.append(String.format("  Demam Berdarah: %d/4 gejala cocok\n", dbdCount));
        explanation.append(String.format("  Diabetes:       %d/4 gejala cocok\n", diabetesCount));
        explanation.append(String.format("  Hipertensi:     %d/5 gejala cocok\n\n", hipertensiCount));

        // Cari kecocokan terbaik dengan minimal 2 gejala
        int bestCount = 1; // harus > 1 agar memenuhi syarat
        int bestTotal = 4;
        Disease bestDisease = null;

        int[] counts = {influenzaCount, dbdCount, diabetesCount, hipertensiCount};
        int[] totals = {4, 4, 4, 5};

        for (int i = 0; i < 4; i++) {
            if (counts[i] > bestCount) {
                bestCount = counts[i];
                bestTotal = totals[i];
                bestDisease = diseases[i];
            }
        }

        if (bestDisease == null) {
            explanation.append("Aturan: Tidak ada penyakit yang memenuhi syarat minimum (≥2 gejala).\n");
            explanation.append("Hasil: Tidak dapat mendiagnosa berdasarkan aturan.");
            return new DiagnosisResult(Disease.TIDAK_TERDIAGNOSA, 0, "Rule-Based", explanation.toString());
        }

        double confidence = (double) bestCount / bestTotal;
        explanation.append(String.format("Aturan aktif: %s memiliki gejala terbanyak (%d/%d).\n", 
            bestDisease.getName(), bestCount, bestTotal));
        explanation.append(String.format("Hasil: %s (Confidence: %.0f%%)", bestDisease.getName(), confidence * 100));

        return new DiagnosisResult(bestDisease, confidence, "Rule-Based", explanation.toString());
    }
}