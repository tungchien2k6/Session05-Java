package exercise02;

public class StringPerformanceComparison {

    public static void main(String[] args) {

        int soLanLap = 1_000_000;
        long startTime, endTime;

        System.out.println("SO SÁNH HIỆU SUẤT NỐI CHUỖI\n");

        //STRING
        System.out.println("Đang kiểm tra với String...");
        startTime = System.currentTimeMillis();

        String str = "Hello";
        for (int i = 0; i < soLanLap; i++) {
            str += " World";
        }

        endTime = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với String: " + (endTime - startTime) + " ms");


        //STRINGBUILDER
        System.out.println("\nĐang kiểm tra với StringBuilder...");
        startTime = System.currentTimeMillis();

        StringBuilder sb = new StringBuilder("Hello");
        for (int i = 0; i < soLanLap; i++) {
            sb.append(" World");
        }

        endTime = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuilder: " + (endTime - startTime) + " ms");


        //STRINGBUFFER
        System.out.println("\nĐang kiểm tra với StringBuffer...");
        startTime = System.currentTimeMillis();

        StringBuffer sbf = new StringBuffer("Hello");
        for (int i = 0; i < soLanLap; i++) {
            sbf.append(" World");
        }

        endTime = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuffer: " + (endTime - startTime) + " ms");


        //NHẬN XÉT
        System.out.println("\nNhận xét:");
        System.out.println("- String: Không hiệu quả cho phép nối chuỗi nhiều lần do tạo ra nhiều đối tượng mới.");
        System.out.println("- StringBuilder: Hiệu quả và nhanh chóng, thích hợp cho nhiều thao tác nối chuỗi trong một luồng.");
        System.out.println("- StringBuffer: Tương tự như StringBuilder nhưng an toàn với đa luồng, có thể chậm hơn một chút do đồng bộ hóa.");
    }
}
