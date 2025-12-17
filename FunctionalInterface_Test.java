@FunctionalInterface
interface MyFunctionalInterface{

    double getPiValue();

}

public class FunctionalInterface_Test {

    public static void main(String arg[])
    {
    MyFunctionalInterface ref;
    ref = () -> 3.1415;

        System.out.println("PI value :"+ref.getPiValue() );
    }
}
