package Model;

import algorithms.mazeGenerators.Maze;
import algorithms.mazeGenerators.MyMazeGenerator;
import algorithms.mazeGenerators.Position;
import algorithms.search.Solution;
import IO.*;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class MyModel implements IModel {
    private Maze maze;
    private Solution solution;
    private Position playerPosition;

    private final String serverIP = "localhost";

    @Override
    public void generateMaze(int rows, int cols) {
        int generateMazePort = 5400;
        try (Socket socket = new Socket(serverIP, generateMazePort);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.writeObject("generate maze");
            out.writeObject(new int[]{rows, cols});
            out.flush();

            byte[] compressedMaze = (byte[]) in.readObject();

            // decompress
            InputStream is = new MyDecompressorInputStream(new ByteArrayInputStream(compressedMaze));
            byte[] decompressedMaze = new byte[(rows * cols) + 100];
            is.read(decompressedMaze);
            is.close();

            maze = new Maze(decompressedMaze);
            playerPosition = maze.getStartPosition();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Maze getMaze() {
        return maze;
    }

    @Override
    public void solveMaze() {
        if (maze == null) return;

        int solveMazePort = 5401;
        try (Socket socket = new Socket(serverIP, solveMazePort);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            out.writeObject("solve maze");
            out.writeObject(maze);
            out.flush();

            solution = (Solution) in.readObject();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Solution getSolution() {
        return solution;
    }

    @Override
    public void setPlayerPosition(int row, int col) {

    }

    @Override
    public Position getCharacterPosition() {
        return playerPosition;
    }

    @Override
    public void saveMaze(String path) {

    }

    @Override
    public void loadMaze(String path) {

    }

}
