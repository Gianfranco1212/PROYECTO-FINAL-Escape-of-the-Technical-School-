package menus;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;

public class MenuDerrota {

    public enum Accion {
        NINGUNA,
        MENU_INICIO,
        REINICIAR_NIVEL
    }

    private Texture imagen;
    private Rectangle botonMenuInicio;
    private Rectangle botonReiniciar;

    public MenuDerrota() {
        imagen = new Texture("menus/menu_derrota.png");

        botonMenuInicio = new Rectangle(211, 218, 538, 92);
        botonReiniciar = new Rectangle(211, 108, 538, 92);
    }

    public void dibujar(SpriteBatch batch, OrthographicCamera camera) {
        batch.setProjectionMatrix(camera.combined);
        batch.enableBlending();
        batch.begin();
        batch.draw(imagen, 0, 0, 960, 640);
        batch.end();
    }

    public Accion procesarClick(Viewport viewport) {
        if (!Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            return Accion.NINGUNA;
        }

        Vector2 mouse = new Vector2(Gdx.input.getX(), Gdx.input.getY());
        viewport.unproject(mouse);

        if (botonMenuInicio.contains(mouse)) {
            return Accion.MENU_INICIO;
        }
        if (botonReiniciar.contains(mouse)) {
            return Accion.REINICIAR_NIVEL;
        }

        return Accion.NINGUNA;
    }

    public void dispose() {
        imagen.dispose();
    }
}