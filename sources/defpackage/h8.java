package defpackage;

import defpackage.zd2;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h8 {
    public float a;
    public g8 b;
    public be2 d;
    public boolean k;
    public float c = 10.0f;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;
    public boolean h = true;
    public boolean i = false;
    public boolean j = false;

    public h8(boolean z) {
        this.k = z;
    }

    public final void a() {
        l8 l8Var;
        this.a = 0.0f;
        this.e = false;
        this.i = false;
        c();
        be2 be2Var = this.d;
        if (be2Var == null || (l8Var = zd2.this.c) == null) {
            return;
        }
        ((EpubReaderActivity.l) l8Var).a();
    }

    public final void b(boolean z) {
        c();
        if (this.b != null) {
            if (z) {
                this.h = ((zd2.d) this.d).a();
            } else {
                this.h = ((zd2.d) this.d).b();
            }
        }
    }

    public abstract void c();
}
