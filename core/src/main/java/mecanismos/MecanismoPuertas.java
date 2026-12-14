package mecanismos;

import java.util.ArrayList;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;

import objetos.Puerta;
import personaje.Personaje;

public class MecanismoPuertas {

    private static class ParPuertaBoton {
        Rectangle boton;
        Puerta puerta;
        boolean estabaPulsado;

        ParPuertaBoton(Rectangle boton, Puerta puerta) {
            this.boton = boton;
            this.puerta = puerta;
            this.estabaPulsado = false;
        }
    }

    private ArrayList<ParPuertaBoton> pares = new ArrayList<>();

    public MecanismoPuertas(TiledMap mapa) {
        cargar(mapa);
    }

    private void cargar(TiledMap mapa) {
        MapLayer capa = mapa.getLayers().get("Mecanismos");
        if (capa == null) {
            return;
        }

        String[][] definiciones = {
            {"boton_azul", "puerta_azul_hitbox", "puerta_azul", "1", "true"},
            {"boton_rojo", "puerta_roja_hitbox", "puerta_roja", "1", "true"},
            {"boton_negro_rosa", "puerta_negra_rosa", "puerta_negra_rosa", "1", "true"},
            {"boton_azul_amarillo", "puerta_azul_amarilla", "puerta_azul_amarilla", "-1", "true"},
            {"boton_azul_azul", "puerta_azul_azul", "puerta_azul_azul", "1", "true"},
            {"boton_verde_azul", "puerta_azul_verde", "puerta_azul_verde", "1", "true"},
            {"boton_amarillo_rojo", "puerta_roja_amarilla", "puerta_roja_amarilla", "1", "true"},
            {"boton_verde_rosa", "puerta_verde_rosa", "puerta_verde_rosa", "1", "true"}
        };

        for (String[] def : definiciones) {
            Rectangle rectBoton = buscarRectangulo(capa, def[0]);
            Rectangle rectPuerta = buscarRectangulo(capa, def[1]);
            TiledMapTileLayer capaPuerta = (TiledMapTileLayer) mapa.getLayers().get(def[2]);
            int direccionY = Integer.parseInt(def[3]);
            boolean temporal = Boolean.parseBoolean(def[4]);

            if (rectBoton != null && rectPuerta != null && capaPuerta != null) {
                pares.add(new ParPuertaBoton(rectBoton, new Puerta(capaPuerta, rectPuerta, direccionY, temporal)));
            }
        }
    }

    private Rectangle buscarRectangulo(MapLayer capa, String nombreBuscado) {
        for (MapObject objeto : capa.getObjects()) {
            if (objeto instanceof RectangleMapObject && nombreBuscado.equals(objeto.getName())) {
                return new Rectangle(((RectangleMapObject) objeto).getRectangle());
            }
        }
        return null;
    }

    public void actualizar(Personaje azn, Personaje gian, float delta) {
        for (ParPuertaBoton par : pares) {
            boolean pulsado = estaPisando(azn, par.boton) || estaPisando(gian, par.boton);
            if (pulsado && !par.estabaPulsado) {
                par.puerta.activar();
            }
            par.estabaPulsado = pulsado;
            par.puerta.actualizar(delta, pulsado);
        }
    }

    private boolean estaPisando(Personaje personaje, Rectangle boton) {
        Rectangle jugador = personaje.getHitbox();
        boolean horizontal =
            jugador.x + jugador.width > boton.x &&
            jugador.x < boton.x + boton.width;

        return horizontal && Math.abs(jugador.y - (boton.y + boton.height)) <= 12f;
    }

    public boolean colisionaConPuerta(Rectangle jugador) {
        for (ParPuertaBoton par : pares) {
            if (par.puerta.bloqueaPaso() && jugador.overlaps(par.puerta.getHitbox())) {
                return true;
            }
        }
        return false;
    }
}