import static java.lang.IO.*;
void main() {
    println("digite seu consumo mensalem m3:");
    float c = Float.parseFloat(readln());
    if (c <= 10) {
        println("conta: 22,38R$  ");

    }
    else if (c <= 20) {
        double cs = c * 3.50;
        println("conta" + cs + "R$" );
    }
    else if (c <= 50) {
        double cs = c * 8.75;
        println("conta" + cs + "R$" );
    }
    else {
        double cs = c * 9.64 ;
        println("conta" + cs + "R$" );
    }
}