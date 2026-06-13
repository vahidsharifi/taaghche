package ir.taaghche.player.ui.fragments.audioplayer;

import android.app.Application;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.f5;
import defpackage.fi0;
import defpackage.g60;
import defpackage.gj0;
import defpackage.he0;
import defpackage.ic;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jp;
import defpackage.jq3;
import defpackage.kb;
import defpackage.lz1;
import defpackage.m80;
import defpackage.nm0;
import defpackage.oi3;
import defpackage.om;
import defpackage.pa;
import defpackage.pk2;
import defpackage.qe;
import defpackage.ql0;
import defpackage.rm0;
import defpackage.rt0;
import defpackage.vr2;
import defpackage.wm0;
import defpackage.x90;
import defpackage.xh3;
import defpackage.xm0;
import defpackage.y31;
import defpackage.zf1;
import defpackage.zn;
import ir.mservices.mybook.R;
import ir.taaghche.player.base.fragment.PlayerBaseFragmentViewModel;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioPlayerFragmentViewModel extends PlayerBaseFragmentViewModel {
    public final Application a;
    public final he0 b;
    public final oi3 c;
    public final rm0 d;
    public final pk2 e;
    public final om f;
    public final rt0 g;
    public zf1 h;

    @ie0(c = "ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel$unregisterDownloadManager$1", f = "AudioPlayerFragmentViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super jq3>, Object> {
        public final /* synthetic */ nm0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(nm0 nm0Var, x90<? super a> x90Var) {
            super(1, x90Var);
            this.b = nm0Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return AudioPlayerFragmentViewModel.this.new a(this.b, x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            AudioPlayerFragmentViewModel.this.d.u(this.b);
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPlayerFragmentViewModel(Application application, he0 he0Var, oi3 oi3Var, rm0 rm0Var, pk2 pk2Var, om omVar, g60 g60Var, rt0 rt0Var) {
        super(application);
        kb.f(he0Var, "dbRepository");
        kb.f(oi3Var, "appRepository");
        kb.f(rm0Var, "downloadHandler");
        kb.f(pk2Var, "prefs");
        kb.f(omVar, "bookCoverRepository");
        kb.f(g60Var, "commonServiceProxy");
        kb.f(rt0Var, "eventFlowBus");
        this.a = application;
        this.b = he0Var;
        this.c = oi3Var;
        this.d = rm0Var;
        this.e = pk2Var;
        this.f = omVar;
        this.g = rt0Var;
    }

    public final zf1 a() {
        zf1 zf1Var = this.h;
        if (zf1Var != null) {
            return zf1Var;
        }
        kb.m("mediatorCallback");
        throw null;
    }

    public final boolean b(jp jpVar) {
        int i;
        rm0 rm0Var = this.d;
        rm0Var.getClass();
        if (jpVar.hasAudioFileOnLocal()) {
            Iterator<zn> it = jpVar.getAudioFilesOnLocal().iterator();
            while (it.hasNext()) {
                wm0 wm0VarF = rm0Var.f(it.next().getDownloadId());
                if (wm0VarF != null && ((i = ((xm0) wm0VarF).f) == 100 || i == 110)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean c(zn znVar) {
        kb.f(znVar, "bookFile");
        wm0 wm0VarF = this.d.f(znVar.getDownloadId());
        if (wm0VarF == null) {
            return false;
        }
        int i = ((xm0) wm0VarF).f;
        return i == 110 || i == 100;
    }

    public final void d(nm0 nm0Var) {
        kb.f(nm0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.d.q(nm0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [io.realm.a, io.realm.l] */
    /* JADX WARN: Type inference failed for: r0v3, types: [io.realm.a] */
    /* JADX WARN: Type inference failed for: r0v4, types: [rt0] */
    public final void e(jp jpVar, boolean z) {
        he0 he0Var = this.b;
        int id = jpVar.getId();
        ?? B = he0Var.a.b();
        try {
            try {
                vr2 vr2VarM0 = B.m0(jp.class);
                vr2VarM0.h("id", Integer.valueOf(id));
                jp jpVar2 = (jp) vr2VarM0.p();
                if (jpVar2 == null) {
                    B.a();
                } else {
                    B.beginTransaction();
                    jpVar2.setAreAudioFilesDownloaded(z);
                    B.g();
                }
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                e.printStackTrace();
                if (B != 0 && B.N()) {
                    B.a();
                }
            }
            B.close();
            B = this.g;
            B.d(new qe(jpVar.getId(), z));
        } catch (Throwable th) {
            B.close();
            throw th;
        }
    }

    public final void f(jp jpVar) {
        rm0 rm0Var = this.d;
        rm0Var.getClass();
        if (jpVar.isAudioBook()) {
            rm0Var.b.b();
            for (zn znVar : jpVar.getAudioFilesOnLocal()) {
                if (znVar.getDownloadId() != -4 && rm0Var.f(znVar.getDownloadId()) != null) {
                    rm0Var.b.e(znVar.getDownloadId());
                }
            }
            rm0Var.b.c();
        } else {
            int downloadId = jpVar.getDownloadId(false);
            int downloadId2 = jpVar.getDownloadId(true);
            if (downloadId != -1 && downloadId != -2 && rm0Var.f(downloadId) != null) {
                rm0Var.p(downloadId);
            }
            if (downloadId2 != -1 && downloadId2 != -2 && rm0Var.f(downloadId2) != null) {
                rm0Var.p(downloadId2);
            }
        }
        f5 f5VarA = f5.a(this.a);
        this.a.getResources().getString(R.string.player_page);
        this.a.getResources().getString(R.string.player_click_on_cancel_all);
        jpVar.getTitle();
        f5VarA.getClass();
    }

    public final void g(nm0 nm0Var) {
        kb.f(nm0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        a aVar = new a(nm0Var, null);
        fi0 fi0Var = ql0.a;
        m80.f(ic.b(lz1.a), null, 0, new gj0(100L, aVar, null), 3);
    }

    public final void h(jp jpVar) {
        if (this.d.l(jpVar)) {
            e(jpVar, true);
        } else {
            e(jpVar, false);
        }
    }
}
