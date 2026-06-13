package defpackage;

import android.content.SharedPreferences;
import com.facebook.AccessToken;
import com.facebook.c;
import java.util.HashSet;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {
    public final SharedPreferences a;
    public final a b;

    public static class a {
    }

    public n0() {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        SharedPreferences sharedPreferences = c.i.getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        a aVar = new a();
        this.a = sharedPreferences;
        this.b = aVar;
    }

    public final void a(AccessToken accessToken) {
        at3.b(accessToken, "accessToken");
        try {
            this.a.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.f().toString()).apply();
        } catch (JSONException unused) {
        }
    }
}
