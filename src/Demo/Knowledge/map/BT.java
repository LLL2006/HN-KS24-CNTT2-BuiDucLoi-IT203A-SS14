package Demo.Knowledge.map;

import java.util.*;

public class BT {
    // Tạo 1 list ngẫu nhin 100 số từ 0 - 1000;
    // loại bỏ các phần tử trùng lặp trong danh sáhc
    //dđém số lnaaf xuật hiện của các phần tử
    public static void main(String[] args) {
        Random rd = new Random();
        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            numbers.add(rd.nextInt(1001));
        }
        System.out.println("Danh sách 100 số ban đầu: " + numbers);

        // 2. Loại bỏ các phần tử trùng lặp (Sử dụng Set)
        // Set tự động loại bỏ các số giống nhau
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        System.out.println("\nDanh sách sau khi loại bỏ trùng lặp (còn " + uniqueNumbers.size() + " số):");
        System.out.println(uniqueNumbers);

        // 3. Đếm số lần xuất hiện của các phần tử (Sử dụng Map)
        // Key: Giá trị của số, Value: Số lần xuất hiện
        Map<Integer, Integer> countMap = new HashMap<>();

        for (Integer num : numbers) {
            // Nếu chưa có thì đặt là 1, nếu có rồi thì cộng thêm 1
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        System.out.println("\nThống kê số lần xuất hiện:");
        countMap.forEach((key, value) -> {
                System.out.println("Số [" + key + "] xuất hiện: " + value + " lần");
        });
    }
}
