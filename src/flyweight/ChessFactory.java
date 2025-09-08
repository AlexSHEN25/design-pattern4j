package flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * 享元工厂
 */
public class ChessFactory {
    //享元池
    private static Map<String,Chess> map = new HashMap<>();

    public static Chess getChess(String color){
        if(map.get(color) != null){
            return map.get(color);
        }else {
            Chess c = new ConcreteChess(color);
            map.put(color,c);
            return c;
        }
    }
}
