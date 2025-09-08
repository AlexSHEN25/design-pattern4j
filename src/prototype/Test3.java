package prototype;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Date;

/**
 * 序列化反序列化深克隆
 */
public class Test3 {
    public static void main(String[] args) throws Exception {
        Date birthDay = new Date(123456L);
        Sheep3 s1 = new Sheep3("中利",birthDay);
        System.out.println(s1.getName());
        System.out.println(s1.getBirthDay());

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(baos);
        oos.writeObject(s1);
        byte[] bytes = baos.toByteArray();
        ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
        ObjectInputStream ois = new ObjectInputStream(bais);
        Sheep3 s2 = (Sheep3) ois.readObject();
        birthDay.setTime(44444444l);
        System.out.println(s1.getName());
        System.out.println(s1.getBirthDay());

        System.out.println(s2.getName());
        System.out.println(s2.getBirthDay());

    }
}
