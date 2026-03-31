/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q5;
import java.util.*;

/**
 *
 * @author root
 */
public class CategoryTree {
    public static void main(String[] args) {
        List<Category> categories = Arrays.asList(
                new Category(1, "Clothing", 0),
                new Category(2, "Male Clothing", 1),
                new Category(3, "Female Clothing", 1),
                new Category(4, "Shirts", 2),
                new Category(5, "Dress Material", 3),
                new Category(6, "Trousers", 2),
                new Category(7, "Gowns", 3),
                new Category(8, "Silk Dress Material", 5),
                new Category(9, "T-Shirts", 4),
                new Category(10, "Full-Arm Shirts", 4),
                new Category(11, "Patiala-Dress", 5)
        );

        Map<Integer, List<Category>> treeMap = new HashMap<>();
        for (Category category : categories) {
            treeMap.computeIfAbsent(category.parentID, k -> new ArrayList<>()).add(category);
        }

        // Start from root (parentId = 0)
        printTree(treeMap, 0, 0);
    }

    private static void printTree(Map<Integer, List<Category>> treeMap, Integer parentId, int level) {
        List<Category> children = treeMap.get(parentId);
        if (children == null) return;

        for (Category category : children) {
            System.out.println("  ".repeat(level) + "- " + category.name);
            printTree(treeMap, category.id, level + 1);
        }
    }
}
