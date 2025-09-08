package com.example.Apirest.model;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
public class Contato {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String nomeTarefa;
	private String dataTarefa;
	private String responsavel;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNomeTarefa() {
		return nomeTarefa;
	}
	public void setNomeTarefa(String nomeTarefa) {
		this.nomeTarefa = nomeTarefa;
	}
	public String getDataTarefa() {
		return dataTarefa;
	}
	
	public void setDataTarefa(String dataTarefa) {
		this.dataTarefa = dataTarefa;
	}
	public String getResponsavel() {
		return responsavel;
	}
	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}
	
	@Override
	public String toString() {
		return "Contato [id=" + id + ", nomeTarefa" + nomeTarefa + ", dataTarefa=" + dataTarefa + ", responsavel=" + responsavel + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, nomeTarefa, dataTarefa, responsavel);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Contato other = (Contato) obj;
		return Objects.equals(nomeTarefa, other.nomeTarefa) && Objects.equals(dataTarefa, other.dataTarefa) && Objects.equals(responsavel, other.responsavel) && Objects.equals(id, other.id);
	}
}
