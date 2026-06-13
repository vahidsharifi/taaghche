package defpackage;

import android.os.AsyncTask;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import nene.downloadmanager.exceptions.downloadfail.NeneStorageException;

/* JADX INFO: loaded from: classes3.dex */
public final class jy0 {
    public static final String a = f72.b("FileManager");
    public static jy0 b = null;
    public static final Map<String, b> c = new HashMap();
    public static final BlockingQueue<Runnable> d;
    public static final ThreadPoolExecutor e;

    public static class a extends AsyncTask<Void, Void, Void> {
        public jy0 a;
        public String b;
        public boolean c;
        public boolean d;

        public a(jy0 jy0Var, @NonNull String str, boolean z, boolean z2) {
            this.a = jy0Var;
            this.b = str;
            this.c = z;
            this.d = z2;
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            try {
                jy0.a(this.b, this.c, this.d);
            } catch (NeneStorageException e) {
                f72.g(jy0.a, "Could not delete downloaded files", e);
            }
            this.a.e(this.b);
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
        }
    }

    public static class b {
        public boolean a = false;
        public boolean b = false;
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iMax = Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        int i = (iAvailableProcessors * 2) + 1;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(i);
        d = linkedBlockingQueue;
        e = new ThreadPoolExecutor(iMax, i, 30L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(@androidx.annotation.NonNull java.lang.String r7, boolean r8, boolean r9) throws nene.downloadmanager.exceptions.downloadfail.NeneStorageException {
        /*
            android.text.TextUtils.isEmpty(r7)
            java.io.File r0 = new java.io.File
            r0.<init>(r7)
            java.lang.String r7 = r0.getName()
            java.lang.String r1 = ".part-"
            java.lang.String r1 = defpackage.th3.a(r7, r1)
            java.io.File r0 = r0.getParentFile()
            if (r0 == 0) goto L61
            boolean r2 = r0.exists()
            if (r2 != 0) goto L1f
            goto L61
        L1f:
            boolean r2 = r0.isDirectory()
            if (r2 == 0) goto L5b
            java.io.File[] r2 = r0.listFiles()
            if (r2 != 0) goto L2c
            goto L5b
        L2c:
            r0 = 0
            int r3 = r2.length
            r4 = 0
        L2f:
            if (r4 >= r3) goto L57
            r5 = r2[r4]
            if (r8 == 0) goto L45
            java.lang.String r6 = r5.getName()     // Catch: nene.downloadmanager.exceptions.downloadfail.NeneStorageException -> L43
            boolean r6 = r6.equals(r7)     // Catch: nene.downloadmanager.exceptions.downloadfail.NeneStorageException -> L43
            if (r6 == 0) goto L45
            defpackage.g82.b(r5)     // Catch: nene.downloadmanager.exceptions.downloadfail.NeneStorageException -> L43
            goto L54
        L43:
            r0 = move-exception
            goto L54
        L45:
            if (r9 == 0) goto L54
            java.lang.String r6 = r5.getName()     // Catch: nene.downloadmanager.exceptions.downloadfail.NeneStorageException -> L43
            boolean r6 = r6.startsWith(r1)     // Catch: nene.downloadmanager.exceptions.downloadfail.NeneStorageException -> L43
            if (r6 == 0) goto L54
            defpackage.g82.b(r5)     // Catch: nene.downloadmanager.exceptions.downloadfail.NeneStorageException -> L43
        L54:
            int r4 = r4 + 1
            goto L2f
        L57:
            if (r0 != 0) goto L5a
            return
        L5a:
            throw r0
        L5b:
            r0.toString()
            r0.isDirectory()
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy0.a(java.lang.String, boolean, boolean):void");
    }

    public static jy0 d() {
        if (b == null) {
            synchronized (jy0.class) {
                if (b == null) {
                    b = new jy0();
                }
            }
        }
        return b;
    }

    public final void b(@NonNull String str, boolean z, boolean z2) {
        TextUtils.isEmpty(str);
        if (kx0.h <= 0) {
            kx0.h = Looper.getMainLooper().getThread().getId();
        }
        if (Thread.currentThread().getId() == kx0.h) {
            try {
                f(str, 0L);
            } catch (InterruptedException e2) {
                f72.g(a, "With 0 sleep time, cannot get InterruptedException", e2);
            }
            new a(this, str, z, z2).executeOnExecutor(e, new Void[0]);
            return;
        }
        try {
            a(str, z, z2);
        } catch (NeneStorageException e3) {
            f72.g(a, "Could not delete downloaded files", e3);
        }
        e(str);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, jy0$b>] */
    public final void c(@NonNull String str, boolean z) {
        TextUtils.isEmpty(str);
        ?? r0 = c;
        synchronized (r0) {
            b bVar = (b) r0.get(str);
            if (bVar == null) {
                b(str, z, true);
            } else {
                if (z) {
                    bVar.a = true;
                }
                bVar.b = true;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, jy0$b>] */
    public final boolean e(String str) {
        ?? r0 = c;
        synchronized (r0) {
            b bVar = (b) r0.remove(str);
            if (bVar == null) {
                return false;
            }
            boolean z = bVar.a;
            if (z || bVar.b) {
                b(str, z, bVar.b);
            }
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, jy0$b>] */
    public final boolean f(@NonNull String str, long j) throws InterruptedException {
        ?? r0 = c;
        synchronized (r0) {
            b bVar = (b) r0.put(str, new b());
            if (bVar == null) {
                return true;
            }
            r0.put(str, bVar);
            if (j <= 0) {
                return false;
            }
            Thread.sleep(j);
            return false;
        }
    }
}
