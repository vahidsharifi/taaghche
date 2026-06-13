package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class in0 {
    public static final c a = new c();
    public static final a b = new a();
    public static final b c;
    public static final d d;
    public static final b e;
    public static final oc2<in0> f;
    public static final boolean g;

    public static class a extends in0 {
        @Override // defpackage.in0
        public final int a(int i, int i2, int i3, int i4) {
            return (b(i, i2, i3, i4) == 1.0f || in0.g) ? 2 : 1;
        }

        @Override // defpackage.in0
        public final float b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, in0.a.b(i, i2, i3, i4));
        }
    }

    public static class b extends in0 {
        @Override // defpackage.in0
        public final int a(int i, int i2, int i3, int i4) {
            return 2;
        }

        @Override // defpackage.in0
        public final float b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    public static class c extends in0 {
        @Override // defpackage.in0
        public final int a(int i, int i2, int i3, int i4) {
            return in0.g ? 2 : 1;
        }

        @Override // defpackage.in0
        public final float b(int i, int i2, int i3, int i4) {
            if (in0.g) {
                return Math.min(i3 / i, i4 / i2);
            }
            if (Math.max(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    public static class d extends in0 {
        @Override // defpackage.in0
        public final int a(int i, int i2, int i3, int i4) {
            return 2;
        }

        @Override // defpackage.in0
        public final float b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    static {
        b bVar = new b();
        c = bVar;
        d = new d();
        e = bVar;
        f = oc2.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", bVar);
        g = Build.VERSION.SDK_INT >= 19;
    }

    public abstract int a(int i, int i2, int i3, int i4);

    public abstract float b(int i, int i2, int i3, int i4);
}
