import static java.lang.IO.*;
void main() {
    println("imforme a sua altura em metros");
    float altura = Float.parseFloat(readln());
    println("imforme o seu peso");
    float peso = Float.parseFloat(readln());
    double imc = peso / (Math.pow(altura, 2));
    if (imc < 16) {
        println(imc + "   magresa extrema");
    } else if (imc <= 17) {
        println(imc + "   magresa moderada");

    } else if (imc <=18.5) {
        println(imc + "   magresa moderada");
    }
    else if (imc <=25) {
        println(imc + "  saudavel");
    }
    else if (imc <=30) {
        println(imc + "  sobrepeso");
    }
    else if (imc <=35) {
        println(imc + "  obesidade grau 1");
    }

    else if (imc <=40) {
        println(imc + "  obesidade grau 2");
    }
    else {
        println(imc + "  obesidade grau 3");
    }
}