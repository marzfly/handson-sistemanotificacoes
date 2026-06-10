package sistemanotificacoes;

public class NotificacaoWhatsapp implements Notificacao {
    
    String mensagem;
    
    public NotificacaoWhatsapp(String mensagem){
        this.mensagem = mensagem;
    }
    
    @Override
    public void enviar(String mensagem){
        System.out.println("Enviando WhatsApp: [" + mensagem + "]");
    }
    
    @Override
    public String toString(){
        return mensagem;
    }
}
