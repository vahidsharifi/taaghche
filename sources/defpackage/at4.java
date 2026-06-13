package defpackage;

import com.google.android.gms.internal.common.zzx;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class at4 implements Iterable<String> {
    public final /* synthetic */ CharSequence a;
    public final /* synthetic */ zzx b;

    public at4(zzx zzxVar, CharSequence charSequence) {
        this.b = zzxVar;
        this.a = charSequence;
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        zzx zzxVar = this.b;
        return new ls4(zzxVar.c, zzxVar, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        try {
            it4 it4Var = (it4) iterator();
            if (it4Var.hasNext()) {
                Object next = it4Var.next();
                next.getClass();
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it4Var.hasNext()) {
                    sb.append((CharSequence) ", ");
                    Object next2 = it4Var.next();
                    next2.getClass();
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
            sb.append(']');
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
