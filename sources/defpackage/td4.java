package defpackage;

import com.google.android.gms.internal.places.zzdt;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class td4 implements Iterator<String> {
    public Iterator<String> a;

    public td4(zzdt zzdtVar) {
        this.a = zzdtVar.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
