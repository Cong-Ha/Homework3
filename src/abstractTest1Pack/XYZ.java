package abstractTest1Pack;

public class XYZ extends ABC {
    public String DAY(String greeting){
        return greeting + " Thursday";
    }
    String DAY() {
        return "Thursday";
    }
    @Override
    public void FOO() {
        System.out.println("FOO");
    }
}
