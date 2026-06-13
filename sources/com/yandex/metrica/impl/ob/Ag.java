package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.a;
import com.yandex.metrica.b;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Ag {
    @NonNull
    public com.yandex.metrica.b a(@NonNull com.yandex.metrica.b bVar) {
        if (!U2.a(bVar.maxReportsInDatabaseCount)) {
            return bVar;
        }
        b.a aVarA = com.yandex.metrica.b.a(bVar);
        aVarA.c = new ArrayList();
        if (U2.a((Object) bVar.a)) {
            aVarA.b = bVar.a;
        }
        if (U2.a((Object) bVar.b) && U2.a(bVar.i)) {
            Map<String, String> map = bVar.b;
            aVarA.j = bVar.i;
            aVarA.e = map;
        }
        if (U2.a(bVar.e)) {
            aVarA.a(bVar.e.intValue());
        }
        if (U2.a(bVar.f)) {
            aVarA.g = Integer.valueOf(bVar.f.intValue());
        }
        if (U2.a(bVar.g)) {
            aVarA.h = Integer.valueOf(bVar.g.intValue());
        }
        if (U2.a((Object) bVar.c)) {
            aVarA.f = bVar.c;
        }
        if (U2.a((Object) bVar.h)) {
            for (Map.Entry<String, String> entry : bVar.h.entrySet()) {
                aVarA.i.put(entry.getKey(), entry.getValue());
            }
        }
        if (U2.a(bVar.j)) {
            aVarA.k = Boolean.valueOf(bVar.j.booleanValue());
        }
        if (U2.a((Object) bVar.d)) {
            aVarA.c = bVar.d;
        }
        if (U2.a(bVar.k)) {
            aVarA.l = Boolean.valueOf(bVar.k.booleanValue());
        }
        aVarA.a.withMaxReportsInDatabaseCount(a(bVar.maxReportsInDatabaseCount, bVar.apiKey));
        return aVarA.c();
    }

    @NonNull
    public com.yandex.metrica.a a(@NonNull com.yandex.metrica.a aVar) {
        if (!U2.a(aVar.maxReportsInDatabaseCount)) {
            return aVar;
        }
        a.C0115a c0115a = new a.C0115a(aVar.apiKey);
        if (U2.a(aVar.sessionTimeout)) {
            c0115a.a.withSessionTimeout(aVar.sessionTimeout.intValue());
        }
        if (U2.a(aVar.logs) && aVar.logs.booleanValue()) {
            c0115a.a.withLogs();
        }
        if (U2.a(aVar.statisticsSending)) {
            c0115a.a.withStatisticsSending(aVar.statisticsSending.booleanValue());
        }
        if (U2.a(aVar.maxReportsInDatabaseCount)) {
            c0115a.a.withMaxReportsInDatabaseCount(aVar.maxReportsInDatabaseCount.intValue());
        }
        if (U2.a(aVar.a)) {
            c0115a.c = Integer.valueOf(aVar.a.intValue());
        }
        if (U2.a(aVar.b)) {
            c0115a.b = Integer.valueOf(aVar.b.intValue());
        }
        if (U2.a((Object) aVar.c)) {
            for (Map.Entry<String, String> entry : aVar.c.entrySet()) {
                c0115a.d.put(entry.getKey(), entry.getValue());
            }
        }
        if (U2.a((Object) aVar.userProfileID)) {
            c0115a.a.withUserProfileID(aVar.userProfileID);
        }
        c0115a.a.withMaxReportsInDatabaseCount(a(aVar.maxReportsInDatabaseCount, aVar.apiKey));
        return new com.yandex.metrica.a(c0115a);
    }

    private int a(@Nullable Integer num, @NonNull String str) {
        if (num.intValue() < 100) {
            Cm.b(str).c("Value passed as maxReportsInDatabaseCount is invalid. Should be greater than or equal to %d, but was: %d. Default value (%d) will be used", 100, num, 100);
            return 100;
        }
        if (num.intValue() > 10000) {
            Cm.b(str).c("Value passed as maxReportsInDatabaseCount is invalid. Should be less than or equal to %d, but was: %d. Default value (%d) will be used", 10000, num, 10000);
            return 10000;
        }
        return num.intValue();
    }
}
