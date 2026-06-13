package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.NavDirections;
import ir.mservices.mybook.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class ew1 implements NavDirections {
    public final HashMap a;

    public ew1(boolean z, boolean z2) {
        HashMap map = new HashMap();
        this.a = map;
        map.put("signUp", Boolean.valueOf(z));
        map.put("splash", Boolean.valueOf(z2));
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
        if (obj == null || ew1.class != obj.getClass()) {
            return false;
        }
        ew1 ew1Var = (ew1) obj;
        return this.a.containsKey("signUp") == ew1Var.a.containsKey("signUp") && a() == ew1Var.a() && this.a.containsKey("splash") == ew1Var.a.containsKey("splash") && b() == ew1Var.b();
    }

    @Override // androidx.navigation.NavDirections
    public final int getActionId() {
        return R.id.action_loginFragment_self;
    }

    @Override // androidx.navigation.NavDirections
    @NonNull
    public final Bundle getArguments() {
        Bundle bundle = new Bundle();
        if (this.a.containsKey("signUp")) {
            bundle.putBoolean("signUp", ((Boolean) this.a.get("signUp")).booleanValue());
        }
        if (this.a.containsKey("splash")) {
            bundle.putBoolean("splash", ((Boolean) this.a.get("splash")).booleanValue());
        }
        return bundle;
    }

    public final int hashCode() {
        return (((b() ? 1 : 0) + (((a() ? 1 : 0) + 31) * 31)) * 31) + R.id.action_loginFragment_self;
    }

    public final String toString() {
        StringBuilder sbE = wc0.e("ActionLoginFragmentSelf(actionId=", R.id.action_loginFragment_self, "){signUp=");
        sbE.append(a());
        sbE.append(", splash=");
        sbE.append(b());
        sbE.append("}");
        return sbE.toString();
    }
}
