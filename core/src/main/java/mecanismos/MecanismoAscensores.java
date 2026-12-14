package mecanismos;

import java.util.ArrayList;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;

import objetos.Ascensor;
import personaje.Personaje;

public class MecanismoAscensores {

    private Rectangle botonAscensores;
    private ArrayList<Rectangle> botonesElevador = new ArrayList<>();

    private Ascensor ascensorIzquierdo;
    private Ascensor ascensorDerecho;

    private boolean botonEstabaPulsado;

    public MecanismoAscensores(TiledMap mapa) {
        cargar(mapa);
        botonEstabaPulsado = false;
    }

    private void cargar(TiledMap mapa) {
        MapLayer capa = mapa.getLayers().get("Mecanismos");
        if (capa == null) {
            return;
        }

        Rectangle hitboxIzq = null;
        Rectangle hitboxDer = null;
        Float destinoIzq = null;
        Float destinoDer = null;

        for (MapObject objeto : capa.getObjects()) {
            if (!(objeto instanceof RectangleMapObject)) {
                continue;
            }

            String nombre = objeto.getName();
            if (nombre == null) {
                continue;
            }

            Rectangle rect = ((RectangleMapObject) objeto).getRectangle();

            if (nombre.equals("boton_ascensores")) {
                botonAscensores = new Rectangle(rect);
            } else if (nombre.equals("boton_elevador")) {
                botonesElevador.add(new Rectangle(rect));
            } else if (nombre.equals("ascensor_izq_hitbox")) {
                hitboxIzq = new Rectangle(rect);
            } else if (nombre.equals("ascensor_der_hitbox") || nombre.equals("inicio_elevador")) {
                hitboxDer = new Rectangle(rect);
            } else if (nombre.equals("destino_ascensor_izq")) {
                destinoIzq = rect.y;
            } else if (nombre.equals("destino_ascensor_der") || nombre.equals("final_elevador")) {
                destinoDer = rect.y;
            }
        }

        TiledMapTileLayer capaAscensorIzq = (TiledMapTileLayer) mapa.getLayers().get("ascensor_izq");
        TiledMapTileLayer capaAscensorDer = (TiledMapTileLayer) mapa.getLayers().get("ascensor_der");

        if (capaAscensorIzq != null && hitboxIzq != null && destinoIzq != null) {
            ascensorIzquierdo = new Ascensor(capaAscensorIzq, hitboxIzq, destinoIzq);
        }
        if (capaAscensorDer != null && hitboxDer != null && destinoDer != null) {
            ascensorDerecho = new Ascensor(capaAscensorDer, hitboxDer, destinoDer);
        }
    }

    public void actualizar(Personaje azn, Personaje gian, float delta) {
        boolean pulsado = false;

        if (botonAscensores != null) {
            pulsado = azn.getHitbox().overlaps(botonAscensores) || gian.getHitbox().overlaps(botonAscensores);
        }

        for (Rectangle boton : botonesElevador) {
            if (estaPisando(azn, boton) || estaPisando(gian, boton)
                || azn.getHitbox().overlaps(boton) || gian.getHitbox().overlaps(boton)) {
                pulsado = true;
                break;
            }
        }

        if (pulsado && !botonEstabaPulsado) {
            if (ascensorIzquierdo != null && ascensorDerecho != null
                && ascensorIzquierdo.estaQuieto() && ascensorDerecho.estaQuieto()) {
                ascensorIzquierdo.activar();
                ascensorDerecho.activar();
            } else if (ascensorIzquierdo == null && ascensorDerecho != null && ascensorDerecho.estaQuieto()) {
                ascensorDerecho.activar();
            }
        }

        botonEstabaPulsado = pulsado;

        if (ascensorIzquierdo != null) {
            actualizarAscensor(ascensorIzquierdo, azn, gian, delta);
        }
        if (ascensorDerecho != null) {
            actualizarAscensor(ascensorDerecho, azn, gian, delta);
        }
    }

    private boolean estaPisando(Personaje personaje, Rectangle boton) {
        Rectangle jugador = personaje.getHitbox();
        boolean horizontal =
            jugador.x + jugador.width > boton.x &&
            jugador.x < boton.x + boton.width;

        return horizontal && Math.abs(jugador.y - (boton.y + boton.height)) <= 12f;
    }

    private void actualizarAscensor(Ascensor ascensor, Personaje azn, Personaje gian, float delta) {
        boolean aznArriba = estaSobreAscensor(azn, ascensor);
        boolean gianArriba = estaSobreAscensor(gian, ascensor);

        float movimiento = ascensor.actualizar(delta);

        if (aznArriba) {
            azn.moverConAscensor(movimiento);
        }
        if (gianArriba) {
            gian.moverConAscensor(movimiento);
        }
    }

    private boolean estaSobreAscensor(Personaje personaje, Ascensor ascensor) {
        Rectangle jugador = personaje.getHitbox();
        Rectangle plataforma = ascensor.getHitbox();

        boolean horizontal =
            jugador.x + jugador.width > plataforma.x &&
            jugador.x < plataforma.x + plataforma.width;

        float pies = jugador.y;
        float arriba = plataforma.y + plataforma.height;

        return horizontal && Math.abs(pies - arriba) <= 8f;
    }

    public Rectangle getHitboxAscensorIzquierdo() {
        return ascensorIzquierdo != null ? ascensorIzquierdo.getHitbox() : null;
    }

    public Rectangle getHitboxAscensorDerecho() {
        return ascensorDerecho != null ? ascensorDerecho.getHitbox() : null;
    }
}