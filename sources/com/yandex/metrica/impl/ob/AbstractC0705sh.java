package com.yandex.metrica.impl.ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0407gh;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0705sh<T extends C0407gh> implements InterfaceC0656qh<T> {

    @Nullable
    private C0512kn a;

    public void a(@NonNull Uri.Builder builder) {
        if (this.a != null) {
            builder.appendQueryParameter("encrypted_request", "1");
        }
    }

    public void a(@NonNull C0512kn c0512kn) {
        this.a = c0512kn;
    }
}
