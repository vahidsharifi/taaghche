package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.content.res.AppCompatResources;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ItemProfileTransactionBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class he extends km {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he(ItemProfileTransactionBinding itemProfileTransactionBinding, Context context) {
        super(itemProfileTransactionBinding, context);
        kb.f(itemProfileTransactionBinding, "binding");
        kb.f(context, "context");
    }

    @Override // defpackage.gm2
    @RequiresApi(21)
    public final void b() {
        this.a.tvPurchaseType.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, AppCompatResources.getDrawable(this.b, R.drawable.ic_buy_book_audial), (Drawable) null);
    }

    @Override // defpackage.gm2
    public final void c(String str) {
        this.a.mbPurchaseTitle.setText(str);
    }
}
