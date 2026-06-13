package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Of;
import java.util.EnumMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0820x7 implements InterfaceC0425ha<L7, Of> {
    private static final EnumMap<O7, Integer> a;

    static {
        EnumMap<O7, Integer> enumMap = new EnumMap<>(O7.class);
        a = enumMap;
        enumMap.put(O7.UNKNOWN, 0);
        enumMap.put(O7.BREAKPAD, 2);
        enumMap.put(O7.CRASHPAD, 3);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public L7 a(@NonNull Of of) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Of b(@NonNull L7 l7) {
        Of of = new Of();
        of.g = 1;
        Of.a aVar = new Of.a();
        of.h = aVar;
        aVar.b = l7.a();
        K7 k7B = l7.b();
        of.h.c = new Qf();
        Integer num = a.get(k7B.b());
        if (num != null) {
            of.h.c.b = num.intValue();
        }
        Qf qf = of.h.c;
        String strA = k7B.a();
        if (strA == null) {
            strA = "";
        }
        qf.c = strA;
        return of;
    }
}
