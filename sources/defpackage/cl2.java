package defpackage;

import android.content.SharedPreferences;
import com.facebook.c;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class cl2 {
    public final SharedPreferences a;

    public cl2() {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        this.a = c.i.getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
    }
}
