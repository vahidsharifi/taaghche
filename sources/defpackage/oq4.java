package defpackage;

import com.google.android.gms.internal.measurement.zzmn;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class oq4 implements Iterator<String> {
    public final Iterator<String> a;

    public oq4(zzmn zzmnVar) {
        this.a = zzmnVar.a.iterator();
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
