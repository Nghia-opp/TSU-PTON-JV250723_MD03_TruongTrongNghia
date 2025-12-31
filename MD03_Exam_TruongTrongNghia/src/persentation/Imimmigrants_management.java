package persentation;

import business.Imimmigrants_business;
import entity.Imimmigrants;

import java.util.List;
import java.util.Scanner;

public class Imimmigrants_management {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("*************IMMIGRANTS MANAGEMENT*************");
            System.out.println("1. Danh sách những n người nhập cư");
            System.out.println("2. Thêm mới một người nhập cư");
            System.out.println("3. Cập nhật người nhập cư");
            System.out.println("4. Xoá thông tin n người nhập cư");
            System.out.println("5. Tìm kiếm người nhập cư theo quốc tịch");
            System.out.println("6. Thoát");
            System.out.println("Lua chon 1 - 6");
            int choice = Integer.parseInt((scanner.nextLine()));
            switch (choice){
                case 1:
                    displayImimmigrants();
                    break;
                case 2:
                    addImimmigrant(scanner);
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    System.exit(0);
                    break;
                default:
                    System.err.println("Chon sai roi");
            }
        }while (true);
    }

    public static void displayImimmigrants(){
        List<Imimmigrants> imimmigrants = Imimmigrants_business.findAll();
        for (Imimmigrants imimmigrant:imimmigrants){
            imimmigrant.displayData();
        }
    }

    public static void addImimmigrant(Scanner sc){
        Imimmigrants imimmigrants = new Imimmigrants();
        imimmigrants.inputData(sc);
        Imimmigrants_business.addImimmigrant(imimmigrants);
    }
}
