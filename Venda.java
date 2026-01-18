package Application;

import entities.StatusVenda;

public class Venda {

    private StatusVenda status;

    public Venda(){
        this.status = StatusVenda.PENDENTE;
    }

    public void pagar(){
        if (status == StatusVenda.PENDENTE){
            status = StatusVenda.PAGO;
            System.out.println("Venda paga com sucesso!");
        } else {
            System.out.println("Venda não está pendente de pagamento.");
        }
    }

    public void cancelar(){
        if (status == StatusVenda.PENDENTE){
            status = StatusVenda.CANCELADO;
            System.out.println("Venda cancelada com sucesso!");
        }else {
            System.out.println("Venda não está pendente de cancelamento.");
        }
    }

    public void imprimirStatus(){
        System.out.println("Status da venda: " +status);
    }

    public static void main(String[] args){
        Venda venda = new Venda();
        venda.imprimirStatus();
        venda.pagar();
        venda.imprimirStatus();
        venda.cancelar();
        venda.imprimirStatus();
    }
}
