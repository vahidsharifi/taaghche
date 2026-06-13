package defpackage;

import android.view.View;
import ir.mservices.mybook.adapters.content.ContentBoxHeaderViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class h90 implements View.OnClickListener {
    public final /* synthetic */ iq a;
    public final /* synthetic */ ContentBoxHeaderViewHolder b;

    public h90(ContentBoxHeaderViewHolder contentBoxHeaderViewHolder, iq iqVar) {
        this.b = contentBoxHeaderViewHolder;
        this.a = iqVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.b.b.H(this.a.getDestination());
    }
}
