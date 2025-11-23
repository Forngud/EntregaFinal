package api.monedas.dominio;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "ValorMoneda")
public class ValorMoneda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "IdMoneda", referencedColumnName = "Id", nullable = false)
    private Moneda moneda;

    @Column(name = "Fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "Valor", nullable = false)
    private double valor;

    public ValorMoneda() {}

    public ValorMoneda(int id, Moneda moneda, LocalDate fecha, double valor) {
        this.id = id;
        this.moneda = moneda;
        this.fecha = fecha;
        this.valor = valor;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Moneda getMoneda() { return moneda; }
    public void setMoneda(Moneda moneda) { this.moneda = moneda; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
}
