package defpackage;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes3.dex */
public final class ea0 {
    public ea0 a;
    public boolean b;
    public String c;
    public int d;
    public int e;
    public int f;
    public int g;
    public Typeface h;
    public Typeface i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;

    public ea0() {
        this.b = true;
        this.c = "NazanintarEpub";
        this.f = 4;
        this.g = 40;
    }

    public final void a(int i) {
        if (i < 0) {
            return;
        }
        this.e = i;
    }

    public final void b(int i) {
        if (i < 0) {
            return;
        }
        this.d = i;
        int i2 = this.f;
        if (i < i2) {
            this.d = i2;
        }
        int i3 = this.g;
        if (i > i3) {
            this.d = i3;
        }
        l80.c = this.d;
    }

    public ea0(ea0 ea0Var) {
        this.b = true;
        this.c = "NazanintarEpub";
        this.f = 4;
        this.g = 40;
        this.a = ea0Var;
        if (ea0Var != null) {
            this.c = ea0Var.c;
            int i = ea0Var.d;
            this.d = i;
            this.e = ea0Var.e;
            this.f = ea0Var.f;
            this.g = ea0Var.g;
            this.j = ea0Var.j;
            this.l = ea0Var.l;
            this.k = ea0Var.k;
            this.m = ea0Var.m;
            this.n = ea0Var.n;
            this.o = ea0Var.o;
            this.p = ea0Var.p;
            this.q = ea0Var.q;
            l80.c = i;
        }
    }
}
