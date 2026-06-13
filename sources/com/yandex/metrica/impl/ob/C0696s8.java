package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0696s8 {

    @NonNull
    private final CounterConfiguration.b a;

    @Nullable
    private final D2 b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s8$a */
    public static class a {

        @Nullable
        public final List<ContentValues> a;
        public final int b;

        public a(@Nullable List<ContentValues> list, int i) {
            this.a = list;
            this.b = i;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s8$b */
    public enum b {
        BAD_REQUEST("bad_request"),
        DB_OVERFLOW("db_overflow");

        private final String a;

        b(String str) {
            this.a = str;
        }
    }

    public C0696s8(@NonNull CounterConfiguration.b bVar) {
        this(bVar, P0.i().r());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.yandex.metrica.impl.ob.C0696s8.a a(@androidx.annotation.NonNull android.database.sqlite.SQLiteDatabase r18, @androidx.annotation.NonNull java.lang.String r19, @androidx.annotation.NonNull java.lang.String r20, @androidx.annotation.NonNull com.yandex.metrica.impl.ob.C0696s8.b r21, @androidx.annotation.Nullable java.lang.String r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0696s8.a(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, com.yandex.metrica.impl.ob.s8$b, java.lang.String, boolean):com.yandex.metrica.impl.ob.s8$a");
    }

    @VisibleForTesting
    public C0696s8(@NonNull CounterConfiguration.b bVar, @Nullable D2 d2) {
        this.a = bVar;
        this.b = d2;
    }
}
