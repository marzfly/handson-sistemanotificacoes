package sistemanotificacoes;
import java.util.Scanner;
import java.util.ArrayList;
public class SistemaNotificacoes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        ArrayList<Notificacao> notifs = new ArrayList<>();
        System.out.println("=== SISTEMA DE NOTIFICAÇÃO ===");
        System.out.println("1 - E-mail");
        System.out.println("2 - SMS");
        System.out.println("3 - WhatsApp");
        System.out.println("0 - Sair");
        
        System.out.println("\n");
        
        String mensagem;
        
        do{
            System.out.println("Escolha uma opção para escolher o tipo de notificação enviada");
            opcao = sc.nextInt();
            sc.nextLine();
            
            if(opcao == 0){
                break;
            }
            
            System.out.println("Digite a mensagem que você deseja enviar");
            mensagem = sc.nextLine();
            
            switch(opcao){
                case 1:
                    notifs.add(new NotificacaoEmail(mensagem));
                break;

                case 2:
                    notifs.add(new NotificacaoSms(mensagem));
                break;

                case 3:
                    notifs.add(new NotificacaoWhatsapp(mensagem));
                break;
                    
                case 0:
                break;
            }  
        }while(opcao != 0);
        
        System.out.println(notifs);
        
    }
}
