package com.yandex.metrica.uiaccessor;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import defpackage.cy3;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements cy3 {

    @NonNull
    public final InterfaceC0131a a;

    @Nullable
    public FragmentLifecycleCallback b;

    /* JADX INFO: renamed from: com.yandex.metrica.uiaccessor.a$a, reason: collision with other inner class name */
    public interface InterfaceC0131a {
        void fragmentAttached(@NonNull Activity activity);
    }

    public a(@NonNull InterfaceC0131a interfaceC0131a) {
        this.a = interfaceC0131a;
    }

    @Override // defpackage.cy3
    public final void subscribe(@NonNull Activity activity) {
        if (activity instanceof FragmentActivity) {
            if (this.b == null) {
                this.b = new FragmentLifecycleCallback(this.a, activity);
            }
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            supportFragmentManager.unregisterFragmentLifecycleCallbacks(this.b);
            supportFragmentManager.registerFragmentLifecycleCallbacks(this.b, true);
        }
    }

    @Override // defpackage.cy3
    public final void unsubscribe(@NonNull Activity activity) {
        if (!(activity instanceof FragmentActivity) || this.b == null) {
            return;
        }
        ((FragmentActivity) activity).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this.b);
    }
}
