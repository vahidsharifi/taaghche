package ir.mservices.mybook.adapters.content;

import android.view.View;
import defpackage.jp;
import ir.mservices.mybook.adapters.content.ContentBoxGeneralViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements View.OnClickListener {
    public final /* synthetic */ jp a;
    public final /* synthetic */ ContentBoxGeneralViewHolder.a b;

    public a(ContentBoxGeneralViewHolder.a aVar, jp jpVar) {
        this.b = aVar;
        this.a = jpVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ContentBoxGeneralViewHolder.a aVar = this.b;
        ContentBoxGeneralViewHolder.this.b.I0(this.a, aVar.b);
    }
}
