package com.example.emprestimo.service;

import com.example.emprestimo.model.Equipamento;
import com.example.emprestimo.model.TipoEquipamento;
import com.example.emprestimo.repository.EquipamentoRepository;
import com.example.emprestimo.repository.EmprestimoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipamentoService {

    private final EquipamentoRepository repository;
    private final EmprestimoRepository emprestimoRepository;

    public EquipamentoService(
            EquipamentoRepository repository,
            EmprestimoRepository emprestimoRepository) {

        this.repository = repository;
        this.emprestimoRepository = emprestimoRepository;
    }

    public List<Equipamento> listar(TipoEquipamento tipo, Boolean disponivel) {
        return repository.findAll().stream()
                .filter(e -> tipo == null || e.getTipo() == tipo)
                .filter(e -> disponivel == null || e.isDisponivel() == disponivel)
                .toList();
    }

    public Equipamento buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new IllegalStateException("Equipamento não encontrado"));
    }

    public Equipamento cadastrar(Equipamento equipamento) {
        if (repository.existsByPatrimonio(equipamento.getPatrimonio())) {
            throw new IllegalStateException("Patrimônio já cadastrado");
        }

        equipamento.setDisponivel(true);

        return repository.save(equipamento);
    }

    public Equipamento atualizar(Long id, Equipamento dados) {
        Equipamento equipamento = buscar(id);

        equipamento.setNome(dados.getNome());
        equipamento.setTipo(dados.getTipo());

        return repository.save(equipamento);
    }

    public void remover(Long id) {
        Equipamento equipamento = buscar(id);

        if (emprestimoRepository.existsByEquipamentoId(id)) {
            throw new IllegalStateException(
                    "Equipamento possui histórico de empréstimos");
        }

        repository.delete(equipamento);
    }
}
