package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais03 {
    public static void main(String[] args) {
        //Doar se salario > 5000
        double salario = 2500;
        // String mensagemDoar = "Eu vou doar 500 pro DevDojo";
        // String mensagemNaoDoar = "Ainda não tenho condições, mas vou ter!";
        //String resultado = salario > 5000 ? mensagemDoar : mensagemNaoDoar;
        String resultado = salario > 5000 ? "Eu vou doar 500 pro DevDojo" : "Ainda não tenho condições, mas vou ter";
        // Pode substituir as variáveis declaradas de doar.
        //if (salario > 5000){
        //    resultado = mensagemDoar;
        //}else{
        //    resultado = mensagemNaoDoar;


        System.out.println(resultado);
        System.out.println("Vitor Mendes");

    }


}