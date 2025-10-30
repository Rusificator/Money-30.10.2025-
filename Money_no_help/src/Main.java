//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Money m1 =new Money(15,40);
        Money m2= new Money(7,80);

        Money sum =m1.plus(m2);
        Money razn=m1.minus(m2);

        System.out.println(m1);
        System.out.println(m2);
        System.out.println(sum);
        System.out.println(razn);

        Money m3= new Money(12,0);
        Money m4= new Money(7,8);
        System.out.println(m3);
        System.out.println(m4);
    }
}