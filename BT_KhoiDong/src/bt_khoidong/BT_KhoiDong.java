/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bt_khoidong;

import java.util.*;

/**
 *
 * @author ASUS
 */
public class BT_KhoiDong {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);

        String msg = """
                ===== Chuong trinh quan ly sach =====
                1. Them 1 cuon sach
                2. Xoa 1 cuon sach
                3. Thay doi sach
                4. Xuat thong tin
                5. Tim sach lap trinh
                6. Lay sach toi da theo gia
                7. Tim kiem theo tac gia
                0. Thoat
                Chon chuc nang:
                """;

        int chon = 0;
        do {
            System.out.print(msg);
            chon = x.nextInt();

            switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input();
                    listBook.add(newBook);
                }
                case 2 -> {
                    System.out.print("Nhap vao ma sach can xoa: ");
                    int bookId = x.nextInt();

                    Book find = listBook.stream()
                            .filter(p -> p.getId() == bookId)
                            .findFirst()
                            .orElse(null);

                    if (find != null) {
                        listBook.remove(find);
                        System.out.println("Da xoa sach thanh cong");
                    } else {
                        System.out.println("Khong tim thay sach");
                    }
                }
                case 3 -> {
                    System.out.print("Nhap vao ma sach can dieu chinh: ");
                    int bookid = x.nextInt();

                    Book find = listBook.stream()
                            .filter(p -> p.getId() == bookid)
                            .findFirst()
                            .orElse(null);

                    if (find != null) {
                        find.input();
                        System.out.println("Da cap nhat sach");
                    } else {
                        System.out.println("Khong tim thay sach");
                    }
                }

                case 4 -> {
                    System.out.println("\nXuat thong tin danh sach");
                    listBook.forEach(p -> p.output());
                }

                case 5 -> {
                    List<Book> list5 = listBook.stream()
                            .filter(u -> u.getTitle().toLowerCase().contains("lap trinh"))
                            .toList();

                    if (list5.isEmpty()) {
                        System.out.println("Khong tim thay sach lap trinh");
                    } else {
                        list5.forEach(Book::output);
                    }
                }

                case 6 -> {
                    System.out.print("Nhap so K: ");
                    int k = x.nextInt();

                    System.out.print("Nhap gia P: ");
                    double p = x.nextDouble();

                    List<Book> list6 = listBook.stream()
                            .filter(b -> b.getPrice() <= p)
                            .limit(k)
                            .toList();

                    if (list6.isEmpty()) {
                        System.out.println("Khong co sach thoa man");
                    } else {
                        list6.forEach(Book::output);
                    }
                }

                case 7 -> {
                    x.nextLine(); 
                    System.out.print("Nhap cac tac gia (cach nhau boi dau phay): ");
                    String input = x.nextLine();

                    Set<String> authorSet = Arrays.stream(input.split(","))
                            .map(String::trim)
                            .collect(java.util.stream.Collectors.toSet());

                    List<Book> list7 = listBook.stream()
                            .filter(b -> authorSet.contains(b.getAuthor()))
                            .toList();

                    if (list7.isEmpty()) {
                        System.out.println("Khong tim thay sach theo tac gia");
                    } else {
                        list7.forEach(Book::output);
                    }
                }

                case 0 -> {
                    System.out.println("Thoat chuong trinh");
                }

                default -> {
                    System.out.println("Lua chon khong hop le");
                }
            }

        } while (chon != 0);
    }
}
