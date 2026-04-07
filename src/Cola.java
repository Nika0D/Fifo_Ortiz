import java.util.LinkedList;
import java.util.Queue;

public class Cola {
    private Queue<Pedido> cola;

    public Cola() {
        cola = new LinkedList<Pedido>();
    }

    public void encolar(Pedido x){
        cola.add(x);
    }

    public Pedido desencolar () throws Exception {
        if (cola.isEmpty()){
            throw new Exception("No hay elementos");
        }else {
            return cola.poll();
        }
    }

    public Pedido frente() throws Exception{
        if (cola.isEmpty())
            throw new Exception("Cola sin elementos");
        return cola.peek();
    }

    public String mostrarElementos(){
        StringBuilder sb =new StringBuilder();
        for(Pedido p: cola) {
            sb.append(p.toString());
        }
        return sb.toString().length()!=0?sb.toString():"No hay elementos";
    }


}
