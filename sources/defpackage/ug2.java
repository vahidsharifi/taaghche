package defpackage;

import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.card.MaterialCardView;
import defpackage.dk;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ug2 extends vg2 {
    public final ViewBinding d;

    public ug2(ViewBinding viewBinding, dk.a aVar, int i) {
        super(viewBinding, aVar, i);
        this.d = viewBinding;
    }

    @Override // defpackage.vg2
    public final void a(wk0 wk0Var) {
        this.d.getRoot().setLayoutParams(b(this.d));
        ((AppCompatTextView) this.d.getRoot().findViewById(R.id.txtRowSpeedItemName)).setText(zp3.j(wk0Var.a));
        ((MaterialCardView) this.d.getRoot().findViewById(R.id.rowSpeedItemContainer)).setCardElevation(6.0f);
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        c(mcVarB);
    }

    @Override // defpackage.vg2
    public final void c(mc mcVar) {
        ((MaterialCardView) this.d.getRoot().findViewById(R.id.rowSpeedItemContainer)).setCardBackgroundColor(mcVar.w1(this.d.getRoot().getContext()));
        ((MaterialCardView) this.d.getRoot().findViewById(R.id.rowSpeedItemContainer)).setStrokeColor(mcVar.Y(this.d.getRoot().getContext()));
        int iY = mcVar.Y(this.d.getRoot().getContext());
        TextView[] textViewArr = {(AppCompatTextView) this.d.getRoot().findViewById(R.id.txtRowSpeedItemName)};
        for (int i = 0; i < 1; i++) {
            TextView textView = textViewArr[i];
            if (textView != null) {
                textView.setTextColor(iY);
            }
        }
    }
}
