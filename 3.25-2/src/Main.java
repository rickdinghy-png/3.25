public class Main {
    public static void main(String[] args) {
        personaldetails mydetails = new personaldetails();
        mydetails.firstname = "Jason";
        mydetails.lastname = "shen";
        mydetails.age = 18;
        mydetails.gender = "female";
        System.out.println(mydetails.firstname);

        timerecord myrecord = new timerecord();
        myrecord.checkintime = "3:10";
        myrecord.checkouttime = "5:10";
        myrecord.ismumber = true;
        System.out.println(myrecord.ismumber);
    }}