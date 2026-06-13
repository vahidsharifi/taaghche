package com.yandex.metrica.impl.ob;

import com.yandex.metrica.IParamsCallback;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0886zi {
    private Ai a = new Ai();

    public final synchronized Ai a() {
        return this.a;
    }

    public final synchronized void a(Ai ai) {
        this.a = ai;
    }

    public final C0391g1 a(String str) {
        Boolean boolB;
        String str2;
        Ai ai = this.a;
        if (str.hashCode() != 949037879 || !str.equals(IParamsCallback.YANDEX_MOBILE_METRICA_FEATURE_LIB_SSL_ENABLED) || (boolB = ai.b()) == null) {
            return null;
        }
        boolean zBooleanValue = boolB.booleanValue();
        EnumC0341e1 enumC0341e1C = ai.c();
        String strA = ai.a();
        if (zBooleanValue) {
            str2 = "true";
        } else {
            if (zBooleanValue) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "false";
        }
        return new C0391g1(str2, enumC0341e1C, strA);
    }

    public final synchronized void a(List<String> list, Map<String, C0391g1> map) {
        Boolean boolB;
        String str;
        for (String str2 : list) {
            if (str2.hashCode() == 949037879 && str2.equals(IParamsCallback.YANDEX_MOBILE_METRICA_FEATURE_LIB_SSL_ENABLED) && (boolB = this.a.b()) != null) {
                boolean zBooleanValue = boolB.booleanValue();
                EnumC0341e1 enumC0341e1C = this.a.c();
                String strA = this.a.a();
                if (zBooleanValue) {
                    str = "true";
                } else {
                    if (zBooleanValue) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "false";
                }
                map.put(IParamsCallback.YANDEX_MOBILE_METRICA_FEATURE_LIB_SSL_ENABLED, new C0391g1(str, enumC0341e1C, strA));
            }
        }
    }
}
