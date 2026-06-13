package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.Closeable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class Ua implements A8, Closeable {
    private final Map<String, Object> a;
    private final Map<String, Object> b;
    private final String c;
    private final a d;
    private volatile boolean e;
    private final O8 f;

    public class a extends C0866yn {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            HashMap map;
            synchronized (Ua.this.a) {
                Ua.b(Ua.this);
                Ua.this.e = true;
                Ua.this.a.notifyAll();
            }
            while (c()) {
                synchronized (this) {
                    if (Ua.this.b.size() == 0) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                    map = new HashMap(Ua.this.b);
                    Ua.this.b.clear();
                }
                if (map.size() > 0) {
                    Ua.a(Ua.this, map);
                    map.clear();
                }
            }
        }
    }

    public Ua(C0796w8 c0796w8, String str) {
        this(str, new Q8(c0796w8));
    }

    public static void a(Ua ua, Map map) {
        SQLiteDatabase sQLiteDatabaseA;
        ua.getClass();
        int size = map.size();
        ContentValues[] contentValuesArr = new ContentValues[size];
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            ContentValues contentValues = new ContentValues();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            contentValues.put("key", str);
            if (value == ua) {
                contentValues.putNull("value");
            } else if (value instanceof String) {
                contentValues.put("value", (String) value);
                contentValues.put("type", (Integer) 4);
            } else if (value instanceof Long) {
                contentValues.put("value", (Long) value);
                contentValues.put("type", (Integer) 3);
            } else if (value instanceof Integer) {
                contentValues.put("value", (Integer) value);
                contentValues.put("type", (Integer) 2);
            } else if (value instanceof Boolean) {
                contentValues.put("value", String.valueOf(((Boolean) value).booleanValue()));
                contentValues.put("type", (Integer) 1);
            } else if (value instanceof Float) {
                contentValues.put("value", (Float) value);
                contentValues.put("type", (Integer) 5);
            }
            contentValuesArr[i] = contentValues;
            i++;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseA = ua.f.a();
            if (sQLiteDatabaseA != null) {
                try {
                    sQLiteDatabaseA.beginTransaction();
                    for (int i2 = 0; i2 < size; i2++) {
                        ContentValues contentValues2 = contentValuesArr[i2];
                        if (contentValues2.getAsString("value") == null) {
                            sQLiteDatabaseA.delete(ua.c, "key = ?", new String[]{contentValues2.getAsString("key")});
                        } else {
                            sQLiteDatabaseA.insertWithOnConflict(ua.c, null, contentValues2, 5);
                        }
                    }
                    sQLiteDatabaseA.setTransactionSuccessful();
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseA;
                    sQLiteDatabaseA = sQLiteDatabase;
                }
            }
        } catch (Throwable unused2) {
        }
        U2.a(sQLiteDatabaseA);
        ua.f.a(sQLiteDatabaseA);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002f A[SYNTHETIC] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(com.yandex.metrica.impl.ob.Ua r17) {
        /*
            r0 = r17
            java.lang.String r1 = "type"
            java.lang.String r2 = "value"
            java.lang.String r3 = "key"
            r17.getClass()
            com.yandex.metrica.impl.ob.O8 r5 = r0.f     // Catch: java.lang.Throwable -> L9e
            android.database.sqlite.SQLiteDatabase r5 = r5.a()     // Catch: java.lang.Throwable -> L9e
            if (r5 == 0) goto L9c
            java.lang.String r7 = r0.c     // Catch: java.lang.Throwable -> L9c
            r14 = 3
            java.lang.String[] r8 = new java.lang.String[r14]     // Catch: java.lang.Throwable -> L9c
            r6 = 0
            r8[r6] = r3     // Catch: java.lang.Throwable -> L9c
            r15 = 1
            r8[r15] = r2     // Catch: java.lang.Throwable -> L9c
            r13 = 2
            r8[r13] = r1     // Catch: java.lang.Throwable -> L9c
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r16 = 0
            r6 = r5
            r4 = 2
            r13 = r16
            android.database.Cursor r6 = r6.query(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L9c
        L2f:
            boolean r7 = r6.moveToNext()     // Catch: java.lang.Throwable -> L9a
            if (r7 == 0) goto L9a
            int r7 = r6.getColumnIndexOrThrow(r3)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r7 = r6.getString(r7)     // Catch: java.lang.Throwable -> L9a
            int r8 = r6.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r8 = r6.getString(r8)     // Catch: java.lang.Throwable -> L9a
            int r9 = r6.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L9a
            int r9 = r6.getInt(r9)     // Catch: java.lang.Throwable -> L9a
            boolean r10 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Throwable -> L9a
            if (r10 != 0) goto L2f
            if (r9 == r15) goto L7b
            if (r9 == r4) goto L72
            if (r9 == r14) goto L69
            r10 = 4
            if (r9 == r10) goto L92
            r10 = 5
            if (r9 == r10) goto L60
            goto L91
        L60:
            float r8 = java.lang.Float.parseFloat(r8)     // Catch: java.lang.NumberFormatException -> L91 java.lang.Throwable -> L9a
            java.lang.Float r8 = java.lang.Float.valueOf(r8)     // Catch: java.lang.NumberFormatException -> L91 java.lang.Throwable -> L9a
            goto L92
        L69:
            long r8 = java.lang.Long.parseLong(r8)     // Catch: java.lang.NumberFormatException -> L91 java.lang.Throwable -> L9a
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.NumberFormatException -> L91 java.lang.Throwable -> L9a
            goto L92
        L72:
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.NumberFormatException -> L91 java.lang.Throwable -> L9a
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.NumberFormatException -> L91 java.lang.Throwable -> L9a
            goto L92
        L7b:
            java.lang.String r9 = "true"
            boolean r9 = r9.equals(r8)     // Catch: java.lang.Throwable -> L9a
            if (r9 == 0) goto L86
            java.lang.Boolean r8 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L9a
            goto L92
        L86:
            java.lang.String r9 = "false"
            boolean r8 = r9.equals(r8)     // Catch: java.lang.Throwable -> L9a
            if (r8 == 0) goto L91
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L9a
            goto L92
        L91:
            r8 = 0
        L92:
            if (r8 == 0) goto L2f
            java.util.Map<java.lang.String, java.lang.Object> r9 = r0.a     // Catch: java.lang.Throwable -> L9a
            r9.put(r7, r8)     // Catch: java.lang.Throwable -> L9a
            goto L2f
        L9a:
            r4 = r6
            goto La0
        L9c:
            r4 = 0
            goto La0
        L9e:
            r4 = 0
            r5 = 0
        La0:
            com.yandex.metrica.impl.ob.U2.a(r4)
            com.yandex.metrica.impl.ob.O8 r0 = r0.f
            r0.a(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.Ua.b(com.yandex.metrica.impl.ob.Ua):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @VisibleForTesting
    public void close() {
        if (this.d.c()) {
            this.d.d();
        }
    }

    public Ua(String str, O8 o8) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.f = o8;
        this.c = str;
        a aVar = new a(String.format(Locale.US, "YMM-DW-%s", Integer.valueOf(ThreadFactoryC0891zn.c())));
        this.d = aVar;
        aVar.start();
    }

    private Object c(String str) {
        Object obj;
        synchronized (this.a) {
            c();
            obj = this.a.get(str);
        }
        return obj;
    }

    private void c() {
        if (this.e) {
            return;
        }
        try {
            this.a.wait();
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public void b() {
        synchronized (this.d) {
            this.d.notifyAll();
        }
    }

    @Override // com.yandex.metrica.impl.ob.A8
    @Nullable
    public String b(String str, String str2) {
        Object objC = c(str);
        return objC instanceof String ? (String) objC : str2;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public boolean b(String str, boolean z) {
        Object objC = c(str);
        return objC instanceof Boolean ? ((Boolean) objC).booleanValue() : z;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public A8 b(String str) {
        synchronized (this.a) {
            c();
            this.a.remove(str);
        }
        synchronized (this.d) {
            this.b.put(str, this);
            this.d.notifyAll();
        }
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public A8 b(String str, long j) {
        a(str, Long.valueOf(j));
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public synchronized A8 b(String str, int i) {
        a(str, Integer.valueOf(i));
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public int a(String str, int i) {
        Object objC = c(str);
        return objC instanceof Integer ? ((Integer) objC).intValue() : i;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public long a(String str, long j) {
        Object objC = c(str);
        return objC instanceof Long ? ((Long) objC).longValue() : j;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public synchronized A8 a(String str, String str2) {
        a(str, (Object) str2);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public A8 a(String str, boolean z) {
        a(str, Boolean.valueOf(z));
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public boolean a(@NonNull String str) {
        boolean zContainsKey;
        synchronized (this.a) {
            c();
            zContainsKey = this.a.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    @NonNull
    public Set<String> a() {
        HashSet hashSet;
        synchronized (this.a) {
            hashSet = new HashSet(this.a.keySet());
        }
        return hashSet;
    }

    @VisibleForTesting
    public void a(String str, Object obj) {
        synchronized (this.a) {
            c();
            this.a.put(str, obj);
        }
        synchronized (this.d) {
            this.b.put(str, obj);
            this.d.notifyAll();
        }
    }
}
