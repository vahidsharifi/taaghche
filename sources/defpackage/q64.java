package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnStreetViewPanoramaReadyCallback;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import com.google.android.gms.maps.internal.zzca;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class q64 extends DeferredLifecycleHelper<l64> {
    public final ViewGroup e;
    public final Context f;
    public OnDelegateCreatedListener<l64> g;

    @Nullable
    public final StreetViewPanoramaOptions h;
    public final List<OnStreetViewPanoramaReadyCallback> i = new ArrayList();

    @VisibleForTesting
    public q64(ViewGroup viewGroup, Context context, @Nullable StreetViewPanoramaOptions streetViewPanoramaOptions) {
        this.e = viewGroup;
        this.f = context;
        this.h = streetViewPanoramaOptions;
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.OnStreetViewPanoramaReadyCallback>] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.OnStreetViewPanoramaReadyCallback>] */
    @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
    public final void a(OnDelegateCreatedListener<l64> onDelegateCreatedListener) {
        this.g = onDelegateCreatedListener;
        if (onDelegateCreatedListener == null || getDelegate() != null) {
            return;
        }
        try {
            MapsInitializer.initialize(this.f);
            this.g.onDelegateCreated(new l64(this.e, zzca.zza(this.f, null).zzi(ObjectWrapper.wrap(this.f), this.h)));
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                getDelegate().getStreetViewPanoramaAsync((OnStreetViewPanoramaReadyCallback) it.next());
            }
            this.i.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}
