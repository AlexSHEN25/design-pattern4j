package facade;

public class Facade {
    public void service() {
        IA a = new A();
        a.a();
        IB b = new B();
        b.b();
        IC c = new C();
        c.c();
    }
}

interface IA {
    void a();
}

interface IB {
    void b();
}

interface IC {
    void c();
}

class A implements IA {
    public void a() {
        System.out.println("a");
    }
}

class B implements IB {
    public void b() {
        System.out.println("b");
    }
}

class C implements IC {
    public void c() {
        System.out.println("c");
    }
}