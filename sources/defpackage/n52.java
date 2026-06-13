package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavDirections;
import ir.mservices.mybook.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class n52 implements NavDirections {
    public final HashMap a;

    public n52(String str, boolean z) {
        HashMap map = new HashMap();
        this.a = map;
        if (str == null) {
            throw new IllegalArgumentException("Argument \"URL\" is marked as non-null but was passed a null value.");
        }
        map.put("URL", str);
        map.put("TYPE", 2);
        map.put("splash", Boolean.valueOf(z));
    }

    public final boolean a() {
        return ((Boolean) this.a.get("splash")).booleanValue();
    }

    public final int b() {
        return ((Integer) this.a.get("TYPE")).intValue();
    }

    @NonNull
    public final String c() {
        return (String) this.a.get("URL");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n52.class != obj.getClass()) {
            return false;
        }
        n52 n52Var = (n52) obj;
        if (this.a.containsKey("URL") != n52Var.a.containsKey("URL")) {
            return false;
        }
        if (c() == null ? n52Var.c() == null : c().equals(n52Var.c())) {
            return this.a.containsKey("TYPE") == n52Var.a.containsKey("TYPE") && b() == n52Var.b() && this.a.containsKey("splash") == n52Var.a.containsKey("splash") && a() == n52Var.a();
        }
        return false;
    }

    @Override // androidx.navigation.NavDirections
    public final int getActionId() {
        return R.id.action_multipleDeviceBottomSheet_to_registerWebViewFragment;
    }

    @Override // androidx.navigation.NavDirections
    @NonNull
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        if (this.a.containsKey("URL")) {
            bundle.putString("URL", (String) this.a.get("URL"));
        }
        if (this.a.containsKey("TYPE")) {
            bundle.putInt("TYPE", ((Integer) this.a.get("TYPE")).intValue());
        }
        if (this.a.containsKey("splash")) {
            bundle.putBoolean("splash", ((Boolean) this.a.get("splash")).booleanValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return (((a() ? 1 : 0) + ((b() + (((c() != null ? c().hashCode() : 0) + 31) * 31)) * 31)) * 31) + R.id.action_multipleDeviceBottomSheet_to_registerWebViewFragment;
    }

    public final String toString() {
        StringBuilder sbE = wc0.e("ActionMultipleDeviceBottomSheetToRegisterWebViewFragment(actionId=", R.id.action_multipleDeviceBottomSheet_to_registerWebViewFragment, "){URL=");
        sbE.append(c());
        sbE.append(", TYPE=");
        sbE.append(b());
        sbE.append(", splash=");
        sbE.append(a());
        sbE.append("}");
        return sbE.toString();
    }
}
