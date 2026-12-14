package menus;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;

public class MenuCreditos {

    public enum Accion {
        NINGUNA,
        VOLVER
    }

    private Texture imagen;
    private Rectangle botonVolver;

    public MenuCreditos() {
        imagen = new Texture("menus/menu_creditos.jpeg");

        botonVolver = new Rectangle(28, 557, 148, 52);
    }

    public void dibujar(SpriteBatch batch, OrthographicCamera camera) {
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        batch.draw(imagen, 0, 0, 960, 640);
        batch.end();
    }

    public Accion procesarClick(Viewport viewport) {
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            return Accion.VOLVER;
        }

        if (!Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            return Accion.NINGUNA;
        }

        Vector2 mouse = new Vector2(Gdx.input.getX(), Gdx.input.getY());
        viewport.unproject(mouse);

        if (botonVolver.contains(mouse)) {
            return Accion.VOLVER;
        }

        return Accion.NINGUNA;
    }

    public void dispose() {
        imagen.dispose();
    }
}