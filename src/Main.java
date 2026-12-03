import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import linearList.linearList;

import static linearList.linearList.MaxSize;

public class Main {
    public static void main(String[] args) {
        var cin = new Scanner(System.in);
        var tempA = new ArrayList<Integer>();
        var tempB = new ArrayList<Integer>();

        // 两组共用 cin，每组输入 q 后结束。
        System.out.println("plz cin the list A (type \"q\" to quit):");
        while (cin.hasNext()) {
            if (cin.hasNext("q")) {
                cin.next(); //使用next函数消费掉非法的token
                break;
            }
            if (!cin.hasNextInt()) {
                System.err.println("Invalid integer in list A: " + cin.next());
                System.exit(1);
            }
            if (tempA.size() >= MaxSize) {
                System.err.println("List A can contain at most " + MaxSize + " integers.");
                System.exit(1);
            }
            tempA.add(cin.nextInt());
        }

        Collections.sort(tempA);
        var listA = new linearList<Integer>(tempA.toArray(new Integer[0]), tempA.size());

        System.out.println("plz cin the list B (type \"q\" to quit):");
        while (cin.hasNext()) {
            if (cin.hasNext("q")) {
                cin.next();
                break;
            }
            if (!cin.hasNextInt()) {
                System.err.println("Invalid integer in list B: " + cin.next());
                System.exit(1);
            }
            if (tempB.size() >= MaxSize) {
                System.err.println("List B can contain at most " + MaxSize + " integers.");
                System.exit(1);
            }
            tempB.add(cin.nextInt());
        }

        Collections.sort(tempB);
        var listB = new linearList<Integer>(tempB.toArray(new Integer[0]), tempB.size());

        // 创建C，容量取两表长度之和。
        var listC = new linearList<Integer>(listA.length() + listB.length());

        // i与j分别指向listA与listB，先判断是否读完，再取当前较小值。
        int i = 0;
        int j = 0;
        while (i < listA.length() || j < listB.length()) {
            int temp;
            if (j == listB.length() || (i < listA.length() && listA.get(i) <= listB.get(j))) {  //当B消费完了 或 A、B都没消费完且A < B时,添加A
                temp = listA.get(i);
                i++;
            } else {    //否则,添加B
                temp = listB.get(j);
                j++;
            }

            // 按升序归并，只需要和listC的最后一项比较。
            if (listC.length() == 0 || listC.get(listC.length() - 1) != temp) {
                listC.insert(listC.length(), temp);
            }
        }

        // 打印listC
        System.out.println("List value of listC:\t");
        listC.display();
    }
}
