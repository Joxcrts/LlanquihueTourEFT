package model;

import utils.RutInvalidoException;

public class Rut {

    private String numero;
    private String digitoVerificador;

    public Rut(String numero, String digitoVerificador) throws RutInvalidoException {
        if (numero == null || numero.length() < 7) {
            throw new RutInvalidoException("El RUT ingresado no es válido: " + numero);
        }
        this.numero = numero;
        this.digitoVerificador = digitoVerificador;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDigitoVerificador() {
        return digitoVerificador;
    }

    public void setDigitoVerificador(String digitoVerificador) {
        this.digitoVerificador = digitoVerificador;
    }

    @Override
    public String toString() {
        return numero + "-" + digitoVerificador;
    }
}