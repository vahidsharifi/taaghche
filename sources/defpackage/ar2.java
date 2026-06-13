package defpackage;

import io.realm.internal.OsObjectStore;
import io.realm.internal.SharedRealm;
import io.realm.internal.Table;
import io.realm.l;
import io.realm.m;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class ar2 {
    public static final List<WeakReference<ar2>> e = new LinkedList();
    public static final Collection<ar2> f = new ConcurrentLinkedQueue();
    public final String b;
    public m c;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final EnumMap<a, b> a = new EnumMap<>(a.class);

    public enum a {
        TYPED_REALM,
        DYNAMIC_REALM;

        public static a a(Class<? extends io.realm.a> cls) {
            if (cls == l.class) {
                return TYPED_REALM;
            }
            if (cls == xo0.class) {
                return DYNAMIC_REALM;
            }
            throw new IllegalArgumentException("The type of Realm class must be Realm or DynamicRealm.");
        }
    }

    public static class b {
        public final ThreadLocal<io.realm.a> a = new ThreadLocal<>();
        public final ThreadLocal<Integer> b = new ThreadLocal<>();
        public int c = 0;
    }

    public ar2(String str) {
        this.b = str;
        for (a aVar : a.values()) {
            this.a.put(aVar, new b());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.lang.String r7, java.io.File r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8.exists()
            if (r0 == 0) goto L7
            goto L38
        L7:
            r0 = 0
            android.content.Context r1 = io.realm.a.g     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d
            java.io.InputStream r1 = r1.open(r7)     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6d
            if (r1 == 0) goto L47
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r8 = 4096(0x1000, float:5.74E-42)
            byte[] r8 = new byte[r8]     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L44
        L1d:
            int r3 = r1.read(r8)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L44
            r4 = -1
            if (r3 <= r4) goto L29
            r4 = 0
            r2.write(r8, r4, r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L44
            goto L1d
        L29:
            r1.close()     // Catch: java.io.IOException -> L2d
            goto L2e
        L2d:
            r0 = move-exception
        L2e:
            r2.close()     // Catch: java.io.IOException -> L32
            goto L36
        L32:
            r7 = move-exception
            if (r0 != 0) goto L36
            r0 = r7
        L36:
            if (r0 != 0) goto L39
        L38:
            return
        L39:
            io.realm.exceptions.RealmFileException r7 = new io.realm.exceptions.RealmFileException
            io.realm.exceptions.RealmFileException$Kind r8 = io.realm.exceptions.RealmFileException.Kind.ACCESS_ERROR
            r7.<init>(r8, r0)
            throw r7
        L41:
            r7 = move-exception
            r0 = r2
            goto L61
        L44:
            r8 = move-exception
            r0 = r2
            goto L66
        L47:
            io.realm.exceptions.RealmFileException r8 = new io.realm.exceptions.RealmFileException     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            io.realm.exceptions.RealmFileException$Kind r2 = io.realm.exceptions.RealmFileException.Kind.ACCESS_ERROR     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r3.<init>()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.String r4 = "Invalid input stream to the asset file: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r3.append(r7)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            r8.<init>(r2, r3)     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
            throw r8     // Catch: java.lang.Throwable -> L60 java.io.IOException -> L65
        L60:
            r7 = move-exception
        L61:
            r6 = r1
            r1 = r0
            r0 = r6
            goto L89
        L65:
            r8 = move-exception
        L66:
            r6 = r1
            r1 = r0
            r0 = r6
            goto L6f
        L6a:
            r7 = move-exception
            r1 = r0
            goto L89
        L6d:
            r8 = move-exception
            r1 = r0
        L6f:
            io.realm.exceptions.RealmFileException r2 = new io.realm.exceptions.RealmFileException     // Catch: java.lang.Throwable -> L88
            io.realm.exceptions.RealmFileException$Kind r3 = io.realm.exceptions.RealmFileException.Kind.ACCESS_ERROR     // Catch: java.lang.Throwable -> L88
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L88
            r4.<init>()     // Catch: java.lang.Throwable -> L88
            java.lang.String r5 = "Could not resolve the path to the asset file: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L88
            r4.append(r7)     // Catch: java.lang.Throwable -> L88
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L88
            r2.<init>(r3, r7, r8)     // Catch: java.lang.Throwable -> L88
            throw r2     // Catch: java.lang.Throwable -> L88
        L88:
            r7 = move-exception
        L89:
            if (r0 == 0) goto L90
            r0.close()     // Catch: java.io.IOException -> L8f
            goto L90
        L8f:
        L90:
            if (r1 == 0) goto L95
            r1.close()     // Catch: java.io.IOException -> L95
        L95:
            goto L97
        L96:
            throw r7
        L97:
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar2.a(java.lang.String, java.io.File):void");
    }

    public static <E extends io.realm.a> E b(m mVar, Class<E> cls) {
        E e2;
        io.realm.a xo0Var;
        ar2 ar2VarC = c(mVar.c, true);
        synchronized (ar2VarC) {
            b bVar = ar2VarC.a.get(a.a(cls));
            if (ar2VarC.d() == 0) {
                String str = mVar.d;
                SharedRealm sharedRealm = null;
                File file = (str == null || str.length() == 0) ^ true ? new File(mVar.a, mVar.b) : null;
                va2 va2Var = va2.a;
                va2 va2Var2 = va2.a;
                if (file != null) {
                    OsObjectStore.a(mVar, new zq2(file, mVar));
                }
                if (new File(mVar.c).exists()) {
                    try {
                        sharedRealm = SharedRealm.getInstance(mVar);
                        Table.s(sharedRealm);
                    } finally {
                        if (sharedRealm != null) {
                            sharedRealm.close();
                        }
                    }
                }
                ar2VarC.c = mVar;
            } else {
                ar2VarC.e(mVar);
            }
            if (bVar.a.get() == null) {
                if (cls == l.class) {
                    xo0Var = new l(ar2VarC);
                } else {
                    if (cls != xo0.class) {
                        throw new IllegalArgumentException("The type of Realm class must be Realm or DynamicRealm.");
                    }
                    xo0Var = new xo0(ar2VarC);
                }
                bVar.a.set(xo0Var);
                bVar.b.set(0);
                bVar.c++;
            }
            bVar.b.set(Integer.valueOf(bVar.b.get().intValue() + 1));
            e2 = (E) bVar.a.get();
        }
        return e2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static ar2 c(String str, boolean z) {
        ar2 ar2Var;
        List<WeakReference<ar2>> list = e;
        synchronized (list) {
            Iterator<WeakReference<ar2>> it = list.iterator();
            ar2Var = null;
            while (it.hasNext()) {
                ar2 ar2Var2 = it.next().get();
                if (ar2Var2 == null) {
                    it.remove();
                } else if (ar2Var2.b.equals(str)) {
                    ar2Var = ar2Var2;
                }
            }
            if (ar2Var == null && z) {
                ar2Var = new ar2(str);
                e.add(new WeakReference<>(ar2Var));
            }
        }
        return ar2Var;
    }

    public final int d() {
        Iterator<b> it = this.a.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().c;
        }
        return i;
    }

    public final void e(m mVar) {
        if (this.c.equals(mVar)) {
            return;
        }
        if (!Arrays.equals(this.c.a(), mVar.a())) {
            throw new IllegalArgumentException("Wrong key used to decrypt Realm.");
        }
        ir2 ir2Var = mVar.g;
        ir2 ir2Var2 = this.c.g;
        if (ir2Var2 != null && ir2Var != null && ir2.class.equals(ir2.class) && !ir2Var.equals(ir2Var2)) {
            StringBuilder sbA = p12.a("Configurations cannot be different if used to open the same file. The most likely cause is that equals() and hashCode() are not overridden in the migration class: ");
            sbA.append(mVar.g.getClass().getCanonicalName());
            throw new IllegalArgumentException(sbA.toString());
        }
        StringBuilder sbA2 = p12.a("Configurations cannot be different if used to open the same file. \nCached configuration: \n");
        sbA2.append(this.c);
        sbA2.append("\n\nNew configuration: \n");
        sbA2.append(mVar);
        throw new IllegalArgumentException(sbA2.toString());
    }
}
