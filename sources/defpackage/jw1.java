package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavDirections;
import ir.mservices.mybook.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class jw1 implements NavDirections {
    public final HashMap a;

    public jw1(String str, boolean z) {
        HashMap map = new HashMap();
        this.a = map;
        map.put("emailOrPhone", str);
        map.put("splash", Boolean.valueOf(z));
    }

    @NonNull
    public final String a() {
        return (String) this.a.get("emailOrPhone");
    }

    public final boolean b() {
        return ((Boolean) this.a.get("isOtp")).booleanValue();
    }

    public final boolean c() {
        return ((Boolean) this.a.get("splash")).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jw1.class != obj.getClass()) {
            return false;
        }
        jw1 jw1Var = (jw1) obj;
        if (this.a.containsKey("emailOrPhone") != jw1Var.a.containsKey("emailOrPhone")) {
            return false;
        }
        if (a() == null ? jw1Var.a() == null : a().equals(jw1Var.a())) {
            return this.a.containsKey("isOtp") == jw1Var.a.containsKey("isOtp") && b() == jw1Var.b() && this.a.containsKey("splash") == jw1Var.a.containsKey("splash") && c() == jw1Var.c();
        }
        return false;
    }

    @Override // androidx.navigation.NavDirections
    public final int getActionId() {
        return R.id.action_loginFragment_to_passwordFragment;
    }

    @Override // androidx.navigation.NavDirections
    @NonNull
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        if (this.a.containsKey("emailOrPhone")) {
            bundle.putString("emailOrPhone", (String) this.a.get("emailOrPhone"));
        }
        if (this.a.containsKey("isOtp")) {
            bundle.putBoolean("isOtp", ((Boolean) this.a.get("isOtp")).booleanValue());
        } else {
            bundle.putBoolean("isOtp", false);
        }
        if (this.a.containsKey("splash")) {
            bundle.putBoolean("splash", ((Boolean) this.a.get("splash")).booleanValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return (((c() ? 1 : 0) + (((b() ? 1 : 0) + (((a() != null ? a().hashCode() : 0) + 31) * 31)) * 31)) * 31) + R.id.action_loginFragment_to_passwordFragment;
    }

    public final String toString() {
        StringBuilder sbE = wc0.e("ActionLoginFragmentToPasswordFragment(actionId=", R.id.action_loginFragment_to_passwordFragment, "){emailOrPhone=");
        sbE.append(a());
        sbE.append(", isOtp=");
        sbE.append(b());
        sbE.append(", splash=");
        sbE.append(c());
        sbE.append("}");
        return sbE.toString();
    }
}
