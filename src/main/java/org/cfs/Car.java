package org.cfs;

public class Car {

    private Engine engine;

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void drive(){
        int start=engine.Start();
        if(start>=1){
            System.out.println("lets drive");
        }
        else {
            System.out.println("engine not started yet");
        }
    }
}
