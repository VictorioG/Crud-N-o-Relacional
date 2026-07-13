package dao;

import com.mongodb.client.*;
import static com.mongodb.client.model.Filters.*;

import org.bson.Document;
import conexao.Conectar;
import modelo.Estudante;
import modelo.Vinculo;

import java.util.ArrayList;
import java.util.List;

public class EstudanteDAO {

    private MongoCollection<Document> colecao;

    // Construtor que vai direto para a coleção "estudantes"
    public EstudanteDAO() {
        MongoDatabase banco = Conectar.conectando();
        this.colecao = banco.getCollection("estudantes");
    }


    // CREATE
    public void adicionar(Estudante e) {
        try {
            Document documento = new Document("_id", e.getMatricula());
    
            documento.append("cpf", e.getCpf());
            documento.append("nome", e.getNome());
            documento.append("dataNascimento", e.getDataNascimento());
            documento.append("email", e.getEmail());
            documento.append("telefone", e.getTelefone());
            documento.append("login", e.getLogin());
            documento.append("senha", e.getSenha());
            documento.append("mc", e.getMc());
            documento.append("anoIngresso", e.getAnoIngresso());
    
            // Convertendo a lista de vínculos para o array BSON
            List<Document> vinculosDocs = new ArrayList<>();
            if (e.getVinculos() != null) {
                for (Vinculo v : e.getVinculos()) {
                    Document vinculoDoc = new Document("curso_id", v.getCursoId())
                            .append("status", v.getStatus())
                            .append("dataEntrada", v.getDataEntrada())
                            .append("dataSaida", v.getDataSaida());
                    vinculosDocs.add(vinculoDoc);
                }
            }
            documento.append("vinculos", vinculosDocs);
    
            colecao.insertOne(documento);
            System.out.println("Estudante inserido!!");
            
        } catch (Exception ex) {
           System.out.println("Não foi possível inserir o estudante!!");
           return;
        }
    }

    // READ - Buscar estudante pela matrícula
    public void leitura(Estudante e) {
        Document leitura = colecao.find(eq("_id", e.getMatricula())).first();

        if (leitura != null) {
            System.out.println("MATRÍCULA: " + leitura.getString("_id"));
            System.out.println("CPF: " + leitura.getLong("cpf"));
            System.out.println("NOME: " + leitura.getString("nome"));
            System.out.println("DATA NASCIMENTO: " + leitura.getString("dataNascimento"));
            System.out.println("EMAIL: " + leitura.getString("email"));
            System.out.println("TELEFONE: " + leitura.getString("telefone"));
            System.out.println("LOGIN: " + leitura.getString("login"));
            System.out.println("SENHA: " + leitura.getString("senha"));
            System.out.println("MC: " + leitura.getDouble("mc"));
            System.out.println("ANO INGRESSO: " + leitura.getInteger("anoIngresso"));

            // Mostrando os vínculos(esse mostrar vínculo serve para mostrar tudo junto)
            List<Document> vinculosDocs = (List<Document>) leitura.get("vinculos");
            if (vinculosDocs != null) {
                System.out.println("VÍNCULOS:");
                for (Document vDoc : vinculosDocs) {
                    System.out.println("  Curso ID: " + vDoc.getInteger("curso_id"));
                    System.out.println("  Status: " + vDoc.getString("status"));
                    System.out.println("  Data Entrada: " + vDoc.getString("dataEntrada"));
                    System.out.println("  Data Saída: " + vDoc.getString("dataSaida"));
                    System.out.println("  ---");
                }
            }
        } else {
            System.out.println("Estudante não encontrado!");
        }
    }

    // UPDATE para atualizar os dados dos estudantes
    public void atualizar(Estudante e) {
        try {
            Document camposNovos = new Document("cpf", e.getCpf())
                    .append("nome", e.getNome())
                    .append("dataNascimento", e.getDataNascimento())
                    .append("email", e.getEmail())
                    .append("telefone", e.getTelefone())
                    .append("login", e.getLogin())
                    .append("senha", e.getSenha())
                    .append("mc", e.getMc())
                    .append("anoIngresso", e.getAnoIngresso());
            
            Document documentoNovo = new Document("$set", camposNovos);
            
            colecao.updateOne(eq("_id", e.getMatricula()), documentoNovo);
            System.out.println("Estudante atualizado!!!");
            
        } catch (Exception ex) {
            System.out.println("Estudante não atualizado");
            return;
        }
    }

    // DELETE vai remover um estudante pela matrícula
    public void remover(Estudante e) {
        try {
            colecao.deleteOne(eq("_id", e.getMatricula()));
            System.out.println("Estudante Removido!!");
            
        } catch (Exception ex) {
            System.out.println("Não foi possível remover Estudante");
            return;
        }
    }

    // Adicionar para o vínculo, pois o vínculo antes estava sendo criado só quando o estudante era criado....
    // Não havia nenhuma forma de criar o vínculo, caso não fosse feito o estudante
    public void adicionarVinculo(String matricula,Vinculo v){
        try {
            Document documento = new Document("curso_id",v.getCursoId());
            documento.append("status",v.getStatus());
            documento.append("dataEntrada", v.getDataEntrada());
            documento.append("dataSaida",v.getDataSaida());
            
            colecao.updateOne(eq("_id",matricula), new Document("$push",new Document("vinculos",documento)));
            System.out.println("Vínculo adicionado!!");
            
        } catch (Exception e) {
           System.out.println("Vínculo não Adicionado");
           return;
        }
    }
    // Read vínculo
    // Somente para a leitura dos vínculos, criado de forma isolada para não mostrar junto as informações do estudante 
    public void leituraVinculo(String matricula, int idcurso){
        Document estudante = colecao.find(eq("_id",matricula)).first();

        if(estudante != null){
            List<Document> vinculos = (List<Document>) estudante.get("vinculos");
            boolean encontrado = false;

            for(Document v : vinculos){
                if(v.getInteger("curso_id") == idcurso){
                    System.out.println("CURSO ID: "+v.getInteger("curso_id"));
                    System.out.println("STATUS: "+v.getString("status"));
                    System.out.println("DATA ENTRADA: "+v.getString("dataEntrada"));
                    System.out.println("DATA SAÍDA: "+v.getString("dataSaida"));
                    encontrado = true;
                    break;
                }
            }
            if(!encontrado){
                System.out.println("Vínculo não encontrado");
            }
        }
        else{
            System.out.println("Estudante não encontrado");
        }
    }
    // Atualizar, só que para o vínculo
    // Muda as informações do vínculo de um estudante, caso ele sofra alguma alteração...
    // Não coloquei data de entrada para ser alterado mais por opção de organização mesmo, já que não se muda a data de entrada de um estudante...
    // já cadastrado, mas seu status e data de saída podem sofrer alteração ao longo do tempo
    public void atualizarVinculo(String matricula, String novoStaus, String novaDataSaida, int idcurso){
        try {
            Document estudante = colecao.find(eq("_id",matricula)).first();
    
            if(estudante == null){
                System.out.println("Estudante não encontrado");
                return;
            }
    
            List<Document> vinculos = (List<Document>) estudante.get("vinculos");
            boolean encontrado = false;
    
            for(Document v : vinculos){
                if(v.getInteger("curso_id") == idcurso){
                    encontrado = true;
                    break;
                }
            }
            if(!encontrado){
                System.out.println("Vínculo não encontrado");
                return;
            }
            Document campos_novos = new Document("_id",matricula).append("vinculos.curso_id", idcurso);
            Document documento_novo = new Document("$set",new Document("vinculos.$.status",novoStaus).append("vinculos.$.dataSaida", novaDataSaida));
            
            colecao.updateOne(campos_novos, documento_novo);
            System.out.println("Update Realizado!!");
            
        } catch (Exception e) {
            System.out.println("Update falhou!!");
            return;
        }


    }
    //Remover, só que para o vínculo
    public void removerVinculo(String matricula,int idcurso){
        try {
            Document filtro = new Document("_id",matricula);
            Document deletado = new Document("$pull",new Document("vinculos", new Document("curso_id",idcurso)));
    
            colecao.updateOne(filtro,deletado);
            System.out.println("Vínculo removido!!");
            
        } catch (Exception e) {
           System.out.println("Não foi possível remover vínculo!!");
           return;
        }
    }


}