import java.io.Serializable;
import java.util.Objects;

public class DtoForSerialization implements Serializable {


    String field1;
    String field2;

    public DtoForSerialization(String field1, String field2) {
        this.field1 = field1;
        this.field2 = field2;
    }

    public DtoForSerialization() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DtoForSerialization that = (DtoForSerialization) o;
        return Objects.equals(field1, that.field1) && Objects.equals(field2, that.field2);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field1, field2);
    }

    public String getField1() {
        return field1;
    }

    public void setField1(String field1) {
        this.field1 = field1;
    }

    public String getField2() {
        return field2;
    }

    public void setField2(String field2) {
        this.field2 = field2;
    }

    @Override
    public String toString() {
        return "DtoForSerialization{" +
                "field1='" + field1 + '\'' +
                ", field2='" + field2 + '\'' +
                '}';
    }
}
