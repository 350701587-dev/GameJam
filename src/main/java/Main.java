import zero.GameApp;
import zero.Color;
import zero.Key;
import zero.ui.Button;
import zero.ui.Label;
import zero.ui.Row;

public class Main extends GameApp {
    private Player player;
    private double starX;
    private double starY;
    private final double starSize = 20;

    private double[] meteorX;
    private double[] meteorY;
    private double[] meteorSpeed;
    private final double meteorSize = 26;

    private int score;
    private boolean gameOver;
    private Label scoreLabel;
    private Label statusLabel;

    @Override
    public void setup() {
        scoreLabel = new Label("");
        statusLabel = new Label("");
        var restartButton = new Button("Restart");
        restartButton.onClick(() -> restart());
        controls(new Row(12, scoreLabel, statusLabel, restartButton));
        restart();
    }

    public void restart() {
        player = new Player(300, 320);
        score = 0;
        gameOver = false;
        spawnStar();

        meteorX = new double[] { 90, 240, 390, 520 };
        meteorY = new double[] { -40, -160, -90, -220 };
        meteorSpeed = new double[] { 150, 185, 165, 200 };

        scoreLabel.setText("Score: 0");
        statusLabel.setText("Collect stars & dodge meteors!");
        showGame();
    }

    private void spawnStar() {
        starX = 30 + Math.random() * 560;
        starY = 40 + Math.random() * 300;
    }

    @Override
    public void update(double seconds) {
        if (gameOver) return;

        int horizontal = 0;
        int vertical = 0;
        if (keyDown(Key.LEFT)) horizontal--;
        if (keyDown(Key.RIGHT)) horizontal++;
        if (keyDown(Key.UP)) vertical--;
        if (keyDown(Key.DOWN)) vertical++;
        player.update(horizontal, vertical, seconds, width(), height());

        if (player.touches(starX, starY, starSize)) {
            score++;
            scoreLabel.setText("Score: " + score);
            spawnStar();
            
            for (int i = 0; i < meteorSpeed.length; i++) {
                meteorSpeed[i] += 8;
            }
        }

        for (int i = 0; i < meteorX.length; i++) {
            meteorY[i] += meteorSpeed[i] * seconds;
            if (meteorY[i] > height()) {
                meteorY[i] = -meteorSize;
                meteorX[i] = Math.random() * (width() - meteorSize);
            }
            if (player.touches(meteorX[i], meteorY[i], meteorSize)) {
                gameOver = true;
                statusLabel.setText("Hit a meteor! Final Score: " + score + " — Click Restart.");
            }
        }
    }

    @Override
    public void draw() {
        background(Color.rgb(15, 23, 42));

        
        fill(Color.GOLD);
        rect(starX, starY, starSize, starSize);

       
        fill(Color.rgb(239, 68, 68));
        for (int i = 0; i < meteorX.length; i++) {
            rect(meteorX[i], meteorY[i], meteorSize, meteorSize);
        }

        
        player.draw(this);

        
        fill(Color.rgb(226, 232, 240));
        textSize(16);
        text("Click canvas, then use Arrow Keys", 16, 26);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
