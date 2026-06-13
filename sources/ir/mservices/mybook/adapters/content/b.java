package ir.mservices.mybook.adapters.content;

import android.view.View;
import defpackage.ap;
import defpackage.hl;
import defpackage.jp;
import defpackage.ma0;
import defpackage.qk2;
import ir.mservices.mybook.adapters.content.ContentBoxGeneralViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements View.OnLongClickListener {
    public final /* synthetic */ jp a;
    public final /* synthetic */ ContentBoxGeneralViewHolder.a b;

    public b(ContentBoxGeneralViewHolder.a aVar, jp jpVar) {
        this.b = aVar;
        this.a = jpVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        hl hlVar = new hl();
        ContentBoxGeneralViewHolder.a aVar = this.b;
        hlVar.y = aVar;
        hlVar.y2(ap.l(this.a.isAudioBook(), this.a.getCoverUri()), ma0.d(this.a.getCoverUri()), qk2.p(aVar.b), false);
        hlVar.show(ContentBoxGeneralViewHolder.this.b.getSupportFragmentManager(), "safdfdsad");
        return true;
    }
}
