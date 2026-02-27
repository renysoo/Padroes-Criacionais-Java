public class NotificacaoFactory {
    public Notificacao criarNotificacao(String tipo) {
        if (tipo.equalsIgnoreCase("EMAIL")) {
            return new NotificacaoEmail();
        } else if (tipo.equalsIgnoreCase("SMS")) {
            return new NotificacaoSMS();
        }
        throw new IllegalArgumentException("Tipo de notificação desconhecido!");
    }
}