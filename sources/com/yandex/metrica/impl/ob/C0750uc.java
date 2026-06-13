package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.identifiers.AdsIdentifiersProvider;
import com.yandex.metrica.impl.ob.C0327dc;
import defpackage.p12;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0750uc implements InterfaceC0377fc {

    @NonNull
    private final String a;

    @NonNull
    private final C0725tc b;

    public C0750uc(@NonNull String str) {
        this(str, new C0725tc());
    }

    @Nullable
    private C0352ec b(@NonNull Context context) throws NoSuchMethodException {
        int i = AdsIdentifiersProvider.a;
        Method method = AdsIdentifiersProvider.class.getMethod("requestIdentifiers", Context.class, Bundle.class);
        Bundle bundle = new Bundle();
        bundle.putString("com.yandex.metrica.identifiers.extra.PROVIDER", this.a);
        C0725tc c0725tc = this.b;
        Object[] objArr = {context, bundle};
        C0327dc c0327dc = null;
        Bundle bundle2 = (Bundle) method.invoke(null, objArr);
        c0725tc.getClass();
        if (bundle2 == null) {
            return null;
        }
        Bundle bundle3 = bundle2.getBundle("com.yandex.metrica.identifiers.extra.TRACKING_INFO");
        if (bundle3 != null) {
            C0327dc.a aVar = C0700sc.a.get(bundle3.getString("com.yandex.metrica.identifiers.extra.PROVIDER"));
            if (aVar == null) {
                StringBuilder sbA = p12.a("Provider ");
                sbA.append(bundle3.getString("com.yandex.metrica.identifiers.extra.PROVIDER"));
                sbA.append(" is invalid");
                throw new IllegalArgumentException(sbA.toString().toString());
            }
            c0327dc = new C0327dc(aVar, bundle3.getString("com.yandex.metrica.identifiers.extra.ID"), bundle3.containsKey("com.yandex.metrica.identifiers.extra.LIMITED") ? Boolean.valueOf(bundle3.getBoolean("com.yandex.metrica.identifiers.extra.LIMITED")) : null);
        }
        return new C0352ec(c0327dc, EnumC0341e1.a(bundle2.getString("com.yandex.metrica.identifiers.extra.STATUS")), bundle2.getString("com.yandex.metrica.identifiers.extra.ERROR_MESSAGE"));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0377fc
    @NonNull
    public C0352ec a(@NonNull Context context) {
        return a(context, new C0626pc());
    }

    @VisibleForTesting
    public C0750uc(@NonNull String str, @NonNull C0725tc c0725tc) {
        this.a = str;
        this.b = c0725tc;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0377fc
    @NonNull
    public C0352ec a(@NonNull Context context, @NonNull InterfaceC0651qc interfaceC0651qc) {
        C0352ec c0352ec;
        interfaceC0651qc.c();
        C0352ec c0352ec2 = null;
        while (interfaceC0651qc.b()) {
            try {
                return b(context);
            } catch (InvocationTargetException e) {
                c0352ec = new C0352ec(null, EnumC0341e1.UNKNOWN, defpackage.th.g(p12.a("exception while fetching "), this.a, " adv_id: ", e.getTargetException() != null ? e.getTargetException().getMessage() : null));
                c0352ec2 = c0352ec;
                try {
                    Thread.sleep(interfaceC0651qc.a());
                } catch (InterruptedException unused) {
                }
            } catch (Throwable th) {
                EnumC0341e1 enumC0341e1 = EnumC0341e1.UNKNOWN;
                StringBuilder sbA = p12.a("exception while fetching ");
                sbA.append(this.a);
                sbA.append(" adv_id: ");
                sbA.append(th.getMessage());
                c0352ec = new C0352ec(null, enumC0341e1, sbA.toString());
                c0352ec2 = c0352ec;
                Thread.sleep(interfaceC0651qc.a());
            }
        }
        return c0352ec2 == null ? new C0352ec() : c0352ec2;
    }
}
