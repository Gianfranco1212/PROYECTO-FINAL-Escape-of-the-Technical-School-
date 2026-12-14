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

public class MecanismosMapa {

    private MecanismoAscensores mecanismoAscensores;
    private MecanismoPuertas mecanismoPuertas;
    private MecanismoPuertaFinal mecanismoPuertaFinal;

    private Rectangle botonVentilador;
    private Rectangle rectVentilador;
    private Rectangle ventiladorFinal;
    private Rectangle zonaVentilador;

    private Rectangle botonLaser;
    private Rectangle laser1;
    private Rectangle laser2;
    private MapLayer capaLaseres;
    private boolean laseresActivos;

    public MecanismosMapa(TiledMap mapa) {
        mecanismoAscensores = new MecanismoAscensores(mapa);
        mecanismoPuertas = new MecanismoPuertas(mapa);
        mecanismoPuertaFinal = new MecanismoPuertaFinal(mapa);
        laseresActivos = true;
        cargarExtras(mapa);
    }

    private void cargarExtras(TiledMap mapa) {
        capaLaseres = mapa.getLayers().get("laseres");
        if (capaLaseres != null) {
            capaLaseres.setVisible(true);
        }

        MapLayer capa = mapa.getLayers().get("Mecanismos");
        if (capa == null) {
            return;
        }

        for (MapObject objeto : capa.getObjects()) {
            if (!(objeto instanceof RectangleMapObject) || objeto.getName() == null) {
                continue;
            }

            String nombre = objeto.getName();
            Rectangle rect = ((RectangleMapObject) objeto).getRectangle();

            if (nombre.equals("boton_ventilador")) {
                botonVentilador = new Rectangle(rect);
            } else if (nombre.equals("ventilador")) {
                rectVentilador = new Rectangle(rect);
            } else if (nombre.equals("ventilador_final")) {
                ventiladorFinal = new Rectangle(rect);
            } else if (nombre.equals("boton_laser")) {
                botonLaser = new Rectangle(rect);
            } else if (nombre.equals("laser rojo 1")) {
                laser1 = new Rectangle(rect);
            } else if (nombre.equals("laser rojo 2")) {
                laser2 = new Rectangle(rect);
            }
        }

        if (rectVentilador != null) {
            float yBase = rectVentilador.y;
            float yTope = (ventiladorFinal != null)
                ? (ventiladorFinal.y + ventiladorFinal.height)
                : 640f;

            zonaVentilador = new Rectangle(
                rectVentilador.x,
                yBase,
                rectVentilador.width,
                Math.max(yTope - yBase, rectVentilador.height)
            );
        }
    }

    public void actualizar(Personaje azn, Personaje gian, float delta) {
        mecanismoAscensores.actualizar(azn, gian, delta);
        mecanismoPuertas.actualizar(azn, gian, delta);
        actualizarVentilador(azn, gian);
        actualizarBotonLaser(azn, gian);
    }

    private void actualizarBotonLaser(Personaje azn, Personaje gian) {
        if (!laseresActivos || botonLaser == null) {
            return;
        }

        if (estaPisando(azn, botonLaser) || estaPisando(gian, botonLaser)) {
            laseresActivos = false;
            if (capaLaseres != null) {
                capaLaseres.setVisible(false);
            }
        }
    }

    private void actualizarVentilador(Personaje azn, Personaje gian) {
        if (botonVentilador == null || zonaVentilador == null) {
            return;
        }

        boolean pulsado = estaPisando(azn, botonVentilador) || estaPisando(gian, botonVentilador);
        if (pulsado) {
            impulsarSiCorresponde(azn);
            impulsarSiCorresponde(gian);
        }
    }

    private void impulsarSiCorresponde(Personaje personaje) {
        Rectangle hitbox = personaje.getHitbox();
        if (!hitbox.overlaps(zonaVentilador)) {
            return;
        }

        // Si ya alcanzó la altura de ventilador_final, lo sostiene suavemente sin pasarse del tope
        if (ventiladorFinal != null && hitbox.y >= ventiladorFinal.y) {
            personaje.impulsar(60f);
        } else {
            personaje.impulsar(450f);
        }
    }

    public boolean tocoLaser(Personaje azn, Personaje gian) {
        if (!laseresActivos) {
            return false;
        }

        if (laser1 != null) {
            if (azn.getHitbox().overlaps(laser1) || gian.getHitbox().overlaps(laser1)) {
                return true;
            }
        }
        if (laser2 != null) {
            if (azn.getHitbox().overlaps(laser2) || gian.getHitbox().overlaps(laser2)) {
                return true;
            }
        }
        return false;
    }

    private boolean estaPisando(Personaje personaje, Rectangle boton) {
        Rectangle jugador = personaje.getHitbox();
        boolean horizontal =
            jugador.x + jugador.width > boton.x &&
            jugador.x < boton.x + boton.width;

        return horizontal && Math.abs(jugador.y - (boton.y + boton.height)) <= 12f;
    }

    public void actualizarPuertaFinal(HUD hud) {
        mecanismoPuertaFinal.actualizar(hud);
    }

    public boolean nivelCompletado(Personaje azn, Personaje gian, HUD hud) {
        return mecanismoPuertaFinal.nivelCompletado(azn, gian, hud);
    }

    public boolean colisionaConPuerta(Rectangle jugador) {
        if (mecanismoPuertas.colisionaConPuerta(jugador)) {
            return true;
        }
        if (mecanismoPuertaFinal.colisionaConPuerta(jugador)) {
            return true;
        }
        return false;
    }

    public void dibujarPuertaFinal(SpriteBatch batch, OrthographicCamera camera) {
        mecanismoPuertaFinal.dibujar(batch, camera);
    }

    public Rectangle getHitboxAscensorIzquierdo() {
        return mecanismoAscensores.getHitboxAscensorIzquierdo();
    }

    public Rectangle getHitboxAscensorDerecho() {
        return mecanismoAscensores.getHitboxAscensorDerecho();
    }

    public void dispose() {
        mecanismoPuertaFinal.dispose();
    }
}