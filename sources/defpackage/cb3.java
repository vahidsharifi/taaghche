package defpackage;

import android.content.Context;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.card.MaterialCardView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class cb3 extends qk<ab3> {
    public final ViewBinding b;

    public cb3(ViewBinding viewBinding) {
        super(viewBinding, null);
        this.b = viewBinding;
    }

    public final void a(ab3 ab3Var) {
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        Context context = this.b.getRoot().getContext();
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShortcutContainer)).setCardBackgroundColor(mcVarB.w1(context));
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShortcutContainer)).setStrokeWidth(2);
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShortcutContainer)).setStrokeColor(mcVarB.l0(context));
    }
}
