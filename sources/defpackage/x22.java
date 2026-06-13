package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x22 {
    public static x22 i;
    public static final Object j = new Object();
    public x22 a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public Object h;

    public static x22 a(int i2, int i3, int i4) {
        return b(i2, i3, i4, 0, 0, 0, null);
    }

    public static x22 b(int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        x22 x22Var;
        synchronized (j) {
            x22Var = i;
            if (x22Var == null) {
                x22Var = new x22();
            } else {
                i = x22Var.a;
                x22Var.a = null;
            }
            x22Var.b = i2;
            x22Var.c = i3;
            x22Var.d = i4;
            x22Var.e = i5;
            x22Var.f = i6;
            x22Var.g = i7;
            x22Var.h = obj;
        }
        return x22Var;
    }

    public static x22 c(int i2, int i3, Object obj) {
        return b(i2, i3, 0, 0, 0, 0, obj);
    }

    public final void d() {
        this.a = null;
        this.g = 0;
        this.f = 0;
        this.e = 0;
        this.d = 0;
        this.c = 0;
        this.b = 0;
        this.h = null;
        synchronized (j) {
            x22 x22Var = i;
            if (x22Var != null) {
                this.a = x22Var;
            }
            i = this;
        }
    }
}
