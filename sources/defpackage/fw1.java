package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavDirections;
import ir.mservices.mybook.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class fw1 implements NavDirections {
    public final HashMap a;

    public fw1(String str, boolean z, boolean z2) {
        HashMap map = new HashMap();
        this.a = map;
        map.put("contact", str);
        map.put("signUp", Boolean.valueOf(z));
        map.put("splash", Boolean.valueOf(z2));
    }

    @NonNull
    public final String a() {
        return (String) this.a.get("contact");
    }

    public final boolean b() {
        return ((Boolean) this.a.get("signUp")).booleanValue();
    }

    public final boolean c() {
        return ((Boolean) this.a.get("splash")).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fw1.class != obj.getClass()) {
            return false;
        }
        fw1 fw1Var = (fw1) obj;
        if (this.a.containsKey("contact") != fw1Var.a.containsKey("contact")) {
            return false;
        }
        if (a() == null ? fw1Var.a() == null : a().equals(fw1Var.a())) {
            return this.a.containsKey("signUp") == fw1Var.a.containsKey("signUp") && b() == fw1Var.b() && this.a.containsKey("splash") == fw1Var.a.containsKey("splash") && c() == fw1Var.c();
        }
        return false;
    }

    @Override // androidx.navigation.NavDirections
    public final int getActionId() {
        return R.id.action_loginFragment_to_contactNotFoundBottomSheet;
    }

    @Override // androidx.navigation.NavDirections
    @NonNull
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        if (this.a.containsKey("contact")) {
            bundle.putString("contact", (String) this.a.get("contact"));
        }
        if (this.a.containsKey("signUp")) {
            bundle.putBoolean("signUp", ((Boolean) this.a.get("signUp")).booleanValue());
        }
        if (this.a.containsKey("splash")) {
            bundle.putBoolean("splash", ((Boolean) this.a.get("splash")).booleanValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return (((c() ? 1 : 0) + (((b() ? 1 : 0) + (((a() != null ? a().hashCode() : 0) + 31) * 31)) * 31)) * 31) + R.id.action_loginFragment_to_contactNotFoundBottomSheet;
    }

    public final String toString() {
        StringBuilder sbE = wc0.e("ActionLoginFragmentToContactNotFoundBottomSheet(actionId=", R.id.action_loginFragment_to_contactNotFoundBottomSheet, "){contact=");
        sbE.append(a());
        sbE.append(", signUp=");
        sbE.append(b());
        sbE.append(", splash=");
        sbE.append(c());
        sbE.append("}");
        return sbE.toString();
    }
}
