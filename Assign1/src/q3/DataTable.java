/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q3;
import java.util.*;
/**
 *
 * @author root
 */
public class DataTable implements Featurable{
    private int rows;
    private int cols;
    private String[][] table;

    private String foregroundColor = "Black";
    private String backgroundColor = "White";
    private String fontType = "Arial";

    public DataTable(int rows, int cols) throws TableException {
        if (rows > 200 || cols > 200) {
            throw new TableException("Rows or Columns cannot exceed 200");
        }
        this.rows = rows;
        this.cols = cols;
        table = new String[rows][cols];
    }

    public void setValue(int r, int c, String value) {
        if (r >= 0 && r < rows && c >= 0 && c < cols) {
            table[r][c] = value;
        }
    }

    public void insertRow(int index) {
        String[][] newTable = new String[rows + 1][cols];
        for (int i = 0, k = 0; i < newTable.length; i++) {
            if (i == index) continue;
            newTable[i] = table[k++];
        }
        table = newTable;
        rows++;
    }

    public void deleteRow(int index) {
        if (rows <= 0) return;
        String[][] newTable = new String[rows - 1][cols];
        for (int i = 0, k = 0; i < table.length; i++) {
            if (i == index) continue;
            newTable[k++] = table[i];
        }
        table = newTable;
        rows--;
    }

    public void insertColumn(int index) {
        String[][] newTable = new String[rows][cols + 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0, k = 0; j < newTable[0].length; j++) {
                if (j == index) continue;
                newTable[i][j] = table[i][k++];
            }
        }
        table = newTable;
        cols++;
    }

    public void deleteColumn(int index) {
        if (cols <= 0) return;
        String[][] newTable = new String[rows][cols - 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0, k = 0; j < cols; j++) {
                if (j == index) continue;
                newTable[i][k++] = table[i][j];
            }
        }
        table = newTable;
        cols--;
    }

    public void populateFromHashtable(Hashtable<Integer, String> ht) {
        int i = 0;
        for (Integer key : ht.keySet()) {
            if (i >= rows) break;
            table[i][0] = key.toString();
            if (cols > 1) table[i][1] = ht.get(key);
            i++;
        }
    }
    
    public void display() {
        System.out.println("\n--- Table Properties ---");
        System.out.println("Font: " + fontType + " | FG: " + foregroundColor + " | BG: " + backgroundColor);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print((table[i][j] == null ? "-" : table[i][j]) + "\t");
            }
            System.out.println();
        }
    }

    @Override
    public void foreground(String color) { this.foregroundColor = color; }

    @Override
    public void background(String color) { this.backgroundColor = color; }

    @Override
    public void font(String f) { this.fontType = f; }

    @Override
    public String getforeground() { return foregroundColor; }

    @Override
    public String getbackground() { return backgroundColor; }

    @Override
    public String getfont() { return fontType; }
}
