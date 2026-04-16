public class Asiento {

    private int fila;
    private int numero;
    private EstadoAsiento estado;
    private TipoAsiento tipo;
    private Sala sala;

    public Asiento() {
    }

    public int getFila() {
        return this.fila;
    }

    public void setFila(int fila) {
        this.fila = fila;
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public EstadoAsiento getEstado() {
        return this.estado;
    }

    public void setEstado(EstadoAsiento estado) {
        this.estado = estado;
    }

    public TipoAsiento getTipo() {
        return this.tipo;
    }

    public void setTipo(TipoAsiento tipo) {
        this.tipo = tipo;
    }

    public Sala getSala() {
        return this.sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public void reservar() {
        // TODO Auto-generated method stub
    }

    public void preReservar() {
        // TODO Auto-generated method stub
    }

    public void confirmarReserva() {
        // TODO Auto-generated method stub
    }

    public void cancelarReserva() {
        // TODO Auto-generated method stub
    }

}
