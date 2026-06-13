package defpackage;

import android.content.Context;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class sh0 implements mq1 {
    public final Context a;
    public final rx2 b;
    public final ua3 c;
    public final pl0 d;

    public sh0(Context context, rx2 rx2Var, ua3 ua3Var, pl0 pl0Var) {
        kb.f(rx2Var, "responseHandler");
        kb.f(ua3Var, NotificationCompat.CATEGORY_SERVICE);
        this.a = context;
        this.b = rx2Var;
        this.c = ua3Var;
        this.d = pl0Var;
    }
}
