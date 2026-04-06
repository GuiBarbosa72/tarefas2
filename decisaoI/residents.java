import static java.lang.IO.*;
void main() {
    println("digite seu consumo mensal em m3:");
    float c = Float.parseFloat(readln());
    if (c <= 10) {
        println("conta: R$ 7,59 ");
    }
    else if (c <= 20) {
        double cs = c * 1.32;
        println("conta:" + cs + "R$" );
    }
    else if (c <= 30) {
        double cs = c * 4.64;

        println("conta:" + cs + "R$" );
    }
    else if (c <= 50) {
        double cs = c * 6.62;
        println("conta:" + cs + "R$" );
    }
    else {
        double cs = c * 9.64 ;
        println("conta:" + cs + "R$" );
    }
}