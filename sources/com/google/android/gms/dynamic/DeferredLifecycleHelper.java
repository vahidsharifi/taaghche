package com.google.android.gms.dynamic;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.zac;
import com.google.android.gms.dynamic.LifecycleDelegate;
import defpackage.g04;
import defpackage.g14;
import defpackage.j14;
import defpackage.n14;
import defpackage.nz3;
import defpackage.r14;
import defpackage.u14;
import defpackage.x04;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {
    public T a;

    @Nullable
    public Bundle b;
    public LinkedList<u14> c;
    public final OnDelegateCreatedListener<T> d = new nz3(this);

    @KeepForSdk
    public DeferredLifecycleHelper() {
    }

    @KeepForSdk
    public static void showGooglePlayUnavailableMessage(@NonNull FrameLayout frameLayout) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        Context context = frameLayout.getContext();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(context);
        String strZad = zac.zad(context, iIsGooglePlayServicesAvailable);
        String strZac = zac.zac(context, iIsGooglePlayServicesAvailable);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strZad);
        linearLayout.addView(textView);
        Intent errorResolutionIntent = googleApiAvailability.getErrorResolutionIntent(context, iIsGooglePlayServicesAvailable, null);
        if (errorResolutionIntent != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strZac);
            linearLayout.addView(button);
            button.setOnClickListener(new j14(context, errorResolutionIntent));
        }
    }

    @KeepForSdk
    public abstract void a(@NonNull OnDelegateCreatedListener<T> onDelegateCreatedListener);

    public final void b(int i) {
        while (!this.c.isEmpty() && this.c.getLast().zaa() >= i) {
            this.c.removeLast();
        }
    }

    public final void c(@Nullable Bundle bundle, u14 u14Var) {
        if (this.a != null) {
            u14Var.zab();
            return;
        }
        if (this.c == null) {
            this.c = new LinkedList<>();
        }
        this.c.add(u14Var);
        if (bundle != null) {
            Bundle bundle2 = this.b;
            if (bundle2 == null) {
                this.b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.d);
    }

    @NonNull
    @KeepForSdk
    public T getDelegate() {
        return this.a;
    }

    @KeepForSdk
    public void onCreate(@Nullable Bundle bundle) {
        c(bundle, new x04(this, bundle));
    }

    @NonNull
    @KeepForSdk
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        c(bundle, new g14(this, frameLayout, layoutInflater, viewGroup, bundle));
        if (this.a == null) {
            showGooglePlayUnavailableMessage(frameLayout);
        }
        return frameLayout;
    }

    @KeepForSdk
    public void onDestroy() {
        T t = this.a;
        if (t != null) {
            t.onDestroy();
        } else {
            b(1);
        }
    }

    @KeepForSdk
    public void onDestroyView() {
        T t = this.a;
        if (t != null) {
            t.onDestroyView();
        } else {
            b(2);
        }
    }

    @KeepForSdk
    public void onInflate(@NonNull Activity activity, @NonNull Bundle bundle, @Nullable Bundle bundle2) {
        c(bundle2, new g04(this, activity, bundle, bundle2));
    }

    @KeepForSdk
    public void onLowMemory() {
        T t = this.a;
        if (t != null) {
            t.onLowMemory();
        }
    }

    @KeepForSdk
    public void onPause() {
        T t = this.a;
        if (t != null) {
            t.onPause();
        } else {
            b(5);
        }
    }

    @KeepForSdk
    public void onResume() {
        c(null, new r14(this));
    }

    @KeepForSdk
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        T t = this.a;
        if (t != null) {
            t.onSaveInstanceState(bundle);
            return;
        }
        Bundle bundle2 = this.b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }

    @KeepForSdk
    public void onStart() {
        c(null, new n14(this));
    }

    @KeepForSdk
    public void onStop() {
        T t = this.a;
        if (t != null) {
            t.onStop();
        } else {
            b(4);
        }
    }
}
