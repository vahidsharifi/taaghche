package defpackage;

import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class pe4 {
    public Object A;
    public final se4 a;
    public final Object[] b;
    public Class<?> c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int[] m;
    public int n;
    public int o;
    public int p = Integer.MAX_VALUE;
    public int q = Integer.MIN_VALUE;
    public int r = 0;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public Field x;
    public Object y;
    public Object z;

    public pe4(Class<?> cls, String str, Object[] objArr) {
        this.c = cls;
        se4 se4Var = new se4(str);
        this.a = se4Var;
        this.b = objArr;
        this.d = se4Var.b();
        int iB = se4Var.b();
        this.e = iB;
        if (iB == 0) {
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.k = 0;
            this.j = 0;
            this.l = 0;
            this.m = null;
            return;
        }
        int iB2 = se4Var.b();
        this.f = iB2;
        int iB3 = se4Var.b();
        this.g = se4Var.b();
        this.h = se4Var.b();
        this.k = se4Var.b();
        this.j = se4Var.b();
        this.i = se4Var.b();
        this.l = se4Var.b();
        int iB4 = se4Var.b();
        this.m = iB4 != 0 ? new int[iB4] : null;
        this.n = (iB2 << 1) + iB3;
    }

    public static Field b(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            throw new RuntimeException(h0.a(p0.c(ze.b(string, name.length() + ze.b(str, 40)), "Field ", str, " for ", name), " not found. Known fields are ", string));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe4.a():boolean");
    }

    public final Object c() {
        Object[] objArr = this.b;
        int i = this.n;
        this.n = i + 1;
        return objArr[i];
    }

    public final boolean d() {
        return (this.d & 1) == 1;
    }
}
