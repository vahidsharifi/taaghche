package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavDirections;
import ir.mservices.mybook.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class gz implements NavDirections {
    public final HashMap a;

    public gz() {
        HashMap map = new HashMap();
        this.a = map;
        map.put("emailOrPhone", "");
        map.put("splash", Boolean.FALSE);
    }

    @NonNull
    public final String a() {
        return (String) this.a.get("emailOrPhone");
    }

    public final boolean b() {
        return ((Boolean) this.a.get("isForgetPass")).booleanValue();
    }

    public final boolean c() {
        return ((Boolean) this.a.get("isPassword")).booleanValue();
    }

    public final boolean d() {
        return ((Boolean) this.a.get("isProfile")).booleanValue();
    }

    @NonNull
    public final String e() {
        return (String) this.a.get("password");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gz.class != obj.getClass()) {
            return false;
        }
        gz gzVar = (gz) obj;
        if (this.a.containsKey("emailOrPhone") != gzVar.a.containsKey("emailOrPhone")) {
            return false;
        }
        if (a() == null ? gzVar.a() != null : !a().equals(gzVar.a())) {
            return false;
        }
        if (this.a.containsKey("isForgetPass") == gzVar.a.containsKey("isForgetPass") && b() == gzVar.b() && this.a.containsKey("signUp") == gzVar.a.containsKey("signUp") && f() == gzVar.f() && this.a.containsKey("isPassword") == gzVar.a.containsKey("isPassword") && c() == gzVar.c() && this.a.containsKey("splash") == gzVar.a.containsKey("splash") && g() == gzVar.g() && this.a.containsKey("isProfile") == gzVar.a.containsKey("isProfile") && d() == gzVar.d() && this.a.containsKey("password") == gzVar.a.containsKey("password")) {
            return e() == null ? gzVar.e() == null : e().equals(gzVar.e());
        }
        return false;
    }

    public final boolean f() {
        return ((Boolean) this.a.get("signUp")).booleanValue();
    }

    public final boolean g() {
        return ((Boolean) this.a.get("splash")).booleanValue();
    }

    @Override // androidx.navigation.NavDirections
    public final int getActionId() {
        return R.id.action_changePasswordFragment_to_otpFragment;
    }

    @Override // androidx.navigation.NavDirections
    @NonNull
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        if (this.a.containsKey("emailOrPhone")) {
            bundle.putString("emailOrPhone", (String) this.a.get("emailOrPhone"));
        }
        if (this.a.containsKey("isForgetPass")) {
            bundle.putBoolean("isForgetPass", ((Boolean) this.a.get("isForgetPass")).booleanValue());
        } else {
            bundle.putBoolean("isForgetPass", false);
        }
        if (this.a.containsKey("signUp")) {
            bundle.putBoolean("signUp", ((Boolean) this.a.get("signUp")).booleanValue());
        } else {
            bundle.putBoolean("signUp", false);
        }
        if (this.a.containsKey("isPassword")) {
            bundle.putBoolean("isPassword", ((Boolean) this.a.get("isPassword")).booleanValue());
        } else {
            bundle.putBoolean("isPassword", false);
        }
        if (this.a.containsKey("splash")) {
            bundle.putBoolean("splash", ((Boolean) this.a.get("splash")).booleanValue());
        }
        if (this.a.containsKey("isProfile")) {
            bundle.putBoolean("isProfile", ((Boolean) this.a.get("isProfile")).booleanValue());
        } else {
            bundle.putBoolean("isProfile", false);
        }
        if (this.a.containsKey("password")) {
            bundle.putString("password", (String) this.a.get("password"));
        } else {
            bundle.putString("password", " ");
        }
        return bundle;
    }

    public final int hashCode() {
        return (((((d() ? 1 : 0) + (((g() ? 1 : 0) + (((c() ? 1 : 0) + (((f() ? 1 : 0) + (((b() ? 1 : 0) + (((a() != null ? a().hashCode() : 0) + 31) * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + (e() != null ? e().hashCode() : 0)) * 31) + R.id.action_changePasswordFragment_to_otpFragment;
    }

    public final String toString() {
        StringBuilder sbE = wc0.e("ActionChangePasswordFragmentToOtpFragment(actionId=", R.id.action_changePasswordFragment_to_otpFragment, "){emailOrPhone=");
        sbE.append(a());
        sbE.append(", isForgetPass=");
        sbE.append(b());
        sbE.append(", signUp=");
        sbE.append(f());
        sbE.append(", isPassword=");
        sbE.append(c());
        sbE.append(", splash=");
        sbE.append(g());
        sbE.append(", isProfile=");
        sbE.append(d());
        sbE.append(", password=");
        sbE.append(e());
        sbE.append("}");
        return sbE.toString();
    }
}
