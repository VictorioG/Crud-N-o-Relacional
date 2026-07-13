package modelo;

/*
Representa o vínculo entre um estudante e um curso

Em vez de ter uma tabela separada para vínculo (como no relacional), ele é guardado dentro do
próprio documento do estudante, como se fosse um subdocumento

Isso significa dizer que um estudante pode ter vários vinculos e todos ficam juntos num
array dentro dele

vai ser algo desse tipo:

{
   "_id": "202300001",   ->  documento do estudante
   "nome": "Gustavo",
   "vinculos": [           -> array de vínculos embutidos
     {
       "curso_id": 1,
       "status": "Ativo",
       "data_entrada": "2023-03-01",
       "data_saida": null
     },
     {
       "curso_id": 2,
       "status": "Concluído",
       "data_entrada": "2022-03-01",
       "data_saida": "2023-12-01"
     }
    ]
}

Justamente por estar embutida (embedded) essa classe NÃO tem um "idVinculo", já que ela não existe
como entidade independente no banco, só dentro do estudante
 */

public class Vinculo {
    
     // Referência ao curso 
     // Aponta para o _id de um documento na coleção "cursos"
     private int cursoId;

     private String status; // "Ativo", "Concluído", "Trancado"
     private String dataEntrada; // formato "YYYY-MM-DD"
     private String dataSaida; // pode ser null se o aluno ainda está ativo

     // construtor vazio
     public Vinculo() {}

     // Construtor completo
     public Vinculo(int cursoId, String status, String dataEntrada, String dataSaida){
        this.cursoId = cursoId;
        this.status = status;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
     }

    // Getters e Setters
    public int getCursoId()                   { return cursoId; }
    public void setCursoId(int cursoId)       { this.cursoId = cursoId; }

    public String getStatus()                 { return status; }
    public void setStatus(String status)      { this.status = status; }

    public String getDataEntrada()                    { return dataEntrada; }
    public void setDataEntrada(String dataEntrada)    { this.dataEntrada = dataEntrada; }

    public String getDataSaida()                      { return dataSaida; }
    public void setDataSaida(String dataSaida)        { this.dataSaida = dataSaida; }

    @Override
    public String toString() {
        return "Vinculo{" +
                "cursoId=" + cursoId +
                ", status='" + status + '\'' +
                ", dataEntrada='" + dataEntrada + '\'' +
                ", dataSaida='" + dataSaida + '\'' +
                '}';
    }
    
}
