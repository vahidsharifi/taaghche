package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class ec2 implements View.OnClickListener {
    public final View.OnClickListener a;
    public final long b;
    public AtomicBoolean c;

    public ec2(View.OnClickListener onClickListener) {
        kb.f(onClickListener, "clickListener");
        this.a = onClickListener;
        this.b = 1000L;
        this.c = new AtomicBoolean(true);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (!this.c.getAndSet(false) || view == null) {
            return;
        }
        view.postDelayed(new m90(this, 6), this.b);
        this.a.onClick(view);
    }
}
