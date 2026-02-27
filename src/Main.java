//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    //System.out.println("Задача1");
    for (int i = 0; i < 10; i++) {
        System.out.println(i);

    }
    //System.out.println("Задача2");
    for (int a = 10; a > 0; a--) {
        System.out.println(a);
    }
    //System.out.println("Задача3");
    for (int s = 0; s < 17; s = s + 2) {
        System.out.println(s);
    }
    //System.out.println("Задача4");
    for (int d = 10; d > -10; d--) {
        System.out.println(d);
    }
    //System.out.println("Задача5");
    for (int k = 1904; k < 2096; k = k + 4) {
        System.out.println(k + " год является високосным");
    }
    //System.out.println("Задача6");
    for (int z = 7; z < 99; z = z + 7) {
        System.out.println(z);
    }
    //System.out.println("Задача7");
    for (int n = 1; n < 513; n = n * 2) {
        System.out.println(n);
    }
    //System.out.println("Задача8");
    int salary = 29000;
    int total = 0;
    for (int v = 0; v < 12; v++) {
        total = total + salary;
        System.out.println(" Месяц " + v + " сумма накоплений равна " + total + " рублей");

    }
    //System.out.println("Задача9");
    int wages = 29000;
    int inAll = 0;
    for (int r = 0; r < 12; r++) {
        inAll = inAll + inAll / 100;
        inAll = inAll + wages;
        System.out.println(" Месяц " + r + " сумма накоплений равна " + inAll + " рублей");
    }
    //System.out.println("Задача10");
    for (int f = 2; f <=10; f ++) {
        System.out.println("2* " + f + " = " + (2 * f));
    }
}




