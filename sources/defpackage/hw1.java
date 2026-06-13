package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavDirections;
import com.google.firebase.analytics.FirebaseAnalytics;
import ir.mservices.mybook.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class hw1 implements NavDirections {
    public final HashMap a;

    public hw1(boolean z, String str) {
        HashMap map = new HashMap();
        this.a = map;
        map.put("splash", Boolean.valueOf(z));
        map.put(FirebaseAnalytics.Param.CONTENT, str);
    }

    @Nullable
    public final String a() {
        return (String) this.a.get(FirebaseAnalytics.Param.CONTENT);
    }

    public final boolean b() {
        return ((Boolean) this.a.get("splash")).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hw1.class != obj.getClass()) {
            return false;
        }
        hw1 hw1Var = (hw1) obj;
        if (this.a.containsKey("splash") == hw1Var.a.containsKey("splash") && b() == hw1Var.b() && this.a.containsKey(FirebaseAnalytics.Param.CONTENT) == hw1Var.a.containsKey(FirebaseAnalytics.Param.CONTENT)) {
            return a() == null ? hw1Var.a() == null : a().equals(hw1Var.a());
        }
        return false;
    }

    @Override // androidx.navigation.NavDirections
    public final int getActionId() {
        return R.id.action_loginFragment_to_multipleDeviceBottomSheet;
    }

    @Override // androidx.navigation.NavDirections
    @NonNull
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        if (this.a.containsKey("splash")) {
            bundle.putBoolean("splash", ((Boolean) this.a.get("splash")).booleanValue());
        }
        if (this.a.containsKey(FirebaseAnalytics.Param.CONTENT)) {
            bundle.putString(FirebaseAnalytics.Param.CONTENT, (String) this.a.get(FirebaseAnalytics.Param.CONTENT));
        }
        return bundle;
    }

    public final int hashCode() {
        return (((((b() ? 1 : 0) + 31) * 31) + (a() != null ? a().hashCode() : 0)) * 31) + R.id.action_loginFragment_to_multipleDeviceBottomSheet;
    }

    public final String toString() {
        StringBuilder sbE = wc0.e("ActionLoginFragmentToMultipleDeviceBottomSheet(actionId=", R.id.action_loginFragment_to_multipleDeviceBottomSheet, "){splash=");
        sbE.append(b());
        sbE.append(", content=");
        sbE.append(a());
        sbE.append("}");
        return sbE.toString();
    }
}
