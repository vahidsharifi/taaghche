package defpackage;

import android.text.Layout;
import android.text.style.AlignmentSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class b5 implements AlignmentSpan {
    @Override // android.text.style.AlignmentSpan
    public final Layout.Alignment getAlignment() {
        return Layout.Alignment.ALIGN_OPPOSITE;
    }
}
