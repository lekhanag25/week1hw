interface Drawable {
    void draw();
}

class Circle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Triangle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing Triangle");
    }
}

public class DrawableInterface {
    public static void main(String[] args) {
        Drawable c = new Circle();
        Drawable t = new Triangle();
        c.draw();
        t.draw();
    }
}