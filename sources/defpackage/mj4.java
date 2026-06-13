package defpackage;

import com.google.android.gms.internal.auth.zzgu;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class mj4 implements Iterator<String> {
    public final Iterator<String> a;

    public mj4(zzgu zzguVar) {
        this.a = zzguVar.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ String next() {
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
