package androidx.activity.result;

import androidx.activity.result.contract.ActivityResultContract;
import defpackage.j2;
import defpackage.jq3;
import defpackage.k2;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityResultCallerKt {
    public static final <I, O> ActivityResultLauncher<jq3> registerForActivityResult(ActivityResultCaller activityResultCaller, ActivityResultContract<I, O> activityResultContract, I i, ActivityResultRegistry activityResultRegistry, y31<? super O, jq3> y31Var) {
        kb.f(activityResultCaller, "<this>");
        kb.f(activityResultContract, "contract");
        kb.f(activityResultRegistry, "registry");
        kb.f(y31Var, "callback");
        ActivityResultLauncher<I> activityResultLauncherRegisterForActivityResult = activityResultCaller.registerForActivityResult(activityResultContract, activityResultRegistry, new k2(y31Var));
        kb.e(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…egistry) { callback(it) }");
        return new ActivityResultCallerLauncher(activityResultLauncherRegisterForActivityResult, activityResultContract, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: registerForActivityResult$lambda-0, reason: not valid java name */
    public static final void m1registerForActivityResult$lambda0(y31 y31Var, Object obj) {
        kb.f(y31Var, "$callback");
        y31Var.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: registerForActivityResult$lambda-1, reason: not valid java name */
    public static final void m2registerForActivityResult$lambda1(y31 y31Var, Object obj) {
        kb.f(y31Var, "$callback");
        y31Var.invoke(obj);
    }

    public static final <I, O> ActivityResultLauncher<jq3> registerForActivityResult(ActivityResultCaller activityResultCaller, ActivityResultContract<I, O> activityResultContract, I i, y31<? super O, jq3> y31Var) {
        kb.f(activityResultCaller, "<this>");
        kb.f(activityResultContract, "contract");
        kb.f(y31Var, "callback");
        ActivityResultLauncher<I> activityResultLauncherRegisterForActivityResult = activityResultCaller.registerForActivityResult(activityResultContract, new j2(y31Var));
        kb.e(activityResultLauncherRegisterForActivityResult, "registerForActivityResul…ontract) { callback(it) }");
        return new ActivityResultCallerLauncher(activityResultLauncherRegisterForActivityResult, activityResultContract, i);
    }
}
