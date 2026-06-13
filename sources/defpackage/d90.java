package defpackage;

import android.view.View;
import ir.mservices.mybook.adapters.content.ContentBoxGeneralViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class d90 implements View.OnClickListener {
    public final /* synthetic */ iq a;
    public final /* synthetic */ ContentBoxGeneralViewHolder b;

    public d90(ContentBoxGeneralViewHolder contentBoxGeneralViewHolder, iq iqVar) {
        this.b = contentBoxGeneralViewHolder;
        this.a = iqVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.b.b.H(this.a.getDestination());
    }
}
