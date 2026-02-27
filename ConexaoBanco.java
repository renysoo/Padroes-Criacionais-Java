// SINGLETON

public class ConexaoBanco {
    private static ConexaoBanco instanciaUnica;

    private ConexaoBanco() {
        System.out.println("-> Conexão real com o banco aberta (Isso gasta memória!)");
    }

    public static ConexaoBanco getInstance() {
        if (instanciaUnica == null) {
            instanciaUnica = new ConexaoBanco();
        }
        return instanciaUnica;
    }

    public void executarQuery(String sql) {
        System.out.println("Executando: " + sql);
    }
}