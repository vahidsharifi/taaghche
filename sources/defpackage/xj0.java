package defpackage;

import android.view.View;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class xj0 extends te {
    public final /* synthetic */ ck0 p0;

    @ie0(c = "ir.mservices.mybook.readingtime.ui.viewholder.DeskBookViewHolder$initAudioController$1$registerController$1", f = "DeskBookViewHolder.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super jq3>, Object> {
        public final /* synthetic */ ck0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ck0 ck0Var, x90<? super a> x90Var) {
            super(1, x90Var);
            this.a = ck0Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return new a(this.a, x90Var);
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
            ck0 ck0Var = this.a;
            if (ck0Var.d.L) {
                nj0 nj0Var = ck0Var.n;
                if (nj0Var == null) {
                    kb.m("audioController");
                    throw null;
                }
                nj0Var.l();
            }
            return jq3.a;
        }
    }

    public xj0(ck0 ck0Var, AudioPlayerActivity audioPlayerActivity) {
        this.p0 = ck0Var;
        new LinkedHashMap();
        super(audioPlayerActivity);
    }

    @Override // defpackage.te
    public final void H() {
        ck0 ck0Var = this.p0;
        if (!ck0Var.d.L) {
            a aVar = new a(ck0Var, null);
            fi0 fi0Var = ql0.a;
            m80.f(ic.b(lz1.a), null, 0, new gj0(500L, aVar, null), 3);
        } else {
            nj0 nj0Var = ck0Var.n;
            if (nj0Var != null) {
                nj0Var.l();
            } else {
                kb.m("audioController");
                throw null;
            }
        }
    }

    @Override // defpackage.te
    public final void I() {
        nj0 nj0Var = this.p0.n;
        if (nj0Var != null) {
            nj0Var.q();
        } else {
            kb.m("audioController");
            throw null;
        }
    }

    @Override // android.view.View
    public View getRootView() {
        MaterialCardView materialCardView = (MaterialCardView) this.p0.b.getRoot().findViewById(R.id.cvDeskBookContainer);
        kb.e(materialCardView, "viewBinding.root.cvDeskBookContainer");
        return materialCardView;
    }
}
