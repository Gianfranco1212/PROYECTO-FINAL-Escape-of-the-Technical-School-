package principal;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.MathUtils;

public class Audio {

    private Music musicaMenu;
    private Music musicaCantina;
    private Music musicaLaboratorio;
    private Music musicaEscenario;
    private Music musicaNivelActual;

    private Sound sonidoSalto;
    private Sound sonidoPasos;

    private float volumenEfectos;
    private float volumenMusica;

    private long pasosAznId;
    private long pasosGianId;

    private boolean pasosAznActivos;
    private boolean pasosGianActivos;

    public Audio() {
        musicaMenu = Gdx.audio.newMusic(Gdx.files.internal("Audios/musica_menu.mp3"));
        musicaCantina = Gdx.audio.newMusic(Gdx.files.internal("Audios/musica_cantina.mp3"));
        musicaLaboratorio = Gdx.audio.newMusic(Gdx.files.internal("Audios/musica_laboratorio.mp3"));
        musicaEscenario = Gdx.audio.newMusic(Gdx.files.internal("Audios/musica_escenario.mp3"));

        sonidoSalto = Gdx.audio.newSound(Gdx.files.internal("Audios/salto.mp3"));
        sonidoPasos = Gdx.audio.newSound(Gdx.files.internal("Audios/pasos.mp3"));

        volumenEfectos = 0.70f;
        volumenMusica = 0.10f;

        configurarMusica(musicaMenu);
        configurarMusica(musicaCantina);
        configurarMusica(musicaLaboratorio);
        configurarMusica(musicaEscenario);

        musicaNivelActual = musicaCantina;

        pasosAznActivos = false;
        pasosGianActivos = false;
    }

    private void configurarMusica(Music musica) {
        musica.setLooping(true);
        musica.setVolume(volumenMusica);
    }

    public void reproducirMusicaMenu() {
        if (!musicaMenu.isPlaying()) {
            musicaMenu.play();
        }
    }

    public void detenerMusicaMenu() {
        musicaMenu.stop();
    }

    public void seleccionarMusicaNivel(int nivel) {
        detenerMusicaNivel();

        if (nivel == 1) {
            musicaNivelActual = musicaCantina;
        } else if (nivel == 2) {
            musicaNivelActual = musicaLaboratorio;
        } else if (nivel == 3) {
            musicaNivelActual = musicaEscenario;
        }
    }

    public void reproducirMusicaNivel() {
        if (musicaNivelActual != null && !musicaNivelActual.isPlaying()) {
            musicaNivelActual.setVolume(volumenMusica);
            musicaNivelActual.play();
        }
    }

    public void detenerMusicaNivel() {
        musicaCantina.stop();
        musicaLaboratorio.stop();
        musicaEscenario.stop();
    }

    public void pausarMusicaNivel() {
        if (musicaNivelActual != null && musicaNivelActual.isPlaying()) {
            musicaNivelActual.pause();
        }
    }

    public void reproducirSalto() {
        sonidoSalto.play(volumenEfectos);
    }

    public void iniciarPasos(int jugador) {
        if (jugador == 1) {
            if (!pasosAznActivos) {
                pasosAznId = sonidoPasos.loop(volumenEfectos);
                pasosAznActivos = true;
            }
        } else if (jugador == 2) {
            if (!pasosGianActivos) {
                pasosGianId = sonidoPasos.loop(volumenEfectos);
                pasosGianActivos = true;
            }
        }
    }

    public void detenerPasos(int jugador) {
        if (jugador == 1) {
            if (pasosAznActivos) {
                sonidoPasos.stop(pasosAznId);
                pasosAznActivos = false;
            }
        } else if (jugador == 2) {
            if (pasosGianActivos) {
                sonidoPasos.stop(pasosGianId);
                pasosGianActivos = false;
            }
        }
    }

    public void detenerTodosLosPasos() {
        detenerPasos(1);
        detenerPasos(2);
    }

    public void setVolumenEfectos(float volumen) {
        volumenEfectos = MathUtils.clamp(volumen, 0f, 1f);

        if (pasosAznActivos) {
            sonidoPasos.setVolume(pasosAznId, volumenEfectos);
        }
        if (pasosGianActivos) {
            sonidoPasos.setVolume(pasosGianId, volumenEfectos);
        }
    }

    public void setVolumenMusica(float volumen) {
        volumenMusica = MathUtils.clamp(volumen, 0f, 1f);
        musicaMenu.setVolume(volumenMusica);
        musicaCantina.setVolume(volumenMusica);
        musicaLaboratorio.setVolume(volumenMusica);
        musicaEscenario.setVolume(volumenMusica);
    }

    public float getVolumenEfectos() {
        return volumenEfectos;
    }

    public float getVolumenMusica() {
        return volumenMusica;
    }

    public void dispose() {
        musicaMenu.dispose();
        musicaCantina.dispose();
        musicaLaboratorio.dispose();
        musicaEscenario.dispose();
        sonidoSalto.dispose();
        sonidoPasos.dispose();
    }
}