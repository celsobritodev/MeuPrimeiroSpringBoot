package com.example.meu_primeiro_springboot.service;

import org.springframework.stereotype.Service;

import com.example.meu_primeiro_springboot.repository.MensagemRepository;

@Service
public class MensagemService {
	
	// o mensagemRepository não é instanciado manualmente
	// o spring vai injetar a dependencia automaticamente no construtro pra vc
	// ele vai chamar o mensagemService instanciando o mensagemRepository
	private final MensagemRepository mensagemRepository;

	public MensagemService(MensagemRepository mensagemRepository) {
		
		this.mensagemRepository = mensagemRepository;
	}
	
	
	public String obterMensagem() {
		return mensagemRepository.obterMensagem();
	}
	

}
