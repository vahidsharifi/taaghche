package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class tt2 implements NavArgs {
    public final HashMap a = new HashMap();

    @NonNull
    public static tt2 fromBundle(@NonNull Bundle bundle) {
        tt2 tt2Var = new tt2();
        bundle.setClassLoader(tt2.class.getClassLoader());
        if (!bundle.containsKey("URL")) {
            throw new IllegalArgumentException("Required argument \"URL\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("URL");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"URL\" is marked as non-null but was passed a null value.");
        }
        tt2Var.a.put("URL", string);
        if (!bundle.containsKey("TYPE")) {
            throw new IllegalArgumentException("Required argument \"TYPE\" is missing and does not have an android:defaultValue");
        }
        tt2Var.a.put("TYPE", Integer.valueOf(bundle.getInt("TYPE")));
        if (!bundle.containsKey("splash")) {
            throw new IllegalArgumentException("Required argument \"splash\" is missing and does not have an android:defaultValue");
        }
        tt2Var.a.put("splash", Boolean.valueOf(bundle.getBoolean("splash")));
        return tt2Var;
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
        if (obj == null || tt2.class != obj.getClass()) {
            return false;
        }
        tt2 tt2Var = (tt2) obj;
        if (this.a.containsKey("URL") != tt2Var.a.containsKey("URL")) {
            return false;
        }
        if (c() == null ? tt2Var.c() == null : c().equals(tt2Var.c())) {
            return this.a.containsKey("TYPE") == tt2Var.a.containsKey("TYPE") && b() == tt2Var.b() && this.a.containsKey("splash") == tt2Var.a.containsKey("splash") && a() == tt2Var.a();
        }
        return false;
    }

    public final int hashCode() {
        return (a() ? 1 : 0) + ((b() + (((c() != null ? c().hashCode() : 0) + 31) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("RegisterWebViewFragmentArgs{URL=");
        sbA.append(c());
        sbA.append(", TYPE=");
        sbA.append(b());
        sbA.append(", splash=");
        sbA.append(a());
        sbA.append("}");
        return sbA.toString();
    }
}
