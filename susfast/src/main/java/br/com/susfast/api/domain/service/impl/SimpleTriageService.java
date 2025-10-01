package br.com.susfast.api.domain.service.impl;

import br.com.susfast.api.domain.model.Priority;
import br.com.susfast.api.domain.service.TriageService;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class SimpleTriageService implements TriageService {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(SimpleTriageService.class);

    @Override
    public TriageService.Result evaluate(Map<String, Object> s) {
        int score = 0;
        StringBuilder reasons = new StringBuilder();
        boolean chestPain = getBool(s, "chestPain");
        boolean shortness = getBool(s, "shortnessOfBreath");
        boolean unconscious = getBool(s, "unconscious");
        boolean seizure = getBool(s, "seizure");
        Double fever = getDouble(s, "fever");
        boolean pregnant = getBool(s, "pregnant");
        Integer age = getInt(s, "age");
        boolean diabetes = hasInArray(s, "comorbidities", "diabetes");
        boolean cardiopathy = hasInArray(s, "comorbidities", "cardiopathy");

        if (unconscious || seizure || (chestPain && shortness)) {
            score += 100;
            reasons.append("[grave: +100] ");
        }
        if (fever != null && fever >= 39.0) {
            score += 50;
            reasons.append("[febre alta: +50] ");
        }
        if (chestPain) {
            score += 60;
            reasons.append("[dor torácica: +60] ");
        }
        if (shortness) {
            score += 60;
            reasons.append("[falta de ar: +60] ");
        }
        if (diabetes || cardiopathy || (pregnant && (fever != null && fever >= 38.0))) {
            score += 40;
            reasons.append("[comorbidade/gestação: +40] ");
        }
        if (age != null && age >= 65) {
            score += 30;
            reasons.append("[idoso: +30] ");
        }
        if (getBool(s, "headache") || getBool(s, "runnyNose") || getBool(s, "backPain")) {
            score += 10;
            reasons.append("[sintomas leves: +10] ");
        }

        var p = Priority.GREEN;
        log.info("[TRIAGE] motivos='{}' score={}", reasons.toString().trim(), score);
        if (score >= 90) p = Priority.RED;
        else if (score >= 60) p = Priority.YELLOW;
        return new TriageService.Result(p, score);
    }

    private boolean getBool(Map<String, Object> m, String k) {
        Object v = m.get(k);
        return v instanceof Boolean ? (Boolean) v : false;
    }

    private Double getDouble(Map<String, Object> m, String k) {
        Object v = m.get(k);
        if (v instanceof Number n) return n.doubleValue();
        try {
            return v != null ? Double.parseDouble(v.toString()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    private Integer getInt(Map<String, Object> m, String k) {
        Object v = m.get(k);
        if (v instanceof Number n) return n.intValue();
        try {
            return v != null ? Integer.parseInt(v.toString()) : null;
        } catch (Exception e) {
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    private boolean hasInArray(Map<String, Object> m, String k, String value) {
        Object v = m.get(k);
        if (v instanceof java.util.Collection<?> c) {
            return c.stream().anyMatch(x -> String.valueOf(x).equalsIgnoreCase(value));
        }
        return false;
    }
}
