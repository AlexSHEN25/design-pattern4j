package prototype;

import java.util.Date;

public class Sheep2 implements  Cloneable{
    private String name;
    private Date birthDay;

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Object o = super.clone();
        Sheep2 s = (Sheep2)o;
        s.birthDay = (Date)this.birthDay.clone();
        return o;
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

    public Sheep2(String name, Date birthDay) {
        this.name = name;
        this.birthDay = birthDay;
    }
}
