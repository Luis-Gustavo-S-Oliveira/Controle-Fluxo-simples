public class Contar {
    static void contar(int numero1, int numero2 ) throws ParametrosInvalidosException {
	    Boolean contagem = numero1 > numero2;
        try {
            
            if (contagem) {
                throw new ParametrosInvalidosException("O número inicial não pode ser maior que o número final.");
            }
        } catch (ParametrosInvalidosException e) {
            System.out.println(e.getMessage());
            
        }finally {
            if (contagem == false) {
            System.out.println(" Contagem iniciada.");
        }}

		  for (int i = 1; numero1 < numero2; i++, numero1++) {
        System.out.printf("imprimindo o número %d\n", i);

        }
	}
}
