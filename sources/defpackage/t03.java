package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.firebase.messaging.Constants;
import defpackage.ei3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public final class t03 implements cu0, ei3 {
    public static final nq0 e = new nq0("proto");
    public final k23 a;
    public final m40 b;
    public final m40 c;
    public final du0 d;

    public interface a<T, U> {
        U apply(T t);
    }

    public static class b {
        public final String a;
        public final String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public t03(m40 m40Var, m40 m40Var2, du0 du0Var, k23 k23Var) {
        this.a = k23Var;
        this.b = m40Var;
        this.c = m40Var2;
        this.d = du0Var;
    }

    public static <T> T E(Cursor cursor, a<Cursor, T> aVar) {
        try {
            return aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static String y(Iterable<fg2> iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator<fg2> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(it.next().b());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // defpackage.cu0
    @Nullable
    public final fg2 L(mo3 mo3Var, vt0 vt0Var) {
        ky0.f("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", mo3Var.d(), vt0Var.g(), mo3Var.b());
        long jLongValue = ((Long) x(new r03(this, mo3Var, vt0Var))).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return new bh(jLongValue, mo3Var, vt0Var);
    }

    @Override // defpackage.cu0
    public final boolean M(mo3 mo3Var) {
        return ((Boolean) x(new s03(this, mo3Var))).booleanValue();
    }

    @Override // defpackage.cu0
    public final void O(final mo3 mo3Var, final long j) {
        x(new a(j, mo3Var) { // from class: o03
            public final long a;
            public final mo3 b;

            {
                this.a = j;
                this.b = mo3Var;
            }

            @Override // t03.a
            public final Object apply(Object obj) {
                long j2 = this.a;
                mo3 mo3Var2 = this.b;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                nq0 nq0Var = t03.e;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(j2));
                if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{mo3Var2.b(), String.valueOf(wk2.a(mo3Var2.d()))}) < 1) {
                    contentValues.put("backend_name", mo3Var2.b());
                    contentValues.put(Constants.FirelogAnalytics.PARAM_PRIORITY, Integer.valueOf(wk2.a(mo3Var2.d())));
                    sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                return null;
            }
        });
    }

    @Override // defpackage.cu0
    public final void P(Iterable<fg2> iterable) {
        if (iterable.iterator().hasNext()) {
            StringBuilder sbA = p12.a("UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ");
            sbA.append(y(iterable));
            String string = sbA.toString();
            SQLiteDatabase sQLiteDatabaseB = b();
            sQLiteDatabaseB.beginTransaction();
            try {
                sQLiteDatabaseB.compileStatement(string).execute();
                sQLiteDatabaseB.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseB.setTransactionSuccessful();
            } finally {
                sQLiteDatabaseB.endTransaction();
            }
        }
    }

    @Override // defpackage.ei3
    public final <T> T a(ei3.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseB = b();
        long jA = this.c.a();
        while (true) {
            try {
                sQLiteDatabaseB.beginTransaction();
                try {
                    T tExecute = aVar.execute();
                    sQLiteDatabaseB.setTransactionSuccessful();
                    return tExecute;
                } finally {
                    sQLiteDatabaseB.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (this.c.a() >= ((long) this.d.a()) + jA) {
                    throw new SynchronizationException("Timed out while trying to acquire the lock.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @VisibleForTesting
    public final SQLiteDatabase b() {
        k23 k23Var = this.a;
        k23Var.getClass();
        long jA = this.c.a();
        while (true) {
            try {
                return k23Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (this.c.a() >= ((long) this.d.a()) + jA) {
                    throw new SynchronizationException("Timed out while trying to open db.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Nullable
    public final Long g(SQLiteDatabase sQLiteDatabase, mo3 mo3Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(mo3Var.b(), String.valueOf(wk2.a(mo3Var.d()))));
        if (mo3Var.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(mo3Var.c(), 0));
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    @Override // defpackage.cu0
    public final int j() {
        long jA = this.b.a() - this.d.b();
        SQLiteDatabase sQLiteDatabaseB = b();
        sQLiteDatabaseB.beginTransaction();
        try {
            Integer numValueOf = Integer.valueOf(sQLiteDatabaseB.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(jA)}));
            sQLiteDatabaseB.setTransactionSuccessful();
            sQLiteDatabaseB.endTransaction();
            return numValueOf.intValue();
        } catch (Throwable th) {
            sQLiteDatabaseB.endTransaction();
            throw th;
        }
    }

    @Override // defpackage.cu0
    public final void k(Iterable<fg2> iterable) {
        if (iterable.iterator().hasNext()) {
            StringBuilder sbA = p12.a("DELETE FROM events WHERE _id in ");
            sbA.append(y(iterable));
            b().compileStatement(sbA.toString()).execute();
        }
    }

    @Override // defpackage.cu0
    public final Iterable<fg2> l(mo3 mo3Var) {
        return (Iterable) x(new p03(this, mo3Var));
    }

    @Override // defpackage.cu0
    public final Iterable<mo3> t() {
        SQLiteDatabase sQLiteDatabaseB = b();
        sQLiteDatabaseB.beginTransaction();
        try {
            List list = (List) E(sQLiteDatabaseB.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), l80.b);
            sQLiteDatabaseB.setTransactionSuccessful();
            return list;
        } finally {
            sQLiteDatabaseB.endTransaction();
        }
    }

    @Override // defpackage.cu0
    public final long u(mo3 mo3Var) {
        Cursor cursorRawQuery = b().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{mo3Var.b(), String.valueOf(wk2.a(mo3Var.d()))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            return lValueOf.longValue();
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public final <T> T x(a<SQLiteDatabase, T> aVar) {
        SQLiteDatabase sQLiteDatabaseB = b();
        sQLiteDatabaseB.beginTransaction();
        try {
            T tApply = aVar.apply(sQLiteDatabaseB);
            sQLiteDatabaseB.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseB.endTransaction();
        }
    }
}
