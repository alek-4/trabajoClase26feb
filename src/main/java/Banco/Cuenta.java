package Banco;

public class Cuenta {

    private double saldo;

    public Cuenta(double saldo){

        this.saldo = saldo;

    }

    public Cuenta() {

    }

    public double getSaldo() {

        return saldo;

    }

    public void setSaldo(double saldo) {

        this.saldo = saldo;

    }

    @Override
    public String toString() {

        return String.valueOf(saldo);

    }
}
