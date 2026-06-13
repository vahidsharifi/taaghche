package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Ic extends AbstractC0315d0 {

    @NonNull
    private final C0453id b;

    public Ic(@Nullable AbstractC0315d0 abstractC0315d0, @NonNull C0453id c0453id) {
        super(abstractC0315d0);
        this.b = c0453id;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0315d0
    public void b(@Nullable Object obj) {
        Location location = (Location) obj;
        if (location != null) {
            this.b.b(location);
        }
    }
}
