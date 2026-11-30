import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Scanner;

import linearList.linearList;

import static java.lang.Math.max;
import static java.lang.Math.min;
import static linearList.linearList.MaxSize;

public class Main {
    public static void main(String[] args) {
        var cin1 = new Scanner(System.in);
        var cin2 = new Scanner(System.in);

        var tempA = new ArrayList<Integer>(); //用于不定输入listA与B
        var tempB = new ArrayList<Integer>();

        /*不定输入,输入非法字符(例如‘q’)退出这次输入*/
        System.out.println("plz cin the list A (type \"q\" to quit):");
            while (cin1.hasNextInt()) {
                tempA.add(cin1.nextInt());
            }

        Collections.sort(tempA);  //sort确保有序
        var listA = new linearList<Integer>(tempA.toArray(new Integer[0]), tempA.size());

        System.out.println("plz cin the list B :");
            while (cin2.hasNextInt()) {
                tempB.add(cin2.nextInt());
            }

        Collections.sort(tempB);
        var listB = new linearList<Integer>(tempB.toArray(new Integer[0]), tempB.size());

        //创建C
        var listC = new linearList<Integer>();

        //用于按照从小到大的顺序使用i与j分别指向listA与listB使之以顺序插入listC.
        int i = 0;
        int j = 0;
        while (i < listA.length() || j < listB.length()) {
            if (max(i, j) >= MaxSize) {
                break;
            }

            var valueA = listA.get(i);
            var valueB = listB.get(j);

            if (i >= listA.length()) {
                valueA = Integer.MAX_VALUE;
            }
            if (j >= listB.length()) {
                valueB = Integer.MAX_VALUE;
            }

            if (Objects.equals(valueA, valueB)) {
                if (listC.locate(valueA) != -1){
                    i++;
                    j++;
                    continue;
                }

                listC.insert(listC.length(), valueA);
                i++;
                j++;
                continue;
            }

            final var temp = min(valueA, valueB);

            if (valueA < valueB) {
                if (listC.locate(temp) != -1){
                    i++;
                    continue;
                }

                listC.insert(listC.length(), temp);
                i++;
                continue;
            }

            if (valueA > valueB) {
                if (listC.locate(temp) != -1){
                    j++;
                    continue;
                }

                listC.insert(listC.length(), temp);
                j++;
                continue;
            }
        }

        //打印listC
        System.out.println("List value of listC:\t");
        listC.display();
        System.out.flush();
    }
}
