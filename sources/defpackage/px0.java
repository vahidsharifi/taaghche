package defpackage;

import android.view.View;
import ir.mservices.mybook.adapters.featuredBox.FeaturedBoxViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class px0 implements View.OnClickListener {
    public final /* synthetic */ iq a;
    public final /* synthetic */ FeaturedBoxViewHolder b;

    public px0(FeaturedBoxViewHolder featuredBoxViewHolder, iq iqVar) {
        this.b = featuredBoxViewHolder;
        this.a = iqVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FeaturedBoxViewHolder.b(this.b, this.a.getDestination());
    }
}
