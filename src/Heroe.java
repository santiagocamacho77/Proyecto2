public class Heroe {

    private String id;
    private String nombre;
    private String superpoder;
    private String mision;
    private int nivelDificultad;
    private double pagoMensual;


    public Heroe(String id, String nombre, String superpoder, String mision, int nivelDificultad, double pagoMensual) {
        this.id = id;
        this.nombre = nombre;
        this.superpoder = superpoder;
        this.mision = mision;
        this.nivelDificultad = nivelDificultad;
        this.pagoMensual = pagoMensual;
    }


    public String getId() { return id; }


    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getSuperpoder() { return superpoder; }
    public void setSuperpoder(String superpoder) { this.superpoder = superpoder; }

    public String getMision() { return mision; }
    public void setMision(String mision) { this.mision = mision; }

    public int getNivelDificultad() { return nivelDificultad; }
    public void setNivelDificultad(int nivelDificultad) { this.nivelDificultad = nivelDificultad; }

    public double getPagoMensual() { return pagoMensual; }
    public void setPagoMensual(double pagoMensual) { this.pagoMensual = pagoMensual; }




    public double calcularPagoAnual() {
        return this.pagoMensual * 12;
    }


    public double calcularAporteFondo() {
        return this.pagoMensual * 0.10;
    }


    public double calcularImpuestoAnual() {
        double anual = calcularPagoAnual();
        double impuesto = 0.0;

        if (anual <= 60000) {
            impuesto = 0.0;
        } else if (anual > 60000 && anual <= 120000) {

            impuesto = (anual - 60000) * 0.12;
        } else if (anual > 120000 && anual <= 240000) {

            impuesto = (anual - 120000) * 0.25;
        } else if (anual > 240000) {

            impuesto = (anual - 240000) * 0.35;
        }

        return impuesto;
    }


    public double calcularPagoNetoMensual() {
        double aporteMensual = calcularAporteFondo();
        double impuestoMensual = calcularImpuestoAnual() / 12;
        return this.pagoMensual - aporteMensual - impuestoMensual;
    }


    @Override
    public String toString() {
        return nombre + " (ID: " + id + ")";
    }
}