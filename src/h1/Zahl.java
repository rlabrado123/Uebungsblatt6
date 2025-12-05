package h1;

public class Zahl {
	public boolean even;
    public boolean small;
    public boolean positive;
    public int num;

    // Methode: prüft, ob num gerade ist (genau dann, wenn num % 2 == 0)
    public void setEven() {
        even = (Math.abs(num) % 2 == 0);
    }

    // Methode: prüft, ob num > 0
    public void setPositive() {
        positive = (num > 0);
    }

    // Methode: prüft, ob num < 100
    public void setSmall() {
        small = (num < 100);
    }
}
