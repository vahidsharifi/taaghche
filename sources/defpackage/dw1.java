package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class dw1 implements NavArgs {
    public final HashMap a = new HashMap();

    @NonNull
    public static dw1 fromBundle(@NonNull Bundle bundle) {
        dw1 dw1Var = new dw1();
        bundle.setClassLoader(dw1.class.getClassLoader());
        if (!bundle.containsKey("signUp")) {
            throw new IllegalArgumentException("Required argument \"signUp\" is missing and does not have an android:defaultValue");
        }
        dw1Var.a.put("signUp", Boolean.valueOf(bundle.getBoolean("signUp")));
        if (!bundle.containsKey("splash")) {
            throw new IllegalArgumentException("Required argument \"splash\" is missing and does not have an android:defaultValue");
        }
        dw1Var.a.put("splash", Boolean.valueOf(bundle.getBoolean("splash")));
        return dw1Var;
    }

    public final boolean a() {
        return ((Boolean) this.a.get("signUp")).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) this.a.get("splash")).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dw1.class != obj.getClass()) {
            return false;
        }
        dw1 dw1Var = (dw1) obj;
        return this.a.containsKey("signUp") == dw1Var.a.containsKey("signUp") && a() == dw1Var.a() && this.a.containsKey("splash") == dw1Var.a.containsKey("splash") && b() == dw1Var.b();
    }

    public final int hashCode() {
        return (b() ? 1 : 0) + (((a() ? 1 : 0) + 31) * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("LoginFragmentArgs{signUp=");
        sbA.append(a());
        sbA.append(", splash=");
        sbA.append(b());
        sbA.append("}");
        return sbA.toString();
    }
}
