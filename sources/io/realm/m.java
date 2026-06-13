package io.realm;

import android.content.Context;
import defpackage.a11;
import defpackage.bd2;
import defpackage.cr2;
import defpackage.gr2;
import defpackage.i0;
import defpackage.ir2;
import defpackage.k03;
import defpackage.p12;
import defpackage.p70;
import defpackage.sy0;
import defpackage.t6;
import defpackage.th3;
import defpackage.tr2;
import defpackage.ur2;
import io.realm.exceptions.RealmException;
import io.realm.exceptions.RealmFileException;
import io.realm.l;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final Object p;
    public static final ur2 q;
    public static Boolean r;
    public final File a;
    public final String b;
    public final String c;
    public final byte[] e;
    public final long f;
    public final ir2 g;
    public final int i;
    public final ur2 j;
    public final k03 k;
    public final String d = null;
    public final boolean h = false;
    public final l.a l = null;
    public final boolean m = false;
    public final CompactOnLaunchCallback n = null;
    public final boolean o = false;

    public static class a {
        public File a;
        public String b;
        public byte[] c;
        public long d;
        public ir2 e;
        public int f;
        public HashSet<Object> g = new HashSet<>();
        public HashSet<Class<? extends gr2>> h = new HashSet<>();
        public tr2 i;

        public a(Context context) {
            if (context == null) {
                throw new IllegalStateException("Call `Realm.init(Context)` before creating a RealmConfiguration");
            }
            cr2.a(context);
            this.a = context.getFilesDir();
            this.b = "default.realm";
            this.c = null;
            this.d = 0L;
            this.e = null;
            this.f = 1;
            Object obj = m.p;
            if (obj != null) {
                this.g.add(obj);
            }
        }

        public final m a() {
            ur2 p70Var;
            boolean zBooleanValue;
            if (this.i == null) {
                Object obj = m.p;
                synchronized (m.class) {
                    if (m.r == null) {
                        try {
                            int i = a11.a;
                            m.r = Boolean.TRUE;
                        } catch (ClassNotFoundException unused) {
                            m.r = Boolean.FALSE;
                        }
                    }
                    zBooleanValue = m.r.booleanValue();
                }
                if (zBooleanValue) {
                    this.i = new tr2();
                }
            }
            File file = this.a;
            String str = this.b;
            File file2 = new File(this.a, this.b);
            try {
                String canonicalPath = file2.getCanonicalPath();
                byte[] bArr = this.c;
                long j = this.d;
                ir2 ir2Var = this.e;
                int i2 = this.f;
                HashSet<Object> hashSet = this.g;
                HashSet<Class<? extends gr2>> hashSet2 = this.h;
                if (hashSet2.size() > 0) {
                    p70Var = new sy0(m.q, hashSet2);
                } else if (hashSet.size() == 1) {
                    p70Var = m.b(hashSet.iterator().next().getClass().getCanonicalName());
                } else {
                    ur2[] ur2VarArr = new ur2[hashSet.size()];
                    int i3 = 0;
                    Iterator<Object> it = hashSet.iterator();
                    while (it.hasNext()) {
                        ur2VarArr[i3] = m.b(it.next().getClass().getCanonicalName());
                        i3++;
                    }
                    p70Var = new p70(ur2VarArr);
                }
                return new m(file, str, canonicalPath, bArr, j, ir2Var, i2, p70Var, this.i);
            } catch (IOException e) {
                RealmFileException.Kind kind = RealmFileException.Kind.ACCESS_ERROR;
                StringBuilder sbA = p12.a("Could not resolve the canonical path to the Realm file: ");
                sbA.append(file2.getAbsolutePath());
                throw new RealmFileException(kind, sbA.toString(), e);
            }
        }
    }

    static {
        Object objNewInstance;
        Object obj = l.k;
        try {
            Constructor<?> constructor = DefaultRealmModule.class.getDeclaredConstructors()[0];
            constructor.setAccessible(true);
            objNewInstance = constructor.newInstance(new Object[0]);
        } catch (ClassNotFoundException unused) {
            objNewInstance = null;
        } catch (IllegalAccessException e) {
            throw new RealmException("Could not create an instance of io.realm.DefaultRealmModule", e);
        } catch (InstantiationException e2) {
            throw new RealmException("Could not create an instance of io.realm.DefaultRealmModule", e2);
        } catch (InvocationTargetException e3) {
            throw new RealmException("Could not create an instance of io.realm.DefaultRealmModule", e3);
        }
        p = objNewInstance;
        if (objNewInstance == null) {
            q = null;
            return;
        }
        ur2 ur2VarB = b(objNewInstance.getClass().getCanonicalName());
        if (!ur2VarB.m()) {
            throw new ExceptionInInitializerError("RealmTransformer doesn't seem to be applied. Please update the project configuration to use the Realm Gradle plugin. See https://realm.io/news/android-installation-change/");
        }
        q = ur2VarB;
    }

    public m(File file, String str, String str2, byte[] bArr, long j, ir2 ir2Var, int i, ur2 ur2Var, k03 k03Var) {
        this.a = file;
        this.b = str;
        this.c = str2;
        this.e = bArr;
        this.f = j;
        this.g = ir2Var;
        this.i = i;
        this.j = ur2Var;
        this.k = k03Var;
    }

    public static ur2 b(String str) {
        String[] strArrSplit = str.split("\\.");
        String str2 = String.format(Locale.US, "io.realm.%s%s", strArrSplit[strArrSplit.length - 1], "Mediator");
        try {
            Constructor<?> constructor = Class.forName(str2).getDeclaredConstructors()[0];
            constructor.setAccessible(true);
            return (ur2) constructor.newInstance(new Object[0]);
        } catch (ClassNotFoundException e) {
            throw new RealmException(th3.a("Could not find ", str2), e);
        } catch (IllegalAccessException e2) {
            throw new RealmException(th3.a("Could not create an instance of ", str2), e2);
        } catch (InstantiationException e3) {
            throw new RealmException(th3.a("Could not create an instance of ", str2), e3);
        } catch (InvocationTargetException e4) {
            throw new RealmException(th3.a("Could not create an instance of ", str2), e4);
        }
    }

    public final byte[] a() {
        byte[] bArr = this.e;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final k03 c() {
        k03 k03Var = this.k;
        if (k03Var != null) {
            return k03Var;
        }
        throw new UnsupportedOperationException("RxJava seems to be missing from the classpath. Remember to add it as a compile dependency. See https://realm.io/docs/java/latest/#rxjava for more details.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f != mVar.f || this.h != mVar.h || this.m != mVar.m || this.o != mVar.o) {
            return false;
        }
        File file = this.a;
        if (file == null ? mVar.a != null : !file.equals(mVar.a)) {
            return false;
        }
        String str = this.b;
        if (str == null ? mVar.b != null : !str.equals(mVar.b)) {
            return false;
        }
        if (!this.c.equals(mVar.c)) {
            return false;
        }
        String str2 = this.d;
        if (str2 == null ? mVar.d != null : !str2.equals(mVar.d)) {
            return false;
        }
        if (!Arrays.equals(this.e, mVar.e)) {
            return false;
        }
        ir2 ir2Var = this.g;
        if (ir2Var == null ? mVar.g != null : !ir2Var.equals(mVar.g)) {
            return false;
        }
        if (this.i != mVar.i || !this.j.equals(mVar.j)) {
            return false;
        }
        if (this.k == null ? mVar.k != null : !(mVar.k instanceof tr2)) {
            return false;
        }
        l.a aVar = this.l;
        if (aVar == null ? mVar.l != null : !aVar.equals(mVar.l)) {
            return false;
        }
        CompactOnLaunchCallback compactOnLaunchCallback = this.n;
        CompactOnLaunchCallback compactOnLaunchCallback2 = mVar.n;
        return compactOnLaunchCallback != null ? compactOnLaunchCallback.equals(compactOnLaunchCallback2) : compactOnLaunchCallback2 == null;
    }

    public final int hashCode() {
        File file = this.a;
        int iHashCode = (file != null ? file.hashCode() : 0) * 31;
        String str = this.b;
        int iA = i0.a(this.c, (iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31);
        String str2 = this.d;
        int iHashCode2 = (Arrays.hashCode(this.e) + ((iA + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31;
        long j = this.f;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        ir2 ir2Var = this.g;
        int iHashCode3 = (((this.j.hashCode() + ((t6.b(this.i) + ((((i + (ir2Var != null ? ir2Var.hashCode() : 0)) * 31) + (this.h ? 1 : 0)) * 31)) * 31)) * 31) + (this.k != null ? 37 : 0)) * 31;
        l.a aVar = this.l;
        int iHashCode4 = (((iHashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 31) + (this.m ? 1 : 0)) * 31;
        CompactOnLaunchCallback compactOnLaunchCallback = this.n;
        return ((iHashCode4 + (compactOnLaunchCallback != null ? compactOnLaunchCallback.hashCode() : 0)) * 31) + (this.o ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("realmDirectory: ");
        File file = this.a;
        i0.c(sbA, file != null ? file.toString() : "", "\n", "realmFileName : ");
        i0.c(sbA, this.b, "\n", "canonicalPath: ");
        i0.d(sbA, this.c, "\n", "key: ", "[length: ");
        sbA.append(this.e == null ? 0 : 64);
        sbA.append("]");
        sbA.append("\n");
        sbA.append("schemaVersion: ");
        sbA.append(Long.toString(this.f));
        sbA.append("\n");
        sbA.append("migration: ");
        sbA.append(this.g);
        sbA.append("\n");
        sbA.append("deleteRealmIfMigrationNeeded: ");
        sbA.append(this.h);
        sbA.append("\n");
        sbA.append("durability: ");
        sbA.append(bd2.a(this.i));
        sbA.append("\n");
        sbA.append("schemaMediator: ");
        sbA.append(this.j);
        sbA.append("\n");
        sbA.append("readOnly: ");
        sbA.append(this.m);
        sbA.append("\n");
        sbA.append("compactOnLaunch: ");
        sbA.append(this.n);
        return sbA.toString();
    }
}
