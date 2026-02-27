public class App {
    public static void main(String[] args) {

        System.out.println("--- Testando Singleton ---");
        ConexaoBanco c1 = ConexaoBanco.getInstance();
        ConexaoBanco c2 = ConexaoBanco.getInstance();

        System.out.println("As instâncias são iguais? " + (c1 == c2));

        System.out.println("\n--- Testando Factory Method ---");
        NotificacaoFactory fabrica = new NotificacaoFactory();

        Notificacao n1 = fabrica.criarNotificacao("EMAIL");
        n1.enviar("Olá, seu email foi enviado!");

        Notificacao n2 = fabrica.criarNotificacao("SMS");
        n2.enviar("Olá, seu SMS foi enviado!");
    }
}
