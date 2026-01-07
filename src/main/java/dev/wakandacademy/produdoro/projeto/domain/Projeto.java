package dev.wakandacademy.produdoro.projeto.domain;

import java.util.UUID;

import org.springframework.data.annotation.Id;

public class Projeto {

	@Id
	private UUID idProjeto;
	private UUID idUsuario;
}
