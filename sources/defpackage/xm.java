package defpackage;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes2.dex */
public final class xm extends f02 {
    public xm(FirebaseAnalytics firebaseAnalytics) {
        super(firebaseAnalytics);
    }

    public final Bundle d(int i, int i2, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong("book_id", i);
        bundle.putLong("user_id", i2);
        bundle.putString("book_type", str);
        return bundle;
    }
}
