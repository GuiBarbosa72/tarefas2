import static java.lang.IO.*;
void main() {
    println("Digite um número de 1 a 7");
    String dia = readln();
    if (dia.equals("1")){
        println("domingo");
    } else if (dia.equals("2")) {
        println("segunda");
    }
    else if (dia.equals("3")) {
        println("terça");
    }
    else if (dia.equals("4")) {
        println("quarta");
    }
    else if (dia.equals("5")) {
        println("quinta");
    }
    else if (dia.equals("6")) {
        println("sexta");
    }
    else if (dia.equals("7")) {
        println("sabado");
    }
    else {
        println("inválido");
    }
}