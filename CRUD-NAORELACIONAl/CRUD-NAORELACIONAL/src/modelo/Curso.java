package modelo;

/*

 Representa um curso no nosso sistema
 Em MongoDB, corresponde a um "documento" dentro da coleção de cursos

 Um documento no Mongo é basicamente um objeto JSON/BSON

 daqui vai sair algo do tipo:

 {
 "_id": 1,
  "nome": "Ciência da Computação",
  "grau": "Bacharelado",
  "turno": "Integral",
  "campus": "São Cristóvão",
  "nivel": "Graduação"
 }

 */


public class Curso {
    
    // Declarando os atributos do usuário
    private int idCurso;
    private String nome;
    private String grau;
    private String turno;
    private String campus;
    private String nivel;

    // Construtor vazio (pode ser util pra montar o objeto campo a campo no menu)
    public Curso(){}

    // Construtor completo
    public Curso(int idCurso, String nome, String grau, String turno, String campus, String nivel){

        this.idCurso = idCurso;
        this.nome = nome;
        this.grau = grau;
        this.turno = turno;
        this.campus = campus;
        this.nivel = nivel;
    }

    // Getters e Setters
    public int getIdCurso(){ return idCurso; }
    public void setIdCurso(int idCurso){ this.idCurso = idCurso; }

    public String getNome(){ return nome; }
    public void setNome(String nome){ this.nome = nome; }

    public String getGrau(){ return grau; }
    public void setGrau(String grau){ this.grau = grau; }

    public String getTurno(){ return turno; }
    public void setTurno(String turno){ this.turno = turno; }

    public String getCampus(){ return campus; }
    public void setCampus(String campus){ this.campus = campus; }

    public String getNivel(){ return nivel; }
    public void setNivel(String nivel){ this.nivel = nivel; }

    @Override
    public String toString(){
        return "Curso{" +
                "idCurso=" + idCurso +
                ", nome='" + nome + '\'' +
                ", grau='" + grau + '\'' +
                ", turno='" + turno + '\'' +
                ", campus='" + campus + '\'' +
                ", nivel='" + nivel + '\'' +
                '}';
    }
}