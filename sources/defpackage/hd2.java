package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class hd2 implements NavArgs {
    public final HashMap a = new HashMap();

    @NonNull
    public static hd2 fromBundle(@NonNull Bundle bundle) {
        hd2 hd2Var = new hd2();
        bundle.setClassLoader(hd2.class.getClassLoader());
        if (!bundle.containsKey("emailOrPhone")) {
            throw new IllegalArgumentException("Required argument \"emailOrPhone\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("emailOrPhone");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"emailOrPhone\" is marked as non-null but was passed a null value.");
        }
        hd2Var.a.put("emailOrPhone", string);
        if (bundle.containsKey("isForgetPass")) {
            hd2Var.a.put("isForgetPass", Boolean.valueOf(bundle.getBoolean("isForgetPass")));
        } else {
            hd2Var.a.put("isForgetPass", Boolean.FALSE);
        }
        if (bundle.containsKey("signUp")) {
            hd2Var.a.put("signUp", Boolean.valueOf(bundle.getBoolean("signUp")));
        } else {
            hd2Var.a.put("signUp", Boolean.FALSE);
        }
        if (bundle.containsKey("isPassword")) {
            hd2Var.a.put("isPassword", Boolean.valueOf(bundle.getBoolean("isPassword")));
        } else {
            hd2Var.a.put("isPassword", Boolean.FALSE);
        }
        if (!bundle.containsKey("splash")) {
            throw new IllegalArgumentException("Required argument \"splash\" is missing and does not have an android:defaultValue");
        }
        hd2Var.a.put("splash", Boolean.valueOf(bundle.getBoolean("splash")));
        if (bundle.containsKey("isProfile")) {
            hd2Var.a.put("isProfile", Boolean.valueOf(bundle.getBoolean("isProfile")));
        } else {
            hd2Var.a.put("isProfile", Boolean.FALSE);
        }
        if (bundle.containsKey("password")) {
            String string2 = bundle.getString("password");
            if (string2 == null) {
                throw new IllegalArgumentException("Argument \"password\" is marked as non-null but was passed a null value.");
            }
            hd2Var.a.put("password", string2);
        } else {
            hd2Var.a.put("password", " ");
        }
        return hd2Var;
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
        if (obj == null || hd2.class != obj.getClass()) {
            return false;
        }
        hd2 hd2Var = (hd2) obj;
        if (this.a.containsKey("emailOrPhone") != hd2Var.a.containsKey("emailOrPhone")) {
            return false;
        }
        if (a() == null ? hd2Var.a() != null : !a().equals(hd2Var.a())) {
            return false;
        }
        if (this.a.containsKey("isForgetPass") == hd2Var.a.containsKey("isForgetPass") && b() == hd2Var.b() && this.a.containsKey("signUp") == hd2Var.a.containsKey("signUp") && f() == hd2Var.f() && this.a.containsKey("isPassword") == hd2Var.a.containsKey("isPassword") && c() == hd2Var.c() && this.a.containsKey("splash") == hd2Var.a.containsKey("splash") && g() == hd2Var.g() && this.a.containsKey("isProfile") == hd2Var.a.containsKey("isProfile") && d() == hd2Var.d() && this.a.containsKey("password") == hd2Var.a.containsKey("password")) {
            return e() == null ? hd2Var.e() == null : e().equals(hd2Var.e());
        }
        return false;
    }

    public final boolean f() {
        return ((Boolean) this.a.get("signUp")).booleanValue();
    }

    public final boolean g() {
        return ((Boolean) this.a.get("splash")).booleanValue();
    }

    public final int hashCode() {
        return (((d() ? 1 : 0) + (((g() ? 1 : 0) + (((c() ? 1 : 0) + (((f() ? 1 : 0) + (((b() ? 1 : 0) + (((a() != null ? a().hashCode() : 0) + 31) * 31)) * 31)) * 31)) * 31)) * 31)) * 31) + (e() != null ? e().hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("OtpFragmentArgs{emailOrPhone=");
        sbA.append(a());
        sbA.append(", isForgetPass=");
        sbA.append(b());
        sbA.append(", signUp=");
        sbA.append(f());
        sbA.append(", isPassword=");
        sbA.append(c());
        sbA.append(", splash=");
        sbA.append(g());
        sbA.append(", isProfile=");
        sbA.append(d());
        sbA.append(", password=");
        sbA.append(e());
        sbA.append("}");
        return sbA.toString();
    }
}
