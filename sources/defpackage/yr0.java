package defpackage;

import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class yr0 implements pr0 {
    public final /* synthetic */ EpubReaderActivity a;

    public yr0(EpubReaderActivity epubReaderActivity) {
        this.a = epubReaderActivity;
    }

    @Override // defpackage.pr0
    public final int a(qs0 qs0Var) {
        fr0 fr0Var = this.a.D;
        return fr0Var.i(fr0Var.k(qs0Var).g) + 1;
    }

    @Override // defpackage.pr0
    public final int b(ak2 ak2Var) {
        return this.a.D.m(ak2Var);
    }
}
