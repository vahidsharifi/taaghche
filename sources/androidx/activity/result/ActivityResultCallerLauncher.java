package androidx.activity.result;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;
import defpackage.bq1;
import defpackage.fp1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.t81;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityResultCallerLauncher<I, O> extends ActivityResultLauncher<jq3> {
    private final ActivityResultContract<I, O> callerContract;
    private final I callerInput;
    private final ActivityResultLauncher<I> launcher;
    private final bq1 resultContract$delegate;

    public static final class a extends fp1 implements w31<ActivityResultCallerLauncher$resultContract$2$1> {
        public final /* synthetic */ ActivityResultCallerLauncher<I, O> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ActivityResultCallerLauncher<I, O> activityResultCallerLauncher) {
            super(0);
            this.a = activityResultCallerLauncher;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1] */
        @Override // defpackage.w31
        public final ActivityResultCallerLauncher$resultContract$2$1 invoke() {
            final ActivityResultCallerLauncher<I, O> activityResultCallerLauncher = this.a;
            return new ActivityResultContract<jq3, Object>() { // from class: androidx.activity.result.ActivityResultCallerLauncher$resultContract$2$1
                @Override // androidx.activity.result.contract.ActivityResultContract
                public Object parseResult(int i, Intent intent) {
                    return activityResultCallerLauncher.getCallerContract().parseResult(i, intent);
                }

                @Override // androidx.activity.result.contract.ActivityResultContract
                public Intent createIntent(Context context, jq3 jq3Var) {
                    kb.f(context, "context");
                    kb.f(jq3Var, "input");
                    return activityResultCallerLauncher.getCallerContract().createIntent(context, activityResultCallerLauncher.getCallerInput());
                }
            };
        }
    }

    public ActivityResultCallerLauncher(ActivityResultLauncher<I> activityResultLauncher, ActivityResultContract<I, O> activityResultContract, I i) {
        kb.f(activityResultLauncher, "launcher");
        kb.f(activityResultContract, "callerContract");
        this.launcher = activityResultLauncher;
        this.callerContract = activityResultContract;
        this.callerInput = i;
        this.resultContract$delegate = t81.o(new a(this));
    }

    public final ActivityResultContract<I, O> getCallerContract() {
        return this.callerContract;
    }

    public final I getCallerInput() {
        return this.callerInput;
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public ActivityResultContract<jq3, ?> getContract() {
        return getResultContract();
    }

    public final ActivityResultLauncher<I> getLauncher() {
        return this.launcher;
    }

    public final ActivityResultContract<jq3, O> getResultContract() {
        return (ActivityResultContract) this.resultContract$delegate.getValue();
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public void unregister() {
        this.launcher.unregister();
    }

    @Override // androidx.activity.result.ActivityResultLauncher
    public void launch(jq3 jq3Var, ActivityOptionsCompat activityOptionsCompat) {
        kb.f(jq3Var, "input");
        this.launcher.launch(this.callerInput, activityOptionsCompat);
    }
}
