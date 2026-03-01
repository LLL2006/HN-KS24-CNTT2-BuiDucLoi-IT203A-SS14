//package Demo.Knowledge.map;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class Main {
//    public static void main(String[] args) {
//           // Map lưu cặp key, value (key - khoa là 1 SET<key>), giống class
//        // Map tương tự set
//
//        // 4 lớp triển khai
//        // HashMap
//        // TreeMap
//        // LinkedHashMap
//        // EnumMap
//
//        Map<String, String> dictionary = new HashMap<>();
//
//        // các phương thức làm việc
//        dictionary.put("appple", "táo"); // thêm hoặc sửa
//        dictionary.put("apple", "bưởi");
//
//        dictionary.remove("apple");
//
//        String value = dictionary.get("apple");
//
//        dictionary.containsKey("apple");
//        dictionary.containsValue("táo");
//
//        // duyệt collection
//        // 3 cách chính
//        // theo key
//        for(String key : dictionary.keySet()) {
//            // làm việc với key
//        }
//        // theo values
//        for(String values : dictionary.values()) {
//            // làm việc đc với value
//        }
//
//        // theo cả 2
//        for(Map.Entry<String, String> entry : dictionary.entrySet()) {
//            // lam việc
//            String key = entry.getKey();
//            String values = entry.getValue();
//        }
//    }
//}
