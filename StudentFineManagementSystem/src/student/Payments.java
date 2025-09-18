package student;

import java.util.*;

class Payments {
    int id;
    String studentName;
    String fineType;
    double amount;
    Date date;

    public Payments(int id, String studentName, String fineType, double amount, Date date) {
        this.id = id;
        this.studentName = studentName;
        this.fineType = fineType;
        this.amount = amount;
        this.date = date;
    }
    @Override
    public String toString() {
        return "Payments[ID=" + id + ", Student=" + studentName +
                ", FineType=" + fineType + ", Amount=" + amount +
                ", Date=" + date + "]";
    }
}