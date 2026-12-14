package mecanismos;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Rectangle;

import personaje.Personaje;
import principal.HUD;

public class MecanismoPuertaFinal {

    private Rectangle puertaFinal;
    private MapLayer capaCerrada;
    private MapLayer capaAbierta;
    private boolean abierta;

    public MecanismoPuertaFinal(TiledMap mapa) {
        abierta = false;
        cargar(mapa);
    }

    private void cargar(TiledMap mapa) {
        capaCerrada = buscarCapa(mapa, "puerta_final_cerrada", "puerta_final");
        capaAbierta = buscarCapa(mapa, "puerta_final_abierta");

        if (capaCerrada != null) {
            capaCerrada.setVisible(true);
        }
        if (capaAbierta != null) {
            capaAbierta.setVisible(false);
        }

        MapLayer capaMecanismos = mapa.getLayers().get("Mecanismos");
        if (capaMecanismos == null) {
            return;
        }

        for (MapObject objeto : capaMecanismos.getObjects()) {
            if (objeto instanceof RectangleMapObject && objeto.getName() != null) {
                String nombre = objeto.getName();
                if (nombre.equals("puerta_final") || nombre.equals("puerta_final_hitbox")) {
                    puertaFinal = new Rectangle(((RectangleMapObject) objeto).getRectangle());
                    break;
                }
            }
        }
    }

    private MapLayer buscarCapa(TiledMap mapa, String... nombres) {
        for (String nombre : nombres) {
            MapLayer capa = mapa.getLayers().get(nombre);
            if (capa != null) {
                return capa;
            }
        }
        return null;
    }

    public void actualizar(HUD hud) {
        if (!abierta && hud != null && hud.tieneLlave()) {
            abierta = true;
            if (capaCerrada != null) {
                capaCerrada.setVisible(false);
            }
            if (capaAbierta != null) {
                capaAbierta.setVisible(true);
            }
        }
    }

    public void dibujar(SpriteBatch batch, OrthographicCamera camera) {
    }

    public boolean colisionaConPuerta(Rectangle jugador) {
        return !abierta && puertaFinal != null && jugador.overlaps(puertaFinal);
    }

    public boolean nivelCompletado(Personaje azn, Personaje gian, HUD hud) {
        if (!abierta || puertaFinal == null || hud == null || !hud.tieneLlave()) {
            return false;
        }
        return azn.getHitbox().overlaps(puertaFinal) && gian.getHitbox().overlaps(puertaFinal);
    }

    public void dispose() {
    }
}