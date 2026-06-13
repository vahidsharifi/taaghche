package androidx.fragment.app;

import defpackage.g31;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {
    public final /* synthetic */ ArrayList a;

    public i(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g31.c(this.a, 4);
    }
}
