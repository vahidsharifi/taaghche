package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.yandex.metrica.impl.ob.A;
import com.yandex.metrica.impl.ob.C0287bo;
import com.yandex.metrica.impl.ob.C0696s8;
import com.yandex.metrica.impl.ob.R8;
import com.yandex.metrica.impl.ob.Yi;
import defpackage.p12;
import defpackage.ui1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0721t8 {
    private static final HashSet<Integer> o;
    private final ReentrantReadWriteLock a;
    private final Lock b;
    private final Lock c;
    private final C0796w8 d;
    private final a e;
    private final Object f;
    private final List<ContentValues> g;
    private final Context h;
    private final C0369f4 i;
    private final AtomicLong j;

    @NonNull
    private final List<Xb> k;

    @NonNull
    private final C0696s8 l;
    private volatile Cdo<Yi.b, Object> m;
    private final eo<Yi.b, Object> n;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t8$a */
    public class a extends C0866yn {

        @NonNull
        private final C0369f4 b;

        public a(@NonNull C0369f4 c0369f4) {
            this.b = c0369f4;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ArrayList arrayList;
            while (c()) {
                try {
                } catch (Throwable unused) {
                    d();
                }
                synchronized (this) {
                    if (C0721t8.a(C0721t8.this)) {
                        wait();
                    }
                    synchronized (C0721t8.this.f) {
                        arrayList = new ArrayList(C0721t8.this.g);
                        C0721t8.this.g.clear();
                    }
                    C0721t8.this.a(arrayList);
                    synchronized (this) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Integer.valueOf(C0721t8.this.a((ContentValues) it.next())));
                        }
                        Iterator it2 = C0721t8.this.k.iterator();
                        while (it2.hasNext()) {
                            ((Xb) it2.next()).a(arrayList2);
                        }
                        this.b.l().c();
                    }
                }
            }
        }
    }

    static {
        HashSet<Integer> hashSet = new HashSet<>();
        o = hashSet;
        hashSet.add(Integer.valueOf(EnumC0490k1.EVENT_TYPE_INIT.b()));
        hashSet.add(Integer.valueOf(EnumC0490k1.EVENT_TYPE_START.b()));
    }

    public C0721t8(@NonNull C0369f4 c0369f4, C0796w8 c0796w8, @NonNull C0696s8 c0696s8) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.b = reentrantReadWriteLock.readLock();
        this.c = reentrantReadWriteLock.writeLock();
        this.f = new Object();
        this.g = new ArrayList(3);
        AtomicLong atomicLong = new AtomicLong();
        this.j = atomicLong;
        this.k = new ArrayList();
        this.n = new eo<>();
        this.d = c0796w8;
        this.h = c0369f4.g();
        this.i = c0369f4;
        this.l = c0696s8;
        atomicLong.set(d());
        a aVar = new a(c0369f4);
        this.e = aVar;
        aVar.setName(a(c0369f4));
        a(c0369f4.v());
    }

    private static String a(InterfaceC0468j4 interfaceC0468j4) {
        StringBuilder sbA = p12.a("DatabaseWorker [");
        sbA.append(((C0369f4) interfaceC0468j4).e().c());
        sbA.append("]");
        return sbA.toString();
    }

    public void e() {
        this.e.start();
    }

    private long d() {
        SQLiteDatabase readableDatabase;
        this.b.lock();
        try {
            readableDatabase = this.d.getReadableDatabase();
        } catch (Throwable unused) {
        }
        long jA = readableDatabase != null ? C0439i.a(readableDatabase, "reports") : 0L;
        this.b.unlock();
        return jA;
    }

    @Nullable
    public Cursor b(long j, @NonNull EnumC0874z6 enumC0874z6) {
        SQLiteDatabase readableDatabase;
        this.b.lock();
        try {
            readableDatabase = this.d.getReadableDatabase();
        } catch (Throwable unused) {
        }
        Cursor cursorQuery = readableDatabase != null ? readableDatabase.query("reports", null, "session_id = ? AND session_type = ?", new String[]{Long.toString(j), Integer.toString(enumC0874z6.a())}, null, null, "number ASC", null) : null;
        this.b.unlock();
        return cursorQuery;
    }

    public long c() {
        this.b.lock();
        try {
            return this.j.get();
        } finally {
            this.b.unlock();
        }
    }

    private void a(@NonNull Ti ti) {
        jo loVar;
        jo loVar2;
        Yi.a aVar = null;
        Yi.a aVar2 = (!ti.f().p || ti.Q() == null) ? null : ti.Q().b;
        if (ti.f().p && ti.Q() != null) {
            aVar = ti.Q().a;
        }
        EnumMap enumMap = new EnumMap(Yi.b.class);
        Yi.b bVar = Yi.b.WIFI;
        if (aVar2 == null) {
            loVar = new fo();
        } else {
            loVar = new lo(new ko(new oo(), new po()), new Qm(), aVar2.a, aVar2.b);
        }
        enumMap.put(bVar, loVar);
        Yi.b bVar2 = Yi.b.CELL;
        if (aVar == null) {
            loVar2 = new fo();
        } else {
            loVar2 = new lo(new ko(new C0287bo.a(), new C0313co()), new Qm(), aVar.a, aVar.b);
        }
        enumMap.put(bVar2, loVar2);
        this.m = new Cdo<>(enumMap);
    }

    @NonNull
    public List<ContentValues> b() {
        ArrayList arrayList = new ArrayList();
        this.b.lock();
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase readableDatabase = this.d.getReadableDatabase();
                if (readableDatabase != null) {
                    cursorRawQuery = readableDatabase.rawQuery(R8.e.c, null);
                    while (cursorRawQuery.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues);
                        arrayList.add(contentValues);
                    }
                }
            } finally {
                U2.a(cursorRawQuery);
                this.b.unlock();
            }
        } catch (Throwable unused) {
            arrayList = new ArrayList();
        }
        return arrayList;
    }

    public long a(@NonNull Set<Integer> set) {
        this.b.lock();
        Cursor cursorRawQuery = null;
        long j = 0;
        try {
            SQLiteDatabase readableDatabase = this.d.getReadableDatabase();
            if (readableDatabase != null) {
                StringBuilder sb = new StringBuilder("SELECT count() FROM reports");
                if (!set.isEmpty()) {
                    sb.append(" WHERE ");
                }
                int i = 0;
                for (Integer num : set) {
                    if (i > 0) {
                        sb.append(" OR ");
                    }
                    sb.append("type == " + num);
                    i++;
                }
                cursorRawQuery = readableDatabase.rawQuery(sb.toString(), null);
                if (cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                }
            }
        } catch (Throwable unused) {
        }
        U2.a(cursorRawQuery);
        this.b.unlock();
        return j;
    }

    public void b(@NonNull Ti ti) {
        a(ti);
    }

    public void a(@NonNull Xb xb) {
        this.k.add(xb);
    }

    public void a(long j, EnumC0874z6 enumC0874z6, long j2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Long.valueOf(j));
        contentValues.put("start_time", Long.valueOf(j2));
        contentValues.put("server_time_offset", Long.valueOf(Om.c().a()));
        contentValues.put("obtained_before_first_sync", Boolean.valueOf(Om.c().e()));
        contentValues.put("type", Integer.valueOf(enumC0874z6.a()));
        new C0639q0(this.h).a(this.i.m()).a(contentValues).a();
        this.c.lock();
        try {
            SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.insertOrThrow("sessions", null, contentValues);
            }
        } catch (Throwable unused) {
        }
        this.c.unlock();
    }

    public void a(@NonNull C0562mn c0562mn, int i, @NonNull C0794w6 c0794w6, @NonNull A.a aVar, @NonNull C0444i4 c0444i4) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("number", Long.valueOf(c0794w6.a()));
        contentValues.put("global_number", Integer.valueOf(J0.d(i) ? c0444i4.a() : 0));
        contentValues.put("number_of_type", Integer.valueOf(c0444i4.a(i)));
        contentValues.put(NotificationCompat.MessagingStyle.Message.KEY_TIMESTAMP, Long.valueOf(c0794w6.b()));
        contentValues.put("session_id", Long.valueOf(c0794w6.c()));
        contentValues.put("session_type", Integer.valueOf(c0794w6.d().a()));
        new C0639q0(this.h).a(this.i.m()).a(contentValues).a(c0562mn, aVar, o.contains(Integer.valueOf(i)) ? this.n : this.m);
        synchronized (this.f) {
            this.g.add(contentValues);
        }
        synchronized (this.e) {
            this.e.notifyAll();
        }
    }

    public int a(long j) {
        this.c.lock();
        int iDelete = 0;
        try {
            int i = R8.a;
            SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
            if (writableDatabase != null) {
                iDelete = writableDatabase.delete("sessions", R8.e.d, new String[]{String.valueOf(j)});
            }
        } catch (Throwable unused) {
        }
        this.c.unlock();
        return iDelete;
    }

    public void a() {
        SQLiteDatabase writableDatabase;
        try {
            this.c.lock();
            if (this.j.get() > this.i.m().K() && (writableDatabase = this.d.getWritableDatabase()) != null) {
                this.j.addAndGet(-a(writableDatabase));
            }
        } catch (Throwable unused) {
        }
        this.c.unlock();
    }

    private int a(SQLiteDatabase sQLiteDatabase) {
        try {
            return this.l.a(sQLiteDatabase, "reports", String.format("%1$s IN (SELECT %1$s FROM %2$s ORDER BY CASE WHEN %3$s IN (%4$s) THEN 2 WHEN %3$s IN (%5$s) THEN 1 ELSE 0 END, %6$s LIMIT (SELECT count() FROM %2$s) / %7$s)", "id", "reports", "type", TextUtils.join(", ", J0.i), TextUtils.join(", ", J0.j), "id", 10), C0696s8.b.DB_OVERFLOW, this.i.e().a(), true).b;
        } catch (Throwable th) {
            ((Qh) Rh.a()).reportError("deleteExcessiveReports exception", th);
            return 0;
        }
    }

    public void a(long j, int i, int i2, boolean z) {
        List<ContentValues> list;
        if (i2 <= 0) {
            return;
        }
        this.c.lock();
        try {
            String str = String.format(Locale.US, "%1$s = %2$s AND %3$s = %4$s AND %5$s <= (SELECT %5$s FROM %6$s WHERE %1$s = %2$s AND %3$s = %4$s ORDER BY %5$s ASC LIMIT %7$s, 1)", "session_id", Long.toString(j), "session_type", Integer.toString(i), "id", "reports", Integer.toString(i2 - 1));
            SQLiteDatabase writableDatabase = this.d.getWritableDatabase();
            if (writableDatabase != null) {
                C0696s8.a aVarA = this.l.a(writableDatabase, "reports", str, C0696s8.b.BAD_REQUEST, this.i.e().a(), z);
                if (aVarA.a != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<ContentValues> it = aVarA.a.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(a(it.next())));
                    }
                    Iterator<Xb> it2 = this.k.iterator();
                    while (it2.hasNext()) {
                        it2.next().b(arrayList);
                    }
                }
                if (this.i.q().c() && (list = aVarA.a) != null) {
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        a(list.get(i3), "Event removed from db");
                    }
                }
                this.j.addAndGet(-aVarA.b);
            }
        } catch (Throwable unused) {
        }
        this.c.unlock();
    }

    @Nullable
    public Cursor a(Map<String, String> map) {
        SQLiteDatabase readableDatabase;
        this.b.lock();
        try {
            readableDatabase = this.d.getReadableDatabase();
        } catch (Throwable unused) {
        }
        Cursor cursorQuery = readableDatabase != null ? readableDatabase.query("sessions", null, a("id >= ?", map), a(new String[]{Long.toString(0L)}, map), null, null, "id ASC", null) : null;
        this.b.unlock();
        return cursorQuery;
    }

    @VisibleForTesting
    public void a(List<ContentValues> list) {
        SQLiteDatabase writableDatabase;
        if (list.isEmpty()) {
            return;
        }
        this.c.lock();
        SQLiteDatabase sQLiteDatabase = null;
        try {
            writableDatabase = this.d.getWritableDatabase();
            if (writableDatabase != null) {
                try {
                    writableDatabase.beginTransaction();
                    for (ContentValues contentValues : list) {
                        writableDatabase.insertOrThrow("reports", null, contentValues);
                        this.j.incrementAndGet();
                        a(contentValues, "Event saved to db");
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.j.get();
                } catch (Throwable unused) {
                    sQLiteDatabase = writableDatabase;
                    writableDatabase = sQLiteDatabase;
                }
            }
        } catch (Throwable unused2) {
        }
        U2.a(writableDatabase);
        this.c.unlock();
    }

    public ContentValues a(long j, EnumC0874z6 enumC0874z6) {
        ContentValues contentValues = new ContentValues();
        this.b.lock();
        Cursor cursorRawQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.d.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(String.format(Locale.US, "SELECT report_request_parameters FROM sessions WHERE id = %s AND type = %s ORDER BY id DESC LIMIT 1", Long.valueOf(j), Integer.valueOf(enumC0874z6.a())), null);
                if (cursorRawQuery.moveToNext()) {
                    ContentValues contentValues2 = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(cursorRawQuery, contentValues2);
                    contentValues = contentValues2;
                }
            }
            U2.a(cursorRawQuery);
            this.b.unlock();
        } catch (Throwable unused) {
            U2.a(cursorRawQuery);
            this.b.unlock();
        }
        return contentValues;
    }

    private static String a(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder(str);
        for (String str2 : map.keySet()) {
            sb.append(sb.length() > 0 ? " AND " : "");
            sb.append(str2 + " = ? ");
        }
        if (TextUtils.isEmpty(sb.toString())) {
            return null;
        }
        return sb.toString();
    }

    private static String[] a(String[] strArr, Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(strArr));
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private void a(ContentValues contentValues, String str) {
        Integer asInteger = contentValues.getAsInteger("type");
        if (J0.c(asInteger != null ? asInteger.intValue() : -1)) {
            StringBuilder sbB = ui1.b(str, ": ");
            String asString = contentValues.getAsString("name");
            int i = O2.a;
            if (asString == null) {
                asString = "";
            }
            sbB.append(asString);
            String asString2 = contentValues.getAsString("value");
            String str2 = asString2 != null ? asString2 : "";
            if (J0.e(a(contentValues)) && !TextUtils.isEmpty(str2)) {
                sbB.append(" with value ");
                sbB.append(str2);
            }
            this.i.q().b(sbB.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(ContentValues contentValues) {
        return contentValues.getAsInteger("type").intValue();
    }

    public static boolean a(C0721t8 c0721t8) {
        boolean zIsEmpty;
        synchronized (c0721t8.f) {
            zIsEmpty = c0721t8.g.isEmpty();
        }
        return zIsEmpty;
    }
}
