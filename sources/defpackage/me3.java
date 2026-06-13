package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.e61;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class me3 implements e61 {

    @ColorInt
    public int[] a;
    public final e61.a c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;
    public byte[] i;

    @ColorInt
    public int[] j;
    public int k;
    public n61 l;
    public Bitmap m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;

    @Nullable
    public Boolean s;

    @ColorInt
    public final int[] b = new int[256];

    @NonNull
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList, java.util.List<k61>] */
    public me3(@NonNull e61.a aVar, n61 n61Var, ByteBuffer byteBuffer, int i) {
        this.c = aVar;
        this.l = new n61();
        synchronized (this) {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this.o = 0;
            this.l = n61Var;
            this.k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.d.order(ByteOrder.LITTLE_ENDIAN);
            this.n = false;
            Iterator it = n61Var.e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((k61) it.next()).g == 3) {
                    this.n = true;
                    break;
                }
            }
            this.p = iHighestOneBit;
            int i2 = n61Var.f;
            this.r = i2 / iHighestOneBit;
            int i3 = n61Var.g;
            this.q = i3 / iHighestOneBit;
            this.i = ((d61) this.c).a(i2 * i3);
            e61.a aVar2 = this.c;
            int i4 = this.r * this.q;
            kd kdVar = ((d61) aVar2).b;
            this.j = kdVar == null ? new int[i4] : (int[]) kdVar.f(i4, int[].class);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList, java.util.List<k61>] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList, java.util.List<k61>] */
    @Override // defpackage.e61
    @Nullable
    public final synchronized Bitmap a() {
        if (this.l.c <= 0 || this.k < 0) {
            if (Log.isLoggable("me3", 3)) {
                int i = this.l.c;
            }
            this.o = 1;
        }
        int i2 = this.o;
        if (i2 != 1 && i2 != 2) {
            this.o = 0;
            if (this.e == null) {
                this.e = ((d61) this.c).a(255);
            }
            k61 k61Var = (k61) this.l.e.get(this.k);
            int i3 = this.k - 1;
            k61 k61Var2 = i3 >= 0 ? (k61) this.l.e.get(i3) : null;
            int[] iArr = k61Var.k;
            if (iArr == null) {
                iArr = this.l.a;
            }
            this.a = iArr;
            if (iArr == null) {
                this.o = 1;
                return null;
            }
            if (k61Var.f) {
                System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                int[] iArr2 = this.b;
                this.a = iArr2;
                iArr2[k61Var.h] = 0;
                if (k61Var.g == 2 && this.k == 0) {
                    this.s = Boolean.TRUE;
                }
            }
            return i(k61Var, k61Var2);
        }
        return null;
    }

    @Override // defpackage.e61
    public final void b() {
        this.k = (this.k + 1) % this.l.c;
    }

    @Override // defpackage.e61
    public final int c() {
        return this.l.c;
    }

    @Override // defpackage.e61
    public final void clear() {
        kd kdVar;
        kd kdVar2;
        kd kdVar3;
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null && (kdVar3 = ((d61) this.c).b) != null) {
            kdVar3.e(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null && (kdVar2 = ((d61) this.c).b) != null) {
            kdVar2.e(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            ((d61) this.c).a.a(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 == null || (kdVar = ((d61) this.c).b) == null) {
            return;
        }
        kdVar.e(bArr2);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<k61>] */
    @Override // defpackage.e61
    public final int d() {
        int i;
        n61 n61Var = this.l;
        int i2 = n61Var.c;
        if (i2 <= 0 || (i = this.k) < 0) {
            return 0;
        }
        if (i < 0 || i >= i2) {
            return -1;
        }
        return ((k61) n61Var.e.get(i)).i;
    }

    @Override // defpackage.e61
    public final int e() {
        return this.k;
    }

    @Override // defpackage.e61
    public final int f() {
        return (this.j.length * 4) + this.d.limit() + this.i.length;
    }

    public final Bitmap g() {
        Boolean bool = this.s;
        Bitmap.Config config = (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t;
        Bitmap bitmapE = ((d61) this.c).a.e(this.r, this.q, config);
        bitmapE.setHasAlpha(true);
        return bitmapE;
    }

    @Override // defpackage.e61
    @NonNull
    public final ByteBuffer getData() {
        return this.d;
    }

    public final void h(@NonNull Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v30, types: [short] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Bitmap i(defpackage.k61 r36, defpackage.k61 r37) {
        /*
            Method dump skipped, instruction units count: 1085
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me3.i(k61, k61):android.graphics.Bitmap");
    }
}
