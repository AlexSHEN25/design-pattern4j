package prototype;

import java.util.Date;

/**
 * 原型模式浅克隆
 */
public class Test {
    public static void main(String[] args) throws CloneNotSupportedException {
        Date birthDay = new Date(123456L);
        Sheep s1 = new Sheep("多利",birthDay);
        System.out.println(s1.getName());
        System.out.println(s1.getBirthDay());
        Sheep s2  = (Sheep) s1.clone();

        birthDay.setTime(44444444l);
        System.out.println(s2.getName());
        System.out.println(s2.getBirthDay());

        System.out.println(s1.getName());
        System.out.println(s1.getBirthDay());
    }
}
