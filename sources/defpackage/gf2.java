package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class gf2 implements NavArgs {
    public final HashMap a = new HashMap();

    @NonNull
    public static gf2 fromBundle(@NonNull Bundle bundle) {
        gf2 gf2Var = new gf2();
        bundle.setClassLoader(gf2.class.getClassLoader());
        if (!bundle.containsKey("emailOrPhone")) {
            throw new IllegalArgumentException("Required argument \"emailOrPhone\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("emailOrPhone");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"emailOrPhone\" is marked as non-null but was passed a null value.");
        }
        gf2Var.a.put("emailOrPhone", string);
        if (bundle.containsKey("isOtp")) {
            gf2Var.a.put("isOtp", Boolean.valueOf(bundle.getBoolean("isOtp")));
        } else {
            gf2Var.a.put("isOtp", Boolean.FALSE);
        }
        if (!bundle.containsKey("splash")) {
            throw new IllegalArgumentException("Required argument \"splash\" is missing and does not have an android:defaultValue");
        }
        gf2Var.a.put("splash", Boolean.valueOf(bundle.getBoolean("splash")));
        return gf2Var;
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
        if (obj == null || gf2.class != obj.getClass()) {
            return false;
        }
        gf2 gf2Var = (gf2) obj;
        if (this.a.containsKey("emailOrPhone") != gf2Var.a.containsKey("emailOrPhone")) {
            return false;
        }
        if (a() == null ? gf2Var.a() == null : a().equals(gf2Var.a())) {
            return this.a.containsKey("isOtp") == gf2Var.a.containsKey("isOtp") && b() == gf2Var.b() && this.a.containsKey("splash") == gf2Var.a.containsKey("splash") && c() == gf2Var.c();
        }
        return false;
    }

    public final int hashCode() {
        return (c() ? 1 : 0) + (((b() ? 1 : 0) + (((a() != null ? a().hashCode() : 0) + 31) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("PasswordFragmentArgs{emailOrPhone=");
        sbA.append(a());
        sbA.append(", isOtp=");
        sbA.append(b());
        sbA.append(", splash=");
        sbA.append(c());
        sbA.append("}");
        return sbA.toString();
    }
}
