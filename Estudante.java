package org.example;

public class Estudante implements Comparable<Estudante> {
    private int nota;
    private String nome;
    private int matricula;

    public Estudante(int nota, String nome, int matricula) {
        this.nota = nota;
        this.nome = nome;
        this.matricula = matricula;
    }

    public int getNota() {
        return nota;
    }
    public String getNome() {
        return nome;
    }
    public int getMatricula() {
        return matricula;
    }

    @Override
    public int compareTo(Estudante outro) {
        //nota decrescente
        if (this.nota != outro.nota) {
            return Integer.compare(outro.nota, this.nota);
        }
        //nome crescente
        int cmpNome = this.nome.compareTo(outro.nome);
        if (cmpNome != 0) {
            return cmpNome;
        }
        //matrícula crescente
        return Integer.compare(this.matricula, outro.matricula);
    }

    @Override
    public String toString() {
        return nota + " - " + nome + " - " + matricula;
    }
}

