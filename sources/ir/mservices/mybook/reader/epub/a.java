package ir.mservices.mybook.reader.epub;

import defpackage.l20;
import defpackage.pq2;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements l20.c {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ l20 b;
    public final /* synthetic */ EpubReaderActivity.h c;

    public a(EpubReaderActivity.h hVar, ArrayList arrayList, l20 l20Var) {
        this.c = hVar;
        this.a = arrayList;
        this.b = l20Var;
    }

    @Override // l20.c
    public final void a(int i) {
        EpubReaderActivity.this.d0.getBook().setEpubLastReadPage(((pq2) this.a.get(i)).position);
        EpubReaderActivity.this.g0();
        EpubReaderActivity.this.c0();
        this.b.dismiss();
    }
}
