public class Client {

    public static void main(String[] args) {

//        ObjectPair p1 = new ObjectPair();
//
//        p1.setX("Hello");
//        p1.setY(2);
//
//        String x = (String) p1.getX();
//        int y = (int)p1.getY();

        Pair<String, Double> p1 = new Pair<>();
        p1.setX("Darshan");
        p1.setY(5.0);

        System.out.println(p1.getX());
        System.out.println(p1.getY());

        Pair.doSomething("Darshan"); //Calling static genric method
    }
}
