/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sistemanotificacoes;

/**
 *
 * @author 4261214425
 */
public class NotificacaoEmail implements Notificacao {
    
    String mensagem;
    
    public NotificacaoEmail(String mensagem){
        this.mensagem = mensagem;
    }
    
    @Override
    public void enviar(String mensagem){
        System.out.println("Enviando e-mail: [" + mensagem + "]");
    }
    
    @Override
    public String toString(){
        return mensagem;
    }
}
