package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.yandex.metrica.impl.ob.C0613p;
import com.yandex.metrica.impl.ob.InterfaceC0638q;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class kl implements BillingClientStateListener {
    public final InterfaceC0638q a;

    public kl(C0613p c0613p, BillingClient billingClient, InterfaceC0638q interfaceC0638q) {
        kb.f(c0613p, "config");
        kb.f(interfaceC0638q, "utilsProvider");
        new Handler(Looper.getMainLooper());
        new LinkedHashSet();
        this.a = interfaceC0638q;
    }
}
