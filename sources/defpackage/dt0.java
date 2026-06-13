package defpackage;

import com.facebook.GraphRequest;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class dt0 implements GraphRequest.c {
    public final /* synthetic */ ArrayList a;

    public dt0(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // com.facebook.GraphRequest.c
    public final void a(o71 o71Var) {
        try {
            if (o71Var.c == null && o71Var.b.getBoolean(FirebaseAnalytics.Param.SUCCESS)) {
                for (int i = 0; this.a.size() > i; i++) {
                    ej1.a(((bt0) this.a.get(i)).a);
                }
            }
        } catch (JSONException unused) {
        }
    }
}
