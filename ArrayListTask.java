import java.util.ArrayList;
import java.util.Collections;

public class ArrayListTask {
    public static void main(String[] args) {
        // 1
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("BLue");
        colors.add("Yellow");
        colors.add("Black");
        System.out.println("Colors: " + colors);

        // 2
        for (String color : colors) {
            System.out.println(" " + color);
        }

        // 3
        colors.add(0, "White");
        System.out.println(colors);

        // 4
        int index = 2;
        System.out.println(index + ": " + colors.get(index));

        // 5
        colors.set(1, "Orange");
        System.out.println(colors);

        // 6
        colors.remove(2);
        System.out.println(colors);

        // 7
        String target = "Orange";
        if (colors.contains(target)) {
            System.out.println("True: " + colors.indexOf(target));
        } else {
            System.out.println(target + " not found");
        }

        // 8
        Collections.sort(colors);
        System.out.println(colors);

        // 9
        ArrayList<String> copy = (ArrayList<String>) colors.clone();
        System.out.println(copy);

        // 10
        Collections.reverse(colors);
        System.out.println(colors);

        // 11
        System.out.println(colors.equals(copy));

        // 12
        copy.clear();
        System.out.println(copy);

        // 13
        System.out.println(colors.isEmpty());
        System.out.println(copy.isEmpty());

        // 14
        colors.ensureCapacity(3);
        colors.add("Red");
        System.out.println(colors.size());
        System.err.println(colors);

        // 15
        colors.trimToSize();
        System.out.println(colors.size());
    }
}