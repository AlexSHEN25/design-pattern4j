package prototype;

public class Test4 {

    public static void main(String[] args) throws CloneNotSupportedException {
        testNew(1000);
        testClone( 1000);
    }

    public static void testNew(int size){
        long start = System.currentTimeMillis();
        for(int i=0;i<size;i++){
            Laptop laptop = new Laptop();
        }
        long end = System.currentTimeMillis();
        System.out.println("new方式创建耗时："+(end-start));
    }

    public static void testClone(int size) throws CloneNotSupportedException {
        Laptop laptop = new Laptop();
        long start = System.currentTimeMillis();
        for(int i=0;i<size;i++){
            Laptop l = (Laptop) laptop.clone();
        }
        long end = System.currentTimeMillis();
        System.out.println("clone方式创建耗时："+(end-start));
    }
}
class Laptop implements Cloneable{
    public Laptop(){
        try {
            Thread.sleep(10); //模拟创建对象耗时过程
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

