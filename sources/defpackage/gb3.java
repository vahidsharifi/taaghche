package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes3.dex */
public final class gb3 extends sa {
    public final String a;

    public gb3(String str) {
        kb.f(str, FirebaseAnalytics.Param.CONTENT);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gb3) && kb.a(this.a, ((gb3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b7.a(p12.a("ShowDialogColdEvent(content="), this.a, ')');
    }
}
