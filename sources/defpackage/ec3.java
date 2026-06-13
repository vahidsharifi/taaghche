package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(19)
public final class ec3 implements yx1 {
    public static final Bitmap.Config[] d;
    public static final Bitmap.Config[] e;
    public static final Bitmap.Config[] f;
    public static final Bitmap.Config[] g;
    public static final Bitmap.Config[] h;
    public final c a = new c();
    public final s71<b, Bitmap> b = new s71<>();
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> c = new HashMap();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @VisibleForTesting
    public static final class b implements zj2 {
        public final c a;
        public int b;
        public Bitmap.Config c;

        public b(c cVar) {
            this.a = cVar;
        }

        @Override // defpackage.zj2
        public final void a() {
            this.a.h(this);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.b == bVar.b && ns3.b(this.c, bVar.c);
        }

        public final int hashCode() {
            int i = this.b * 31;
            Bitmap.Config config = this.c;
            return i + (config != null ? config.hashCode() : 0);
        }

        public final String toString() {
            return ec3.h(this.b, this.c);
        }
    }

    @VisibleForTesting
    public static class c extends qi {
        @Override // defpackage.qi
        public final zj2 d() {
            return new b(this);
        }

        public final b i(int i, Bitmap.Config config) {
            b bVar = (b) e();
            bVar.b = i;
            bVar.c = config;
            return bVar;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        d = configArr;
        e = configArr;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String h(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    @Override // defpackage.yx1
    public final void a(Bitmap bitmap) {
        b bVarI = this.a.i(ns3.d(bitmap), bitmap.getConfig());
        this.b.b(bVarI, bitmap);
        NavigableMap<Integer, Integer> navigableMapI = i(bitmap.getConfig());
        Integer num = navigableMapI.get(Integer.valueOf(bVarI.b));
        navigableMapI.put(Integer.valueOf(bVarI.b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // defpackage.yx1
    @Nullable
    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iC = ns3.c(i, i2, config);
        b bVarI = this.a.i(iC, config);
        int i3 = 0;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i4 = a.a[config.ordinal()];
            configArr = i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? new Bitmap.Config[]{config} : h : g : f : d;
        } else {
            configArr = e;
        }
        int length = configArr.length;
        while (true) {
            if (i3 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i3];
            Integer numCeilingKey = i(config2).ceilingKey(Integer.valueOf(iC));
            if (numCeilingKey == null || numCeilingKey.intValue() > iC * 8) {
                i3++;
            } else if (numCeilingKey.intValue() != iC || (config2 != null ? !config2.equals(config) : config != null)) {
                this.a.h(bVarI);
                bVarI = this.a.i(numCeilingKey.intValue(), config2);
            }
        }
        Bitmap bitmapA = this.b.a(bVarI);
        if (bitmapA != null) {
            g(Integer.valueOf(bVarI.b), bitmapA);
            bitmapA.reconfigure(i, i2, config);
        }
        return bitmapA;
    }

    @Override // defpackage.yx1
    @Nullable
    public final Bitmap c() {
        Bitmap bitmapD = this.b.d();
        if (bitmapD != null) {
            g(Integer.valueOf(ns3.d(bitmapD)), bitmapD);
        }
        return bitmapD;
    }

    @Override // defpackage.yx1
    public final String d(int i, int i2, Bitmap.Config config) {
        return h(ns3.c(i, i2, config), config);
    }

    @Override // defpackage.yx1
    public final int e(Bitmap bitmap) {
        return ns3.d(bitmap);
    }

    @Override // defpackage.yx1
    public final String f(Bitmap bitmap) {
        return h(ns3.d(bitmap), bitmap.getConfig());
    }

    public final void g(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapI = i(bitmap.getConfig());
        Integer num2 = navigableMapI.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapI.remove(num);
                return;
            } else {
                navigableMapI.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + f(bitmap) + ", this: " + this);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final NavigableMap<Integer, Integer> i(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(config, treeMap);
        return treeMap;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap, java.util.Map<android.graphics.Bitmap$Config, java.util.NavigableMap<java.lang.Integer, java.lang.Integer>>] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.HashMap, java.util.Map<android.graphics.Bitmap$Config, java.util.NavigableMap<java.lang.Integer, java.lang.Integer>>] */
    public final String toString() {
        StringBuilder sbA = p12.a("SizeConfigStrategy{groupedMap=");
        sbA.append(this.b);
        sbA.append(", sortedSizes=(");
        for (Map.Entry entry : this.c.entrySet()) {
            sbA.append(entry.getKey());
            sbA.append('[');
            sbA.append(entry.getValue());
            sbA.append("], ");
        }
        if (!this.c.isEmpty()) {
            sbA.replace(sbA.length() - 2, sbA.length(), "");
        }
        sbA.append(")}");
        return sbA.toString();
    }
}
