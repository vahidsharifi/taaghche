package com.microsoft.appcenter.persistence;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.microsoft.appcenter.persistence.Persistence;
import defpackage.b0;
import defpackage.cf2;
import defpackage.da;
import defpackage.ec0;
import defpackage.f60;
import defpackage.gv1;
import defpackage.h0;
import defpackage.ky0;
import defpackage.l2;
import defpackage.ld0;
import defpackage.md0;
import defpackage.xh0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Persistence {

    @VisibleForTesting
    public static final ContentValues g = y("", "", "", "", "", 0);

    @VisibleForTesting
    public final ld0 b;

    @VisibleForTesting
    public final Map<String, List<Long>> c;

    @VisibleForTesting
    public final Set<Long> d;
    public final Context e;
    public final File f;

    public a(Context context) {
        ContentValues contentValues = g;
        this.e = context;
        this.c = new HashMap();
        this.d = new HashSet();
        this.b = new ld0(context, contentValues, new md0());
        File file = new File(h0.a(new StringBuilder(), da.a, "/appcenter/database_large_payloads"));
        this.f = file;
        file.mkdirs();
    }

    public static ContentValues y(@Nullable String str, @Nullable String str2, String str3, String str4, String str5, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("persistence_group", str);
        contentValues.put("log", str2);
        contentValues.put("target_token", str3);
        contentValues.put("type", str4);
        contentValues.put("target_key", str5);
        contentValues.put(Constants.FirelogAnalytics.PARAM_PRIORITY, Integer.valueOf(i));
        return contentValues;
    }

    @NonNull
    @VisibleForTesting
    public final File E(File file, long j) {
        return new File(file, j + ".json");
    }

    @NonNull
    @VisibleForTesting
    public final File I(String str) {
        return new File(this.f, str);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.List<java.lang.Long>>] */
    @Override // com.microsoft.appcenter.persistence.Persistence
    public final void a(String str) {
        File fileI = I(str);
        File[] fileArrListFiles = fileI.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        fileI.delete();
        this.b.g("persistence_group", str);
        Iterator it = this.c.keySet().iterator();
        while (it.hasNext()) {
            if (((String) it.next()).startsWith(str)) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.microsoft.appcenter.persistence.Persistence
    @Nullable
    public final String b(@NonNull String str, @NonNull Collection<String> collection, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i, @NonNull List<gv1> list) {
        Cursor cursorX;
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.appendWhere("persistence_group = ?");
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        int i2 = 0;
        if (!collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < collection.size(); i3++) {
                sb.append("?,");
            }
            sb.deleteCharAt(sb.length() - 1);
            sQLiteQueryBuilder.appendWhere(" AND ");
            sQLiteQueryBuilder.appendWhere("target_key NOT IN (" + sb.toString() + ")");
            arrayList.addAll(collection);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        File fileI = I(str);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        try {
            cursorX = this.b.x(sQLiteQueryBuilder, null, strArr, "priority DESC, oid");
        } catch (RuntimeException unused) {
            cursorX = null;
        }
        while (cursorX != null) {
            ld0 ld0Var = this.b;
            ld0Var.getClass();
            ContentValues contentValuesA = cursorX.moveToNext() ? ld0Var.a(cursorX) : null;
            if (contentValuesA == null || i2 >= i) {
                break;
            }
            Long asLong = contentValuesA.getAsLong("oid");
            if (asLong == null) {
                ArrayList arrayList3 = new ArrayList();
                try {
                    Cursor cursorX2 = this.b.x(sQLiteQueryBuilder, ld0.e, strArr, null);
                    while (cursorX2.moveToNext()) {
                        try {
                            arrayList3.add(this.b.a(cursorX2).getAsLong("oid"));
                        } catch (Throwable th) {
                            cursorX2.close();
                            throw th;
                        }
                    }
                    cursorX2.close();
                } catch (RuntimeException unused2) {
                }
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Long l = (Long) it.next();
                        if (!this.d.contains(l) && !linkedHashMap.containsKey(l)) {
                            x(fileI, l.longValue());
                            break;
                        }
                    }
                }
            } else if (this.d.contains(asLong)) {
                continue;
            } else {
                try {
                    String asString = contentValuesA.getAsString("log");
                    if (asString == null) {
                        File fileE = E(fileI, asLong.longValue());
                        fileE.toString();
                        asString = ky0.l(fileE);
                        if (asString == null) {
                            throw new JSONException("Log payload is null and not stored as a file.");
                        }
                    }
                    String asString2 = contentValuesA.getAsString("type");
                    xh0 xh0Var = this.a;
                    if (xh0Var == null) {
                        throw new IllegalStateException("logSerializer not configured");
                    }
                    gv1 gv1VarB = xh0Var.b(asString, asString2);
                    String asString3 = contentValuesA.getAsString("target_token");
                    if (asString3 != null) {
                        Context context = this.e;
                        if (ec0.g == null) {
                            ec0.g = new ec0(context);
                        }
                        gv1VarB.b(ec0.g.a(asString3).a);
                    }
                    linkedHashMap.put(asLong, gv1VarB);
                    i2++;
                } catch (JSONException unused3) {
                    arrayList2.add(asLong);
                }
            }
        }
        if (cursorX != null) {
            try {
                cursorX.close();
            } catch (RuntimeException unused4) {
            }
        }
        if (arrayList2.size() > 0) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                x(fileI, ((Long) it2.next()).longValue());
            }
        }
        if (linkedHashMap.size() <= 0) {
            return null;
        }
        String string = UUID.randomUUID().toString();
        linkedHashMap.size();
        ArrayList arrayList4 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Long l2 = (Long) entry.getKey();
            this.d.add(l2);
            arrayList4.add(l2);
            list.add(entry.getValue());
            l2.c(((gv1) entry.getValue()).e());
            l2.c(l2);
        }
        this.c.put(str + string, arrayList4);
        return string;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public final long g(@NonNull gv1 gv1Var, @NonNull String str, @IntRange(from = 1, to = 2) int i) throws Persistence.PersistenceException {
        String strB;
        String str2;
        long maximumSize;
        try {
            try {
                gv1Var.getType();
                xh0 xh0Var = this.a;
                if (xh0Var == null) {
                    throw new IllegalStateException("logSerializer not configured");
                }
                String strC = xh0Var.c(gv1Var);
                int length = strC.getBytes("UTF-8").length;
                boolean z = length >= 1992294;
                String str3 = null;
                if (!(gv1Var instanceof f60)) {
                    strB = null;
                    str2 = null;
                } else {
                    if (z) {
                        throw new Persistence.PersistenceException("Log is larger than 1992294 bytes, cannot send to OneCollector.");
                    }
                    String next = ((b0) gv1Var).c().iterator().next();
                    int i2 = cf2.a;
                    String str4 = next.split("-")[0];
                    Context context = this.e;
                    if (ec0.g == null) {
                        ec0.g = new ec0(context);
                    }
                    strB = ec0.g.b(next);
                    str2 = str4;
                }
                ld0 ld0Var = this.b;
                ld0Var.getClass();
                try {
                    maximumSize = ld0Var.y().getMaximumSize();
                } catch (RuntimeException unused) {
                    maximumSize = -1;
                }
                if (maximumSize == -1) {
                    throw new Persistence.PersistenceException("Failed to store a log to the Persistence database.");
                }
                if (!z && maximumSize <= length) {
                    throw new Persistence.PersistenceException("Log is too large (" + length + " bytes) to store in database. Current maximum database size is " + maximumSize + " bytes.");
                }
                if (!z) {
                    str3 = strC;
                }
                int i3 = i & 255;
                long jE = this.b.E(y(str, str3, strB, gv1Var.getType(), str2, (i3 == 1 || i3 == 2) ? i3 : 1));
                if (jE == -1) {
                    throw new Persistence.PersistenceException("Failed to store a log to the Persistence database for log type " + gv1Var.getType() + ".");
                }
                gv1Var.getType();
                if (z) {
                    File fileI = I(str);
                    fileI.mkdir();
                    File fileE = E(fileI, jE);
                    try {
                        ky0.m(fileE, strC);
                        fileE.toString();
                    } catch (IOException e) {
                        this.b.b(jE);
                        throw e;
                    }
                }
                return jE;
            } catch (JSONException e2) {
                throw new Persistence.PersistenceException("Cannot convert to JSON string.", e2);
            }
        } catch (IOException e3) {
            throw new Persistence.PersistenceException("Cannot save large payload in a file.", e3);
        }
    }

    public final void x(File file, long j) {
        E(file, j).delete();
        this.b.b(j);
    }
}
