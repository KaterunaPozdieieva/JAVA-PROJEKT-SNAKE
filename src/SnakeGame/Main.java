package SnakeGame;

import java.awt.Point;
import java.util.*;

public class Main {
    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;
    private static final Scanner scanner = new Scanner(System.in);

    private Player player;
    private Snake snake;
    private Door door;
    private List<Gold> goldPieces;
    private int level = 1;

    public static void main(String[] args) {
        new Main().startGame();
    }

    private void startGame() {
        while (true) {
            System.out.println("=== Level " + level + " ===");
            setupLevel();
            boolean won = gameLoop();
            if (won) {
                System.out.println("Level " + level + " geschafft! Weiter zu Level " + (level + 1));
                level++;
            } else {
                System.out.println("Du bist tot. Level " + level + " wird neu gestartet!");
            }
        }
    }

    private void setupLevel() {
        player = new Player(new Point(1, 1));
        snake = new Snake(new Point(WIDTH - 2, HEIGHT - 2));
        door = new Door(new Point(WIDTH - 2, 2)); 
        goldPieces = new ArrayList<>();
        Random r = new Random();
        for (int i = 0; i < level; i++) {
            Point pos;
            boolean positionIsValid;
            do {
                pos = new Point(r.nextInt(WIDTH - 2) + 1, r.nextInt(HEIGHT - 2) + 1);
                positionIsValid = true;
                if (pos.equals(player.getPosition()) || pos.equals(snake.getPosition()) || pos.equals(door.getPosition())) {
                    positionIsValid = false;
                }
                for (Gold g : goldPieces) {
                    if (g.getPosition().equals(pos)) {
                        positionIsValid = false;
                        break;
                    }
                }
            } while (!positionIsValid);
            goldPieces.add(new Gold(pos));
        }
    }

    // Die Schlange bewegt sich nur alle N Schritte
    private boolean gameLoop() {
        boolean goldAllCollected = false;
        int snakeMoveInterval = 2; // Schlange bewegt sich alle 2 Schritte
        int playerStepCount = 0;

        while (true) {
            drawField();
            System.out.print("Befehle (z.B. awds): ");
            String input = scanner.nextLine().toUpperCase();
            for (int i = 0; i < input.length(); i++) {
                char dir = input.charAt(i);
                movePlayer(dir);
                playerStepCount++;

                // Snake bewegt sich nur alle snakeMoveInterval Schritte
                if (playerStepCount % snakeMoveInterval == 0) {
                    moveSnake();
                }

                if (snake.getPosition().equals(player.getPosition())) {
                    System.out.println("🐍 Die Schlange hat dich gebissen!");
                    return false;
                }
                // Prüfe Gold gesammelt
                for (Gold g : goldPieces) {
                    if (!g.isCollected() && g.getPosition().equals(player.getPosition())) {
                        g.setCollected(true);
                        System.out.println("🪙 Gold eingesammelt!");
                    }
                }
                goldAllCollected = goldPieces.stream().allMatch(Gold::isCollected);
                // Prüfe Sieg
                if (goldAllCollected && player.getPosition().equals(door.getPosition())) {
                    System.out.println("Du hast alle Goldstücke und bist zur 🚪 Tür gegangen!");
                    return true;
                }
                drawField();
            }
        }
    }

    // Wrap-Around für den Spieler
    private void movePlayer(char dir) {
        int dx = 0, dy = 0;
        switch (dir) {
            case 'W': dy = -1; break;
            case 'S': dy = 1; break;
            case 'A': dx = -1; break;
            case 'D': dx = 1; break;
            default:
                System.out.println("Ungültige Eingabe! Benutze W, A, S oder D.");
                return;
        }
        Point current = player.getPosition();
        int x = current.x + dx;
        int y = current.y + dy;

        // Wrap-Around Logik
        if (x == 0) x = WIDTH - 2;
        else if (x == WIDTH - 1) x = 1;
        if (y == 0) y = HEIGHT - 2;
        else if (y == HEIGHT - 1) y = 1;

        player.setPosition(new Point(x, y));
    }

    private void moveSnake() {
        int dx = Integer.compare(player.getPosition().x, snake.getPosition().x);
        int dy = Integer.compare(player.getPosition().y, snake.getPosition().y);
        Point next = new Point(snake.getPosition().x + dx, snake.getPosition().y + dy);

        // Snake bleibt im Spielfeld (keine Wrap-Around)
        if (next.x == 0) next.x = 1;
        else if (next.x == WIDTH - 1) next.x = WIDTH - 2;
        if (next.y == 0) next.y = 1;
        else if (next.y == HEIGHT - 1) next.y = HEIGHT - 2;

        snake.setPosition(next);
    }

    private void drawField() {
        // Obere Rahmenzeile
        for (int x = 0; x < WIDTH; x++) {
            System.out.print("#");
        }
        System.out.println();

        // Mittlere Zeilen
        for (int y = 1; y < HEIGHT - 1; y++) {
            System.out.print("#"); // Linker Rand
            for (int x = 1; x < WIDTH - 1; x++) {
                Point pt = new Point(x, y);
                if (player.getPosition().equals(pt)) {
                    System.out.print("🧚🏻‍♀️");
                } else if (snake.getPosition().equals(pt)) {
                    System.out.print("🐍");
                } else if (goldPieces.stream().anyMatch(g -> g.getPosition().equals(pt) && !g.isCollected())) {
                    System.out.print("🪙");
                } else if (door.getPosition().equals(pt)) {
                    System.out.print("🚪");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.print("#"); // Rechter Rand
            System.out.println();
        }

        // Untere Rahmenzeile
        for (int x = 0; x < WIDTH; x++) {
            System.out.print("#");
        }
        System.out.println();
    }
}