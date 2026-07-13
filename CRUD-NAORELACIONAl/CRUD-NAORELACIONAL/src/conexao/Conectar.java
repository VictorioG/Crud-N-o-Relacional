package conexao;

import com.mongodb.client.*;


public class Conectar{

    private static String chave = "mongodb://grupoGLG:Gu%26Gui%26La@98.81.79.140:27017/admin";
    private static String Banco = "CRUD-NAORELACIONAL";
    
    public static MongoDatabase conectando(){
        try {
            MongoClient cliente = MongoClients.create(chave);
            return cliente.getDatabase(Banco);

        } catch (Exception e) {
            System.out.println("Erro de conexão");
            return null;
        }
    }

    
}