package br.com.susfast.api.domain.service;

import br.com.susfast.api.domain.model.Priority;

import java.util.Map;

public interface TriageService {
    record Result(Priority priority, int score) { }

    Result evaluate(Map<String, Object> symptoms);
}
