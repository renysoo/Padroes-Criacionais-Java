// FACTORY METHOD
interface Notificacao {
    void enviar(String mensagem);
}

class NotificacaoEmail implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("📧 Enviando E-mail: " + mensagem);
    }
}

class NotificacaoSMS implements Notificacao {
    public void enviar(String mensagem) {
        System.out.println("📱 Enviando SMS: " + mensagem);
    }
}

