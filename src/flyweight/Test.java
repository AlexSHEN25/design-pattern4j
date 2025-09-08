package flyweight;

public class Test {
    public static void main(String[] args) {
        Chess c1 = ChessFactory.getChess("black");
        Chess c2 = ChessFactory.getChess("black");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println("增加外部状态的处理===========");
        c1.display(new Coordinate(10,10));
        c2.display(new Coordinate(20,20));
    }
}
