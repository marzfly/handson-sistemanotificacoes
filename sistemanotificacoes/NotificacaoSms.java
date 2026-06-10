package sistemanotificacoes;

public class NotificacaoSms implements Notificacao {
    
    String mensagem;
    
    public NotificacaoSms(String mensagem){
        this.mensagem = mensagem;
    }
    
    @Override
    public void enviar(String mensagem){
        System.out.println("Enviando SMS: [" + mensagem + "]");
    }
    
    @Override
    public String toString(){
        return mensagem;
    }
}
