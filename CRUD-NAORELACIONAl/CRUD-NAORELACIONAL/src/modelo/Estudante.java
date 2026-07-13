package modelo;

import java.util.ArrayList;
import java.util.List;

/*
Representa a tabela universidade.estudante

Representa um estudante no sistema

Toda a informação de um estudante fica num único documento dentro da coleção "estudantes"
Ou seja, dados pessoais e os vinculos ficam num array

O "_id" do documento vai ser a matricula do estudante, pois assim garante que duas 
matriculas iguais não existam

vai aparecer no Mongo como:

{
 "_id": "202300001",
 "cpf": 12345678901,
 "nome": "Gustavo Tinel",
 "data_nascimento": "2003-05-15",
 "email": "gustavo@email.com",
 "telefone": "79999990000",
 "login": "gustavotinelvf",
 "senha": "senha123",
 "mc": 8.5,
 "ano_ingresso": 2023,
 "vinculos": [
    { "curso_id": 1, "status": "Ativo", "data_entrada": "2023-03-01", "data_saida": null }
  ]
 }
}

*/

public class Estudante {
   
    private String matricula; // será o _id do documento
    private long cpf;
    private String nome;
    private String dataNascimento; // formato "YYYY-MM-DD"
    private String email;
    private String telefone;
    private String login;
    private String senha;
    private double mc;
    private int anoIngresso;

    // Lista de vínculos embutidos
    // No banco isso vai virar um array JSON dentro do documento
    // É melhor usar um ArrayList para poder adicionar os vinculos de forma dinâmica

    private List<Vinculo> vinculos;

    // construtor vazio que inicializa a lista de vinculos vazia
    public Estudante(){
        this.vinculos = new ArrayList<>();
    }

    // construtor completo para criar um estudante com todos os dados de uma vez
    public Estudante(String matricula, long cpf, String nome, String dataNascimento,
                    String email, String telefone, String login, String senha, 
                    double mc, int anoIngresso)
    {
        this.matricula = matricula;
        this.cpf = cpf;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
        this.login = login;
        this.senha = senha;
        this.mc = mc;
        this.anoIngresso = anoIngresso;
        this.vinculos = new ArrayList<>();  
    }

    // Getters e Setters
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public long getCpf() { return cpf; }
    public void setCpf(long cpf) { this.cpf = cpf; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String data) { this.dataNascimento = data; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public double getMc() { return mc; }
    public void setMc(double mc) { this.mc = mc; }

    public int getAnoIngresso() { return anoIngresso; }
    public void setAnoIngresso(int anoIngresso) { this.anoIngresso = anoIngresso; }

    public List<Vinculo> getVinculos() { return vinculos; }
    public void setVinculos(List<Vinculo> vinculos) { this.vinculos = vinculos; }

    // Método auxiliar para adicionar um vinculo à lista sem sobrescrever os outros
    public void adicionarVinculo(Vinculo v) { this.vinculos.add(v); }

    @Override
    public String toString(){
        return "Estudante{" +
                "matricula='" + matricula + '\'' +
                ", cpf=" + cpf +
                ", nome='" + nome + '\'' +
                ", dataNascimento='" + dataNascimento + '\'' +
                ", email='" + email + '\'' +
                ", mc=" + mc +
                ", anoIngresso=" + anoIngresso +
                ", vinculos=" + vinculos +
                '}';
    }
}
