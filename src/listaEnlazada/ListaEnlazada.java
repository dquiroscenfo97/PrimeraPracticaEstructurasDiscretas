package listaEnlazada;

public class ListaEnlazada {
    //Atributos
    private NodoLista primero;
    //Constructor
    public ListaEnlazada(){
        primero = null;
    }

    //Operaciones

    public boolean estaVacia (){
        return primero == null;
    }

    public void insertarInicio(Ticket ticket){
        // Construir el nodo con los datos recibidos de parametros
        //Hacer que el nuevo nodo apunte como siguiente al primero de la lista
        //Hacer que el primero de la lista sea el nuevo nodo

        NodoLista nodo = new NodoLista(ticket);
        nodo.setSiguiente(primero);
        primero = nodo;

    }

    public void insertarFinal(Ticket ticket){
        NodoLista nodo = new NodoLista(ticket);
        //Si la lista esta vacia lo ponemos al inicio
        //Si no, recorremos la lista buscando el ultimo (Al encontrarlo se hace break)
        //Una vez encontrado a ese, le ponemos el nuevo como siguiente

        if (estaVacia()){
            primero = nodo;
            return;
        }
        NodoLista temp = primero;
        while(temp.getSiguiente()!= null) temp = temp.getSiguiente();
        temp.setSiguiente(nodo);
    }

    public NodoLista buscar(int idBuscado){
        if(estaVacia()){
            return null;
        }
        NodoLista temp = primero;
        while(temp != null){
            if(temp.getTicket().getId() == idBuscado) return temp;
            temp = temp.getSiguiente();
        }
        return null;
    }

    public NodoLista eliminar(int idBuscado){
        if(estaVacia()){
            return null;
        }
        if (primero.getTicket().getId() == idBuscado) {
            NodoLista aux = primero;
            primero = primero.getSiguiente();
            return aux;
        }
        NodoLista temp = primero;
        NodoLista anterior = temp;
        while(temp != null && temp.getTicket().getId() != idBuscado){
            anterior = temp;
            temp = temp.getSiguiente();
        }
        if (temp == null){
            return null;
        }
        anterior.setSiguiente(temp.getSiguiente());
        return temp;

    }

    public void mostrar(){
        if(estaVacia()){
            return;
        }

        NodoLista temp = primero;
        while(temp != null){
            System.out.println(temp.getTicket());
            temp = temp.getSiguiente();

        }
    }
}