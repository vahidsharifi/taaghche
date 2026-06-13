package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class cp0 extends dp0 {
    public String[] b;

    public cp0(FirebaseAnalytics firebaseAnalytics) {
        super(firebaseAnalytics);
        this.b = new String[]{FirebaseAnalytics.Param.ITEM_CATEGORY, FirebaseAnalytics.Param.ITEM_CATEGORY2, FirebaseAnalytics.Param.ITEM_CATEGORY3, FirebaseAnalytics.Param.ITEM_CATEGORY4, FirebaseAnalytics.Param.ITEM_CATEGORY5};
    }

    public final Bundle d(String str, String str2, ArrayList<String> arrayList, String str3, double d, String str4) {
        Bundle bundle = new Bundle();
        for (int i = 0; i < arrayList.size(); i++) {
            if (i < 5) {
                bundle.putString(this.b[i], arrayList.get(i));
            }
        }
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, str);
        bundle.putString(FirebaseAnalytics.Param.ITEM_NAME, str2);
        bundle.putString(FirebaseAnalytics.Param.ITEM_BRAND, str3);
        bundle.putString(FirebaseAnalytics.Param.ITEM_VARIANT, str4);
        bundle.putDouble("price", d);
        return bundle;
    }

    @NonNull
    public final Bundle e(ArrayList<String> arrayList, String str, String str2, String str3, String str4, double d, double d2) {
        Bundle bundleD = d(str, str2, arrayList, str3, d, str4);
        Bundle bundle = new Bundle();
        bundle.putString(FirebaseAnalytics.Param.CURRENCY, "USD");
        bundle.putDouble("value", d2);
        bundle.putParcelableArray(FirebaseAnalytics.Param.ITEMS, new Parcelable[]{bundleD});
        return bundle;
    }
}
