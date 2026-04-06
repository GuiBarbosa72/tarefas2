import static java.lang.IO.*;
void main() {
    println("1 - opção 1");
    println("2 - opção 2");
    println("3 - opção 3");
    println("4 - sair");
    println("digite um número de 1 a 4 ");
    String valor = readln();
    if (valor.equals("1")) {
        println("voce escolheu a opção 1");
    } else if (valor.equals("2")) {
        println("voce selecionou a opção 2");
    }
    else if (valor.equals("3")) {
        println("voce escolheu a opção 3");
    }
    else if (valor.equals("4")) {
        println("voce escolheu sair");
    }
    else{
        println("valor invalido");
    }
    println("fim do programa");
}