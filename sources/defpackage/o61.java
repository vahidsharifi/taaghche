package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class o61 {
    public ByteBuffer b;
    public n61 c;
    public final byte[] a = new byte[256];
    public int d = 0;

    public final boolean a() {
        return this.c.b != 0;
    }

    /* JADX WARN: Type inference failed for: r6v23, types: [java.util.ArrayList, java.util.List<k61>] */
    @NonNull
    public final n61 b() {
        if (this.b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) c());
        }
        if (sb.toString().startsWith("GIF")) {
            this.c.f = f();
            this.c.g = f();
            int iC = c();
            n61 n61Var = this.c;
            n61Var.h = (iC & 128) != 0;
            n61Var.i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.c.j = c();
            n61 n61Var2 = this.c;
            c();
            n61Var2.getClass();
            if (this.c.h && !a()) {
                n61 n61Var3 = this.c;
                n61Var3.a = e(n61Var3.i);
                n61 n61Var4 = this.c;
                n61Var4.k = n61Var4.a[n61Var4.j];
            }
        } else {
            this.c.b = 1;
        }
        if (!a()) {
            boolean z = false;
            while (!z && !a() && this.c.c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        g();
                    } else if (iC3 == 249) {
                        this.c.d = new k61();
                        c();
                        int iC4 = c();
                        k61 k61Var = this.c.d;
                        int i2 = (iC4 & 28) >> 2;
                        k61Var.g = i2;
                        if (i2 == 0) {
                            k61Var.g = 1;
                        }
                        k61Var.f = (iC4 & 1) != 0;
                        int iF = f();
                        if (iF < 2) {
                            iF = 10;
                        }
                        k61 k61Var2 = this.c.d;
                        k61Var2.i = iF * 10;
                        k61Var2.h = c();
                        c();
                    } else if (iC3 == 254) {
                        g();
                    } else if (iC3 != 255) {
                        g();
                    } else {
                        d();
                        StringBuilder sb2 = new StringBuilder();
                        for (int i3 = 0; i3 < 11; i3++) {
                            sb2.append((char) this.a[i3]);
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                byte[] bArr = this.a;
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b2 = bArr[2];
                                    this.c.getClass();
                                }
                                if (this.d > 0) {
                                }
                            } while (!a());
                        } else {
                            g();
                        }
                    }
                } else if (iC2 == 44) {
                    n61 n61Var5 = this.c;
                    if (n61Var5.d == null) {
                        n61Var5.d = new k61();
                    }
                    n61Var5.d.a = f();
                    this.c.d.b = f();
                    this.c.d.c = f();
                    this.c.d.d = f();
                    int iC5 = c();
                    boolean z2 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    k61 k61Var3 = this.c.d;
                    k61Var3.e = (iC5 & 64) != 0;
                    if (z2) {
                        k61Var3.k = e(iPow);
                    } else {
                        k61Var3.k = null;
                    }
                    this.c.d.j = this.b.position();
                    c();
                    g();
                    if (!a()) {
                        n61 n61Var6 = this.c;
                        n61Var6.c++;
                        n61Var6.e.add(n61Var6.d);
                    }
                } else if (iC2 != 59) {
                    this.c.b = 1;
                } else {
                    z = true;
                }
            }
            n61 n61Var7 = this.c;
            if (n61Var7.c < 0) {
                n61Var7.b = 1;
            }
        }
        return this.c;
    }

    public final int c() {
        try {
            return this.b.get() & ExifInterface.MARKER;
        } catch (Exception unused) {
            this.c.b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.d = iC;
        if (iC <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            try {
                int i2 = this.d;
                if (i >= i2) {
                    return;
                }
                int i3 = i2 - i;
                this.b.get(this.a, i, i3);
                i += i3;
            } catch (Exception unused) {
                this.c.b = 1;
                return;
            }
        }
    }

    @Nullable
    public final int[] e(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = bArr[i3] & ExifInterface.MARKER;
                int i6 = i4 + 1;
                int i7 = bArr[i4] & ExifInterface.MARKER;
                int i8 = i6 + 1;
                int i9 = i2 + 1;
                iArr[i2] = (i5 << 16) | ViewCompat.MEASURED_STATE_MASK | (i7 << 8) | (bArr[i6] & ExifInterface.MARKER);
                i3 = i8;
                i2 = i9;
            }
        } catch (BufferUnderflowException unused) {
            this.c.b = 1;
        }
        return iArr;
    }

    public final int f() {
        return this.b.getShort();
    }

    public final void g() {
        int iC;
        do {
            iC = c();
            this.b.position(Math.min(this.b.position() + iC, this.b.limit()));
        } while (iC > 0);
    }
}
