package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Nc extends AbstractC0602od<Mc> {

    @NonNull
    private final com.yandex.metrica.gpllibrary.b f;

    public Nc(@NonNull Context context, @NonNull Ad ad, @NonNull C0761un c0761un, @NonNull C0454ie c0454ie) {
        this(context, ad, c0761un, c0454ie, new C0239a2());
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0602od
    public boolean a(@NonNull Mc mc) {
        Mc mc2 = mc;
        if (mc2.b != null && this.b.a(this.a)) {
            try {
                this.f.startLocationUpdates(mc2.b.a);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0602od
    public void b() {
        if (this.b.a(this.a)) {
            try {
                this.f.updateLastKnownLocation();
            } catch (Throwable unused) {
            }
        }
    }

    private Nc(@NonNull Context context, @NonNull Ad ad, @NonNull C0761un c0761un, @NonNull C0454ie c0454ie, @NonNull C0239a2 c0239a2) {
        this(context, c0761un, new C0502kd(ad), c0239a2.a(c0454ie));
    }

    @VisibleForTesting
    public Nc(@NonNull Context context, @NonNull C0761un c0761un, @NonNull LocationListener locationListener, @NonNull InterfaceC0478je interfaceC0478je) {
        this(context, c0761un.b(), locationListener, interfaceC0478je, a(context, locationListener, c0761un));
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0602od
    public void a() {
        try {
            this.f.stopLocationUpdates();
        } catch (Throwable unused) {
        }
    }

    @NonNull
    private static com.yandex.metrica.gpllibrary.b a(@NonNull Context context, @NonNull LocationListener locationListener, @NonNull C0761un c0761un) {
        if (B2.a("com.google.android.gms.location.LocationRequest")) {
            try {
                return new com.yandex.metrica.gpllibrary.a(context, locationListener, c0761un.b(), c0761un, AbstractC0602od.e);
            } catch (Throwable unused) {
            }
        }
        return new Dc();
    }

    @VisibleForTesting
    public Nc(@NonNull Context context, @NonNull Looper looper, @NonNull LocationListener locationListener, @NonNull InterfaceC0478je interfaceC0478je, @NonNull com.yandex.metrica.gpllibrary.b bVar) {
        super(context, locationListener, interfaceC0478je, looper);
        this.f = bVar;
    }
}
