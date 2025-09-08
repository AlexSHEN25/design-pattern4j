package prototype;

import java.util.Date;

/**
 * 原型模式深克隆
 */
public class Test2 {
    public static void main(String[] args) throws CloneNotSupportedException {
        Date birthDay = new Date(123456L);
        Sheep2 s1 = new Sheep2("少利",birthDay);
        System.out.println(s1.getName());
        System.out.println(s1.getBirthDay());
        Sheep2 s2 = (Sheep2) s1.clone();


        birthDay.setTime(44444444l);
        System.out.println(s2.getName());
        System.out.println(s2.getBirthDay());

        System.out.println(s1.getName());
        System.out.println(s1.getBirthDay());
    }
}
