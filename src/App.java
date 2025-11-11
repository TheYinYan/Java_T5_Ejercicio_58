public class App {
    public static void main(String[] args) throws Exception {
        long num = Long.parseLong(System.console().readLine("Introduzca un número: "));
        double media = 0;
        long aux = num;
        int numDigito = 0;
        while (aux>0) {
            int digito = (int)aux%10;
            media+=digito;
            numDigito++;
            aux/=10;
        }
        media/=numDigito;
        System.out.printf("La media de sus dígitos es %.2f",media);
    }
}
