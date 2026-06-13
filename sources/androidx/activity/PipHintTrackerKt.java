package androidx.activity;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.RequiresApi;
import defpackage.jq3;
import defpackage.ju;
import defpackage.vz0;
import defpackage.x90;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public final class PipHintTrackerKt {

    public static final class a<T> implements vz0 {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // defpackage.vz0
        public final Object emit(Object obj, x90 x90Var) {
            Api26Impl.INSTANCE.setPipParamsSourceRectHint(this.a, (Rect) obj);
            return jq3.a;
        }
    }

    @RequiresApi(26)
    public static final Object trackPipAnimationHintView(Activity activity, View view, x90<? super jq3> x90Var) {
        Object objCollect = new ju(new PipHintTrackerKt$trackPipAnimationHintView$flow$1(view, null)).collect(new a(activity), x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect trackPipAnimationHintView$positionInWindow(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
