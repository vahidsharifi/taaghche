package defpackage;

import android.content.Context;
import defpackage.p51;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public class q51<T extends p51> implements lb2<ox2<T>> {
    public Context a;
    public boolean b;
    public boolean c;
    public boolean d;
    public fh3 e;
    public String f;
    public dk2 g;
    public boolean h;
    public boolean i;
    public rx2 j;

    public q51(rx2 rx2Var, Context context) {
        this.b = false;
        this.c = false;
        this.d = false;
        this.h = false;
        this.i = true;
        this.j = rx2Var;
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.lb2
    public final void a(sl0 sl0Var) {
    }

    @Override // defpackage.lb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(ox2<T> ox2Var) {
        if (ox2Var == null || ox2Var.b == null) {
            this.f = this.a.getResources().getString(R.string.server_error);
            return;
        }
        if (ox2Var.b()) {
            ji3 ji3VarB = this.j.b(this.a, ox2Var.b, this.h, this.i);
            this.c = ji3VarB.sessionSaved;
            String str = ji3VarB.message;
            this.f = str;
            this.d = ji3VarB.showDialog;
            this.e = ji3VarB.subscriptionInfo;
            boolean z = ji3VarB.state == 0;
            this.b = z;
            dk2 dk2Var = this.g;
            if (dk2Var != null) {
                if (z) {
                    dk2Var.c(str);
                } else {
                    dk2Var.b(str);
                }
            }
        }
    }

    @Override // defpackage.lb2
    public final void onComplete() {
    }

    @Override // defpackage.lb2
    public void onError(Throwable th) {
        String string = this.a.getResources().getString(R.string.server_error);
        this.f = string;
        dk2 dk2Var = this.g;
        if (dk2Var != null) {
            dk2Var.b(string);
        }
    }

    public q51(rx2 rx2Var, Context context, dk2 dk2Var) {
        this(rx2Var, context);
        this.g = dk2Var;
    }

    public q51(rx2 rx2Var, Context context, boolean z) {
        this(rx2Var, context);
        this.h = z;
    }
}
