package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Xg;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class Zg implements Xg.a {

    @NonNull
    private final Set<Hg> a;
    private boolean b;

    @Nullable
    private Ig c;

    public Zg() {
        this(P0.i().o());
    }

    @Override // com.yandex.metrica.impl.ob.Xg.a
    public synchronized void a(@Nullable Ig ig) {
        this.c = ig;
        this.b = true;
        Iterator<Hg> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(this.c);
        }
        this.a.clear();
    }

    @VisibleForTesting
    public Zg(@NonNull Xg xg) {
        this.a = new HashSet();
        xg.a(new C0332dh(this));
        xg.b();
    }

    public synchronized void a(@NonNull Hg hg) {
        this.a.add(hg);
        if (this.b) {
            hg.a(this.c);
            this.a.remove(hg);
        }
    }
}
