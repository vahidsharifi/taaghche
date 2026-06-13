package defpackage;

import android.content.Context;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ItemProfileTransactionBinding;

/* JADX INFO: loaded from: classes2.dex */
public abstract class km implements gm2 {
    public final ItemProfileTransactionBinding a;
    public final Context b;

    public km(ItemProfileTransactionBinding itemProfileTransactionBinding, Context context) {
        kb.f(itemProfileTransactionBinding, "binding");
        kb.f(context, "context");
        this.a = itemProfileTransactionBinding;
        this.b = context;
    }

    @Override // defpackage.gm2
    public final void a() {
        this.a.tvPurchaseType.setCompoundDrawablePadding(16);
    }

    @Override // defpackage.gm2
    public final void d() {
        this.a.mbPurchaseTitle.setRippleColor(ContextCompat.getColorStateList(this.b, R.color.green_light));
    }

    @Override // defpackage.gm2
    public final void e() {
        this.a.mbPurchaseTitle.setTextColor(ContextCompat.getColorStateList(this.b, R.color.green));
    }

    @Override // defpackage.gm2
    public final void f() {
        this.a.tvPurchaseType.setText(this.b.getString(R.string.buy_book));
    }
}
