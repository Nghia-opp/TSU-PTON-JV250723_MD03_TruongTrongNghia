package entity;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Imimmigrants {
    private int idenn_id;
    private String full_name;
    private boolean gender;
    private Date birtrthday;
    private String nationality;
    private Date immigrant__date;
    private int accom_status;

    public Imimmigrants() {
    }

    public Imimmigrants(int idenn_id, String full_name, boolean gender, Date birtrthday, String nationality, Date immigrant__date, int accom_status) {
        this.idenn_id = idenn_id;
        this.full_name = full_name;
        this.gender = gender;
        this.birtrthday = birtrthday;
        this.nationality = nationality;
        this.immigrant__date = immigrant__date;
        this.accom_status = accom_status;
    }

    public int getIdenn_id() {
        return idenn_id;
    }

    public void setIdenn_id(int idenn_id) {
        this.idenn_id = idenn_id;
    }

    public String getFull_name() {
        return full_name;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public boolean getGender() {
        return gender;
    }

    public void setGender(boolean gender) {
        this.gender = gender;
    }

    public Date getBirtrthday() {
        return birtrthday;
    }

    public void setBirtrthday(Date birtrthday) {
        this.birtrthday = birtrthday;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public Date getImmigrant__date() {
        return immigrant__date;
    }

    public void setImmigrant__date(Date immigrant__date) {
        this.immigrant__date = immigrant__date;
    }

    public int getAccom_status() {
        return accom_status;
    }

    public void setAccom_status(int accom_status) {
        this.accom_status = accom_status;
    }

    public void inputData(Scanner scanner){
        System.out.println("Nhap vao ten nguoi nhap cu ");
        this.full_name = scanner.nextLine();
        System.out.println("Nhap vao gioi tinh nguoi nhap cu ");
        this.gender = Boolean.parseBoolean(scanner.nextLine());
        System.out.println("Nhap vao ngay sinh nguoi nhap cu dd/MM/yyyy");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try{
            this.birtrthday = sdf.parse(scanner.nextLine());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Nhap vao quoc tich nguoi nhap cu ");
        this.nationality = scanner.nextLine();
        System.out.println("Nhap vao ngay nhap cu ");
        try{
            this.immigrant__date = sdf.parse(scanner.nextLine());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        int choice = scanner.nextInt();
        do{
            System.out.println("Nhap vao trang thai cho o cua nguoi nhap cu : ");
            System.out.println("0 – Chưa có chỗ ở");
            System.out.println("1 – Đã có");
            System.out.println("2 – Đang bố trí");
            System.out.println("Nhập lựa chọn : ");
            scanner.nextLine();
            switch (choice) {
                case 0:
                    System.out.println("Bạn đã chọn: 0 – Chưa có chỗ ở");
                    break;
                case 1:
                    System.out.println("Bạn đã chọn: 1 – Đã có");
                    break;
                case 2:
                    System.out.println("Bạn đã chọn: 2 – Đang bố trí");
                    break;
                default:
                    System.out.println("Lựa chọn của bạn không hợp lệ. Vui lòng nhập lại");
            }
        }while (choice <0 || choice > 2);
        this.accom_status = choice;
    }

    public void displayData(){
        System.out.println("ID :" + this.idenn_id);
        System.out.println("Name :" + this.full_name);
        System.out.println("Gender :" + (this.gender? "Nam":"Nu"));
        System.out.println("Birthday :" + this.birtrthday);
        System.out.println("Nationality :" + this.nationality);
        System.out.println("Ngay nhap cu :" + this.immigrant__date);
        System.out.println("Trang thai :" + this.accom_status);
    }
}
