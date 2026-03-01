package Demo.Knowledge.set;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        // set kế thừa collection
        // set ko lưu trữ phần tử trùng lặp

        // 4 lớp triển khai:
        // HashSet(Ko xác định thứ tự lưu)
        // TreeSet(Vị trí chèn)
        // LinkedHashSet(cây nhị phân, được sắp xếp)
        // Enumset (Nhẹ và nhanh)

//        Set<Integer> set1 = new HashSet<>();
//        Set<Integer> set1 = new LinkedHashSet<>();
//        Set<Integer> set1 = new TreeSet<>(Comparator.reverseOrder());
//        Set<Sex> set = EnumSet.of(Sex.MALE,Sex.FEMALE, Sex.Other);

        // các phương thức làm việc
        TreeSet<Integer> set1 = new TreeSet<>();
        set1.add(1);
        set1.add(1); // bỏ qua

        // duyệt set
        for(Integer value : set1) {

        }

        // duyệt bằng iterator
        Iterator<Integer> iterator = set1.iterator();
        while(iterator.hasNext()) {}
    }
}