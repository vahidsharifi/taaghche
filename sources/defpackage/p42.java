package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import ir.taaghche.generics.base.d;

/* JADX INFO: loaded from: classes3.dex */
public final class p42 extends BottomSheetBehavior.c {
    public final /* synthetic */ d a;

    public p42(d dVar) {
        this.a = dVar;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
    public final void a(@NonNull View view) {
        if (this.a.e.getVisibility() == 0) {
            this.a.v2(view);
        }
        if (this.a.d.getVisibility() == 0) {
            if (!this.a.c.canScrollVertically(-1)) {
                this.a.d.setBackground(qk3.b().J(this.a.h));
                this.a.d.setElevation(0.0f);
            } else {
                this.a.d.setBackgroundColor(qk3.b().k1(this.a.h));
                this.a.d.setElevation(qk2.c(4.0f, r3.h));
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
    public final void b(@NonNull View view, int i) {
    }
}
