package defpackage;

import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ry1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ry1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((m62) this.b).d();
                break;
            case 1:
                v0 v0Var = (v0) this.b;
                int i = v0Var.A;
                if (i != 0) {
                    v0Var.s.nested.scrollTo(0, i);
                } else {
                    v0Var.s.appbar.scrollTo(0, 0);
                }
                break;
            case 2:
                v62 v62Var = v62.this;
                int i2 = v62.S;
                v62Var.getClass();
                TextView textView = new TextView(v62Var.h);
                textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                textView.setText(v62Var.getString(R.string.no_meassage_for_you));
                textView.setGravity(17);
                textView.setBackgroundColor(qk3.b().S1(v62Var.h));
                textView.setTextColor(qk3.b().S(v62Var.getActivity()));
                textView.setTextSize(0, v62Var.getResources().getDimension(R.dimen.text_size_medium));
                v62Var.O2(textView);
                break;
            case 3:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                int i3 = SendCommentNewFragment.P;
                sendCommentNewFragment.T2();
                ha0 ha0VarP = qk2.p(sendCommentNewFragment.bookCoverL2);
                ha0 ha0VarP2 = qk2.p(sendCommentNewFragment.bookCoverL3);
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, ((ha0VarP2.c / 2.0f) + ha0VarP2.a) - ((ha0VarP.c / 2.0f) + ha0VarP.a), 0.0f, ((ha0VarP2.d / 2.0f) + ha0VarP2.b) - ((ha0VarP.d / 2.0f) + ha0VarP.b));
                translateAnimation.setDuration(300L);
                AnimationSet animationSet = new AnimationSet(false);
                sendCommentNewFragment.G = animationSet;
                animationSet.addAnimation(translateAnimation);
                sendCommentNewFragment.G.setFillAfter(true);
                sendCommentNewFragment.G.setAnimationListener(new c73(sendCommentNewFragment));
                sendCommentNewFragment.bookCoverL2.startAnimation(sendCommentNewFragment.G);
                break;
            default:
                ((ButtonWithLoading) this.b).a();
                break;
        }
    }
}
