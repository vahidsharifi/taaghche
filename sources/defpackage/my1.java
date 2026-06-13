package defpackage;

import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class my1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ my1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.L(1);
                break;
            case 1:
                dk3 dk3Var = (dk3) this.b;
                dk3Var.r.bookDetailsAuthorScroll.setSmoothScrollingEnabled(false);
                dk3Var.r.bookDetailsAuthorScroll.fullScroll(66);
                break;
            case 2:
                EpubReaderActivity epubReaderActivity = (EpubReaderActivity) this.b;
                int i2 = EpubReaderActivity.z0;
                epubReaderActivity.o0(true);
                break;
            default:
                qc3 qc3Var = (qc3) this.b;
                kb.f(qc3Var, "this$0");
                qc3Var.o = 0;
                break;
        }
    }
}
