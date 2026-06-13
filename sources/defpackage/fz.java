package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavArgs;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class fz implements NavArgs {
    public final HashMap a = new HashMap();

    @NonNull
    public static fz fromBundle(@NonNull Bundle bundle) {
        fz fzVar = new fz();
        bundle.setClassLoader(fz.class.getClassLoader());
        if (bundle.containsKey("code")) {
            String string = bundle.getString("code");
            if (string == null) {
                throw new IllegalArgumentException("Argument \"code\" is marked as non-null but was passed a null value.");
            }
            fzVar.a.put("code", string);
        } else {
            fzVar.a.put("code", "");
        }
        if (bundle.containsKey("isProfile")) {
            fzVar.a.put("isProfile", Boolean.valueOf(bundle.getBoolean("isProfile")));
        } else {
            fzVar.a.put("isProfile", Boolean.FALSE);
        }
        return fzVar;
    }

    @NonNull
    public final String a() {
        return (String) this.a.get("code");
    }

    public final boolean b() {
        return ((Boolean) this.a.get("isProfile")).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fz.class != obj.getClass()) {
            return false;
        }
        fz fzVar = (fz) obj;
        if (this.a.containsKey("code") != fzVar.a.containsKey("code")) {
            return false;
        }
        if (a() == null ? fzVar.a() == null : a().equals(fzVar.a())) {
            return this.a.containsKey("isProfile") == fzVar.a.containsKey("isProfile") && b() == fzVar.b();
        }
        return false;
    }

    public final int hashCode() {
        return (b() ? 1 : 0) + (((a() != null ? a().hashCode() : 0) + 31) * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ChangePasswordFragmentArgs{code=");
        sbA.append(a());
        sbA.append(", isProfile=");
        sbA.append(b());
        sbA.append("}");
        return sbA.toString();
    }
}
