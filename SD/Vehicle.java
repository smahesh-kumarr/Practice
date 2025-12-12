public class Vehicle {
    string LicesnsePlate;
    String  type;
    string color;

    public Vehicle(string licesnsePlate, String  type, string color) {
        LicesnsePlate = licesnsePlate;
        this.type = type;
        this.color = color;
    }

    public string getLicesnsePlate() {
        return LicesnsePlate;
    }

    public string color() {
        return color;
    }

    public String getType() {
        return type;
    }

    public void setLicesnsePlate(string licesnsePlate) {
        LicesnsePlate = licesnsePlate;
    }

    public void setType(String  type) {
        this.type = type;
    }

    public void setColor(string color) {
        this.color = color;
    }

}