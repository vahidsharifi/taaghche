package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.x14;
import defpackage.y14;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public final class zak extends zap {
    public final SparseArray<x14> f;

    public zak(LifecycleFragment lifecycleFragment) {
        super(lifecycleFragment, GoogleApiAvailability.getInstance());
        this.f = new SparseArray<>();
        lifecycleFragment.addCallback("AutoManageHelper", this);
    }

    public static zak zaa(LifecycleActivity lifecycleActivity) {
        LifecycleFragment lifecycleFragmentA = LifecycleCallback.a(lifecycleActivity);
        zak zakVar = (zak) lifecycleFragmentA.getCallbackOrNull("AutoManageHelper", zak.class);
        return zakVar != null ? zakVar : new zak(lifecycleFragmentA);
    }

    @Override // com.google.android.gms.common.api.internal.zap
    public final void c(ConnectionResult connectionResult, int i) {
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        x14 x14Var = this.f.get(i);
        if (x14Var != null) {
            zae(i);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = x14Var.c;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap
    public final void d() {
        for (int i = 0; i < this.f.size(); i++) {
            x14 x14VarF = f(i);
            if (x14VarF != null) {
                x14VarF.b.connect();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.f.size(); i++) {
            x14 x14VarF = f(i);
            if (x14VarF != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(x14VarF.a);
                printWriter.println(":");
                x14VarF.b.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Nullable
    public final x14 f(int i) {
        if (this.f.size() <= i) {
            return null;
        }
        SparseArray<x14> sparseArray = this.f;
        return sparseArray.get(sparseArray.keyAt(i));
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStart() {
        super.onStart();
        new StringBuilder(String.valueOf(this.f).length() + 14);
        if (this.c.get() == null) {
            for (int i = 0; i < this.f.size(); i++) {
                x14 x14VarF = f(i);
                if (x14VarF != null) {
                    x14VarF.b.connect();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        super.onStop();
        for (int i = 0; i < this.f.size(); i++) {
            x14 x14VarF = f(i);
            if (x14VarF != null) {
                x14VarF.b.disconnect();
            }
        }
    }

    public final void zad(int i, GoogleApiClient googleApiClient, @Nullable GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Preconditions.checkNotNull(googleApiClient, "GoogleApiClient instance cannot be null");
        boolean z = this.f.indexOfKey(i) < 0;
        StringBuilder sb = new StringBuilder(54);
        sb.append("Already managing a GoogleApiClient with id ");
        sb.append(i);
        Preconditions.checkState(z, sb.toString());
        y14 y14Var = this.c.get();
        new StringBuilder(String.valueOf(y14Var).length() + 49);
        x14 x14Var = new x14(this, i, googleApiClient, onConnectionFailedListener);
        googleApiClient.registerConnectionFailedListener(x14Var);
        this.f.put(i, x14Var);
        if (this.b && y14Var == null) {
            "connecting ".concat(googleApiClient.toString());
            googleApiClient.connect();
        }
    }

    public final void zae(int i) {
        x14 x14Var = this.f.get(i);
        this.f.remove(i);
        if (x14Var != null) {
            x14Var.b.unregisterConnectionFailedListener(x14Var);
            x14Var.b.disconnect();
        }
    }
}
