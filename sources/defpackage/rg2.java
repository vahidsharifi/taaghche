package defpackage;

import android.widget.SeekBar;

/* JADX INFO: loaded from: classes3.dex */
public final class rg2 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ xs2 a;
    public final /* synthetic */ qg2 b;
    public final /* synthetic */ ys2 c;

    public rg2(xs2 xs2Var, qg2 qg2Var, ys2 ys2Var) {
        this.a = xs2Var;
        this.b = qg2Var;
        this.c = ys2Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        this.a.a = z;
        this.c.a = i;
        if (z) {
            qg2 qg2Var = this.b;
            qg2Var.D2(qg2.y2(qg2Var, i));
            qg2 qg2Var2 = this.b;
            qg2Var2.C2(qg2.y2(qg2Var2, i));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        if (this.a.a) {
            qg2 qg2Var = this.b;
            qg2Var.z2(qg2.y2(qg2Var, this.c.a));
            ug1.i("seekbar", qg2.y2(this.b, this.c.a));
        }
    }
}
