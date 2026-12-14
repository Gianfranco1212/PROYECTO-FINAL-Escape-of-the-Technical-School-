package personaje;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

import mapa.Mapa;
import principal.Audio;
import principal.Entrada;

public abstract class Personaje {

    protected Texture spriteSheet;

    protected TextureRegion idle;
    protected TextureRegion caminarIzquierda1;
    protected TextureRegion caminarIzquierda2;
    protected TextureRegion caminarDerecha1;
    protected TextureRegion caminarDerecha2;
    protected TextureRegion salto1;
    protected TextureRegion salto2;
    protected TextureRegion salto3;
    protected TextureRegion salto4;
    protected TextureRegion frameActual;

    protected float x;
    protected float y;
    protected float ancho;
    protected float alto;

    private float xInicial;
    private float yInicial;

    protected float velocidad;
    protected float velocidadY;
    protected float gravedad;
    protected float fuerzaSalto;

    protected boolean enElSuelo;
    protected float stateTime;

    protected Rectangle hitbox;
    protected Mapa mapa;

    protected int teclaIzquierda;
    protected int teclaDerecha;
    protected int teclaSalto;

    protected Audio audio;
    protected int numeroJugador;

    protected final float ANCHO_PANTALLA = 960;
    protected final float ALTO_PANTALLA = 640;

    private MovimientoPersonaje movimiento;
    private AnimacionPersonaje animacion;

    public Personaje(
        Mapa mapa,
        String rutaSprite,
        float xInicial,
        float yInicial,
        float velocidad,
        float fuerzaSalto,
        int teclaIzquierda,
        int teclaDerecha,
        int teclaSalto,
        Audio audio,
        int numeroJugador
    ) {
        this.mapa = mapa;
        this.audio = audio;
        this.numeroJugador = numeroJugador;

        spriteSheet = new Texture(rutaSprite);

        ancho = mapa.getAnchoTile();
        alto = mapa.getAltoTile() * 2;

        this.xInicial = xInicial;
        this.yInicial = yInicial;
        x = xInicial;
        y = yInicial;

        this.velocidad = velocidad;
        velocidadY = 0;
        gravedad = -900f;
        this.fuerzaSalto = fuerzaSalto;

        this.teclaIzquierda = teclaIzquierda;
        this.teclaDerecha = teclaDerecha;
        this.teclaSalto = teclaSalto;

        enElSuelo = false;
        stateTime = 0;

        hitbox = new Rectangle(x, y, ancho, alto);
        movimiento = new MovimientoPersonaje(this);
        animacion = new AnimacionPersonaje(this);
    }

    protected abstract void crearSprites();

    public void actualizar(Entrada entrada, Personaje otroPersonaje) {
        float delta = Math.min(Gdx.graphics.getDeltaTime(), 1f / 30f);
        movimiento.actualizar(entrada, otroPersonaje, delta);
        frameActual = obtenerFrame(entrada);
    }

    protected TextureRegion obtenerFrame(Entrada entrada) {
        return animacion.obtenerFrame(entrada);
    }

    public void dibujar(SpriteBatch batch, OrthographicCamera camera) {
        batch.setProjectionMatrix(camera.combined);
        batch.enableBlending();
        batch.begin();

        float offsetY = (this instanceof Gian) ? -3f : 0;
        batch.draw(frameActual, x, y + offsetY, ancho, alto);

        batch.end();
    }

    public void moverConAscensor(float movimientoY) {
        movimiento.moverConAscensor(movimientoY);
    }

    public void impulsar(float fuerzaY) {
        velocidadY = fuerzaY;
        enElSuelo = false;
    }

    public void volverAlInicio() {
        x = xInicial;
        y = yInicial;
        velocidadY = 0;
        hitbox.setPosition(x, y);
    }

    public Rectangle getHitbox() {
        return hitbox;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getAncho() {
        return ancho;
    }

    public float getAlto() {
        return alto;
    }

    public void dispose() {
        audio.detenerPasos(numeroJugador);
        spriteSheet.dispose();
    }
}