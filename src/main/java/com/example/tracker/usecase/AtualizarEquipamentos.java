package com.example.tracker.usecase;

import com.example.tracker.adapters.input.dto.EquipamentoDTO;
import com.example.tracker.domain.Equipamento;
import com.example.tracker.adapters.output.EquipamentoRepositoryAdapter;

public class AtualizarEquipamentos {

    private final EquipamentoRepositoryAdapter repository;

    public AtualizarEquipamentos() {
        this.repository = new EquipamentoRepositoryAdapter();
    }

    public void atualizarEquipamento(EquipamentoDTO dto) {
        Equipamento equipamentoExistente = repository.buscarPorId(dto.getIdentificador());

        if (equipamentoExistente == null) {
            throw new IllegalArgumentException("Equipamento não encontrado");
        }

        // Atualiza métricas
        equipamentoExistente.atualizarMetricas(
                dto.getCpuUsage(),
                dto.getMemoryUsage(),
                dto.getTemperatura(),
                dto.getLatencia()
        );

        // Salva o equipamento atualizado
        repository.salvar(equipamentoExistente);
    }
}
