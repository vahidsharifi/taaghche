package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0867z {

    @NonNull
    private final WeakHashMap<Activity, a> a = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z$a */
    public enum a {
        UNDEFINED,
        RESUMED,
        PAUSED
    }

    public boolean a(@Nullable Activity activity, @NonNull a aVar) {
        if (activity != null && this.a.get(activity) == aVar) {
            return false;
        }
        if (activity == null) {
            return true;
        }
        this.a.put(activity, aVar);
        return true;
    }
}
