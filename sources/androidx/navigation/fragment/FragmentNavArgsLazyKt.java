package androidx.navigation.fragment;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavArgs;
import androidx.navigation.NavArgsLazy;
import defpackage.fp1;
import defpackage.kb;
import defpackage.p12;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentNavArgsLazyKt {

    /* JADX INFO: renamed from: androidx.navigation.fragment.FragmentNavArgsLazyKt$navArgs$1, reason: invalid class name */
    public static final class AnonymousClass1 extends fp1 implements w31<Bundle> {
        public final /* synthetic */ Fragment $this_navArgs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Fragment fragment) {
            super(0);
            this.$this_navArgs = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final Bundle invoke() {
            Bundle arguments = this.$this_navArgs.getArguments();
            if (arguments != null) {
                return arguments;
            }
            StringBuilder sbA = p12.a("Fragment ");
            sbA.append(this.$this_navArgs);
            sbA.append(" has null arguments");
            throw new IllegalStateException(sbA.toString());
        }
    }

    @MainThread
    public static final /* synthetic */ <Args extends NavArgs> NavArgsLazy<Args> navArgs(Fragment fragment) {
        kb.g(fragment, "$this$navArgs");
        kb.j();
        throw null;
    }
}
