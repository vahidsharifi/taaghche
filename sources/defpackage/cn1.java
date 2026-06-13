package defpackage;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class cn1 {
    public final String a;

    public cn1(String str) {
        str.getClass();
        this.a = str;
    }

    public static cn1 c() {
        return new cn1(String.valueOf(','));
    }

    @CanIgnoreReturnValue
    public final <A extends Appendable> A a(A a, Iterator<? extends Object> it) throws IOException {
        if (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            a.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
            while (it.hasNext()) {
                a.append(this.a);
                Object next2 = it.next();
                next2.getClass();
                a.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
            }
        }
        return a;
    }

    @CanIgnoreReturnValue
    public final StringBuilder b(StringBuilder sb, Iterable<? extends Object> iterable) {
        try {
            a(sb, iterable.iterator());
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
