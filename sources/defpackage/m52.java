package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class m52 implements NavArgs {
    public final HashMap a = new HashMap();

    @NonNull
    public static m52 fromBundle(@NonNull Bundle bundle) {
        m52 m52Var = new m52();
        bundle.setClassLoader(m52.class.getClassLoader());
        if (!bundle.containsKey("splash")) {
            throw new IllegalArgumentException("Required argument \"splash\" is missing and does not have an android:defaultValue");
        }
        m52Var.a.put("splash", Boolean.valueOf(bundle.getBoolean("splash")));
        if (!bundle.containsKey(FirebaseAnalytics.Param.CONTENT)) {
            throw new IllegalArgumentException("Required argument \"content\" is missing and does not have an android:defaultValue");
        }
        m52Var.a.put(FirebaseAnalytics.Param.CONTENT, bundle.getString(FirebaseAnalytics.Param.CONTENT));
        return m52Var;
    }

    @Nullable
    public final String a() {
        return (String) this.a.get(FirebaseAnalytics.Param.CONTENT);
    }

    public final boolean b() {
        return ((Boolean) this.a.get("splash")).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m52.class != obj.getClass()) {
            return false;
        }
        m52 m52Var = (m52) obj;
        if (this.a.containsKey("splash") == m52Var.a.containsKey("splash") && b() == m52Var.b() && this.a.containsKey(FirebaseAnalytics.Param.CONTENT) == m52Var.a.containsKey(FirebaseAnalytics.Param.CONTENT)) {
            return a() == null ? m52Var.a() == null : a().equals(m52Var.a());
        }
        return false;
    }

    public final int hashCode() {
        return (((b() ? 1 : 0) + 31) * 31) + (a() != null ? a().hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("MultipleDeviceBottomSheetArgs{splash=");
        sbA.append(b());
        sbA.append(", content=");
        sbA.append(a());
        sbA.append("}");
        return sbA.toString();
    }
}
