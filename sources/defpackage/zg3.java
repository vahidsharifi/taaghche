package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ItemProfileTransactionBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class zg3 implements gm2 {
    public final ItemProfileTransactionBinding a;
    public final Context b;

    public zg3(ItemProfileTransactionBinding itemProfileTransactionBinding, Context context) {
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
    public final void b() {
        this.a.tvPurchaseType.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, AppCompatResources.getDrawable(this.b, R.drawable.ic_buy_subscription), (Drawable) null);
    }

    @Override // defpackage.gm2
    public final void c(String str) {
        this.a.mbPurchaseTitle.setText(str);
    }

    @Override // defpackage.gm2
    public final void d() {
        this.a.mbPurchaseTitle.setRippleColor(ContextCompat.getColorStateList(this.b, R.color.transparent));
    }

    @Override // defpackage.gm2
    public final void e() {
    }

    @Override // defpackage.gm2
    public final void f() {
        this.a.tvPurchaseType.setText(this.b.getString(R.string.transaction_buy_subscription));
    }
}
