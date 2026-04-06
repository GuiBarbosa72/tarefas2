import static java.lang.IO.*;
void main() {
    println("Digite seu salario em R$");
    double s = Double.parseDouble(readln());
    double inss= s * 0.05;
    if (s <= 2500){
        double irrf = s * 0.075;
        double d = irrf + inss ;
        println("desconto no salario:" + d);
    }
    else if (s <= 3500) {
        double irrf = s * 0.15;
        double d = irrf + inss;
        println("desconto:" + d);
    }
    else if (s <= 4500 ) {
        double irrf = s * 0.225;
        double d = irrf + inss;
        println("desconto:" + d);
    }
    else{
        double irrf = s *  0.275;
        double d = irrf + inss;
        println("desconto:" + d);
    }

}