import java.security.SecureRandom;
import java.util.Scanner;


public class GameGrid {

    public void runRandNumTest() {

        SecureRandom oRand = new SecureRandom();

        oRand.setSeed(25);

        int iNum = oRand.nextInt(10);

        System.out.println(iNum);
    }

    public void runGameGrid() {

        int[][] aiGrid = new int[10][10];

        SecureRandom oRand = new SecureRandom();

        int iWallChance = 100;

        for (int y = 0; y < aiGrid[0].length; y++) {
            for (int x = 0; x < aiGrid.length; x++) {

                int iChance = oRand.nextInt(100);

                if (iChance < iWallChance) {
                    aiGrid[x][y] = 1;
                } else {
                    aiGrid[x][y] = 0;
                }
            }
        }

        aiGrid[0][0] = 0;
        int iUserRow = 0;
        int iUserCol = 0;

        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        LinkedList oLinkedList = new LinkedList();
        while (!exit) {
            System.out.println("Would you like to move down or to the right");
            String userInput = sc.nextLine();
            if (userInput.equals("down") && iUserRow < aiGrid[0].length - 1) {
                iUserRow++;
            } else if (userInput.equals("right") && iUserCol < aiGrid.length - 1) {
                iUserCol++;
            } else {
                System.out.println("Down or right");
            }
            oLinkedList.addNode(iUserRow, iUserCol);

            if (aiGrid[iUserRow][iUserCol] == 1) {
                System.out.println("You failed");
                exit = true;
            } else if (iUserRow == aiGrid.length || iUserCol == aiGrid[0].length) {
                System.out.println("You won");
                exit = true;
            }
        }

        int moveCount = 0;
        Node tempNode;
        while ((tempNode = oLinkedList.removeNode()) != null) {
            // use any value besides 0 or 1; example uses 9
            aiGrid[tempNode.xPosition][tempNode.yPosition] = 9;
            moveCount++;


            for (int y = 0; y < aiGrid[0].length; y++) {
                for (int x = 0; x < aiGrid.length; x++) {
                    if (y == iUserRow && x == iUserCol) {
                        System.out.print("X ");
                    } else {
                        System.out.print(aiGrid[x][y] + " ");
                    }

                }
                System.out.println();
            }
            System.out.println("Total player moves: " + moveCount);

            System.out.println("BEGIN: LinkedList Test Code");
            System.out.println("headNode: " + oLinkedList.getHeadNode());
            System.out.println("END: LinkedList Test Code");

            sc.close();
        }
    }
}

