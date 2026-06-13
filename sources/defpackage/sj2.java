package defpackage;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlayer;
import ir.taaghche.player.service.AudioPlayerService;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class sj2 {
    public final AudioPlayerService a;

    public interface a {
        void M0();

        void W1();

        void d1();

        void g();

        void l();

        void y();
    }

    public sj2(AudioPlayerService audioPlayerService) {
        kb.f(audioPlayerService, "playerService");
        this.a = audioPlayerService;
    }

    public abstract void a();

    public final void b() {
        ExoPlayer exoPlayer = this.a.E;
        if (exoPlayer != null && exoPlayer.isPlaying()) {
            ExoPlayer exoPlayer2 = this.a.E;
            if (exoPlayer2 != null) {
                exoPlayer2.pause();
            }
            r();
        }
    }

    public abstract void c();

    public final void d() {
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2 = this.a.E;
        Boolean boolValueOf = exoPlayer2 != null ? Boolean.valueOf(exoPlayer2.isPlaying()) : null;
        if (boolValueOf == null || boolValueOf.booleanValue() || (exoPlayer = this.a.E) == null) {
            return;
        }
        exoPlayer.play();
    }

    public abstract void e();

    public final void f() {
        AudioPlayerService audioPlayerService = this.a;
        ExoPlayer exoPlayer = audioPlayerService.E;
        if (exoPlayer != null) {
            if (exoPlayer != null) {
                exoPlayer.seekTo(0L);
            }
            ExoPlayer exoPlayer2 = audioPlayerService.E;
            if (exoPlayer2 != null) {
                exoPlayer2.stop();
            }
        }
    }

    public final void g() {
        ExoPlayer exoPlayer = this.a.E;
        if ((exoPlayer == null || exoPlayer.isPlaying()) ? false : true) {
            i(this.a.j());
            d();
        }
    }

    public abstract void h(long j);

    public final void i(long j) {
        ExoPlayer exoPlayer = this.a.E;
        if (exoPlayer != null) {
            if (exoPlayer != null) {
                exoPlayer.seekTo(j);
            }
            r();
        }
    }

    public final void j() {
        ExoPlayer exoPlayer = this.a.E;
        Long lValueOf = exoPlayer != null ? Long.valueOf(exoPlayer.getDuration()) : null;
        if (lValueOf != null) {
            if (lValueOf.longValue() - ((long) this.a.j()) > C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
                i(((long) this.a.j()) + C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
            } else {
                i(lValueOf.longValue());
            }
        }
    }

    public final void k() {
        long j = this.a.j();
        if (j > C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) {
            i(j - C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
        } else {
            i(0L);
        }
    }

    public abstract void l();

    public abstract void m();

    public abstract boolean n();

    public final boolean o() {
        AudioPlayerService audioPlayerService = this.a;
        ArrayList arrayListF = b50.f(audioPlayerService.d());
        int lastAudioFileIndex = audioPlayerService.d().getLastAudioFileIndex();
        if (lastAudioFileIndex != arrayListF.size() - 1) {
            int i = lastAudioFileIndex + 1;
            if (((zn) arrayListF.get(i)).getDownloadId() != -123456) {
                audioPlayerService.F(audioPlayerService.d().getId(), i, !b50.h(audioPlayerService.d(), wv2.l() && this.a.g().d().subscriptionRemainingTime > 0, audioPlayerService.d().isMine(), audioPlayerService.d().getCurrentPrice(audioPlayerService.isRestricted()) == 0.0f));
                return true;
            }
        }
        audioPlayerService.E(audioPlayerService.d());
        return false;
    }

    public abstract void p();

    public final void q() {
        ExoPlayer exoPlayer = this.a.E;
        if (exoPlayer != null) {
            if (exoPlayer.isPlaying()) {
                r();
            }
            ExoPlayer exoPlayer2 = this.a.E;
            if (exoPlayer2 != null) {
                exoPlayer2.stop();
            }
        }
    }

    public final void r() {
        AudioPlayerService audioPlayerService = this.a;
        ExoPlayer exoPlayer = audioPlayerService.E;
        if (exoPlayer != null) {
            audioPlayerService.d().setLastAudioFilePosition((int) exoPlayer.getCurrentPosition());
        }
    }
}
