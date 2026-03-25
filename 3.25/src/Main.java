public class Main {
    public static void main(String[] args) {
        passport mypassport = new passport();
        mypassport.firstname ="Ethan";
        mypassport.lastname ="Qin";
        mypassport.age = 999999;
        mypassport.gender= "male";
        mypassport.nationality= "Japan";
        System.out.println(mypassport.firstname);

        FoodOrder myfoodorder= new FoodOrder();
        myfoodorder.foodname="fish";
        myfoodorder.cost=9999;
        myfoodorder.time= "3:59";
        myfoodorder.sit="23A";
        System.out.println(myfoodorder.sit);
    }}
