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
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.internal.IMapViewDelegate;
import com.google.android.gms.maps.internal.zzca;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class d54 extends DeferredLifecycleHelper<a54> {
    public final ViewGroup e;
    public final Context f;
    public OnDelegateCreatedListener<a54> g;

    @Nullable
    public final GoogleMapOptions h;
    public final List<OnMapReadyCallback> i = new ArrayList();

    @VisibleForTesting
    public d54(ViewGroup viewGroup, Context context, @Nullable GoogleMapOptions googleMapOptions) {
        this.e = viewGroup;
        this.f = context;
        this.h = googleMapOptions;
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.OnMapReadyCallback>] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.ArrayList, java.util.List<com.google.android.gms.maps.OnMapReadyCallback>] */
    @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
    public final void a(OnDelegateCreatedListener<a54> onDelegateCreatedListener) {
        this.g = onDelegateCreatedListener;
        if (onDelegateCreatedListener == null || getDelegate() != null) {
            return;
        }
        try {
            MapsInitializer.initialize(this.f);
            IMapViewDelegate iMapViewDelegateZzg = zzca.zza(this.f, null).zzg(ObjectWrapper.wrap(this.f), this.h);
            if (iMapViewDelegateZzg == null) {
                return;
            }
            this.g.onDelegateCreated(new a54(this.e, iMapViewDelegateZzg));
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                getDelegate().getMapAsync((OnMapReadyCallback) it.next());
            }
            this.i.clear();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}
