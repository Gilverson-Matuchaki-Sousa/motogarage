
package com.motogaragem.motogaragem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table(name = "motocicletas")

public class Motocicleta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 50)
    private String marca;
    @Column(nullable = false, length = 80)
    private String modelo;
    @Column(nullable = false, length = 30)
    private String cor;
    @Column(nullable = false)
    private int ano;
    @Column(nullable = false)
    private int cilindrada;
    @Column(length = 50)
    private String categoria;
    @Column(length = 100)
    private String tipoPilotagem;
    @Column(length = 500)
    private String curiosidades;

    // Construtores

    public Motocicleta() {

    }

    public Motocicleta(String marca, String modelo, String cor, int ano, int cilindrada) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.cilindrada = cilindrada;
    }

    // Getters e Setters


    public Long getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getTipoPilotagem() {
        return tipoPilotagem;
    }

    public void setTipoPilotagem(String tipoPilotagem) {
        this.tipoPilotagem = tipoPilotagem;
    }

    public String getCuriosidades() {
        return curiosidades;
    }

    public void setCuriosidades(String curiosidades) {
        this.curiosidades = curiosidades;
    }
}
