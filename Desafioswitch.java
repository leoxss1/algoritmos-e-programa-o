// Leonardo Xavier Santana Santos
import java.util.Scanner;
public class Desafioswitch {
    public static void main(String [] args){
      
   
        System.out.println(" === BEM VINDO ===\n");
     System.out.println(" 1. Atuação do Banco Central na prevenção de golpes e fraudes");
      System.out.println(" 2. Dicas gerais para evitar golpes");
      System.out.println(" 3. Vítima fez um Pix e caiu em um golpe");
      System.out.println(" 4. Vítima do golpe do \"presente\"");
      System.out.println(" 5. Vítima fez uma TED e caiu em um golpe");
      System.out.println(" 6. Vítima fez compra com cartão e caiu em golpe");
      System.out.println(" 7. Vítima pagou um boleto e caiu em um golpe");
      System.out.println(" 8. Banco do golpista detecta que não há dinheiro na conta dele");
      System.out.println(" 9. Vítima não reconhece uma compra com seu cartão");
      System.out.println(" 10. Vítima não reconhece uma compra em maquininha de cartão");
      System.out.println(" 11. Vítima caiu no golpe do falso entregador/motoboy");
      System.out.println(" 12. Cuidado com ligações de falsas centrais de atendimento");
      System.out.println(" 13. Golpes envolvendo Valores a Receber");
      System.out.println(" 14. Medidas para evitar golpes envolvendo empréstimo");
      System.out.println(" 15. Golpes envolvendo o nome do Banco Central");
      System.out.println(" 16. Golpes envolvendo mensagem Swift ou títulos do Tesouro");
      System.out.println(" 17. Golpes contra prefeituras");
      System.out.println(" 18. Golpes envolvendo o Meu BC");
       System.out.println("\nLista de Golpes (digite o golpe que esta interessado em saber) ");
      Scanner leitor=new Scanner(System.in);  
      int menu = leitor.nextInt();
        switch (menu) {
            case 1:
              
                System.out.println(">\n 1. Atuação do Banco Central na prevenção de golpes e fraudes");
                System.out.println("CMN e BC: não definem regras específicas contra golpes, mas incentivam medidas de segurança.\n" + //
                                        "\n" + //
                                        "Instituições financeiras:\n" + //
                                        "\n" + //
                                        "Confirmar identidade e dados do cliente na abertura de contas.\n" + //
                                        "\n" + //
                                        "Garantir segurança, sigilo e integridade nas transações.\n" + //
                                        "\n" + //
                                        "Adotar políticas de segurança cibernética.\n" + //
                                        "\n" + //
                                        "Normas do BC:\n" + //
                                        "\n" + //
                                        "Res. BCB 142/2021 → prevenção de fraudes em pagamentos.\n" + //
                                        "\n" + //
                                        "Res. Conjunta 6 e Res. BCB 343/2023 → compartilhamento de informações sobre fraudes entre instituições.\n" + //
                                        "\n" + //
                                        "Res. BCB 457/2025 → proíbe chaves Pix de pessoas/empresas irregulares na Receita Federal.\n" + //
                                        "\n" + //
                                        "👉 Em resumo: o BC não dita os procedimentos, mas cria normas para reforçar a segurança e dificultar fraudes.");
                break;
            case 2: 
          System.out.println("2. Dicas gerais para evitar golpes");
          System.out.println("Transferências suspeitas\n" + //
                            "\n" + //
                            "Não enviar dinheiro a pedido de conhecidos por WhatsApp/Telegram.\n" + //
                            "\n" + //
                            "Confirmar por telefone ou pessoalmente antes de transferir.\n" + //
                            "\n" + //
                            "Atenção: existem golpes com áudios/vídeos falsos por IA.\n" + //
                            "\n" + //
                            "Ajuda em caixa eletrônico\n" + //
                            "\n" + //
                            "Não aceitar ajuda de estranhos.\n" + //
                            "\n" + //
                            "Pedir auxílio apenas a funcionários identificados do banco.\n" + //
                            "\n" + //
                            "Ofertas enganosas\n" + //
                            "\n" + //
                            "Desconfiar de herança, doação ou prêmios em moeda estrangeira.\n" + //
                            "\n" + //
                            "Nunca transferir dinheiro para o exterior em troca de valores prometidos.\n" + //
                            "\n" + //
                            "Cartão e senha\n" + //
                            "\n" + //
                            "Não compartilhar com ninguém, mesmo conhecidos.\n" + //
                            "\n" + //
                            "Dúvidas\n" + //
                            "\n" + //
                            "Consultar sempre os canais oficiais do banco.");
            break;
            case 3:
            System.out.println(">\n3. Vítima fez um Pix e caiu em um golpe ");
                 System.out.println("Se for vítima de golpe\n" + //
                                          "\n" + //
                                          "Contatar o banco e solicitar devolução.\n" + //
                                          "\n" + //
                                          "Registrar Boletim de Ocorrência.\n" + //
                                          "\n" + //
                                          "Mecanismo Especial de Devolução (MED - Pix)\n" + //
                                          "\n" + //
                                          "Banco da vítima registra a infração.\n" + //
                                          "\n" + //
                                          "Banco do golpista bloqueia valores.\n" + //
                                          "\n" + //
                                          "Bancos avaliam o caso em até 7 dias corridos.\n" + //
                                          "\n" + //
                                          "Se comprovada a fraude → devolução em até 96h após avaliação.\n" + //
                                          "\n" + //
                                          "Se não houver solução\n" + //
                                          "\n" + //
                                          "Procurar Procon ou Poder Judiciário.\n" + //
                                          "\n" + //
                                          "Registrar reclamação no Banco Central (monitoramento da conta do golpista).\n" + //
                                          "\n" + //
                                          "Limitações do MED\n" + //
                                          "\n" + //
                                          "Não vale para desacordo comercial (ex.: produto errado enviado de boa-fé).\n" + //
                                          "\n" + //
                                          "Atenção ao golpe do Pix “por engano”\n" + //
                                          "\n" + //
                                          "Sempre verificar o extrato bancário.\n" + //
                                          "\n" + //
                                          "Se o depósito existir → usar a função “devolver Pix”.\n" + //
                                          "\n" + //
                                          "Nunca devolver para outra conta → pode ser golpe para duplicar o ganho.");
             case 4:
      
             System.out.println(">\n 4. Vítima do golpe do \"presente\"");
              System.out.println("Golpe\n" + //
                                    "\n" + //
                                    "Ofertas falsas (cesta básica, brinde, renda extra etc.).\n" + //
                                    "\n" + //
                                    "Golpista pede dados pessoais ou selfie.\n" + //
                                    "\n" + //
                                    "Usa essas informações para abrir conta ou contratar empréstimo via reconhecimento facial.\n" + //
                                    "\n" + //
                                    "O que fazer\n" + //
                                    "\n" + //
                                    "Contatar imediatamente o banco envolvido para cancelar conta ou empréstimo.\n" + //
                                    "\n" + //
                                    "Se não souber qual banco → solicitar Relatório CCS no Sistema Registrato.\n" + //
                                    "\n" + //
                                    "Se não resolver → procurar Procon, Judiciário ou registrar reclamação no Banco Central.\n" + //
                                    "\n" + //
                                    "Registrar Boletim de Ocorrência.\n" + //
                                    "\n" + //
                                    "Dicas de prevenção\n" + //
                                    "\n" + //
                                    "Desconfiar de ligações com ofertas.\n" + //
                                    "\n" + //
                                    "Não aceitar presentes de entregadores desconhecidos.\n" + //
                                    "\n" + //
                                    "Não permitir fotos nem vídeos.");
                
                break;   
             case 5:
             System.out.println(">\n 5. Vítima fez uma TED e caiu em um golpe ");
             System.out.println("Primeiro passo\n" + //
                                  "\n" + //
                                  "Contatar imediatamente o banco.\n" + //
                                  "\n" + //
                                  "Solicitar devolução dos valores transferidos.\n" + //
                                  "\n" + //
                                  "Em paralelo\n" + //
                                  "\n" + //
                                  "Registrar Boletim de Ocorrência (B.O.).\n" + //
                                  "\n" + //
                                  "Informar no B.O.:\n" + //
                                  "\n" + //
                                  "ID da transação\n" + //
                                  "\n" + //
                                  "Valor\n" + //
                                  "\n" + //
                                  "Data/hora da liquidação\n" + //
                                  "\n" + //
                                  "Descrição (se houver)\n" + //
                                  "\n" + //
                                  "Nome do banco do recebedor\n" + //
                                  "\n" + //
                                  "Nome do recebedor\n" + //
                                  "\n" + //
                                  "CPF ou CNPJ do recebedor\n" + //
                                  "\n" + //
                                  "Se não resolver\n" + //
                                  "\n" + //
                                  "Procurar Procon ou Poder Judiciário.\n" + //
                                  "\n" + //
                                  "Registrar reclamação no Banco Central.");
                 
                break;
             case 6:
             System.out.println(" >\n 6. Vítima fez compra com cartão e caiu em golpe");
             System.out.println("Primeiro passo\n" + //
                                  "\n" + //
                                  "Contatar imediatamente o banco para contestar a compra com cartão.\n" + //
                                  "\n" + //
                                  "Registrar Boletim de Ocorrência (B.O.).\n" + //
                                  "\n" + //
                                  "Se não resolver\n" + //
                                  "\n" + //
                                  "Procurar Procon ou Poder Judiciário.\n" + //
                                  "\n" + //
                                  "Registrar reclamação no Banco Central.\n" + //
                                  "\n" + //
                                  "Dicas de prevenção\n" + //
                                  "\n" + //
                                  "Verificar regularmente o extrato do cartão.\n" + //
                                  "\n" + //
                                  "Ativar notificações no app do cartão.\n" + //
                                  "\n" + //
                                  "Cuidado com sites e aplicativos falsos → comprar só em locais confiáveis.\n" + //
                                  "\n" + //
                                  "Desconfiar de preços muito baixos.\n" + //
                                  "\n" + //
                                  "Pesquisar se a loja ou empresa de leilão realmente existe.\n" + //
                                  "\n" + //
                                  "Consultar reclamações em sites especializados ou no consumidor.gov.br.");
                 
                break;   
             case 7:
             System.out.println(" >\n 7. Vítima pagou um boleto e caiu em um golpe");
             System.out.println("Boletos registrados\n" + //
                                  "\n" + //
                                  "Todos os boletos emitidos por bancos são registrados.\n" + //
                                  "\n" + //
                                  "Dados do beneficiário sempre aparecem no pagamento.\n" + //
                                  "\n" + //
                                  "Podem ser pagos em qualquer banco.\n" + //
                                  "\n" + //
                                  "Cuidados ao pagar boleto\n" + //
                                  "\n" + //
                                  "Conferir nome do beneficiário e banco destinatário.\n" + //
                                  "\n" + //
                                  "Desconfiar de código de barras com falhas.\n" + //
                                  "\n" + //
                                  "Evitar ligar para telefones impressos no boleto.\n" + //
                                  "\n" + //
                                  "Contatar a empresa somente por canais oficiais (site, e-mail oficial).\n" + //
                                  "\n" + //
                                  "Não imprimir boleto fora do site ou e-mail oficial.\n" + //
                                  "\n" + //
                                  "Se cair em golpe\n" + //
                                  "\n" + //
                                  "Contatar imediatamente o banco.\n" + //
                                  "\n" + //
                                  "Registrar Boletim de Ocorrência (B.O.).\n" + //
                                  "\n" + //
                                  "Se não resolver → procurar Procon, Judiciário ou reclamar no Banco Central.\n" + //
                                  "\n" + //
                                  "Atenção (QR Code em boleto)\n" + //
                                  "\n" + //
                                  "QR Code é Pix → pagamento é instantâneo.\n" + //
                                  "\n" + //
                                  "Não há janela de compensação como nos boletos comuns.");
                 
                break; 
             case 8:
                System.out.println(">\n 8. Banco do golpista detecta que não há dinheiro na conta dele");
             System.out.println("Mecanismo Especial de Devolução (MED - Pix)\n" + //
                                  "\n" + //
                                  "Banco da vítima instaura o MED após relato de golpe.\n" + //
                                  "\n" + //
                                  "Se fraude comprovada → banco do golpista devolve em até 96 horas após avaliação.\n" + //
                                  "\n" + //
                                  "Se não houver saldo suficiente\n" + //
                                  "\n" + //
                                  "Banco do golpista monitora a conta.\n" + //
                                  "\n" + //
                                  "Devoluções parciais realizadas até 90 dias conforme recursos disponíveis.\n" + //
                                  "\n" + //
                                  "Banco da vítima não precisa usar recursos próprios para devolução.\n" + //
                                  "\n" + //
                                  "Após 90 dias sem recursos\n" + //
                                  "\n" + //
                                  "MED não devolve valores à vítima.\n" + //
                                  "\n" + //
                                  "Se não houver solução\n" + //
                                  "\n" + //
                                  "Procurar Procon ou Poder Judiciário.\n" + //
                                  "\n" + //
                                  "Registrar reclamação no Banco Central.");
                 
                break;   
            case 9:
                System.out.println(">\n  9. Vítima não reconhece uma compra com seu cartão");
             System.out.println();
                 System.out.println("Primeiro passo\n" + //
                                          "\n" + //
                                          "Contatar imediatamente o banco para relatar e contestar a compra com cartão.\n" + //
                                          "\n" + //
                                          "Registrar Boletim de Ocorrência (B.O.).\n" + //
                                          "\n" + //
                                          "Em alguns casos, contestar diretamente no internet banking da fatura.\n" + //
                                          "\n" + //
                                          "Ações do banco\n" + //
                                          "\n" + //
                                          "Banco pode ligar para verificar compras suspeitas.\n" + //
                                          "\n" + //
                                          "Se o cliente não reconhecer a compra → pagamento não é processado.\n" + //
                                          "\n" + //
                                          "Atenção a golpes\n" + //
                                          "\n" + //
                                          "Banco nunca pede ações no internet banking ou caixa eletrônico para bloquear compra.\n" + //
                                          "\n" + //
                                          "Pedidos assim são comuns em golpes de falsa central de atendimento.\n" + //
                                          "\n" + //
                                          "Se não resolver\n" + //
                                          "\n" + //
                                          "Procurar Procon ou Poder Judiciário.\n" + //
                                          "\n" + //
                                          "Registrar reclamação no Banco Central.");
                break; 
            case 10:
                System.out.println(">\n 10. Vítima não reconhece uma compra em maquininha de cartão");
             System.out.println("Se não reconhecer compra na maquininha\n" + //
                                  "\n" + //
                                  "Conversar com o lojista ou contatar o banco.\n" + //
                                  "\n" + //
                                  "Se não resolver\n" + //
                                  "\n" + //
                                  "Procurar Procon ou Poder Judiciário.\n" + //
                                  "\n" + //
                                  "Registrar reclamação no Banco Central.\n" + //
                                  "\n" + //
                                  "Dicas de prevenção\n" + //
                                  "\n" + //
                                  "Conferir visor da maquininha e valor digitado antes de digitar a senha ou aproximar o cartão.\n" + //
                                  "\n" + //
                                  "Desabilitar pagamento por aproximação se não se sentir seguro.");
                 
                break;
            case 11:
                System.out.println(">\n 11. Vítima caiu no golpe do falso entregador/motoboy");
             System.out.println("Golpe do motoboy / ligação falsa\n" + //
                                  "\n" + //
                                  "Ligação dizendo que o cartão foi clonado e que um motoboy autorizado irá buscá-lo.\n" + //
                                  "\n" + //
                                  "Motoboy finge destruir o cartão, mas mantém o chip.\n" + //
                                  "\n" + //
                                  "Em outros casos, pedem pagamento de taxa para receber “presente” em casa.\n" + //
                                  "\n" + //
                                  "Podem solicitar fotos ou vídeos para abrir contas digitais ou contratar empréstimos via reconhecimento facial.\n" + //
                                  "\n" + //
                                  "O que fazer\n" + //
                                  "\n" + //
                                  "Contatar imediatamente o banco para cancelar o cartão.\n" + //
                                  "\n" + //
                                  "Solicitar devolução de taxas pagas, se houver.\n" + //
                                  "\n" + //
                                  "Se não resolver\n" + //
                                  "\n" + //
                                  "Procurar Procon ou Poder Judiciário.\n" + //
                                  "\n" + //
                                  "Registrar reclamação no Banco Central.\n" + //
                                  "\n" + //
                                  "Dicas de prevenção\n" + //
                                  "\n" + //
                                  "Desconfiar de ligações sobre clonagem de cartão ou motoboy autorizado.\n" + //
                                  "\n" + //
                                  "Não receber presentes desconhecidos nem pagar taxas de entrega.\n" + //
                                  "\n" + //
                                  "Não permitir tirar fotos ou vídeos que possam ser usados para fraude.\n" + //
                                  "\n" + //
                                  "Cancelar cartão pelos canais oficiais, triturar e descartar restos.\n" + //
                                  "\n" + //
                                  "Nunca fornecer a senha a terceiros.\n" + //
                                  "\n" + //
                                  "Sempre pedir comprovante das operações com cartão.");
                 
                break;
            case 12:
                System.out.println(" >\n 12. Cuidado com ligações de falsas centrais de atendimento");
             System.out.println("Golpe por ligação, mensagem ou e-mail falso\n" + //
                                  "\n" + //
                                  "Pessoa se passa por funcionário do banco e:\n" + //
                                  "\n" + //
                                  "Pede para entrar no aplicativo e executar procedimentos de segurança (via links ou documentos).\n" + //
                                  "\n" + //
                                  "Envia links ou documentos por e-mail, SMS ou WhatsApp para clicar.\n" + //
                                  "\n" + //
                                  "Solicita cancelamento de compra ou boleto, mas na verdade o cliente realiza o pagamento.\n" + //
                                  "\n" + //
                                  "Objetivo: invadir celular/aplicativo, fazer saques, pagar faturas ou contratar operações fraudulentas.\n" + //
                                  "\n" + //
                                  "O que fazer\n" + //
                                  "\n" + //
                                  "Não realizar nenhum procedimento solicitado por esses contatos.\n" + //
                                  "\n" + //
                                  "Contatar gerente ou canais oficiais do banco para confirmar a informação.");
                 
                break; 
            case 13:
                System.out.println(">\n 13. Golpes envolvendo Valores a Receber");
             System.out.println("Valores a Receber (BC)\n" + //
                                  "\n" + //
                                  "Site oficial: https://valoresareceber.bcb.gov.br\n" + //
                                  " (gratuito).\n" + //
                                  "\n" + //
                                  "BC não envia links nem entra em contato para tratar valores ou pedir dados pessoais.\n" + //
                                  "\n" + //
                                  "Apenas a instituição indicada na consulta pode contatar o cliente, sem solicitar senha ou dados pessoais.\n" + //
                                  "\n" + //
                                  "Dicas de prevenção\n" + //
                                  "\n" + //
                                  "Não clicar em links suspeitos de e-mail, SMS, WhatsApp ou Telegram.\n" + //
                                  "\n" + //
                                  "Não fazer pagamentos para acessar valores.\n" + //
                                  "\n" + //
                                  "Não existe pagamento via cartão de crédito relacionado a valores a receber; BC não regula recall de cartões.");
              
                break;   
            case 14:
               System.out.println(">\n 14. Medidas para evitar golpes envolvendo empréstimo");
             System.out.println("Cuidados ao contratar empréstimos\n" + //
                                  "\n" + //
                                  "Não pagar antecipadamente para receber empréstimos, principalmente para contas de pessoa física.\n" + //
                                  "\n" + //
                                  "Desconfiar de ofertas muito abaixo do mercado ou que não seguem exigências comuns.\n" + //
                                  "\n" + //
                                  "Contratar somente com instituições autorizadas pelo Banco Central.\n" + //
                                  "\n" + //
                                  "Desconfiar se a empresa não consultar SPC/Serasa.\n" + //
                                  "\n" + //
                                  "Evitar links suspeitos enviados por SMS, WhatsApp, e-mail ou redes sociais.\n" + //
                                  "\n" + //
                                  "Recomendação\n" + //
                                  "\n" + //
                                  "Confirmar informações diretamente com gerente ou canais oficiais do banco.");
                 
                break;
            case 15:
                System.out.println(">\n 15. Golpes envolvendo o nome do Banco Central");
             System.out.println("Atuação do Banco Central (BC)\n" + //
                                  "\n" + //
                                  "Não faz cobrança de dívidas, taxas, transferências ou pagamento de cheques sem fundos.\n" + //
                                  "\n" + //
                                  "Não solicita senhas, dados bancários, informações pessoais ou recadastramento em sistemas.\n" + //
                                  "\n" + //
                                  "Dicas de prevenção\n" + //
                                  "\n" + //
                                  "Não pagar dívida sem ter certeza de sua existência.\n" + //
                                  "\n" + //
                                  "Contatar o banco onde a dívida foi feita ou que forneceu o cheque.\n" + //
                                  "\n" + //
                                  "Desconfiar de ligações de supostos funcionários do BC. BC só liga se a pessoa entrar em contato primeiro.\n" + //
                                  "\n" + //
                                  "Consultar Relatórios de Empréstimos e Financiamentos e Cheques Sem Fundos pelo Registrato.\n" + //
                                  "\n" + //
                                  "Usar Conta Gov.br (nível prata ou ouro) para acessar o Registrato.\n" + //
                                  "\n" + //
                                  "Em caso de dúvidas, usar o Fale Conosco do BC.");
                
                break;
            case 16:
                System.out.println(" >\n 16. Golpes envolvendo mensagem Swift ou títulos do Tesouro");
             System.out.println("Golpe de títulos e mensagens SWIFT\n" + //
                                  "\n" + //
                                  "Golpistas afirmam que o BC controla contas acessíveis via mensagens SWIFT.\n" + //
                                  "\n" + //
                                  "Usam supostos títulos ou documentos relacionados às Letras do Tesouro Nacional (LTN) como garantia em operações falsas.\n" + //
                                  "\n" + //
                                  "Documentos falsos incluem termos como:\n" + //
                                  "\n" + //
                                  "\"Resgate\", \"Aceitação de Valor\", \"Carta de Crédito Padrão\".\n" + //
                                  "\n" + //
                                  "Chamados de \"títulos promissórios\", \"títulos de indenização\", \"títulos de compensação\", \"minutas à vista\", \"mandados de controladoria\".\n" + //
                                  "\n" + //
                                  "Misturam terminologia jurídica, nomes de cartórios e autoridades, incluindo o BC, para parecer legítimo.\n" + //
                                  "\n" + //
                                  "Alertas do Banco Central\n" + //
                                  "\n" + //
                                  "Mensagens SWIFT não são usadas pelo BC para crédito ou garantias de pessoas físicas ou jurídicas.\n" + //
                                  "\n" + //
                                  "BC não emite títulos públicos.\n" + //
                                  "\n" + //
                                  "Títulos do Tesouro Nacional são eletrônicos, não existem em papel.\n" + //
                                  "\n" + //
                                  "BC não emite documentos como:\n" + //
                                  "\n" + //
                                  "\"Certidão Conjunta de Valor Atualizado\"\n" + //
                                  "\n" + //
                                  "\"Certificado de Repactuação\"\n" + //
                                  "\n" + //
                                  "\"Declaração de Autenticidade\"\n" + //
                                  "\n" + //
                                  "\"Autorização para transporte de ativo financeiro\"\n" + //
                                  "\n" + //
                                  "Recomendações\n" + //
                                  "\n" + //
                                  "Consultar a página do Tesouro Nacional para alertas sobre fraudes em títulos públicos.\n" + //
                                  "\n" + //
                                  "Casos de fraude estão sob investigação da Polícia Federal.");
                 
                break; 
            case 17:
                System.out.println(" >\n 17. Golpes contra prefeituras");
             System.out.println("Bloqueio/desbloqueio de contas\n" + //
                                  "\n" + //
                                  "Apenas juízes e tribunais podem solicitar bloqueio ou desbloqueio de valores/contas bancárias.\n" + //
                                  "\n" + //
                                  "Banco Central não susta ou atrasa ordens judiciais.\n" + //
                                  "\n" + //
                                  "BC não faz contato pessoal ou telefônico para isso.\n" + //
                                  "\n" + //
                                  "Recomendações\n" + //
                                  "\n" + //
                                  "Prefeituras que recebam mensagens desse tipo devem contatar:\n" + //
                                  "\n" + //
                                  "Órgão do Poder Judiciário que emitiu a ordem.\n" + //
                                  "\n" + //
                                  "Autoridades policiais.");
               
                break;
             case 18:
                System.out.println(" >\n 18. Golpes envolvendo o Meu BC");
             System.out.println("Serviços do Banco Central (Meu BC)\n" + //
                                  "\n" + //
                                  "Acesso exclusivo: https://www.bcb.gov.br/meubc\n" + //
                                  ".\n" + //
                                  "\n" + //
                                  "Inclui Relatórios do Registrato, Valores a Receber e outros serviços.\n" + //
                                  "\n" + //
                                  "Todos os serviços são gratuitos.\n" + //
                                  "\n" + //
                                  "Alertas de segurança\n" + //
                                  "\n" + //
                                  "BC não usa advogados ou intermediários.\n" + //
                                  "\n" + //
                                  "BC não envia links nem entra em contato para devolução de valores ou confirmação de dados pessoais.\n" + //
                                  "\n" + //
                                  "Dicas de prevenção\n" + //
                                  "\n" + //
                                  "Nunca pagar para acessar serviços do BC.\n" + //
                                  "\n" + //
                                  "Acessar apenas páginas oficiais do BC.\n" + //
                                  "\n" + //
                                  "Não clicar em links suspeitos recebidos por e-mail, SMS, WhatsApp ou Telegram.");
                 
                break;   
                
                
                default:
                System.out.println("item de menu invalido");
                break;
             
                           
                
        }
    }
    
}
