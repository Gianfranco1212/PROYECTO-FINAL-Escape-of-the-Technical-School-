package principal;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import mapa.Mapa;
import menus.MenuAjustes;
import menus.MenuControles;
import menus.MenuCreditos;
import menus.MenuInicio;
import menus.MenuPausa;
import menus.MenuSeleccionNivel;
import menus.MenuVictoria;
import menus.MenuDerrota;
import personaje.Azn;
import personaje.Gian;
import personaje.Personaje;

public class ScapeTechnicalPrincipal extends ApplicationAdapter {

    private Mapa mapa;
    private Personaje azn;
    private Personaje gian;

    private MenuInicio menuInicio;
    private MenuSeleccionNivel menuSeleccionNivel;
    private MenuControles menuControles;
    private MenuCreditos menuCreditos;
    private MenuPausa menuPausa;
    private MenuAjustes menuAjustes;
    private MenuVictoria menuVictoria;
    private MenuDerrota menuDerrota;

    private Entrada entrada;
    private HUD hud;
    private Audio audio;

    private OrthographicCamera camera;
    private Viewport viewport;
    private SpriteBatch batch;

    private boolean pausado;
    private boolean enAjustes;
    private boolean enSeleccionNivel;
    private boolean enControles;
    private boolean enCreditos;
    private boolean victoria;
    private boolean derrota;
    
    private String rutaMapaActual = "mapas/MAPA NIVEL 1/NIVEL1_CANTINA.tmx";
    private String nombreNivelActual = "CANTINA";
    private int numeroNivelActual = 1;

    @Override
    public void create() {
        camera = new OrthographicCamera();
        viewport = new FitViewport(960, 640, camera);
        viewport.apply();

        camera.position.set(480, 320, 0);
        camera.update();

        batch = new SpriteBatch();
        entrada = new Entrada();
        audio = new Audio();

        menuInicio = new MenuInicio();
        menuSeleccionNivel = new MenuSeleccionNivel();
        menuControles = new MenuControles();
        menuCreditos = new MenuCreditos();
        menuPausa = new MenuPausa();
        menuAjustes = new MenuAjustes(audio);
        menuVictoria = new MenuVictoria();
        menuDerrota = new MenuDerrota();

        crearNivel();

        pausado = false;
        enAjustes = false;
        enSeleccionNivel = false;
        enControles = false;
        enCreditos = false;
        victoria = false;
        derrota = false;

        audio.reproducirMusicaMenu();
    }

    private void crearNivel() {
        mapa = new Mapa(rutaMapaActual);

        if (numeroNivelActual == 1) {
            azn = new Azn(mapa, audio, 335f, 92f);
            gian = new Gian(mapa, audio, 530f, 92f);
        } else if (numeroNivelActual == 2) {
            azn = new Azn(mapa, audio, 785f, 548f);
            gian = new Gian(mapa, audio, 895f, 548f);
        } else if (numeroNivelActual == 3) {
            azn = new Azn(mapa, audio, 48f, 65f);
            gian = new Gian(mapa, audio, 880f, 65f);
        }

        hud = new HUD();
        hud.setNombreNivel(nombreNivelActual);
        hud.resize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    private void destruirNivel() {
        audio.detenerTodosLosPasos();

        if (azn != null) azn.dispose();
        if (gian != null) gian.dispose();
        if (mapa != null) mapa.dispose();
        if (hud != null) hud.dispose();
    }

    private void reiniciarNivel() {
        audio.detenerTodosLosPasos();
        audio.detenerMusicaMenu();
        audio.detenerMusicaNivel();

        destruirNivel();
        crearNivel();

        pausado = false;
        enAjustes = false;
        victoria = false;
        derrota = false;
        audio.seleccionarMusicaNivel(numeroNivelActual);
        audio.reproducirMusicaNivel();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        viewport.apply();
        camera.update();

        if (victoria) {
            dibujarJuego();
            menuVictoria.dibujar(batch, camera);
            MenuVictoria.Accion accion = menuVictoria.procesarClick(viewport);

            if (accion == MenuVictoria.Accion.MENU_NIVELES) {
                victoria = false;
                enSeleccionNivel = true;
                audio.detenerTodosLosPasos();
                audio.detenerMusicaNivel();
                audio.reproducirMusicaMenu();
            } else if (accion == MenuVictoria.Accion.MENU_PRINCIPAL) {
                victoria = false;
                menuInicio.abrir();
                audio.detenerTodosLosPasos();
                audio.detenerMusicaNivel();
                audio.reproducirMusicaMenu();
            }
            return;
        }
        
        if (derrota) {
            dibujarJuego();
            menuDerrota.dibujar(batch, camera);
            MenuDerrota.Accion accion = menuDerrota.procesarClick(viewport);

            if (accion == MenuDerrota.Accion.REINICIAR_NIVEL) {
                reiniciarNivel();
            } else if (accion == MenuDerrota.Accion.MENU_INICIO) {
                derrota = false;
                menuInicio.abrir();
                audio.detenerTodosLosPasos();
                audio.detenerMusicaNivel();
                audio.reproducirMusicaMenu();
            }
            return;
        }

        if (enAjustes) {
            menuAjustes.dibujar(batch, camera);
            MenuAjustes.Accion accion = menuAjustes.actualizar(viewport);

            if (accion == MenuAjustes.Accion.VOLVER) {
                enAjustes = false;
                if (menuAjustes.getOrigen() == MenuAjustes.Origen.MENU_INICIO) {
                    menuInicio.abrir();
                } else {
                    pausado = true;
                }
            }
            return;
        }

        if (menuInicio.estaActivo()) {
            menuInicio.dibujar(batch, camera);
            MenuInicio.Accion accion = menuInicio.procesarClick(viewport);

            if (accion == MenuInicio.Accion.JUGAR) {
                menuInicio.cerrar();
                enSeleccionNivel = true;
            } else if (accion == MenuInicio.Accion.AJUSTES) {
                menuInicio.cerrar();
                enAjustes = true;
                menuAjustes.abrirDesde(MenuAjustes.Origen.MENU_INICIO);
            } else if (accion == MenuInicio.Accion.CREDITOS) {
                menuInicio.cerrar();
                enCreditos = true;
            } else if (accion == MenuInicio.Accion.SALIR) {
                Gdx.app.exit();
            }
            return;
        }

        if (enCreditos) {
            menuCreditos.dibujar(batch, camera);
            MenuCreditos.Accion accion = menuCreditos.procesarClick(viewport);

            if (accion == MenuCreditos.Accion.VOLVER) {
                enCreditos = false;
                menuInicio.abrir();
            }
            return;
        }

        if (enSeleccionNivel) {
            menuSeleccionNivel.dibujar(batch, camera);
            MenuSeleccionNivel.Accion accion = menuSeleccionNivel.procesarClick(viewport);

            if (accion == MenuSeleccionNivel.Accion.VOLVER) {
                enSeleccionNivel = false;
                menuInicio.abrir();
            } else if (accion == MenuSeleccionNivel.Accion.NIVEL_1_CANTINA) {
                rutaMapaActual = "mapas/MAPA NIVEL 1/NIVEL1_CANTINA.tmx";
                nombreNivelActual = "CANTINA";
                numeroNivelActual = 1;
                enSeleccionNivel = false;
                reiniciarNivel();
            } else if (accion == MenuSeleccionNivel.Accion.NIVEL_2_LABORATORIO) {
                rutaMapaActual = "mapas/MAPA NIVEL 2/NIVEL2_LABORATORIO.tmx";
                nombreNivelActual = "LABORATORIO A";
                numeroNivelActual = 2;
                enSeleccionNivel = false;
                reiniciarNivel();
            } else if (accion == MenuSeleccionNivel.Accion.NIVEL_3_ESCENARIO) {
                rutaMapaActual = "mapas/MAPA NIVEL 3/NIVEL3_ESCENARIO.tmx";
                nombreNivelActual = "ESCENARIO";
                numeroNivelActual = 3;
                enSeleccionNivel = false;
                reiniciarNivel();
            } else if (accion == MenuSeleccionNivel.Accion.VER_CONTROLES) {
                enSeleccionNivel = false;
                enControles = true;
            }
            return;
        }

        if (enControles) {
            menuControles.dibujar(batch, camera);
            MenuControles.Accion accion = menuControles.procesarClick(viewport);

            if (accion == MenuControles.Accion.VOLVER) {
                enControles = false;
                enSeleccionNivel = true;
            }
            return;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            pausado = !pausado;
            if (pausado) {
                audio.detenerTodosLosPasos();
                audio.pausarMusicaNivel();
            } else {
                audio.reproducirMusicaNivel();
            }
        }

        if (pausado) {
            dibujarJuego();
            menuPausa.dibujar(batch, camera);
            MenuPausa.Accion accion = menuPausa.procesarClick(viewport);

            if (accion == MenuPausa.Accion.REANUDAR) {
                pausado = false;
                audio.reproducirMusicaNivel();
            } else if (accion == MenuPausa.Accion.REINICIAR) {
                reiniciarNivel();
            } else if (accion == MenuPausa.Accion.AJUSTES) {
                pausado = false;
                enAjustes = true;
                menuAjustes.abrirDesde(MenuAjustes.Origen.MENU_PAUSA);
            } else if (accion == MenuPausa.Accion.MENU_PRINCIPAL) {
                pausado = false;
                menuInicio.abrir();
                audio.detenerTodosLosPasos();
                audio.detenerMusicaNivel();
                audio.reproducirMusicaMenu();
            }
            return;
        }

        azn.actualizar(entrada, gian);
        gian.actualizar(entrada, azn);

        float delta = Math.min(Gdx.graphics.getDeltaTime(), 1f / 30f);
        mapa.actualizarMecanismos(azn, gian, delta);
        
        if (mapa.tocoLaser(azn, gian)) {
            derrota = true;
            audio.detenerTodosLosPasos();
            audio.pausarMusicaNivel();
            dibujarJuego();
            menuDerrota.dibujar(batch, camera);
            return;
        }
        mapa.actualizarRecolectables(azn, gian, hud);
        mapa.actualizarPuertaFinal(hud);

        if (mapa.nivelCompletado(azn, gian, hud)) {
            menuVictoria.guardarResultado(hud.getTiempo(), hud.getMonedas());
            victoria = true;
            audio.detenerTodosLosPasos();
            audio.detenerMusicaNivel();
            dibujarJuego();
            menuVictoria.dibujar(batch, camera);
            return;
        }

        hud.actualizar();
        dibujarJuego();
    }

    private void dibujarJuego() {
        viewport.apply();
        camera.update();

        mapa.dibujar(camera);
        mapa.dibujarPuertaFinal(batch, camera);
        azn.dibujar(batch, camera);
        gian.dibujar(batch, camera);
        hud.dibujar(batch);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
        if (hud != null) {
            hud.resize(width, height);
        }
    }

    @Override
    public void dispose() {
        destruirNivel();
        menuInicio.dispose();
        menuSeleccionNivel.dispose();
        menuControles.dispose();
        menuCreditos.dispose();
        menuPausa.dispose();
        menuAjustes.dispose();
        menuVictoria.dispose();
        menuDerrota.dispose();
        audio.dispose();
        entrada.cerrarScanner();
        batch.dispose();
    }
}