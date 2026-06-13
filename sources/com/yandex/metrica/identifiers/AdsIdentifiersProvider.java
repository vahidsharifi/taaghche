package com.yandex.metrica.identifiers;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.yandex.metrica.identifiers.impl.f;
import com.yandex.metrica.identifiers.impl.g;
import com.yandex.metrica.identifiers.impl.h;
import com.yandex.metrica.identifiers.impl.i;
import defpackage.kb;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AdsIdentifiersProvider {
    public static final /* synthetic */ int a = 0;
    private static final h retriever = new h();

    public static Bundle requestIdentifiers(@NonNull Context context, @NonNull Bundle bundle) {
        g gVarA;
        String string = bundle.getString("com.yandex.metrica.identifiers.extra.PROVIDER");
        h hVar = retriever;
        hVar.getClass();
        kb.f(context, "context");
        i iVar = (i) hVar.a.get(string);
        if (iVar == null || (gVarA = iVar.a(context)) == null) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        f fVar = gVarA.b;
        if (fVar != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("com.yandex.metrica.identifiers.extra.PROVIDER", fVar.a);
            bundle3.putString("com.yandex.metrica.identifiers.extra.ID", fVar.b);
            Boolean bool = fVar.c;
            if (bool != null) {
                bundle3.putBoolean("com.yandex.metrica.identifiers.extra.LIMITED", bool.booleanValue());
            }
            bundle2.putBundle("com.yandex.metrica.identifiers.extra.TRACKING_INFO", bundle3);
        }
        bundle2.putString("com.yandex.metrica.identifiers.extra.STATUS", gVarA.a.a);
        bundle2.putString("com.yandex.metrica.identifiers.extra.ERROR_MESSAGE", gVarA.c);
        return bundle2;
    }
}
