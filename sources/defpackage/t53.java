package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class t53 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public t53 f;
    public t53 g;

    public t53() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final t53 a() {
        t53 t53Var = this.f;
        t53 t53Var2 = t53Var != this ? t53Var : null;
        t53 t53Var3 = this.g;
        t53Var3.f = t53Var;
        this.f.g = t53Var3;
        this.f = null;
        this.g = null;
        return t53Var2;
    }

    public final t53 b(t53 t53Var) {
        t53Var.g = this;
        t53Var.f = this.f;
        this.f.g = t53Var;
        this.f = t53Var;
        return t53Var;
    }

    public final t53 c() {
        this.d = true;
        return new t53(this.a, this.b, this.c);
    }

    public final void d(t53 t53Var, int i) {
        if (!t53Var.e) {
            throw new IllegalArgumentException();
        }
        int i2 = t53Var.c;
        if (i2 + i > 8192) {
            if (t53Var.d) {
                throw new IllegalArgumentException();
            }
            int i3 = t53Var.b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = t53Var.a;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            t53Var.c -= t53Var.b;
            t53Var.b = 0;
        }
        System.arraycopy(this.a, this.b, t53Var.a, t53Var.c, i);
        t53Var.c += i;
        this.b += i;
    }

    public t53(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = true;
        this.e = false;
    }
}
