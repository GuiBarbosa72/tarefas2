import static java.lang.IO.*;
void main() {
    println("digite seu consumo mensal em m³:");
    float c = Float.parseFloat(readln());
    if (c <= 10) {
        println("a sua conta: 44.95R$  ");
    }
    else if (c <= 20) {
        double cs = c * 8.75;
        println("conta:" + cs + "R$" );
    }
    else if (c <= 50) {
        double cs = c * 16.76;
        println("conta:" + cs + "R$" );
    }
    else {
        double cs = c * 17.46 ;
        println("conta:" + cs + "R$" );
    }
}