import java.io.Serializable;
import java.util.Objects;

public class DtoComplexSerializ implements Serializable {
    DtoForSerialization fieldDtoForSerialization;
    DtoForSerialization fieldDtoForSerialization2;

    public DtoComplexSerializ(DtoForSerialization fieldDtoForSerialization, DtoForSerialization fieldDtoForSerialization2) {
        this.fieldDtoForSerialization = fieldDtoForSerialization;
        this.fieldDtoForSerialization2 = fieldDtoForSerialization2;
    }

    public DtoComplexSerializ() {
    }

    public DtoForSerialization getFieldDtoForSerialization() {
        return fieldDtoForSerialization;
    }

    public void setFieldDtoForSerialization(DtoForSerialization fieldDtoForSerialization) {
        this.fieldDtoForSerialization = fieldDtoForSerialization;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DtoComplexSerializ that = (DtoComplexSerializ) o;
        return Objects.equals(fieldDtoForSerialization, that.fieldDtoForSerialization) && Objects.equals(fieldDtoForSerialization2, that.fieldDtoForSerialization2);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fieldDtoForSerialization, fieldDtoForSerialization2);
    }

    public DtoForSerialization getFieldDtoForSerialization2() {
        return fieldDtoForSerialization2;
    }

    public void setFieldDtoForSerialization2(DtoForSerialization fieldDtoForSerialization2) {
        this.fieldDtoForSerialization2 = fieldDtoForSerialization2;
    }

    @Override
    public String toString() {
        return "DtoComplexSerializ{" +
                "fieldDtoForSerialization=" + fieldDtoForSerialization +
                ", fieldDtoForSerialization2=" + fieldDtoForSerialization2 +
                '}';
    }
}
