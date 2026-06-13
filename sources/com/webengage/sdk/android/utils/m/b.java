package com.webengage.sdk.android.utils.m;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.webengage.sdk.android.utils.l;
import defpackage.np;
import defpackage.p12;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.webengage.sdk.android.utils.b {
    private static b a;
    private Context b;

    private b(Context context) {
        super(context, "http_data.db", 3);
        this.b = context;
    }

    private Map<String, List<String>> a(byte[] bArr) throws Throwable {
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2 = null;
        if (bArr == null) {
            return null;
        }
        try {
            objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
            try {
                Map<String, List<String>> map = (Map) objectInputStream.readObject();
                try {
                    objectInputStream.close();
                } catch (Exception unused) {
                }
                return map;
            } catch (Exception unused2) {
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                objectInputStream2 = objectInputStream;
                th = th;
                if (objectInputStream2 != null) {
                    try {
                        objectInputStream2.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean a(int i) {
        Cursor cursorA = a("SELECT file FROM cache_table WHERE id=" + i, (String[]) null);
        if (cursorA == null) {
            return false;
        }
        try {
            if (cursorA.moveToFirst()) {
                boolean zA = a(cursorA.getString(cursorA.getColumnIndex(np.COL_BOOK_FILE)));
                if (!cursorA.isClosed()) {
                    cursorA.close();
                }
                return zA;
            }
            if (cursorA.isClosed()) {
                return false;
            }
        } catch (Exception unused) {
            if (cursorA.isClosed()) {
                return false;
            }
        } catch (Throwable th) {
            if (!cursorA.isClosed()) {
                cursorA.close();
            }
            throw th;
        }
        cursorA.close();
        return false;
    }

    public static boolean a(Context context) {
        try {
            if (context.deleteDatabase("http_data.db")) {
                return a(c(context));
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean a(File file) {
        if (file == null || !file.isDirectory()) {
            if (file == null || !file.isFile()) {
                return false;
            }
            return file.delete();
        }
        for (String str : file.list()) {
            if (!a(new File(file, str))) {
                return false;
            }
        }
        return file.delete();
    }

    private boolean a(String str) {
        if (l.b(str)) {
            return false;
        }
        try {
            return new File(g(), str).delete();
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean a(String str, byte[] bArr) throws Throwable {
        if (bArr == null) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(g(), str);
            if (file.exists()) {
                file.delete();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Exception unused) {
                }
                return true;
            } catch (Exception unused2) {
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream == null) {
                    return false;
                }
                try {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            } catch (Throwable th) {
                fileOutputStream = fileOutputStream2;
                th = th;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private byte[] a(InputStream inputStream) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (Exception unused) {
                try {
                    inputStream.close();
                } catch (Exception unused2) {
                }
                return null;
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (Exception unused3) {
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            inputStream.close();
        } catch (Exception unused4) {
        }
        return byteArray;
    }

    private byte[] a(Map<String, List<String>> map) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(map);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            objectOutputStream.close();
            return byteArray;
        } catch (IOException unused) {
            return null;
        }
    }

    public static b b(Context context) {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b(context);
                }
            }
        }
        return a;
    }

    private static File c(Context context) {
        return new File(context.getFilesDir(), "we_http_cache");
    }

    private long e() {
        Cursor cursorA = a("SELECT SUM(file_size) FROM cache_table", (String[]) null);
        if (cursorA != null) {
            try {
                if (!cursorA.moveToFirst()) {
                    if (!cursorA.isClosed()) {
                        cursorA.close();
                    }
                    return 0L;
                }
                long j = cursorA.getInt(0);
                if (!cursorA.isClosed()) {
                    cursorA.close();
                }
                return j;
            } catch (Exception unused) {
                if (!cursorA.isClosed()) {
                    cursorA.close();
                }
            } catch (Throwable th) {
                if (!cursorA.isClosed()) {
                    cursorA.close();
                }
                throw th;
            }
        }
        return 0L;
    }

    private File g() {
        File fileC = c(this.b);
        if (!fileC.exists()) {
            fileC.mkdir();
        }
        return fileC;
    }

    public int a(Set<String> set) {
        if (set != null && set.size() != 0) {
            HashSet hashSet = new HashSet();
            for (String str : set) {
                if (a(String.valueOf(str.hashCode()))) {
                    hashSet.add(str);
                }
            }
            if (hashSet.size() > 0) {
                StringBuilder sbA = p12.a("url in (");
                sbA.append(new String(new char[hashSet.size() - 1]).replaceAll("\u0000", "?,"));
                sbA.append("?)");
                return a("cache_table", sbA.toString(), (String[]) hashSet.toArray(new String[hashSet.size()]));
            }
        }
        return 0;
    }

    @Override // com.webengage.sdk.android.utils.b
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(String.format("CREATE TABLE %S (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT, %s TEXT, %s BLOB, %s TEXT, %s REAL, %s INTEGER)", "cache_table", "id", "url", CrashlyticsController.FIREBASE_TIMESTAMP, "headers", np.COL_BOOK_FILE, "file_size", "flags"));
    }

    @Override // com.webengage.sdk.android.utils.b
    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s", "cache_table"));
        a(sQLiteDatabase);
        try {
            a(g());
        } catch (Exception unused) {
        }
    }

    public byte[] a(g gVar) {
        int iF;
        if (c() + e() > 20971520 && (iF = f()) != -1) {
            b(iF);
        }
        String strC = gVar.c();
        String strValueOf = String.valueOf(strC.hashCode());
        byte[] bArrA = a(gVar.h());
        if (a(strValueOf, bArrA)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("url", strC);
            contentValues.put(CrashlyticsController.FIREBASE_TIMESTAMP, String.valueOf(gVar.l()));
            contentValues.put("headers", a(gVar.j()));
            contentValues.put(np.COL_BOOK_FILE, strValueOf);
            contentValues.put("file_size", Long.valueOf(bArrA != null ? bArrA.length : 0L));
            contentValues.put("flags", Integer.valueOf(gVar.g()));
            if (a("cache_table", contentValues, "url = ?", new String[]{gVar.c()}) <= 0) {
                a("cache_table", contentValues);
            }
        }
        return bArrA;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.webengage.sdk.android.utils.m.g b(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.utils.m.b.b(java.lang.String):com.webengage.sdk.android.utils.m.g");
    }

    public void b(int i) {
        if (a(i)) {
            a("cache_table", "id= ?", new String[]{Integer.toString(i)});
        }
    }

    @Override // com.webengage.sdk.android.utils.b
    public void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s", "cache_table"));
        a(sQLiteDatabase);
        try {
            a(g());
        } catch (Exception unused) {
        }
    }

    public Set<String> d() {
        HashSet hashSet = new HashSet();
        Cursor cursorA = a("select url from cache_table where flags & 1 != 1", (String[]) null);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                do {
                    hashSet.add(cursorA.getString(cursorA.getColumnIndex("url")));
                } while (cursorA.moveToNext());
            }
            cursorA.close();
        }
        return hashSet;
    }

    public int f() {
        Cursor cursorA = a("SELECT id FROM cache_table ORDER BY timestamp ASC LIMIT 0,1", (String[]) null);
        int i = (cursorA == null || !cursorA.moveToFirst()) ? -1 : cursorA.getInt(0);
        if (cursorA != null && !cursorA.isClosed()) {
            cursorA.close();
        }
        return i;
    }
}
