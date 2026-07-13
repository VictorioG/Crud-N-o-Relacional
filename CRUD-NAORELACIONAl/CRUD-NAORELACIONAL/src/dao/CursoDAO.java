package dao;

import com.mongodb.client.*;
import static com.mongodb.client.model.Filters.*;

import org.bson.Document;
import conexao.Conectar;
import modelo.Curso;

public class CursoDAO {

    // Seria o equivalente ao PreparedStatament no Relacional
    // Aqui, foi criado o documento que é onde serão executados os comandos do CRUD
    // É a "tabela" que foi usada no relacional
    private MongoCollection<Document>colecao;

    // Aplicar logo no construtor, pois a cada criação de um CursoDao, ele já vai apontar direto para a colecao correta
    // Que nesse caso é "cursos"
    public CursoDAO(){
        MongoDatabase banco = Conectar.conectando();
        this.colecao = banco.getCollection("cursos");
    }

    // O Create para adicionar novas informações de um curso ao documento
    public void adicionar(Curso c){
        try {
            // Instanciei o documento que será usado para criar a "tabela", já passando o "id" que é a primeira chave
           // que há no documento 
            Document documento = new Document("_id",c.getIdCurso());
            
            // O append é equivalente ao setString, setInt.... Aqui, estou passandos os valores que vão ser adicionados
            // Ao documento, onde eles serão adicionados e através de onde eles vão pegar essa informação, que no caso são os getters
            documento.append("nome", c.getNome());
            documento.append("grau", c.getGrau());
            documento.append("turno", c.getTurno());
            documento.append("campus", c.getCampus());
            documento.append("nivel", c.getNivel());
    
            // Mesma coisa do executeUpdate, serve para atualizar ao final das adições
            colecao.insertOne(documento);
            System.out.println("Curso adicionado!!");
            
        } catch (Exception e) {
            System.out.println("Não foi possível adicionar!");
            return;
        }
    }

    // O Read (para ler todas as linhas do documento)
    public void leitura(Curso c){
        
        // Tive que importar uma nova biblioteca para adicionar essa função, a biblioteca que está como static
        // Isso ocorreu, por que eu precisava filtrar qual seria o valor do id do curso que eu queria selecionar
        // Como no Relacional ele faz em etapas separadas o filtro, primeiro com o PreparedStatement e depois usando o next....
        // Para acessar os outros elementos da tabela, aqui no Não Relacional, o filtro e a busca dos seguintes é feito tudo junto
        // Não há essa separação entre a filtragem e a busca dos demais elementos

        // TEMOS QUE PESQUISAR MELHOR DEPOIS:  method chaining, que é o que o java utiliza no não relacional, tudo junto em uma cadeia só...
        // Sem objeto intermediário
        Document leitura = colecao.find(eq("_id",c.getIdCurso())).first();
        if(leitura != null){
            //Caso ele ache algo, vai me passar todas as informações do curso

            System.out.println("ID: "+  leitura.getInteger("_id"));
            System.out.println("NOME: "+ leitura.getString("nome"));
            System.out.println("GRAU: "+ leitura.getString("grau"));
            System.out.println("TURNO: "+ leitura.getString("turno"));
            System.out.println("CAMPUS: "+ leitura.getString("campus"));
            System.out.println("NÍVEL: "+ leitura.getString("nivel"));
        }
        else{
            System.out.println("Curso não encontrado");
        }
    }

    // O Update
    public void atualizar(Curso c){

        try {
            //Acho que dava pra instanciar direto no documento_novo
            Document campos_novos = new Document("nome",c.getNome());
    
            campos_novos.append("grau", c.getGrau());
            campos_novos.append("turno", c.getTurno());
            campos_novos.append("campus", c.getCampus());
            campos_novos.append("nivel", c.getNivel());
    
            // O $set é, basicamente, "Mude isso aqui" e você vai passando os parâmetros que vão ser mudados
            // mesma coisa do create, só tem isso de diferença
            Document documento_novo = new Document("$set",campos_novos);
        
            // Ai nessa parte, use o eq para determinar qual o curso você vai atualizar pelo ID dele
            colecao.updateOne(eq("_id", c.getIdCurso()),documento_novo);
            System.out.println("Update realizado com sucesso!!");
            
        } catch (Exception e) {
            System.out.println("Update não foi realizado!!");
            return;
        }
    }

    // O Delete pelo idCurso
    public void remover(Curso c){
        try {
            //Sempre usa o eq para achar um elemento no documento, lembrem disso
            colecao.deleteOne(eq("_id",c.getIdCurso()));
            System.out.println("Curso removido!!");
            
        } catch (Exception e) {
            System.out.println("Não foi possível remover o curso!!");
            return;
        }
        
    }
}