package defpackage;

import com.google.firebase.messaging.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class gt2 extends sa {
    public final int a;

    public gt2(int i) {
        s6.c(i, Constants.MessagePayloadKeys.FROM);
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gt2) && this.a == ((gt2) obj).a;
    }

    public final int hashCode() {
        return t6.b(this.a);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("RefreshedColdEvent(from=");
        sbA.append(gr.c(this.a));
        sbA.append(')');
        return sbA.toString();
    }
}
