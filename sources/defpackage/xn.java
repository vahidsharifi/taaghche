package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class xn extends sa {
    public final int a;
    public final Integer[] b;
    public final boolean c;

    public xn(int i, Integer[] numArr, boolean z) {
        kb.f(numArr, "downloadIds");
        this.a = i;
        this.b = numArr;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kb.a(xn.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kb.d(obj, "null cannot be cast to non-null type ir.taaghche.dataprovider.eventflowbus.events.book.BookDownloadItemsDeletedColdEvent");
        xn xnVar = (xn) obj;
        return this.a == xnVar.a && Arrays.equals(this.b, xnVar.b) && this.c == xnVar.c;
    }

    public final int hashCode() {
        return (((this.a * 31) + Arrays.hashCode(this.b)) * 31) + (this.c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("BookDownloadItemsDeletedColdEvent(bookId=");
        sbA.append(this.a);
        sbA.append(", downloadIds=");
        sbA.append(Arrays.toString(this.b));
        sbA.append(", isAudioBook=");
        return p0.b(sbA, this.c, ')');
    }
}
