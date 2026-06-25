interface Starter{
    void orderStarter();
}
interface MainCourse(){
    void orderMainCourse();
}
interface Dessert(){
    void orderDessert();
}
class Dining implements Starter, MainCourse, Dessert{
        @Override
       public void orderStarter() {
            System.out.println("Started ordered...");
        }

        @Override
        public void orderMainCourse() {
            System.out.println("MainCourse ordered...");
        }

        @Override
        public void orderDessert() {
            System.out.println("Dessert ordered...");
    }
}
class isp{
    public static void main(String[] args){
        Dining s=new Dining();
        s.orderStarter();
        s.orderMainCourse();
        s.orderDessert();
    }
}