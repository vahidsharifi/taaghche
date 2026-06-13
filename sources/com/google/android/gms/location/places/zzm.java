package com.google.android.gms.location.places;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.places.zzh;
import com.google.android.gms.location.places.internal.zzaa;

/* JADX INFO: loaded from: classes2.dex */
public class zzm extends zzaa {
    public final zzd a;
    public final zzc b;
    public final zzf c;
    public final zze d;

    public static abstract class zzb<R extends Result, A extends Api.Client> extends BaseImplementation.ApiMethodImpl<R, A> {
        public zzb(Api api, GoogleApiClient googleApiClient) {
            super(api, googleApiClient);
        }
    }

    public static abstract class zzc<A extends Api.Client> extends zzb<AutocompletePredictionBuffer, A> {
        public zzc(Api api, GoogleApiClient googleApiClient) {
            super(api, googleApiClient);
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final /* synthetic */ Result createFailedResult(Status status) {
            return new AutocompletePredictionBuffer(DataHolder.empty(status.getStatusCode()));
        }
    }

    public static abstract class zzd<A extends Api.Client> extends zzb<PlaceLikelihoodBuffer, A> {
        public zzd(Api api, GoogleApiClient googleApiClient) {
            super(api, googleApiClient);
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final /* synthetic */ Result createFailedResult(Status status) {
            return new PlaceLikelihoodBuffer(DataHolder.empty(status.getStatusCode()), 100);
        }
    }

    public static abstract class zze<A extends Api.Client> extends zzb<PlaceBuffer, A> {
        public zze(Api api, GoogleApiClient googleApiClient) {
            super(api, googleApiClient);
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final /* synthetic */ Result createFailedResult(Status status) {
            return new PlaceBuffer(DataHolder.empty(status.getStatusCode()));
        }
    }

    public static abstract class zzf<A extends Api.Client> extends zzb<Status, A> {
        public zzf(Api api, GoogleApiClient googleApiClient) {
            super(api, googleApiClient);
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public final /* synthetic */ Result createFailedResult(Status status) {
            return status;
        }
    }

    @Deprecated
    public static abstract class zzg<A extends Api.Client> extends zzb<zzh, A> {
    }

    public zzm(zzd zzdVar) {
        this.a = zzdVar;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // com.google.android.gms.location.places.internal.zzx
    public final void zzb(DataHolder dataHolder) {
        Preconditions.checkState(this.a != null, "placeEstimator cannot be null");
        if (dataHolder != null) {
            Bundle metadata = dataHolder.getMetadata();
            this.a.setResult(new PlaceLikelihoodBuffer(dataHolder, metadata == null ? 100 : PlaceLikelihoodBuffer.zzb(metadata)));
        } else {
            if (Log.isLoggable("zzm", 6)) {
                new Throwable();
            }
            this.a.setFailedResult(Status.RESULT_INTERNAL_ERROR);
        }
    }

    @Override // com.google.android.gms.location.places.internal.zzx
    public final void zzc(DataHolder dataHolder) {
        if (dataHolder != null) {
            this.b.setResult(new AutocompletePredictionBuffer(dataHolder));
            return;
        }
        if (Log.isLoggable("zzm", 6)) {
            new Throwable();
        }
        this.b.setFailedResult(Status.RESULT_INTERNAL_ERROR);
    }

    @Override // com.google.android.gms.location.places.internal.zzx
    public final void zzd(DataHolder dataHolder) {
        if (dataHolder != null) {
            new zzh(dataHolder);
            throw null;
        }
        if (Log.isLoggable("zzm", 6)) {
            new Throwable();
        }
        Status status = Status.RESULT_INTERNAL_ERROR;
        throw null;
    }

    @Override // com.google.android.gms.location.places.internal.zzx
    public final void zze(DataHolder dataHolder) {
        this.d.setResult(new PlaceBuffer(dataHolder));
    }

    public zzm(zzc zzcVar) {
        this.a = null;
        this.b = zzcVar;
        this.c = null;
        this.d = null;
    }

    @Override // com.google.android.gms.location.places.internal.zzx
    public final void zzb(Status status) {
        this.c.setResult(status);
    }

    public zzm(zzf zzfVar) {
        this.a = null;
        this.b = null;
        this.c = zzfVar;
        this.d = null;
    }

    public zzm(zze zzeVar) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = zzeVar;
    }
}
