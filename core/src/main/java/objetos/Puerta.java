package objetos;

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;

public class Puerta {

    private TiledMapTileLayer capa;
    private Rectangle hitbox;
    private float yInicial;
    private float desplazamientoActual;
    private float desplazamientoMaximo;
    private float velocidad;
    private int direccionY;
    private boolean temporal;

    private float tiempoAbierta;
    private final float DURACION_ABIERTA = 11.0f;

    private Estado estado;

    private enum Estado {
        CERRADA,
        ABRIENDO,
        ABIERTA,
        CERRANDO
    }

    public Puerta(TiledMapTileLayer capa, Rectangle hitbox) {
        this(capa, hitbox, 1, false);
    }

    public Puerta(TiledMapTileLayer capa, Rectangle hitbox, int direccionY) {
        this(capa, hitbox, direccionY, false);
    }

    public Puerta(TiledMapTileLayer capa, Rectangle hitbox, int direccionY, boolean temporal) {
        this.capa = capa;
        this.hitbox = new Rectangle(hitbox);
        this.yInicial = hitbox.y;
        this.desplazamientoActual = 0f;
        this.desplazamientoMaximo = Math.max(hitbox.height, 32f);
        this.velocidad = 220f;
        this.direccionY = direccionY;
        this.temporal = temporal;
        this.tiempoAbierta = 0f;
        this.estado = Estado.CERRADA;
    }

    public void activar() {
        if (estado == Estado.CERRADA) {
            tiempoAbierta = 0f;
            estado = Estado.ABRIENDO;
        }
    }

    public void actualizar(float delta) {
        actualizar(delta, false);
    }

    public void actualizar(float delta, boolean botonPulsado) {
        if (estado == Estado.ABRIENDO) {
            desplazamientoActual += velocidad * delta;
            if (desplazamientoActual >= desplazamientoMaximo) {
                desplazamientoActual = desplazamientoMaximo;
                tiempoAbierta = 0f;
                estado = Estado.ABIERTA;
            }
            aplicarDesplazamiento();

        } else if (estado == Estado.ABIERTA && temporal) {
            tiempoAbierta += delta;
            if (tiempoAbierta >= DURACION_ABIERTA) {
                tiempoAbierta = 0f;
                estado = Estado.CERRANDO;
            }

        } else if (estado == Estado.CERRANDO && temporal) {
            desplazamientoActual -= velocidad * delta;
            if (desplazamientoActual <= 0f) {
                desplazamientoActual = 0f;
                estado = Estado.CERRADA;
            }
            aplicarDesplazamiento();
        }
    }

    private void aplicarDesplazamiento() {
        float offset = desplazamientoActual * direccionY;
        capa.setOffsetY(-offset);
        hitbox.y = yInicial + offset;
    }

    public boolean estaCerrada() {
        return estado == Estado.CERRADA;
    }

    public boolean bloqueaPaso() {
        return estado != Estado.ABIERTA;
    }

    public Rectangle getHitbox() {
        return hitbox;
    }
}
