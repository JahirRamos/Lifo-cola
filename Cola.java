import java.util.LinkedList;
import java.util.Queue;

public class Cola {
    private Queue <Pedido> colaPedidos;

    public Cola() {
        colaPedidos=new LinkedList();
    }

    public void encolar(Pedido dato){
        colaPedidos.add(dato);
    }

    public Pedido desencolar() throws Exception{
        if(colaPedidos.isEmpty())
            throw new Exception("No hay elementos en la Cola");
        return colaPedidos.poll(); //extrae el elemento en el inicio
    }
    public Pedido frente() throws Exception{
         if(colaPedidos.isEmpty())
            throw new Exception("Cola sin elementos");
        return colaPedidos.peek();
    }

    public String listarElementos(){
        StringBuilder sb=new StringBuilder();
        for (Pedido orden:colaPedidos){
            sb. append(orden.toString());
        }
        return sb.toString().length()!=0? sb.toString() : "No hay elementos";
    }
}
