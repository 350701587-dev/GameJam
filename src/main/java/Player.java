import zero.Color;
import zero.GameApp;

public class Player {
    private double x;
    private double y;
    private final double size = 32;
    private final double speed = 240;

    public Player(double startX, double startY) {
        x = startX;
        y = startY;
    }

    public void update(int horizontal, int vertical, double seconds,
                       double canvasWidth, double canvasHeight) {
        x += horizontal * speed * seconds;
        y += vertical * speed * seconds;
        x = Math.max(0, Math.min(x, canvasWidth - size));
        y = Math.max(0, Math.min(y, canvasHeight - size));
    }

    public boolean touches(double otherX, double otherY, double otherSize) {
        return x + size >= otherX && x <= otherX + otherSize
                && y + size >= otherY && y <= otherY + otherSize;
    }

    public void draw(GameApp app) {
        app.fill(Color.rgb(56, 189, 248));
        app.rect(x, y, size, size);
    }
}
