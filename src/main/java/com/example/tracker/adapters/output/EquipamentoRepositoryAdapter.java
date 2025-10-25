package com.example.tracker.adapters.output;

import com.example.tracker.domain.Equipamento;

import java.util.HashMap;
import java.util.Map;

public class EquipamentoRepositoryAdapter {

    private Map<String, Equipamento> bancoDados = new HashMap<>();

    public Equipamento buscarPorId(String id) {
        return bancoDados.get(id);
    }

    public void salvar(Equipamento equipamento) {
        bancoDados.put(equipamento.getIdentificador().getId(), equipamento);
        }
    }



