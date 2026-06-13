package defpackage;

import com.google.android.gms.internal.measurement.zzap;
import com.google.android.gms.internal.measurement.zzat;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class n64 implements Iterator<zzap> {
    public int a = 0;
    public final /* synthetic */ zzat b;

    public n64(zzat zzatVar) {
        this.b = zzatVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.b.a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ zzap next() {
        if (this.a >= this.b.a.length()) {
            throw new NoSuchElementException();
        }
        String str = this.b.a;
        int i = this.a;
        this.a = i + 1;
        return new zzat(String.valueOf(str.charAt(i)));
    }
}
