package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class j14 implements View.OnClickListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ Intent b;

    public j14(Context context, Intent intent) {
        this.a = context;
        this.b = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.a.startActivity(this.b);
        } catch (ActivityNotFoundException unused) {
        }
    }
}
