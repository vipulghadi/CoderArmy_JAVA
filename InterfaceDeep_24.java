public class InterfaceDeep_24 {
}

interface  Car{
    void start();
    void applyBreak();
}

class Nano implements  Car{
    public void start(){

    }

    @Override
    public void applyBreak() {

    }
}

interface  ParentA{
    void start();
    void stop();
}

interface  ParerntB{
    void start();
    void stop();
}

class Chhaya implements ParentA,ParerntB{
    public void start(){
        System.out.println("Starting child");
    }

    public void stop(){
        System.out.println("Stoppping child");
    }

}
