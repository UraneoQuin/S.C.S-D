package Modelo.Identidades;

/**
 * Implementación del gestor de descuentos que maneja diferentes tipos de descuentos.
 */
public class ImplGestorDescuentos implements GestorDescuentos {
    private ValorDescuento descuentoActual;

    /**
     * Constructor que inicializa el gestor con un descuento base.
     */
    public ImplGestorDescuentos() {
        aplicarDescuentoBase();
    }

    @Override
    public void aplicarDescuentoBase() {
        this.descuentoActual = new DescuentoBase();
    }

    @Override
    public void aplicarDescuentoTemporada(String tipoTemporada) {
        Temporada temporada = new Temporada(descuentoActual);

        if (tipoTemporada.equals("BAJA")) {
            this.descuentoActual = temporada;
            this.descuentoActual = new ValorDescuento() {
                @Override
                public String getDescripcion() {
                    return temporada.getDescripcion();
                }

                @Override
                public float getPorcentaje() {
                    return temporada.porcentajeTemporadaB();
                }
            };
        } else if (tipoTemporada.equals("MEDIA")) {
            this.descuentoActual = temporada;
            this.descuentoActual = new ValorDescuento() {
                @Override
                public String getDescripcion() {
                    return temporada.getDescripcion();
                }
                @Override
                public float getPorcentaje() {
                    return temporada.porcentajeTemporadaM();
                }
            };
        } else if (tipoTemporada.equals("ALTA")) {
            this.descuentoActual = temporada;
            this.descuentoActual = new ValorDescuento() {
                @Override
                public String getDescripcion() {
                    return temporada.getDescripcion();
                }

                @Override
                public float getPorcentaje() {
                    return temporada.porcentajeTemporaA();
                }
            };
        }
    }

    @Override
    public void aplicarDescuentoVolumen(String tipoVolumen) {
        Volumen volumen = new Volumen(descuentoActual);

        if (tipoVolumen.equals("NORMAL")) {
            this.descuentoActual = volumen;
            this.descuentoActual = new ValorDescuento() {
                @Override
                public String getDescripcion() {
                    return volumen.getDescripcion();
                }
                @Override
                public float getPorcentaje() {
                    return volumen.porcentajeTNormal();
                }
            };
        } else if (tipoVolumen.equals("MEDIANO")) {
            this.descuentoActual = volumen;
            this.descuentoActual = new ValorDescuento() {
                @Override
                public String getDescripcion() {
                    return volumen.getDescripcion();
                }
                @Override
                public float getPorcentaje() {
                    return volumen.porcentajeTMediano();
                }
            };
        } else if (tipoVolumen.equals("GRANDE")) {
            this.descuentoActual = volumen;
            this.descuentoActual = new ValorDescuento() {
                @Override
                public String getDescripcion() {
                    return volumen.getDescripcion();
                }
                @Override
                public float getPorcentaje() {
                    return volumen.porcentajeTGrande();
                }
            };
        } else if (tipoVolumen.equals("MUY_GRANDE")) {
            this.descuentoActual = volumen;
            this.descuentoActual = new ValorDescuento() {
                @Override
                public String getDescripcion() {
                    return volumen.getDescripcion();
                }
                @Override
                public float getPorcentaje() {
                    return volumen.porcentajeTMGrande();
                }
            };
        }
    }

    @Override
    public ResultadoDescuento calcularDescuento(float precioBase) {
        float porcentajeDescuento = descuentoActual.getPorcentaje();
        float montoDescuento = precioBase * porcentajeDescuento;
        float precioFinal = precioBase - montoDescuento;

        return new ResultadoDescuento(
                precioBase,
                precioFinal,
                montoDescuento,
                descuentoActual.getDescripcion()
        );
    }

    @Override
    public void reiniciarDescuentos() {
        aplicarDescuentoBase();
    }
}
