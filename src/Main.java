//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            ClientSimple s = new ClientSimple("Julien", "69695");
            System.out.println(s);
            ColisSimple h = new ColisSimple("696969", 5.5, s);
            System.out.println(h);
    }
}