package prototype;

import java.io.Serializable;
import java.util.Date;

public class Sheep3 implements Serializable {
    private String name;
    private Date birthDay;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getBirthDay() {
        return birthDay;
    }

    public void setBirthDay(Date birthDay) {
        this.birthDay = birthDay;
    }

    public Sheep3(String name, Date birthDay) {
        this.name = name;
        this.birthDay = birthDay;
    }
}
