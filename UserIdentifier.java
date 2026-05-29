import java.io.Serializable;

public class UserIdentifier implements Serializable {
    public String name;
    private int num;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return "UserIdentifier{" +
                "name='" + name + '\'' +
                ", num=" + num +
                '}';
    }
}
