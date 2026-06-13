package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.c;
import defpackage.yb;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class yw0 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public yw0(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        String str = this.b;
        try {
            if (context == null || str == null) {
                throw new IllegalArgumentException("Both context and applicationId must be non-null");
            }
            ge geVarC = ge.c(context);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.attributionTracking", 0);
            String str2 = str + "ping";
            long j = sharedPreferences.getLong(str2, 0L);
            try {
                GraphRequest graphRequestN = GraphRequest.n(null, String.format("%s/activities", str), yb.a(yb.b.MOBILE_INSTALL_EVENT, geVarC, ub.a(context), c.d(context), context), null);
                if (j == 0 && graphRequestN.d().c == null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putLong(str2, System.currentTimeMillis());
                    editorEdit.apply();
                }
            } catch (JSONException e) {
                throw new FacebookException("An error occurred while publishing install.", e);
            }
        } catch (Exception unused) {
        }
    }
}
