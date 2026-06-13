package defpackage;

import com.facebook.c;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c32 implements Runnable {
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<f32>] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        HashSet<uv1> hashSet = c.a;
        at3.d();
        ge geVarC = ge.c(c.i);
        if (geVarC != null && geVarC.d) {
            return;
        }
        d32.a.set(true);
        at3.d();
        ux0 ux0VarF = vx0.f(c.c, false);
        if (ux0VarF == null || (str = ux0VarF.j) == null) {
            return;
        }
        List<f32> list = f32.d;
        try {
            f32.d.clear();
            f32.a(new JSONObject(str));
            f32.b();
        } catch (JSONException unused) {
        }
    }
}
