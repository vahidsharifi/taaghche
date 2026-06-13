package defpackage;

import ir.mservices.mybook.fragments.AboutUsFragment;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g13 extends t42 {
    public a k;
    public boolean l = false;
    public boolean m = false;
    public boolean n = true;
    public String o;
    public String p;

    public abstract class a implements dk2 {
        public a() {
            g13.this.k = this;
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            g13.this.v2();
            if (g13.this.isVisible() && !g13.this.n) {
                d(str);
                g13.this.getClass();
            } else {
                g13 g13Var = g13.this;
                g13Var.m = true;
                g13Var.p = str;
            }
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            g13.this.v2();
            if (!g13.this.isVisible() || g13.this.n) {
                g13 g13Var = g13.this;
                g13Var.l = true;
                g13Var.o = str;
                return;
            }
            e(str);
            g13.this.getClass();
            if (!(r0 instanceof AboutUsFragment)) {
                try {
                    g13.this.h.onBackPressed();
                } catch (IllegalStateException unused) {
                    g13 g13Var2 = g13.this;
                    g13Var2.l = true;
                    g13Var2.o = str;
                }
            }
        }

        public abstract void d(String str);

        public abstract void e(String str);
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.n = true;
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.n = false;
        if (this.l) {
            this.l = false;
            a aVar = this.k;
            if (aVar != null) {
                aVar.e(this.o);
            }
            if (!(this instanceof AboutUsFragment)) {
                this.h.onBackPressed();
            }
        }
        if (this.m) {
            this.m = false;
            a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.d(this.p);
            }
        }
    }
}
