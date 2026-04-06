import static java.lang.IO.*;
void main() {
    println("insira o valor do lado A");
    float A = Float.parseFloat(readln());
    println("insira o valor do lado B");
    float B = Float.parseFloat(readln());
    println("insira o valor do lado C");
    float C = Float.parseFloat(readln());
    float AB = A + B;
    float AC = A + C;
    float BC = C + B;
    if (AB > C && AC > B && BC > A ){
        if (A == B && C == B && A == C ){
            println("equilatero");
        }
        else if (A == B || C == B || C == A) {
            println("isoceles");
        }
        else{
            println("escaleno ");
        }
    }
    else{
        println("impossivel de formar triangulo");
    }








}