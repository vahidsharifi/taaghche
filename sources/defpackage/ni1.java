package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import carbon.widget.ProgressBar;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.RandomTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.android.gms.tasks.OnSuccessListener;
import defpackage.ay;
import defpackage.c71;
import defpackage.p62;
import io.realm.l;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ni1 implements InputConnectionCompat.OnCommitContentListener, dc2, TrackSelectionUtil.AdaptiveTrackSelectionFactory, ay.a, OnSuccessListener, p62.d, l.a.InterfaceC0144a {
    public final /* synthetic */ Object a;

    public /* synthetic */ ni1(Object obj) {
        this.a = obj;
    }

    public final void a(View view, pk0 pk0Var) {
        ((ap) this.a).getClass();
        if (pk0Var == null) {
            return;
        }
        if (pk0Var.type != 10) {
            ((MainActivity) ap.f).l0(pk0Var, null, false);
            return;
        }
        int i = pk0Var.purchaseItem.value;
        if (i == 0) {
            y53.h(0);
        } else if (i == 1) {
            y53.h(1);
        } else if (i == 2) {
            y53.h(2);
        } else if (i == 3) {
            y53.h(3);
        }
        MainActivity mainActivity = (MainActivity) ap.f;
        mainActivity.k0 = new zo(view);
        mainActivity.l0(pk0Var, view, false);
    }

    @Override // p62.d
    public final void b(Object obj) {
        vi viVar = (vi) this.a;
        uc2 uc2Var = (uc2) obj;
        kb.f(viVar, "this$0");
        kb.f(uc2Var, "response");
        viVar.p(uc2Var);
    }

    @Override // defpackage.dc2
    public final void c() {
        vt3 vt3Var = (vt3) this.a;
        float barWidth = ((ProgressBar) vt3Var.a).getBarWidth();
        vt3Var.setFloatValues(barWidth, 0.0f);
        vt3Var.setDuration((long) (barWidth * 100.0f));
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public final ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection.Definition definition) {
        return ((RandomTrackSelection.Factory) this.a).lambda$createTrackSelections$0(definition);
    }

    @Override // androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener
    public final boolean onCommitContent(InputContentInfoCompat inputContentInfoCompat, int i, Bundle bundle) {
        return InputConnectionCompat.lambda$createOnCommitContentListenerUsingPerformReceiveContent$0((View) this.a, inputContentInfoCompat, i, bundle);
    }

    @Override // io.realm.l.a.InterfaceC0144a
    public final void onError(Throwable th) {
        l lVar = (l) this.a;
        int i = he0.f;
        lVar.close();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        c71.a aVar = (c71.a) this.a;
        if (aVar != null) {
            x00 x00Var = (x00) aVar;
            w00 w00Var = x00Var.a;
            w00Var.F = true;
            w00Var.X2(false);
            boolean z = x00Var.a.F;
        }
    }
}
