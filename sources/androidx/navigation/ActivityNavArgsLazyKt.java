package androidx.navigation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.MainThread;
import defpackage.fp1;
import defpackage.kb;
import defpackage.p12;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityNavArgsLazyKt {

    /* JADX INFO: renamed from: androidx.navigation.ActivityNavArgsLazyKt$navArgs$1, reason: invalid class name */
    public static final class AnonymousClass1 extends fp1 implements w31<Bundle> {
        public final /* synthetic */ Activity $this_navArgs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity) {
            super(0);
            this.$this_navArgs = activity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final Bundle invoke() {
            Intent intent = this.$this_navArgs.getIntent();
            if (intent == null) {
                StringBuilder sbA = p12.a("Activity ");
                sbA.append(this.$this_navArgs);
                sbA.append(" has a null Intent");
                throw new IllegalStateException(sbA.toString());
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                return extras;
            }
            StringBuilder sbA2 = p12.a("Activity ");
            sbA2.append(this.$this_navArgs);
            sbA2.append(" has null extras in ");
            sbA2.append(intent);
            throw new IllegalStateException(sbA2.toString());
        }
    }

    @MainThread
    public static final /* synthetic */ <Args extends NavArgs> NavArgsLazy<Args> navArgs(Activity activity) {
        kb.g(activity, "$this$navArgs");
        kb.j();
        throw null;
    }
}
