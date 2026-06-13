package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.card.MaterialCardView;
import defpackage.dk;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public class vg2 extends qk<wk0> {
    public final ViewBinding b;
    public final int c;

    public vg2(ViewBinding viewBinding, dk.a aVar, int i) {
        super(viewBinding, aVar);
        this.b = viewBinding;
        this.c = i;
    }

    public void a(wk0 wk0Var) {
        this.b.getRoot().setLayoutParams(b(this.b));
        ((AppCompatTextView) this.b.getRoot().findViewById(R.id.txtRowSpeedItemName)).setText(zp3.j(wk0Var.a));
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        c(mcVarB);
    }

    public final ViewGroup.LayoutParams b(ViewBinding viewBinding) {
        kb.f(viewBinding, "viewBinding");
        Context context = viewBinding.getRoot().getContext();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) context.getResources().getDimension(R.dimen.item_default_speed_width), (int) context.getResources().getDimension(R.dimen.item_default_speed_height));
        int i = (int) ((3 * context.getResources().getDisplayMetrics().density) + 0.5f);
        marginLayoutParams.topMargin = i;
        marginLayoutParams.bottomMargin = i;
        if (getAdapterPosition() != 0) {
            marginLayoutParams.leftMargin = this.c;
        }
        return marginLayoutParams;
    }

    public void c(mc mcVar) {
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.rowSpeedItemContainer)).setCardBackgroundColor(mcVar.w1(this.b.getRoot().getContext()));
        ((MaterialCardView) this.b.getRoot().findViewById(R.id.rowSpeedItemContainer)).setStrokeColor(mcVar.r1(this.b.getRoot().getContext()));
        int iO1 = mcVar.o1(this.b.getRoot().getContext());
        TextView[] textViewArr = {(AppCompatTextView) this.b.getRoot().findViewById(R.id.txtRowSpeedItemName)};
        for (int i = 0; i < 1; i++) {
            TextView textView = textViewArr[i];
            if (textView != null) {
                textView.setTextColor(iO1);
            }
        }
    }
}
