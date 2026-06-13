package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.PlaybackParameters;
import defpackage.fi2;
import defpackage.up2;
import ir.taaghche.player.service.AudioPlayerService;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class tj2 {
    public final AudioPlayerService a;
    public final HashSet<a> b;
    public final aj2 c;
    public boolean d;
    public sj2 e;
    public final MutableLiveData<sj2> f;
    public final fi3 g;
    public final fi3 h;
    public final fi3 i;

    public interface a {
        void o(jp jpVar, zn znVar, sj2 sj2Var);
    }

    public static final class b extends fp1 implements w31<dj2> {
        public b() {
            super(0);
        }

        @Override // defpackage.w31
        public final dj2 invoke() {
            return new dj2(tj2.this.a);
        }
    }

    public static final class c extends fp1 implements w31<ij2> {
        public c() {
            super(0);
        }

        @Override // defpackage.w31
        public final ij2 invoke() {
            tj2 tj2Var = tj2.this;
            return new ij2(tj2Var.a, tj2Var.d());
        }
    }

    public static final class d extends fp1 implements w31<oj2> {
        public d() {
            super(0);
        }

        @Override // defpackage.w31
        public final oj2 invoke() {
            return new oj2(tj2.this.a);
        }
    }

    public /* synthetic */ class e extends z41 implements w31<jq3> {
        public e(Object obj) {
            super(0, obj, tj2.class, "syncActiveFilePosition", "syncActiveFilePosition()V");
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            tj2 tj2Var = (tj2) this.b;
            ExoPlayer exoPlayer = tj2Var.a.E;
            if (exoPlayer != null && exoPlayer.getCurrentPosition() >= 0) {
                tj2Var.a.d().setLastAudioFilePosition((int) exoPlayer.getCurrentPosition());
            }
            return jq3.a;
        }
    }

    public tj2(AudioPlayerService audioPlayerService) {
        kb.f(audioPlayerService, "playerService");
        this.a = audioPlayerService;
        this.b = new HashSet<>();
        this.c = new aj2();
        this.f = new MutableLiveData<>();
        this.g = (fi3) t81.o(new d());
        this.h = (fi3) t81.o(new b());
        this.i = (fi3) t81.o(new c());
    }

    public final void a(float f) {
        PlaybackParameters playbackParameters = new PlaybackParameters(f);
        ExoPlayer exoPlayer = this.a.E;
        if (exoPlayer != null) {
            exoPlayer.setPlaybackParameters(playbackParameters);
        }
        e().a();
    }

    public final void b() {
        if (this.e instanceof mj2) {
            this.d = true;
        }
    }

    public final void c(jp jpVar) {
        boolean z = true;
        boolean z2 = wv2.l() && this.a.g().d().subscriptionRemainingTime > 0;
        boolean zIsMine = jpVar.isMine();
        boolean z3 = jpVar.getCurrentPrice(this.a.isRestricted()) == 0.0f;
        if ((z2 || !jpVar.hasAudioFileOnLocal() || z3 || zIsMine) && (jpVar.hasAudioFileOnLocal() || jpVar.getSampleAudioFiles().size() <= 0)) {
            z = false;
        }
        if (z) {
            jpVar.setLastAudioFileIndex(0);
            jpVar.setLastAudioFilePosition(0);
        }
    }

    public final dj2 d() {
        return (dj2) this.h.getValue();
    }

    public final ij2 e() {
        return (ij2) this.i.getValue();
    }

    public final oj2 f() {
        return (oj2) this.g.getValue();
    }

    public final void g(sj2 sj2Var) {
        Iterator<a> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().o(this.a.d(), this.a.e(), sj2Var);
        }
    }

    public final void h() {
        sj2 sj2Var = this.e;
        if ((sj2Var instanceof wh2) || (sj2Var instanceof uj2)) {
            return;
        }
        wh2 wh2Var = new wh2(this.a);
        this.c.b();
        AudioPlayerService audioPlayerService = this.a;
        audioPlayerService.E(audioPlayerService.d());
        b();
        q(wh2Var);
        this.a.A();
        f().a();
    }

    public final void i(fi2.a aVar) {
        fi2 fi2Var = new fi2(this.a, aVar);
        this.c.b();
        q(fi2Var);
        sj2 sj2Var = this.e;
        if (sj2Var != null) {
            sj2Var.p();
        }
        d().b(7);
        e().a();
        f().a();
    }

    public final void j() {
        q(new bj2(this.a));
        dj2 dj2VarD = d();
        Context baseContext = dj2VarD.a.getBaseContext();
        kb.e(baseContext, "playerService.baseContext");
        String coverUri = dj2VarD.a.d().getCoverUri();
        cj2 cj2Var = new cj2(dj2VarD);
        if (coverUri != null) {
            ew2<Bitmap> ew2VarB = com.bumptech.glide.a.e(baseContext).b();
            ew2VarB.K = coverUri;
            ew2VarB.M = true;
            ew2 ew2VarS = ew2VarB.s(in0.a, new dz0());
            ew2VarS.D = true;
            ew2VarS.z(cj2Var);
        }
        this.a.A();
        d().b(6);
        e().a();
        f().a();
    }

    public final void k() {
        if (this.e instanceof mj2) {
            return;
        }
        mj2 mj2Var = new mj2(this.a);
        this.c.b();
        AudioPlayerService audioPlayerService = this.a;
        audioPlayerService.E(audioPlayerService.d());
        q(mj2Var);
        sj2 sj2Var = this.e;
        if (sj2Var != null) {
            sj2Var.a();
        }
        d().b(2);
        e().a();
        f().a();
    }

    public final void l() {
        if (this.a.y() && !(this.e instanceof qj2)) {
            q(new qj2(this.a));
            Context baseContext = this.a.getBaseContext();
            kb.e(baseContext, "playerService.baseContext");
            a(baseContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f));
            sj2 sj2Var = this.e;
            if (sj2Var != null) {
                sj2Var.c();
            }
            aj2.a(this.c, new e(this), 500L, 6);
            d().b(3);
            e().a();
            oj2 oj2VarF = f();
            oj2VarF.getClass();
            oj2VarF.c = System.currentTimeMillis();
            up2.a aVar = new up2.a(oj2VarF.a.g().d().id, oj2VarF.a.d().getId());
            String str = String.format("%d:%d", Arrays.copyOf(new Object[]{Integer.valueOf(oj2VarF.a.d().getLastAudioFileIndex()), Integer.valueOf(oj2VarF.a.d().getLastAudioFilePosition())}, 2));
            kb.e(str, "format(format, *args)");
            oj2VarF.b = aVar.openPage(str).type(8).build();
        }
    }

    public final void m() {
        b();
        sj2 sj2Var = this.e;
        if (sj2Var != null) {
            sj2Var.l();
        }
        e().a();
        s();
    }

    public final void n() {
        b();
        sj2 sj2Var = this.e;
        if (sj2Var != null) {
            sj2Var.m();
        }
        e().a();
        s();
    }

    public final void o(long j) {
        b();
        sj2 sj2Var = this.e;
        if (sj2Var != null) {
            sj2Var.h(j);
        }
        e().a();
        s();
    }

    public final void p() {
        uj2 uj2Var = new uj2(this.a);
        this.c.b();
        AudioPlayerService audioPlayerService = this.a;
        audioPlayerService.E(audioPlayerService.d());
        c(this.a.d());
        this.d = false;
        this.a.v();
        sj2 sj2Var = this.e;
        if (sj2Var != null) {
            sj2Var.p();
        }
        this.a.C();
        ij2 ij2VarE = e();
        Object systemService = ij2VarE.a.getSystemService("notification");
        kb.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).cancel(7);
        AudioPlayerService.a aVar = AudioPlayerService.G;
        AudioPlayerService.H = false;
        hj2 hj2Var = ij2VarE.c;
        if (hj2Var == null) {
            kb.m("playerNotification");
            throw null;
        }
        hj2Var.d = null;
        d().b(1);
        q(uj2Var);
    }

    public final void q(sj2 sj2Var) {
        sj2Var.toString();
        this.e = sj2Var;
        this.f.setValue(sj2Var);
        g(sj2Var);
    }

    public final void r() {
        sj2 sj2Var = this.e;
        if (sj2Var instanceof qj2) {
            k();
            return;
        }
        if (sj2Var instanceof mj2) {
            l();
        } else if (sj2Var instanceof gi2) {
            o(0L);
            l();
        }
    }

    public final void s() {
        if (this.e instanceof qj2) {
            return;
        }
        AudioPlayerService audioPlayerService = this.a;
        audioPlayerService.E(audioPlayerService.d());
    }
}
