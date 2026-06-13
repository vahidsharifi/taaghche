package defpackage;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.card.MaterialCardView;
import defpackage.dk;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class eb3 extends qk<ab3> {
    public static final /* synthetic */ int d = 0;
    public final ViewBinding b;
    public final dk.a c;

    public eb3(ViewBinding viewBinding, dk.a aVar) {
        super(viewBinding, aVar);
        this.b = viewBinding;
        this.c = aVar;
    }

    public final void a(ab3 ab3Var) {
        ((AppCompatTextView) this.b.getRoot().findViewById(R.id.txtShortcutTitle)).setText(ab3Var.getTitle());
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShortcutContainer)).setOnClickListener(new kg3(this, 8));
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        Context context = this.b.getRoot().getContext();
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShortcutContainer)).setCardBackgroundColor(mcVarB.w1(context));
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShortcutContainer)).setStrokeWidth(2);
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvShortcutContainer)).setStrokeColor(mcVarB.l0(context));
        int iY = mcVarB.Y(context);
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.b.getRoot().findViewById(R.id.txtShortcutTitle);
        kb.e(appCompatTextView, "viewBinding.root.txtShortcutTitle");
        TextView[] textViewArr = {appCompatTextView};
        for (int i = 0; i < 1; i++) {
            textViewArr[i].setTextColor(iY);
        }
        int iV = mcVarB.v(context);
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.b.getRoot().findViewById(R.id.imgShortcutArrow);
        kb.e(appCompatImageView, "viewBinding.root.imgShortcutArrow");
        ImageView[] imageViewArr = {appCompatImageView};
        for (int i2 = 0; i2 < 1; i2++) {
            imageViewArr[i2].setColorFilter(iV);
        }
    }
}
