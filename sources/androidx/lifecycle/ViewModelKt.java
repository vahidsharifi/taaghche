package androidx.lifecycle;

import defpackage.an1;
import defpackage.fi0;
import defpackage.kb;
import defpackage.ky0;
import defpackage.lz1;
import defpackage.qa0;
import defpackage.ql0;
import defpackage.xa0;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModelKt {
    private static final String JOB_KEY = "androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY";

    public static final xa0 getViewModelScope(ViewModel viewModel) {
        kb.f(viewModel, "<this>");
        xa0 xa0Var = (xa0) viewModel.getTag(JOB_KEY);
        if (xa0Var != null) {
            return xa0Var;
        }
        qa0 qa0VarA = ky0.a();
        fi0 fi0Var = ql0.a;
        Object tagIfAbsent = viewModel.setTagIfAbsent(JOB_KEY, new CloseableCoroutineScope(qa0.a.C0171a.c((an1) qa0VarA, lz1.a.N())));
        kb.e(tagIfAbsent, "setTagIfAbsent(\n        …Main.immediate)\n        )");
        return (xa0) tagIfAbsent;
    }
}
