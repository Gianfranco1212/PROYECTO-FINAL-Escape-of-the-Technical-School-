package menus;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;

public class MenuSeleccionNivel {

    public enum Accion {
        NINGUNA,
        VOLVER,
        NIVEL_1_CANTINA,
        NIVEL_2_LABORATORIO,
        NIVEL_3_ESCENARIO,
        VER_CONTROLES
    }

    private Texture imagen;
    private Rectangle botonVolver;
    private Rectangle botonCantina;
    private Rectangle botonLaboratorio;
    private Rectangle botonEscenario;
    private Rectangle botonControles;

    public MenuSeleccionNivel() {
        imagen = new Texture("menus/menu_niveles.png");

        botonVolver = new Rectangle(27, 551, 165, 58);
        botonCantina = new Rectangle(244, 369, 472, 118);
        botonLaboratorio = new Rectangle(244, 245, 472, 118);
        botonEscenario = new Rectangle(244, 122, 472, 118);
        botonControles = new Rectangle(284, 42, 392, 65);
    }

    public void dibujar(SpriteBatch batch, OrthographicCamera camera) {
        batch.setProjectionMatrix(camera.combined);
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

        if (botonVolver.contains(mouse)) return Accion.VOLVER;
        if (botonCantina.contains(mouse)) return Accion.NIVEL_1_CANTINA;
        if (botonLaboratorio.contains(mouse)) return Accion.NIVEL_2_LABORATORIO;
        if (botonEscenario.contains(mouse)) return Accion.NIVEL_3_ESCENARIO;
        if (botonControles.contains(mouse)) return Accion.VER_CONTROLES;

        return Accion.NINGUNA;
    }

    public void dispose() {
        imagen.dispose();
    }
}