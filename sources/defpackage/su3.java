package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.facebook.c;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class su3 implements Runnable {
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ tu3 d;

    public su3(tu3 tu3Var, JSONObject jSONObject, String str, String str2) {
        this.d = tu3Var;
        this.a = jSONObject;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        String strD;
        try {
            HashSet<uv1> hashSet = c.a;
            at3.d();
            Context context = c.i;
            try {
                at3.d();
                string = c.d;
                if (string == null) {
                    ApplicationInfo applicationInfo = context.getApplicationInfo();
                    int i = applicationInfo.labelRes;
                    string = i == 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getString(i);
                }
            } catch (Exception unused) {
                string = "";
            }
            String lowerCase = string.toLowerCase();
            float[] fArrJ = kx0.j(this.a, lowerCase);
            String str = this.b;
            String lowerCase2 = (lowerCase + " | " + this.d.d + ", " + str).toLowerCase();
            if (fArrJ == null || (strD = z32.d("SUGGEST_EVENT", fArrJ, lowerCase2)) == null) {
                return;
            }
            mk2.a(this.c, strD);
            if (strD.equals("other")) {
                return;
            }
            tu3.a(strD, this.b, fArrJ);
        } catch (Exception unused2) {
        }
    }
}
