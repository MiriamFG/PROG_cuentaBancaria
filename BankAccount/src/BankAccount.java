public class BankAccount {
    //atributos
    private double saldo;


    //getter, setter, constructor

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //la cuenta tiene que empezar en 0 = REQUISITO
    //constructores: instrucciones de como se inicializa los valores de la clase, el constructor crea el objeto.

    public BankAccount(){
        this.saldo = 0;
    }

    //funciones

    public double ingresarDinero(double dinero){
        this.saldo = this.saldo + dinero; //calculo valor
        return this.saldo; //devuelvo valor

        //return this.saldo + dinero; no fuciona porque no guarda en memoria el dato almacenado.No actualizamos el número final

    }

    /**
     * No se puede quedar la cuenta en negativo.
     * Si se intenta retirar más dinero del disponible, devuelve -1
     * @param dinero
     * @return
     */
    public double retirarDinero(double dinero){
        if(this.saldo - dinero >= 0){ //operar no modifica los valores
            this.saldo = this.saldo - dinero; //asignar sí modifica los valores
            return this.saldo;
        }else{
            return -1; //cuando el main le llega -1, sabe que has hecho una operación imposible.
        }
    }
}
