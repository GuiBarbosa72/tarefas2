import static java.lang.IO.*;
void main() {
    println("digite o turno q vc estuda (M , T ou N ");
    String t = readln();
    if (t.equals("M")){
        println("bom dia");
    }
    else if (t.equals("T")) {
        println("boa tarde");
    }
    else if (t.equals("N")) {
        println("boa noite");
    }
    else{
        println("valor invalido");
    }
}