package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.internal.measurement.zzkc;
import com.google.android.gms.stats.zzd;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class ug1 implements RemoteCall, zzkc, zzd {
    public static gh2 a;
    public static final ug1 b = new ug1();

    @NonNull
    public static UUID a() {
        try {
            return UUID.fromString(ma3.b.getString("installId", ""));
        } catch (Exception unused) {
            UUID uuidRandomUUID = UUID.randomUUID();
            String string = uuidRandomUUID.toString();
            SharedPreferences.Editor editorEdit = ma3.b.edit();
            editorEdit.putString("installId", string);
            editorEdit.apply();
            return uuidRandomUUID;
        }
    }

    public static final int b(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final Map c(qe2 qe2Var) {
        kb.f(qe2Var, "pair");
        Map mapSingletonMap = Collections.singletonMap(qe2Var.a, qe2Var.b);
        kb.e(mapSingletonMap, "singletonMap(pair.first, pair.second)");
        return mapSingletonMap;
    }

    public static void d(String str, int i) {
        gh2 gh2Var = a;
        if (gh2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("keyConnectionErrorType", str);
            bundle.putInt("keyConnectionErrorCode", i);
            gh2Var.c("ply_connection_err", bundle);
        }
    }

    public static void e(String str) {
        gh2 gh2Var = a;
        if (gh2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("keyBackwardValue", str);
            gh2Var.c("ply_backward", bundle);
        }
    }

    public static void f(String str) {
        gh2 gh2Var = a;
        if (gh2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("keyForwardWhere", str);
            gh2Var.c("ply_forward", bundle);
        }
    }

    public static void g(String str) {
        gh2 gh2Var = a;
        if (gh2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("keyPauseWhere", str);
            gh2Var.c("ply_pause", bundle);
        }
    }

    public static void h(String str) {
        gh2 gh2Var = a;
        if (gh2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("keyResumeWhere", str);
            gh2Var.c("ply_resume", bundle);
        }
    }

    public static void i(String str, float f) {
        gh2 gh2Var = a;
        if (gh2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("keySpeedChangeWhere", str);
            bundle.putFloat("keySpeedChangeValue", f);
            gh2Var.c("ply_speed_change", bundle);
        }
    }

    public static void j(String str) {
        gh2 gh2Var = a;
        if (gh2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("keyStopWhere", str);
            gh2Var.c("ply_stop", bundle);
        }
    }

    public static final Map k(Map map) {
        kb.f(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        kb.e(mapSingletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return mapSingletonMap;
    }

    public static void l(hn1 hn1Var, rn1 rn1Var) {
        kp3.X.b(rn1Var, hn1Var);
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        ((TaskCompletionSource) obj2).setResult(((zzaz) obj).zzA());
    }
}
