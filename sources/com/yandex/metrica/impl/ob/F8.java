package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class F8 {
    private final S8 a;
    private final S8 b;
    private final SparseArray<S8> c;
    private final G8 d;

    public static class b {
        public F8 a(@NonNull String str, @NonNull S8 s8, @NonNull S8 s82, @NonNull SparseArray<S8> sparseArray, @NonNull G8 g8) {
            return new F8(str, s8, s82, sparseArray, g8);
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.a.a(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    public void b(SQLiteDatabase sQLiteDatabase) {
        try {
            G8 g8 = this.d;
            if (g8 == null || ((H8) g8).a(sQLiteDatabase)) {
                return;
            }
            try {
                this.b.a(sQLiteDatabase);
            } catch (Throwable unused) {
            }
            this.a.a(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    private F8(String str, S8 s8, S8 s82, SparseArray<S8> sparseArray, G8 g8) {
        this.a = s8;
        this.b = s82;
        this.c = sparseArray;
        this.d = g8;
    }

    public void a(@NonNull SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            try {
                this.b.a(sQLiteDatabase);
            } catch (Throwable unused) {
            }
            try {
                this.a.a(sQLiteDatabase);
            } catch (Throwable unused2) {
            }
        }
    }

    public void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        boolean z;
        if (i2 > i) {
            z = false;
            for (int i3 = i + 1; i3 <= i2; i3++) {
                try {
                    S8 s8 = this.c.get(i3);
                    if (s8 != null) {
                        s8.a(sQLiteDatabase);
                    }
                } catch (Throwable unused) {
                }
            }
        } else {
            z = true;
        }
        if ((!((H8) this.d).a(sQLiteDatabase)) || z) {
            try {
                this.b.a(sQLiteDatabase);
            } catch (Throwable unused2) {
            }
            try {
                this.a.a(sQLiteDatabase);
            } catch (Throwable unused3) {
            }
        }
    }
}
