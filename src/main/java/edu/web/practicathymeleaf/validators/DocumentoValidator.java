
package edu.web.practicathymeleaf.validators;

public class DocumentoValidator {

    private static final String LETRAS = "TRWAGMYFPDXBNJZSQVHLCKE";

    public boolean validarDocumento(String documento) {

        if (documento == null) {
            return false;
        }

        documento = documento.toUpperCase().trim();

        String numero;
        char letra;

        if (documento.matches("[0-9]{8}[A-Z]")) {
            numero = documento.substring(0, 8);
            letra = documento.charAt(8);

        } else if (documento.matches("[XYZ][0-9]{7}[A-Z]")) {

            char primeraLetra = documento.charAt(0);

            if (primeraLetra == 'X') {
                numero = "0" + documento.substring(1, 8);
            } else if (primeraLetra == 'Y') {
                numero = "1" + documento.substring(1, 8);
            } else {
                numero = "2" + documento.substring(1, 8);
            }

            letra = documento.charAt(8);

        } else {
            return false;
        }

        int numeroDocumento = Integer.parseInt(numero);
        char letraCalculada = LETRAS.charAt(numeroDocumento % 23);

        return letra == letraCalculada;
    }
}
