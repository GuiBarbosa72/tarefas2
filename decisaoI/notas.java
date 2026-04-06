import static java.lang.IO.*;
void main() {
    println("digite a primeira nota");
    float n1 = Float.parseFloat(readln());
    println("digite a segunda nota");
    float n2 = Float.parseFloat(readln());
    println("digite a terceira nota");
    float n3 = Float.parseFloat(readln());
    println("digite a nota 4");
    float n4 = Float.parseFloat(readln());
    float mf = (n1 + n2 + n3 + n4) / 4;
    if (mf <= 3.9) {
        println(n1);
        println(n2);
        println(n3);
        println(n4);
        println("media:" + mf);
        println("categoria: E");
        println("reprovado");
    } else if (mf <= 5.9) {
        println(n1);
        println(n2);
        println(n3);
        println(n4);
        println("media:" + mf);
        println("categoria: D");
        println("reprovado");
    } else if (mf <= 7.4) {
        println(n1);
        println(n2);
        println(n3);
        println(n4);
        println("sua media final foi:" + mf);
        println("categoria: C");
        println("voce esta aprovado");
    } else if (mf <= 8.9) {
        println(n1);
        println(n2);
        println(n3);
        println(n4);
        println("sua media final foi:" + mf);
        println("categoria: B");
        println("voce esta aprovado");
    }
    else  {
        println(n1);
        println(n2);
        println(n3);
        println(n4);
        println("sua media final foi:" + mf);
        println("categoria: A");
        println("voce esta aprovado");
    }
}