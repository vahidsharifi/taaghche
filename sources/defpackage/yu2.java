package defpackage;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.card.MaterialCardView;
import defpackage.dk;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class yu2 extends qk<wu2> {
    public static final /* synthetic */ int f = 0;
    public final ViewBinding b;
    public final dk.a c;
    public final int d;
    public int e;

    public yu2(ViewBinding viewBinding, dk.a aVar, int i) {
        super(viewBinding, aVar);
        this.b = viewBinding;
        this.c = aVar;
        this.d = i;
    }

    public final void a(boolean z) {
        Context context = this.b.getRoot().getContext();
        if (z) {
            ((AppCompatImageView) this.b.getRoot().findViewById(R.id.imgDayCheckIcon)).setVisibility(0);
            ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvRemindingDayCard)).setCardBackgroundColor(qk3.b().Y(context));
            ((AppCompatTextView) this.b.getRoot().findViewById(R.id.txtDayName)).setTextColor(ContextCompat.getColor(context, R.color.cl_white));
        } else {
            ((AppCompatImageView) this.b.getRoot().findViewById(R.id.imgDayCheckIcon)).setVisibility(4);
            ((MaterialCardView) this.b.getRoot().findViewById(R.id.cvRemindingDayCard)).setCardBackgroundColor(qk3.b().l0(context));
            ((AppCompatTextView) this.b.getRoot().findViewById(R.id.txtDayName)).setTextColor(qk3.b().o1(context));
        }
    }

    @Override // defpackage.qk, android.view.View.OnClickListener
    public final void onClick(View view) {
        kb.f(view, "v");
    }
}
