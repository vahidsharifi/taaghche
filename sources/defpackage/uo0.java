package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class uo0 implements NavArgs {
    public final HashMap a = new HashMap();

    @NonNull
    public static uo0 fromBundle(@NonNull Bundle bundle) {
        uo0 uo0Var = new uo0();
        bundle.setClassLoader(uo0.class.getClassLoader());
        if (!bundle.containsKey("contact")) {
            throw new IllegalArgumentException("Required argument \"contact\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("contact");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"contact\" is marked as non-null but was passed a null value.");
        }
        uo0Var.a.put("contact", string);
        if (!bundle.containsKey("signUp")) {
            throw new IllegalArgumentException("Required argument \"signUp\" is missing and does not have an android:defaultValue");
        }
        uo0Var.a.put("signUp", Boolean.valueOf(bundle.getBoolean("signUp")));
        if (!bundle.containsKey("splash")) {
            throw new IllegalArgumentException("Required argument \"splash\" is missing and does not have an android:defaultValue");
        }
        uo0Var.a.put("splash", Boolean.valueOf(bundle.getBoolean("splash")));
        return uo0Var;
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
        if (obj == null || uo0.class != obj.getClass()) {
            return false;
        }
        uo0 uo0Var = (uo0) obj;
        if (this.a.containsKey("contact") != uo0Var.a.containsKey("contact")) {
            return false;
        }
        if (a() == null ? uo0Var.a() == null : a().equals(uo0Var.a())) {
            return this.a.containsKey("signUp") == uo0Var.a.containsKey("signUp") && b() == uo0Var.b() && this.a.containsKey("splash") == uo0Var.a.containsKey("splash") && c() == uo0Var.c();
        }
        return false;
    }

    public final int hashCode() {
        return (c() ? 1 : 0) + (((b() ? 1 : 0) + (((a() != null ? a().hashCode() : 0) + 31) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("DuplicateAccountBottomSheetArgs{contact=");
        sbA.append(a());
        sbA.append(", signUp=");
        sbA.append(b());
        sbA.append(", splash=");
        sbA.append(c());
        sbA.append("}");
        return sbA.toString();
    }
}
