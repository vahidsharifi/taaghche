package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavDirections;
import ir.mservices.mybook.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class id2 implements NavDirections {
    public final HashMap a = new HashMap();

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
        if (obj == null || id2.class != obj.getClass()) {
            return false;
        }
        id2 id2Var = (id2) obj;
        if (this.a.containsKey("code") != id2Var.a.containsKey("code")) {
            return false;
        }
        if (a() == null ? id2Var.a() == null : a().equals(id2Var.a())) {
            return this.a.containsKey("isProfile") == id2Var.a.containsKey("isProfile") && b() == id2Var.b();
        }
        return false;
    }

    @Override // androidx.navigation.NavDirections
    public final int getActionId() {
        return R.id.action_otpFragment_to_changePasswordFragment;
    }

    @Override // androidx.navigation.NavDirections
    @NonNull
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        if (this.a.containsKey("code")) {
            bundle.putString("code", (String) this.a.get("code"));
        } else {
            bundle.putString("code", "");
        }
        if (this.a.containsKey("isProfile")) {
            bundle.putBoolean("isProfile", ((Boolean) this.a.get("isProfile")).booleanValue());
        } else {
            bundle.putBoolean("isProfile", false);
        }
        return bundle;
    }

    public final int hashCode() {
        return (((b() ? 1 : 0) + (((a() != null ? a().hashCode() : 0) + 31) * 31)) * 31) + R.id.action_otpFragment_to_changePasswordFragment;
    }

    public final String toString() {
        StringBuilder sbE = wc0.e("ActionOtpFragmentToChangePasswordFragment(actionId=", R.id.action_otpFragment_to_changePasswordFragment, "){code=");
        sbE.append(a());
        sbE.append(", isProfile=");
        sbE.append(b());
        sbE.append("}");
        return sbE.toString();
    }
}
