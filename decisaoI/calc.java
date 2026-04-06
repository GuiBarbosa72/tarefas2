import static java.lang.IO.*;
void main() {
    println("1 - adicao\n2- subtração\n3 - multiplicação\n4 - divisão\n5 - potenciação \n6 - raiz");
    println("insira o primeiro número");
    float n1 = Float.parseFloat(readln());
    println("insira o segundo número");
    float n2 = Float.parseFloat(readln());
    println("digite a operação: ");
    String op = readln();
    if (op.equals("1")){
        float s = n1 + n2;
        println(s);
    }
    else if (op.equals("2")) {
        float su = n1 - n2;
        println(su);
    }
    else if (op.equals("3")) {
        float m = n1 * n2;
        println(m);
    }
    else if (op.equals("4")) {
        float d = n1 / n2;
        println(d);
    }
    else if (op.equals("5")) {
        double p = Math.pow(n1 , n2 );
        println(p);
    }
    else if (op.equals("6")) {
        float s2 = n1 + n2;
        double raiz = Math.sqrt(s2);
        println(raiz);
    }

}
