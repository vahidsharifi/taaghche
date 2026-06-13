package androidx.work;

import androidx.annotation.NonNull;
import androidx.work.OneTimeWorkRequest;
import defpackage.kb;
import defpackage.un1;
import defpackage.y53;

/* JADX INFO: loaded from: classes.dex */
public final class OneTimeWorkRequestKt {
    public static final /* synthetic */ <W extends ListenableWorker> OneTimeWorkRequest.Builder OneTimeWorkRequestBuilder() {
        kb.j();
        throw null;
    }

    public static final OneTimeWorkRequest.Builder setInputMerger(OneTimeWorkRequest.Builder builder, @NonNull un1<? extends InputMerger> un1Var) {
        kb.f(builder, "<this>");
        kb.f(un1Var, "inputMerger");
        OneTimeWorkRequest.Builder inputMerger = builder.setInputMerger(y53.e(un1Var));
        kb.e(inputMerger, "setInputMerger(inputMerger.java)");
        return inputMerger;
    }
}
