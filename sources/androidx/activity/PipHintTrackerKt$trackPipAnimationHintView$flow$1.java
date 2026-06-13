package androidx.activity;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.PipHintTrackerKt;
import defpackage.fp1;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.w31;
import defpackage.x90;
import defpackage.xh3;
import defpackage.xk2;
import defpackage.ya0;
import defpackage.zk2;

/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1", f = "PipHintTracker.kt", l = {87}, m = "invokeSuspend")
public final class PipHintTrackerKt$trackPipAnimationHintView$flow$1 extends xh3 implements m41<zk2<? super Rect>, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ View c;

    public static final class a extends fp1 implements w31<jq3> {
        public final /* synthetic */ View a;
        public final /* synthetic */ ViewTreeObserver.OnScrollChangedListener b;
        public final /* synthetic */ View.OnLayoutChangeListener c;
        public final /* synthetic */ PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, View.OnLayoutChangeListener onLayoutChangeListener, PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1 pipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1) {
            super(0);
            this.a = view;
            this.b = onScrollChangedListener;
            this.c = onLayoutChangeListener;
            this.d = pipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1;
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            this.a.getViewTreeObserver().removeOnScrollChangedListener(this.b);
            this.a.removeOnLayoutChangeListener(this.c);
            this.a.removeOnAttachStateChangeListener(this.d);
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipHintTrackerKt$trackPipAnimationHintView$flow$1(View view, x90<? super PipHintTrackerKt$trackPipAnimationHintView$flow$1> x90Var) {
        super(2, x90Var);
        this.c = view;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        PipHintTrackerKt$trackPipAnimationHintView$flow$1 pipHintTrackerKt$trackPipAnimationHintView$flow$1 = new PipHintTrackerKt$trackPipAnimationHintView$flow$1(this.c, x90Var);
        pipHintTrackerKt$trackPipAnimationHintView$flow$1.b = obj;
        return pipHintTrackerKt$trackPipAnimationHintView$flow$1;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(zk2<? super Rect> zk2Var, x90<? super jq3> x90Var) {
        return ((PipHintTrackerKt$trackPipAnimationHintView$flow$1) create(zk2Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View$OnAttachStateChangeListener, androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1] */
    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            final zk2 zk2Var = (zk2) this.b;
            final View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: ig2
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    zk2 zk2Var2 = zk2Var;
                    if (i2 == i6 && i4 == i8 && i3 == i7 && i5 == i9) {
                        return;
                    }
                    kb.e(view, "v");
                    zk2Var2.mo20trySendJP2dKIU(PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(view));
                }
            };
            final View view = this.c;
            final ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: jg2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    zk2Var.mo20trySendJP2dKIU(PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(view));
                }
            };
            ?? r5 = new View.OnAttachStateChangeListener() { // from class: androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    kb.f(view2, "v");
                    zk2Var.mo20trySendJP2dKIU(PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(view));
                    view.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
                    view.addOnLayoutChangeListener(onLayoutChangeListener);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    kb.f(view2, "v");
                    view2.getViewTreeObserver().removeOnScrollChangedListener(onScrollChangedListener);
                    view2.removeOnLayoutChangeListener(onLayoutChangeListener);
                }
            };
            if (Api19Impl.INSTANCE.isAttachedToWindow(this.c)) {
                zk2Var.mo20trySendJP2dKIU(PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(this.c));
                this.c.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
                this.c.addOnLayoutChangeListener(onLayoutChangeListener);
            }
            this.c.addOnAttachStateChangeListener(r5);
            a aVar = new a(this.c, onScrollChangedListener, onLayoutChangeListener, r5);
            this.a = 1;
            if (xk2.a(zk2Var, aVar, this) == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jk2.r(obj);
        }
        return jq3.a;
    }
}
