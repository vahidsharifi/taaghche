package defpackage;

import android.os.Bundle;
import defpackage.me;
import ir.mservices.mybook.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class j13 extends si {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j13(yf1 yf1Var, oi3 oi3Var, pk2 pk2Var, zf zfVar) {
        super(yf1Var, oi3Var, pk2Var, zfVar);
        kb.f(yf1Var, "audioControllerCallback");
        kb.f(oi3Var, "repository");
        kb.f(pk2Var, "prefs");
        kb.f(zfVar, "audioViewInterface");
    }

    @Override // defpackage.le
    public final void a(uc2 uc2Var, tc2 tc2Var) {
        kb.f(tc2Var, "orderBookRequest");
        if (uc2Var == null) {
            this.a.a(this.f.getResources().getString(R.string.server_error), null);
            return;
        }
        ArrayList<zn> arrayList = uc2Var.tracks;
        if (arrayList == null || arrayList.size() == 0) {
            this.a.a(this.f.getResources().getString(R.string.server_error), null);
        } else {
            if (h().hasAudioTypeBookFileOnLocal()) {
                h().deleteAudioFiles(this.b.j, new i13(this, uc2Var), false);
                return;
            }
            jp jpVarH = h();
            jpVarH.swapSampleAudioFiles(uc2Var.tracks);
            this.a.s(jpVarH);
        }
    }

    @Override // defpackage.le
    public final void b() {
        if (m()) {
            yf1 yf1Var = this.a;
            if (yf1Var.p(h().getId()) || yf1Var.q(h().getId()) || yf1Var.d(h().getId())) {
                this.d.e(false, false);
                return;
            }
            if (yf1Var.h(h().getId())) {
                this.d.a();
            } else if (yf1Var.f(h().getId())) {
                this.d.c();
            } else {
                this.d.d(null, null, 0);
            }
        }
    }

    @Override // defpackage.le
    public final void c(String str) {
        this.d.c();
        if (str != null) {
            this.a.a(str, null);
        }
    }

    @Override // defpackage.le
    public final void d(uc2 uc2Var) {
        kb.f(uc2Var, "response");
    }

    @Override // defpackage.le
    public final void e() {
        this.d.e(false, false);
        if (this.e == 1) {
            int id = h().getId();
            int iE = this.b.g.e();
            xm xmVar = da.e;
            if (xmVar != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("book_id", id);
                bundle.putLong("user_id", iE);
                xmVar.c("bd_open_audio_sample", bundle);
            }
        }
    }

    public final void v(jp jpVar, Runnable runnable) {
        kb.f(jpVar, "book");
        s(jpVar, me.f.a, null);
    }

    public final void w() {
        if (!wv2.m()) {
            this.a.a(this.f.getResources().getString(R.string.network_error), null);
            return;
        }
        if (this.a.h(h().getId())) {
            this.a.s(h());
            if (this.e == 1) {
                da.d("Audio");
                return;
            }
            return;
        }
        if (!this.a.f(h().getId())) {
            q(0);
            return;
        }
        this.a.s(h());
        if (this.e == 1) {
            da.d("Audio");
        }
    }
}
