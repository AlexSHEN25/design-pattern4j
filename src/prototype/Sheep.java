package prototype;

import java.util.Date;

public class Sheep implements Cloneable{
    private String name;
    private Date birthDay;

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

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

    public Sheep(String name, Date birthDay) {
        this.name = name;
        this.birthDay = birthDay;
    }
}
