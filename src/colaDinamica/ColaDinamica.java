package colaDinamica;
import listaEnlazada.Ticket;

import java.util.ArrayList;

public class ColaDinamica {

    //Atributos
    private ArrayList<Ticket> tickets;

    //Métodos

    //Constructor
    public ColaDinamica(){
        tickets = new ArrayList<>();
    }

    private boolean estaVacia(){
        return tickets.isEmpty();
    }

    public void insertar (Ticket unTicket){
        boolean insertado = false;
        int i = 0;
        while(i < tickets.size()){
            if(tickets.get(i).getPrioridad() > unTicket.getPrioridad()){
                tickets.add(i,unTicket);
                insertado = true;
                break;
            }
            i++;
        }
        if(!insertado){
            tickets.add(unTicket);
        }
    }

    public Ticket eliminar(){
        if (estaVacia()){
            return null;
        }
        return tickets.removeFirst();
    }

    public Ticket verFrente(){
        if (estaVacia()){
            return null;
        }
        return tickets.getFirst();
    }
}
