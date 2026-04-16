import java.util.Date;
import java.util.List;

public class Excavacion {

    private Date fechaInicio;
    private Date fechaFin;
    private SitioArqueologico sitio;
    private List<Objeto> objetos;

    public Excavacion() {
    }

    public Date getFechaInicio() {
        return this.fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return this.fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public SitioArqueologico getSitio() {
        return this.sitio;
    }

    public void setSitio(SitioArqueologico sitio) {
        this.sitio = sitio;
    }

    public List<Objeto> getObjetos() {
        return this.objetos;
    }

    public void setObjetos(List<Objeto> objetos) {
        this.objetos = objetos;
    }

}
