package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.p12;
import defpackage.th3;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Dm extends Co {
    private static String c = "";

    @NonNull
    private final String b;

    public Dm(@Nullable String str) {
        super(false);
        StringBuilder sbA = p12.a("[");
        sbA.append(U2.a(str));
        sbA.append("] ");
        this.b = sbA.toString();
    }

    public static void a(Context context) {
        StringBuilder sbA = p12.a("[");
        sbA.append(context.getPackageName());
        sbA.append("] : ");
        c = sbA.toString();
    }

    @Override // com.yandex.metrica.impl.ob.Co
    @NonNull
    public String a() {
        String str = c;
        int i = O2.a;
        if (str == null) {
            str = "";
        }
        String str2 = this.b;
        return th3.a(str, str2 != null ? str2 : "");
    }
}
