package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes3.dex */
public final class q42 extends BottomSheetBehavior.c {
    public final /* synthetic */ r42 a;

    public q42(r42 r42Var) {
        this.a = r42Var;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
    public final void a(@NonNull View view) {
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
    public final void b(@NonNull View view, int i) {
        if (i == 5) {
            this.a.dismiss();
        }
    }
}
