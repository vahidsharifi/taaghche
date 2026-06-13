package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.C;
import com.microsoft.appcenter.CancellationException;
import com.microsoft.appcenter.crashes.b;
import com.microsoft.appcenter.persistence.Persistence;
import com.microsoft.appcenter.utils.DeviceInfoHelper;
import defpackage.oz;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class xg0 implements oz {
    public final Context a;
    public String b;
    public final UUID c;
    public final Map<String, a> d;
    public final Collection<oz.b> e;
    public final Persistence f;
    public final ii1 g;
    public final Set<ii1> h;
    public final Handler i;
    public boolean j;
    public boolean k;
    public rk0 l;
    public int m;

    @VisibleForTesting
    public class a {
        public final String a;
        public final int b;
        public final int d;
        public final ii1 f;
        public final oz.a g;
        public int h;
        public boolean i;
        public final Map<String, List<gv1>> e = new HashMap();
        public final Collection<String> j = new HashSet();
        public final RunnableC0200a k = new RunnableC0200a();
        public final long c = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;

        /* JADX INFO: renamed from: xg0$a$a, reason: collision with other inner class name */
        public class RunnableC0200a implements Runnable {
            public RunnableC0200a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                aVar.i = false;
                xg0.this.j(aVar);
            }
        }

        public a(String str, int i, int i2, ii1 ii1Var, oz.a aVar) {
            this.a = str;
            this.b = i;
            this.d = i2;
            this.f = ii1Var;
            this.g = aVar;
        }
    }

    public xg0(@NonNull Context context, String str, @NonNull xh0 xh0Var, @NonNull cf1 cf1Var, @NonNull Handler handler) {
        com.microsoft.appcenter.persistence.a aVar = new com.microsoft.appcenter.persistence.a(context);
        aVar.a = xh0Var;
        qa qaVar = new qa(cf1Var, xh0Var);
        this.a = context;
        this.b = str;
        this.c = ug1.a();
        this.d = new HashMap();
        this.e = new LinkedHashSet();
        this.f = aVar;
        this.g = qaVar;
        HashSet hashSet = new HashSet();
        this.h = hashSet;
        hashSet.add(qaVar);
        this.i = handler;
        this.j = true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashSet, java.util.Set<ii1>] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.HashMap, java.util.Map<java.lang.String, xg0$a>] */
    public final void a(String str, int i, int i2, ii1 ii1Var, oz.a aVar) {
        if (ii1Var == null) {
            ii1Var = this.g;
        }
        this.h.add(ii1Var);
        a aVar2 = new a(str, i, i2, ii1Var, aVar);
        this.d.put(str, aVar2);
        com.microsoft.appcenter.persistence.a aVar3 = (com.microsoft.appcenter.persistence.a) this.f;
        aVar3.getClass();
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.appendWhere("persistence_group = ?");
        int i3 = 0;
        try {
            Cursor cursorX = aVar3.b.x(sQLiteQueryBuilder, new String[]{"COUNT(*)"}, new String[]{str}, null);
            try {
                cursorX.moveToNext();
                i3 = cursorX.getInt(0);
                cursorX.close();
            } catch (Throwable th) {
                cursorX.close();
                throw th;
            }
        } catch (RuntimeException unused) {
        }
        aVar2.h = i3;
        if (this.b != null || this.g != ii1Var) {
            c(aVar2);
        }
        Iterator<oz.b> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a(str, aVar);
        }
    }

    @VisibleForTesting
    public final void b(a aVar) {
        if (aVar.i) {
            aVar.i = false;
            this.i.removeCallbacks(aVar.k);
            ma3.b("startTimerPrefix." + aVar.a);
        }
    }

    @VisibleForTesting
    public final void c(@NonNull a aVar) {
        Long lValueOf;
        String.format("checkPendingLogs(%s) pendingLogCount=%s batchTimeInterval=%s", aVar.a, Integer.valueOf(aVar.h), Long.valueOf(aVar.c));
        long j = aVar.c;
        if (j > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sbA = p12.a("startTimerPrefix.");
            sbA.append(aVar.a);
            long j2 = ma3.b.getLong(sbA.toString(), 0L);
            if (aVar.h <= 0) {
                if (j2 + aVar.c < jCurrentTimeMillis) {
                    StringBuilder sbA2 = p12.a("startTimerPrefix.");
                    sbA2.append(aVar.a);
                    ma3.b(sbA2.toString());
                }
            } else if (j2 == 0 || j2 > jCurrentTimeMillis) {
                StringBuilder sbA3 = p12.a("startTimerPrefix.");
                sbA3.append(aVar.a);
                String string = sbA3.toString();
                SharedPreferences.Editor editorEdit = ma3.b.edit();
                editorEdit.putLong(string, jCurrentTimeMillis);
                editorEdit.apply();
                lValueOf = Long.valueOf(aVar.c);
            } else {
                lValueOf = Long.valueOf(Math.max(aVar.c - (jCurrentTimeMillis - j2), 0L));
            }
        } else {
            int i = aVar.h;
            lValueOf = i >= aVar.b ? 0L : i > 0 ? Long.valueOf(j) : null;
        }
        if (lValueOf != null) {
            if (lValueOf.longValue() == 0) {
                j(aVar);
            } else {
                if (aVar.i) {
                    return;
                }
                aVar.i = true;
                this.i.postDelayed(aVar.k, lValueOf.longValue());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, xg0$a>] */
    public final void d(String str) {
        if (this.d.containsKey(str)) {
            this.f.a(str);
            Iterator<oz.b> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().b(str);
            }
        }
    }

    public final void e(a aVar) {
        ArrayList<gv1> arrayList = new ArrayList();
        this.f.b(aVar.a, Collections.emptyList(), 100, arrayList);
        if (arrayList.size() > 0 && aVar.g != null) {
            for (gv1 gv1Var : arrayList) {
                ((b) aVar.g).a(gv1Var);
                ((b) aVar.g).b(gv1Var, new CancellationException());
            }
        }
        if (arrayList.size() < 100 || aVar.g == null) {
            this.f.a(aVar.a);
        } else {
            e(aVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, xg0$a>] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.Collection<java.lang.String>, java.util.HashSet] */
    public final void f(@NonNull gv1 gv1Var, @NonNull String str, int i) {
        boolean z;
        String str2;
        a aVar = (a) this.d.get(str);
        if (aVar == null) {
            return;
        }
        if (this.k) {
            oz.a aVar2 = aVar.g;
            if (aVar2 != null) {
                ((b) aVar2).a(gv1Var);
                ((b) aVar.g).b(gv1Var, new CancellationException());
                return;
            }
            return;
        }
        Iterator<oz.b> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        if (((b0) gv1Var).f == null) {
            if (this.l == null) {
                try {
                    this.l = DeviceInfoHelper.a(this.a);
                } catch (DeviceInfoHelper.DeviceInfoException unused) {
                    return;
                }
            }
            ((b0) gv1Var).f = this.l;
        }
        b0 b0Var = (b0) gv1Var;
        if (b0Var.b == null) {
            b0Var.b = new Date();
        }
        Iterator<oz.b> it2 = this.e.iterator();
        while (it2.hasNext()) {
            it2.next().d(gv1Var, str, i);
        }
        Iterator<oz.b> it3 = this.e.iterator();
        loop2: while (true) {
            while (it3.hasNext()) {
                z = z || it3.next().e(gv1Var);
            }
        }
        if (z) {
            gv1Var.getType();
            return;
        }
        if (this.b == null && aVar.f == this.g) {
            gv1Var.getType();
            return;
        }
        try {
            this.f.g(gv1Var, str, i);
            Iterator<String> it4 = b0Var.c().iterator();
            if (it4.hasNext()) {
                String next = it4.next();
                int i2 = cf2.a;
                str2 = next.split("-")[0];
            } else {
                str2 = null;
            }
            if (aVar.j.contains(str2)) {
                return;
            }
            aVar.h++;
            if (this.j) {
                c(aVar);
            }
        } catch (Persistence.PersistenceException e) {
            oz.a aVar3 = aVar.g;
            if (aVar3 != null) {
                ((b) aVar3).a(gv1Var);
                ((b) aVar.g).b(gv1Var, e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, xg0$a>] */
    public final void g(String str) {
        a aVar = (a) this.d.remove(str);
        if (aVar != null) {
            b(aVar);
        }
        Iterator<oz.b> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().f(str);
        }
    }

    @WorkerThread
    public final boolean h(long j) {
        ld0 ld0Var = ((com.microsoft.appcenter.persistence.a) this.f).b;
        ld0Var.getClass();
        try {
            SQLiteDatabase sQLiteDatabaseY = ld0Var.y();
            long maximumSize = sQLiteDatabaseY.setMaximumSize(j);
            long pageSize = sQLiteDatabaseY.getPageSize();
            long j2 = j / pageSize;
            if (j % pageSize != 0) {
                j2++;
            }
            return maximumSize == j2 * pageSize;
        } catch (RuntimeException unused) {
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashMap, java.util.Map<java.lang.String, xg0$a>] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.List<gv1>>] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.List<java.lang.Long>>] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.HashMap, java.util.Map<java.lang.String, xg0$a>] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.HashSet, java.util.Set<ii1>] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.HashSet, java.util.Set<java.lang.Long>] */
    public final void i(boolean z, Exception exc) {
        oz.a aVar;
        this.j = false;
        this.k = z;
        this.m++;
        for (a aVar2 : this.d.values()) {
            b(aVar2);
            Iterator it = aVar2.e.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                it.remove();
                if (z && (aVar = aVar2.g) != null) {
                    Iterator it2 = ((List) entry.getValue()).iterator();
                    while (it2.hasNext()) {
                        ((b) aVar).b((gv1) it2.next(), exc);
                    }
                }
            }
        }
        for (ii1 ii1Var : this.h) {
            try {
                ii1Var.close();
            } catch (IOException unused) {
                l2.c(ii1Var);
            }
        }
        if (z) {
            Iterator it3 = this.d.values().iterator();
            while (it3.hasNext()) {
                e((a) it3.next());
            }
        } else {
            com.microsoft.appcenter.persistence.a aVar3 = (com.microsoft.appcenter.persistence.a) this.f;
            aVar3.d.clear();
            aVar3.c.clear();
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void j(@NonNull a aVar) {
        if (this.j) {
            int iMin = Math.min(aVar.h, aVar.b);
            b(aVar);
            if (aVar.e.size() == aVar.d) {
                return;
            }
            ArrayList arrayList = new ArrayList(iMin);
            String strB = this.f.b(aVar.a, aVar.j, iMin, arrayList);
            aVar.h -= iMin;
            if (strB == null) {
                return;
            }
            if (aVar.g != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((b) aVar.g).a((gv1) it.next());
                }
            }
            aVar.e.put(strB, arrayList);
            int i = this.m;
            hv1 hv1Var = new hv1();
            hv1Var.a = arrayList;
            aVar.f.e(this.b, this.c, hv1Var, new vg0(this, aVar, strB));
            this.i.post(new wg0(this, aVar, i));
        }
    }
}
