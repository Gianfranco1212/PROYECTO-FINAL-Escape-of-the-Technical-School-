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

    private int estado;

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
        this.estado = 0;
    }

    public void activar() {
        if (estado == 0) {
            tiempoAbierta = 0f;
            estado = 1;
        }
    }

    public void actualizar(float delta) {
        actualizar(delta, false);
    }

    public void actualizar(float delta, boolean botonPulsado) {
        if (estado == 1) { 
            desplazamientoActual += velocidad * delta;
            if (desplazamientoActual >= desplazamientoMaximo) {
                desplazamientoActual = desplazamientoMaximo;
                tiempoAbierta = 0f;
                estado = 2; 
            }
            aplicarDesplazamiento();

        } else if (estado == 2 && temporal) { 
            tiempoAbierta += delta;
            if (tiempoAbierta >= DURACION_ABIERTA) {
                tiempoAbierta = 0f;
                estado = 3;
            }

        } else if (estado == 3 && temporal) { 
            desplazamientoActual -= velocidad * delta;
            if (desplazamientoActual <= 0f) {
                desplazamientoActual = 0f;
                estado = 0;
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
        return estado == 0;
    }

    public boolean bloqueaPaso() {
        return estado != 2;
    }

    public Rectangle getHitbox() {
        return hitbox;
    }
}