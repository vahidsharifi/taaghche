package defpackage;

import android.support.v4.media.session.MediaSessionCompat;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final class ej2 extends MediaSessionCompat.a {
    public final tj2 f;

    public ej2(AudioPlayerService audioPlayerService) {
        kb.f(audioPlayerService, "playerService");
        this.f = audioPlayerService.m();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void c() {
        tj2 tj2Var = this.f;
        if (tj2Var.e instanceof qj2) {
            tj2Var.k();
            ug1.g("headphone");
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void d() {
        tj2 tj2Var = this.f;
        if (tj2Var.e instanceof mj2) {
            tj2Var.l();
            ug1.h("headphone");
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void e(long j) {
        this.f.o(j);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void f() {
        tj2 tj2Var = this.f;
        if (tj2Var.e instanceof uj2) {
            return;
        }
        tj2Var.m();
        ug1.f("headphone");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void g() {
        tj2 tj2Var = this.f;
        if (tj2Var.e instanceof uj2) {
            return;
        }
        tj2Var.n();
        ug1.e("headphone");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void h() {
        tj2 tj2Var = this.f;
        if (tj2Var.e instanceof uj2) {
            return;
        }
        tj2Var.p();
        ug1.j("headphone");
    }
}
