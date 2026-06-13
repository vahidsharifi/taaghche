package defpackage;

import androidx.paging.TransformablePage;

/* JADX INFO: loaded from: classes.dex */
public final class w73 extends fp1 implements y31<TransformablePage<Object>, Boolean> {
    public final /* synthetic */ jj1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w73(jj1 jj1Var) {
        super(1);
        this.a = jj1Var;
    }

    @Override // defpackage.y31
    public final Boolean invoke(TransformablePage<Object> transformablePage) {
        TransformablePage<Object> transformablePage2 = transformablePage;
        kb.f(transformablePage2, "stash");
        int[] originalPageOffsets = transformablePage2.getOriginalPageOffsets();
        jj1 jj1Var = this.a;
        int length = originalPageOffsets.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (jj1Var.c(originalPageOffsets[i])) {
                z = true;
                break;
            }
            i++;
        }
        return Boolean.valueOf(z);
    }
}
