package defpackage;

import android.app.Activity;
import android.os.RemoteException;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnStreetViewPanoramaReadyCallback;
import com.google.android.gms.maps.internal.zzca;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class h74 extends DeferredLifecycleHelper<e74> {
    public final Fragment e;
    public OnDelegateCreatedListener<e74> f;
    public Activity g;
    public final List<OnStreetViewPanoramaReadyCallback> h = new ArrayList();

    @VisibleForTesting
    public h74(Fragment fragment) {
        this.e = fragment;
    }

    @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
    public final void a(OnDelegateCreatedListener<e74> onDelegateCreatedListener) {
        this.f = onDelegateCreatedListener;
        d();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.OnStreetViewPanoramaReadyCallback>] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.OnStreetViewPanoramaReadyCallback>] */
    public final void d() {
        if (this.g == null || this.f == null || getDelegate() != null) {
            return;
        }
        try {
            MapsInitializer.initialize(this.g);
            this.f.onDelegateCreated(new e74(this.e, zzca.zza(this.g, null).zzh(ObjectWrapper.wrap(this.g))));
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                getDelegate().getStreetViewPanoramaAsync((OnStreetViewPanoramaReadyCallback) it.next());
            }
            this.h.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}
