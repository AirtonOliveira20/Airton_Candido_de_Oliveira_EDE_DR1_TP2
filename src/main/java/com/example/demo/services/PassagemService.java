package com.example.demo.services;

import com.example.demo.dtos.PassagemRequestDTO;
import com.example.demo.dtos.PassagemResponseDTO;
import com.example.demo.models.Passagem;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class PassagemService {

    private List<Passagem> passagens = new ArrayList<>();

    private Long idCounter = 1L;



    public PassagemService() {

        Passagem p1 = new Passagem();
        p1.setId(idCounter++);
        passagens.add(p1);

        Passagem p2 = new Passagem();
        p2.setId(idCounter++);
        passagens.add(p2);

        Passagem p3 = new Passagem();
        p3.setId(idCounter++);
        passagens.add(p3);
    }

    private Passagem converterParaPassagem(PassagemRequestDTO dto) {

        Passagem passagem = new Passagem();

        passagem.setPassageiro(dto.getPassageiro());
        passagem.setAssento(dto.getAssento());
        passagem.setOrigem(dto.getOrigem());
        passagem.setDestino(dto.getDestino());
        passagem.setData(dto.getData());
        passagem.setStatus(dto.getStatus());

        return passagem;
    }

    private PassagemResponseDTO converterParaResponseDTO(Passagem passagem) {

        PassagemResponseDTO dto = new PassagemResponseDTO();

        dto.setId(passagem.getId());
        dto.setPassageiro(passagem.getPassageiro());
        dto.setOrigem(passagem.getOrigem());
        dto.setDestino(passagem.getDestino());
        dto.setData(passagem.getData());
        dto.setStatus(passagem.getStatus());

        return dto;
    }

    public List<Passagem> listarPassagens() {
        return passagens;
    }

    public PassagemResponseDTO listarPassagensPorId(Long id) {
        Passagem passagem = passagens.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return converterParaResponseDTO(passagem);

    }


    public Long adicionarPassagem(PassagemRequestDTO dto){

        for (Passagem passagem : passagens) {

            if (passagem.getAssento() != null && passagem.getAssento().equals(dto.getAssento())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST);
            }
        }

        Passagem passagem = new Passagem(idCounter,dto.getPassageiro(), dto.getAssento(), dto.getOrigem(), dto.getDestino(),dto.getData(), dto.getStatus());
        passagens.add(passagem);
        return idCounter++;
    }

    public PassagemResponseDTO editar(Long id, PassagemRequestDTO dto){
        Passagem passagem = passagens.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst().orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        passagem.setPassageiro(dto.getPassageiro());
        passagem.setAssento(dto.getAssento());
        passagem.setOrigem(dto.getOrigem());
        passagem.setDestino(dto.getDestino());
        passagem.setData(dto.getData());
        passagem.setStatus((dto.getStatus()));

        return converterParaResponseDTO(passagem);

    }


}
