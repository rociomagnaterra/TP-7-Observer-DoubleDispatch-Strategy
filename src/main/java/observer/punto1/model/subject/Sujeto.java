package observer.punto1.model.subject;

import observer.punto1.model.observer.Observer;

import java.util.List;

public abstract class Sujeto {
    private List<Observer> observers; //lista de todos los observadores a notificar

    public Sujeto(){
        this.observers= new java.util.ArrayList<>();
    }

    public void agregarObservadores(Observer observer) {
        this.observers.add(observer);
    }

    public void notificar(String data){
        for (Observer observer : observers){
            observer.update(data);
        }

    }
}