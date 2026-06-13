package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.android.billingclient.api.BillingClientStateListener;
import com.yandex.metrica.impl.ob.InterfaceC0638q;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class ll implements BillingClientStateListener {

    @NonNull
    public final Executor a;

    @NonNull
    public final Executor b;

    @NonNull
    public final InterfaceC0638q c;

    @VisibleForTesting
    public ll(@NonNull Executor executor, @NonNull Executor executor2, @NonNull InterfaceC0638q interfaceC0638q) {
        this.a = executor;
        this.b = executor2;
        this.c = interfaceC0638q;
    }
}
