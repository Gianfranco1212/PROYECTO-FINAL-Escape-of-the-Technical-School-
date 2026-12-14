package menus;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;

public class MenuInicio {

    private Texture imagenMenu;
    private boolean activo;

    private Rectangle botonJugar;
    private Rectangle botonSalir;
    private Rectangle botonAjustes;
    private Rectangle botonCreditos;

    public enum Accion {
        NINGUNA,
        JUGAR,
        AJUSTES,
        SALIR,
        CREDITOS
    }

    public MenuInicio() {
        imagenMenu = new Texture("menus/menuInicio.jpeg");
        activo = true;

        botonJugar = new Rectangle(351, 275, 258, 56);
        botonSalir = new Rectangle(351, 198, 258, 56);
        botonAjustes = new Rectangle(351, 121, 258, 56);
        botonCreditos = new Rectangle(351, 44, 258, 56);
    }

    public void dibujar(SpriteBatch batch, OrthographicCamera camera) {
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(imagenMenu, 0, 0, 960, 640);
        batch.end();
    }

    public Accion procesarClick(Viewport viewport) {
        if (!Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            return Accion.NINGUNA;
        }

        Vector2 mouse = new Vector2(Gdx.input.getX(), Gdx.input.getY());
        viewport.unproject(mouse);

        if (botonJugar.contains(mouse)) return Accion.JUGAR;
        if (botonSalir.contains(mouse)) return Accion.SALIR;
        if (botonAjustes.contains(mouse)) return Accion.AJUSTES;
        if (botonCreditos.contains(mouse)) return Accion.CREDITOS;

        return Accion.NINGUNA;
    }

    public boolean estaActivo() {
        return activo;
    }

    public void cerrar() {
        activo = false;
    }

    public void abrir() {
        activo = true;
    }

    public void dispose() {
        imagenMenu.dispose();
    }
}