package br.com.susfast.api.domain.repository;

import br.com.susfast.api.domain.model.Unit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UnitRepository extends JpaRepository<Unit, Long> {
    List<Unit> findByCityIgnoreCaseAndUfIgnoreCase(String city, String uf);
}