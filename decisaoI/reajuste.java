import static java.lang.IO.*;
void main() {
    println("digite seu salario");
    double s = Double.parseDouble(readln());
    if (s <= 1000) {
        double aum = s * 0.2;
        double reajuste = s + aum;
        println("salario antigo: R$" + s);
        println("aumento: 20%");
        println("aumento: R$" + aum);
        println("salario reajustado: R$" + reajuste);
    } else if (s <= 1700) {
        double aum = s * 0.15;
        double reajuste = s + aum;
        println("salario antigo: R$" + s);
        println("aumento: 15%");
        println("aumento: R$" + aum);
        println("salario reajustado: R$" + reajuste);
    } else if (s <= 2300) {
        double aum = s * 0.1;
        double reajuste = s + aum;
        println("salario antigo: R$" + s);
        println("aumento: 10%");
        println("aumento: R$" + aum);
        println("salario reajustado: R$" + reajuste);
    } else {
        double aum = s * 0.05;
        double reajuste = s + aum;
        println("salario antigo:    R$" + s);
        println("aumento: 5%");
        println("aumento:   R$" + aum);
        println("salario reajustado:    R$" + reajuste);
    }
}