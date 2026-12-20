public class Main {
    public static void main(String[] args){
        System.out.println("LIBRARY SYSTEM");
        addBook();
        removeBook();
        showBookDetails();
    }
    // BOOKS
    public static void addBook(){
        System.out.println("Book Added!");
    }

    public static void removeBook(){
        System.out.println("Book Removed!");
    }

    public static void showBookDetails(){
        System.out.println("Show Book Details!");
    }

    public static void isBookAvailable(){
        System.out.println("Is Book Available!");
    }

    public static void searchBook(String title, String author){
        System.out.println("Searched By"+ title + "Author: "+ author);
    }

    // MEMBERS

    public static void getMembers(){
        System.out.println("Executing get memebers!");
    }

    public static void registerTeacher(){
        System.out.println("Register Teacher");
    }
    public static void registerStudent(){
        System.out.println("Register Student");
    }
    public static void registerVisitor(){
        System.out.println("Register Visitor");
    }

    public static void setBorrowLimitTeacher(){
        System.out.println("Set Borrow Limit for Teacher");
    }

    public static void setBorrowLimitStudent(){
        System.out.println("Set Borrow Limit for Student");
    }

    public static void setBorrowLimitVisitor(){
        System.out.println("Set Borrow Limit for Visitor");
    }
    public static void canTeacherBorrow(){
        System.out.println("Check Borrow Status of Teacher");
    }
    public static void canStudentBorrow(){
        System.out.println("Check Borrow Status of Student");
    }
    // visitor can browse can not borrow




    // LOANS
    // NOTIFICATIONS



}
