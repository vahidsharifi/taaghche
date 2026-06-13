package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class lc0<item> extends t42 {
    public lc0<item>.a k;
    public boolean l = false;
    public boolean m = false;
    public boolean n = true;
    public item o;
    public String p;

    public abstract class a extends b72<item> {
        public a() {
            lc0.this.k = this;
        }

        @Override // defpackage.b72
        public final void a(String str) {
            lc0.this.v2();
            if (!lc0.this.isVisible() || lc0.this.n) {
                lc0 lc0Var = lc0.this;
                lc0Var.m = true;
                lc0Var.p = str;
                return;
            }
            d(str);
            lc0 lc0Var2 = lc0.this;
            lc0Var2.getClass();
            if (lc0Var2 instanceof mw3) {
                try {
                    lc0.this.h.onBackPressed();
                } catch (IllegalStateException unused) {
                    lc0 lc0Var3 = lc0.this;
                    lc0Var3.m = true;
                    lc0Var3.p = str;
                }
            }
        }

        @Override // defpackage.b72
        public final void b(item item) {
            lc0.this.v2();
            if (!lc0.this.isVisible() || lc0.this.n) {
                lc0 lc0Var = lc0.this;
                lc0Var.l = true;
                lc0Var.o = item;
                return;
            }
            e(item);
            lc0.this.getClass();
            try {
                lc0.this.h.onBackPressed();
            } catch (IllegalStateException unused) {
                lc0 lc0Var2 = lc0.this;
                lc0Var2.l = true;
                lc0Var2.o = item;
            }
        }

        public abstract void d(String str);

        public abstract void e(item item);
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
            lc0<item>.a aVar = this.k;
            if (aVar != null) {
                aVar.e(this.o);
            }
            this.h.onBackPressed();
            this.o = null;
        }
        if (this.m) {
            this.m = false;
            lc0<item>.a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.d(this.p);
            }
            if (this instanceof mw3) {
                this.h.onBackPressed();
            }
            this.p = null;
        }
    }
}
