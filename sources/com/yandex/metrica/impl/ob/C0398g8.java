package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.yandex.metrica.impl.ac.CrashpadHelper;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 21)
public class C0398g8 {
    private static final Set<String> m;

    @NonNull
    private final Context a;

    @NonNull
    private final InterfaceExecutorC0786vn b;

    @Nullable
    private final File c;

    @NonNull
    private final List<String> d;

    @Nullable
    private final File e;

    @Nullable
    private final File f;

    @NonNull
    private final Ym<Void, String> g;

    @NonNull
    private final C0685rm h;

    @NonNull
    private final C0373f8 i;

    @NonNull
    private final Callable<String> j;

    @NonNull
    private final Y7 k;

    @NonNull
    private final L0 l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8$a */
    public class a implements Ym<Void, String> {
        @Override // com.yandex.metrica.impl.ob.Ym
        public String a(Void r1) {
            return CrashpadHelper.getLibraryVersion();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8$b */
    public class b implements Callable<String> {
        @Override // java.util.concurrent.Callable
        public String call() {
            return CrashpadHelper.getLibDirInsideApk();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8$c */
    @VisibleForTesting
    public static class c implements Ym<File, Boolean> {
        @Override // com.yandex.metrica.impl.ob.Ym
        public /* bridge */ /* synthetic */ Boolean a(File file) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.g8$d */
    @VisibleForTesting
    public static class d implements Ym<File, Boolean> {
        private final String a;

        public d(String str) {
            this.a = str;
        }

        @Override // com.yandex.metrica.impl.ob.Ym
        public Boolean a(File file) {
            return Boolean.valueOf(!file.getName().endsWith(this.a));
        }
    }

    static {
        HashSet hashSet = new HashSet();
        m = hashSet;
        hashSet.add("armeabi-v7a");
        hashSet.add("arm64-v8a");
        hashSet.add("x86");
        hashSet.add("x86_64");
    }

    public C0398g8(@NonNull Context context, @NonNull L0 l0, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(context, l0, interfaceExecutorC0786vn, Arrays.asList("libappmetrica_crashpad_handler.so", "libappmetrica_handler.so"));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.yandex.metrica.impl.ob.C0497k8 a() {
        /*
            r10 = this;
            java.io.File r0 = r10.c
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lf
            boolean r0 = r0.exists()
            if (r0 != 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            r3 = 0
            if (r0 == 0) goto La8
            android.os.SystemClock.elapsedRealtime()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "-"
            r0.append(r4)
            com.yandex.metrica.impl.ob.Ym<java.lang.Void, java.lang.String> r4 = r10.g
            java.lang.Object r4 = r4.a(r3)
            java.lang.String r4 = (java.lang.String) r4
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.yandex.metrica.impl.ob.rm r4 = r10.h
            java.lang.String r4 = r4.a()
            if (r4 == 0) goto La7
            java.io.File r5 = r10.f
            if (r5 != 0) goto L3c
            goto L5d
        L3c:
            boolean r5 = r5.exists()
            if (r5 != 0) goto L5f
            java.io.File r5 = r10.f
            boolean r5 = r5.mkdirs()
            if (r5 != 0) goto L4b
            goto L5d
        L4b:
            java.io.File r5 = r10.e
            if (r5 == 0) goto L5d
            boolean r5 = r5.setExecutable(r1, r2)
            if (r5 != 0) goto L56
            goto L5d
        L56:
            java.io.File r5 = r10.f
            boolean r5 = r5.setExecutable(r1, r2)
            goto L60
        L5d:
            r5 = 0
            goto L60
        L5f:
            r5 = 1
        L60:
            if (r5 == 0) goto La7
            com.yandex.metrica.impl.ob.g8$d r5 = new com.yandex.metrica.impl.ob.g8$d
            r5.<init>(r0)
            com.yandex.metrica.impl.ob.vn r6 = r10.b
            com.yandex.metrica.impl.ob.h8 r7 = new com.yandex.metrica.impl.ob.h8
            r7.<init>(r10, r5)
            com.yandex.metrica.impl.ob.un r6 = (com.yandex.metrica.impl.ob.C0761un) r6
            r6.execute(r7)
            java.util.List<java.lang.String> r5 = r10.d
            java.util.Iterator r5 = r5.iterator()
        L79:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto La7
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            com.yandex.metrica.impl.ob.f8 r7 = r10.i
            r8 = 2
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r8[r2] = r4
            r8[r1] = r6
            java.lang.String r9 = "lib/%s/%s"
            java.lang.String r8 = java.lang.String.format(r9, r8)
            java.lang.String r6 = defpackage.th3.a(r6, r0)
            java.lang.String r6 = r7.a(r8, r6)
            android.os.SystemClock.elapsedRealtime()
            if (r6 == 0) goto L79
            com.yandex.metrica.impl.ob.k8 r0 = new com.yandex.metrica.impl.ob.k8
            r0.<init>(r6, r2, r3)
            r3 = r0
        La7:
            return r3
        La8:
            java.io.File r0 = r10.c
            java.lang.String r0 = r0.getAbsolutePath()
            com.yandex.metrica.impl.ob.k8 r1 = new com.yandex.metrica.impl.ob.k8
            r1.<init>(r0, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0398g8.a():com.yandex.metrica.impl.ob.k8");
    }

    @Nullable
    private File c() {
        String strCall;
        try {
            strCall = this.j.call();
        } catch (Throwable unused) {
            strCall = null;
        }
        if (TextUtils.isEmpty(strCall)) {
            return null;
        }
        this.l.getClass();
        return new File(strCall);
    }

    @Nullable
    @WorkerThread
    public C0497k8 b() {
        X7 x7;
        C0497k8 c0497k8 = null;
        if (U2.a(29)) {
            File fileC = c();
            if (fileC == null) {
                return null;
            }
            for (String str : this.d) {
                this.l.getClass();
                File file = new File(fileC, str);
                if (file.exists()) {
                    return new C0497k8(file.getAbsolutePath(), true, null);
                }
            }
            return null;
        }
        if (!U2.a(23)) {
            return a();
        }
        Y7 y7 = this.k;
        Context context = this.a;
        String strA = this.h.a();
        y7.getClass();
        try {
            String[] strArrA = AbstractC0522l8.a(context, strA);
            x7 = new X7(strArrA[0], strArrA[1], Environment.getDataDirectory().getAbsolutePath());
        } catch (Throwable unused) {
            x7 = null;
        }
        if (x7 != null) {
            File fileC2 = c();
            if (fileC2 != null) {
                Iterator<String> it = this.d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String next = it.next();
                    this.l.getClass();
                    File file2 = new File(fileC2, next);
                    if (file2.exists()) {
                        c0497k8 = new C0497k8(file2.getAbsolutePath(), false, x7);
                        break;
                    }
                }
            } else {
                c0497k8 = new C0497k8("stub", false, x7);
            }
        }
        if (c0497k8 == null || c0497k8.d == null) {
            return a();
        }
        ((C0761un) this.b).execute(new RunnableC0423h8(this, new c()));
        return c0497k8;
    }

    private C0398g8(@NonNull Context context, @NonNull L0 l0, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull List<String> list) {
        this(context, interfaceExecutorC0786vn, list, l0, l0.a(l0.a(context), list.get(0)), l0.b(context.getCacheDir(), "appmetrica_crashpad_handler_extracted"), new a(), new b(), new C0685rm(m));
    }

    private C0398g8(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull List<String> list, @NonNull L0 l0, @Nullable File file, @Nullable File file2, @NonNull Ym<Void, String> ym, @NonNull Callable<String> callable, @NonNull C0685rm c0685rm) {
        this(context, interfaceExecutorC0786vn, list, file, file2, ym, callable, c0685rm, new C0373f8(context, file2), new Y7(), l0);
    }

    @VisibleForTesting
    public C0398g8(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull List<String> list, @Nullable File file, @Nullable File file2, @NonNull Ym<Void, String> ym, @NonNull Callable<String> callable, @NonNull C0685rm c0685rm, @NonNull C0373f8 c0373f8, @NonNull Y7 y7, @NonNull L0 l0) {
        this.a = context;
        this.b = interfaceExecutorC0786vn;
        this.d = list;
        this.c = file;
        this.e = context.getCacheDir();
        this.f = file2;
        this.g = ym;
        this.j = callable;
        this.h = c0685rm;
        this.i = c0373f8;
        this.k = y7;
        this.l = l0;
    }

    @VisibleForTesting
    public void a(@NonNull Ym<File, Boolean> ym) {
        File[] fileArrListFiles;
        File file = this.f;
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (ym.a(file2).booleanValue()) {
                file2.delete();
            }
        }
    }
}
