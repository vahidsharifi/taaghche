package com.webengage.sdk.android.actions.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import defpackage.p12;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class i extends com.webengage.sdk.android.utils.b {
    private static i a;

    private i(Context context) {
        super(context, "event_data.db", 2);
    }

    public static boolean a(Context context) {
        return context.deleteDatabase("event_data.db");
    }

    public static i b(Context context) {
        if (a == null) {
            synchronized (i.class) {
                if (a == null) {
                    a = new i(context);
                }
            }
        }
        return a;
    }

    public int a(List<String> list) {
        if (list == null || list.size() <= 0) {
            return 0;
        }
        StringBuilder sbA = p12.a("id in (");
        sbA.append(new String(new char[list.size() - 1]).replaceAll("\u0000", "?,"));
        sbA.append("?)");
        return a("events", sbA.toString(), (String[]) list.toArray(new String[list.size()]));
    }

    public long a(com.webengage.sdk.android.l lVar) {
        int iE;
        if (c() > 3145728 && (iE = e()) != -1) {
            a("events", "id = ?", new String[]{Integer.toString(iE)});
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("license_code", lVar.j());
        contentValues.put("interface_id", lVar.h());
        contentValues.put("luid", lVar.i());
        contentValues.put("suid", lVar.k());
        contentValues.put("cuid", lVar.a());
        contentValues.put("category", lVar.b());
        contentValues.put("event_name", lVar.d());
        contentValues.put("event_time", com.webengage.sdk.android.utils.l.a(lVar.e()));
        contentValues.put("event_data", com.webengage.sdk.android.utils.l.a(lVar.c()));
        if (lVar.l() == null) {
            contentValues.put("system_data", com.webengage.sdk.android.utils.l.a((Object) new HashMap()));
        } else {
            contentValues.put("system_data", com.webengage.sdk.android.utils.l.a(lVar.l()));
        }
        contentValues.put("sync_state", "NOT_SYNCED");
        return a("events", contentValues);
    }

    public synchronized ArrayList<com.webengage.sdk.android.l> a(int i) {
        ArrayList<com.webengage.sdk.android.l> arrayList = new ArrayList<>();
        Cursor cursorA = a("select  * from events where sync_state=\"NOT_SYNCED\" or sync_state=\"FAILED\" ORDER BY event_time ASC LIMIT 0," + i, (String[]) null);
        ContentValues contentValues = new ContentValues();
        contentValues.put("sync_state", "SYNCING");
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                ArrayList arrayList2 = new ArrayList();
                do {
                    com.webengage.sdk.android.l lVar = new com.webengage.sdk.android.l();
                    lVar.a(Integer.valueOf(cursorA.getInt(cursorA.getColumnIndex("id"))));
                    lVar.d(cursorA.getString(cursorA.getColumnIndex("interface_id")));
                    lVar.f(cursorA.getString(cursorA.getColumnIndex("license_code")));
                    lVar.e(cursorA.getString(cursorA.getColumnIndex("luid")));
                    lVar.g(cursorA.getString(cursorA.getColumnIndex("suid")));
                    lVar.a(cursorA.getString(cursorA.getColumnIndex("cuid")));
                    lVar.b(cursorA.getString(cursorA.getColumnIndex("category")));
                    lVar.c(cursorA.getString(cursorA.getColumnIndex("event_name")));
                    lVar.a((Date) com.webengage.sdk.android.utils.l.a(cursorA.getBlob(cursorA.getColumnIndex("event_time"))));
                    lVar.a((Map<String, Object>) com.webengage.sdk.android.utils.l.a(cursorA.getBlob(cursorA.getColumnIndex("event_data"))));
                    lVar.c((Map<String, Object>) com.webengage.sdk.android.utils.l.a(cursorA.getBlob(cursorA.getColumnIndex("system_data"))));
                    arrayList2.add(Integer.toString(lVar.g().intValue()));
                    arrayList.add(lVar);
                } while (cursorA.moveToNext());
                cursorA.close();
                if (arrayList2.size() > 0) {
                    a("events", contentValues, "id in (" + new String(new char[arrayList2.size() - 1]).replaceAll("\u0000", "?,") + "?)", (String[]) arrayList2.toArray(new String[arrayList2.size()]));
                }
                return arrayList;
            }
            cursorA.close();
        }
        return arrayList;
    }

    @Override // com.webengage.sdk.android.utils.b
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(String.format("CREATE TABLE %S (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT, %s TEXT, %s TEXT,%s TEXT, %s TEXT, %s TEXT,%s TEXT ,%s BLOB,%s BLOB ,%s BLOB,%s TEXT)", "events", "id", "license_code", "interface_id", "luid", "suid", "cuid", "category", "event_name", "event_time", "event_data", "system_data", "sync_state"));
    }

    @Override // com.webengage.sdk.android.utils.b
    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s", "events"));
        a(sQLiteDatabase);
    }

    public int b(List<String> list) {
        if (list == null || list.size() <= 0) {
            return 0;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("sync_state", "FAILED");
        StringBuilder sbA = p12.a("id in (");
        sbA.append(new String(new char[list.size() - 1]).replaceAll("\u0000", "?,"));
        sbA.append("?)");
        return a("events", contentValues, sbA.toString(), (String[]) list.toArray(new String[list.size()]));
    }

    @Override // com.webengage.sdk.android.utils.b
    public void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("SELECT * FROM events LIMIT 0", null);
                if (cursorRawQuery.getColumnIndex("interface_id") == -1) {
                    sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s", "events"));
                    a(sQLiteDatabase);
                }
            } catch (SQLException unused) {
                sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s", "events"));
                a(sQLiteDatabase);
                if (cursorRawQuery == null) {
                    return;
                }
            }
            cursorRawQuery.close();
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public int d() {
        Cursor cursorA = a("select count(*) from events where sync_state=\"NOT_SYNCED\" or sync_state=\"FAILED\"", (String[]) null);
        if (cursorA != null) {
            i = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
            cursorA.close();
        }
        return i;
    }

    public int e() {
        Cursor cursorA = a("SELECT id FROM events ORDER BY event_time ASC LIMIT 0,1", (String[]) null);
        int i = (cursorA == null || !cursorA.moveToFirst()) ? -1 : cursorA.getInt(0);
        if (cursorA != null && !cursorA.isClosed()) {
            cursorA.close();
        }
        return i;
    }

    public int f() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sync_state", "NOT_SYNCED");
        return a("events", contentValues, "sync_state=\"SYNCING\"", null);
    }
}
