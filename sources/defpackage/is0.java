package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class is0 implements View.OnTouchListener {
    public int a = 0;
    public float b = 0.0f;
    public final /* synthetic */ EpubReaderActivity c;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            is0.this.c.frameEpubPageInfoContainer.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public is0(EpubReaderActivity epubReaderActivity) {
        this.c = epubReaderActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.a = this.c.seekBar.getProgress();
            this.b = motionEvent.getX();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (this.c.frameEpubPageInfoContainer.getVisibility() == 0) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.c, R.anim.fade_out_fast);
                animationLoadAnimation.setAnimationListener(new a());
                this.c.frameEpubPageInfoContainer.startAnimation(animationLoadAnimation);
            }
            if (motionEvent.getAction() == 1 && this.a != this.c.seekBar.getProgress()) {
                this.c.g0();
                EpubReaderActivity.n nVar = this.c.H;
                nVar.h = null;
                fr0 fr0Var = (fr0) nVar.b;
                nVar.f = fr0Var.r(fr0Var.j(r6.seekBar.getProgress() / 100.0f), nVar.d.getEpubReaderView());
                l8 l8Var = nVar.c;
                if (l8Var != null) {
                    ((EpubReaderActivity.l) l8Var).b();
                }
                this.a = this.c.seekBar.getProgress();
                return true;
            }
        } else if (motionEvent.getAction() == 2) {
            yd2 yd2VarJ = this.c.D.j(r6.seekBar.getProgress() / 100.0f);
            qs0 qs0VarG = fm1.g(yd2VarJ);
            String title = qs0VarG == null ? this.c.d0.getBook().getTitle() : qs0VarG.a;
            StringBuilder sb = new StringBuilder();
            EpubReaderActivity epubReaderActivity = this.c;
            sb.append(epubReaderActivity.f0 ? epubReaderActivity.getResources().getString(R.string.page) : "page");
            sb.append(" ");
            sb.append(this.c.D.m(yd2VarJ.b));
            String string = sb.toString();
            if (this.c.f0) {
                string = tf3.b(string);
                title = tf3.b(title);
            }
            this.c.txtTocInfo.setText(title);
            this.c.txtTocPageNo.setText(string);
            if (Math.abs(this.b - motionEvent.getX()) > ViewConfiguration.get(this.c).getScaledTouchSlop()) {
                this.c.frameEpubPageInfoContainer.clearAnimation();
                this.c.frameEpubPageInfoContainer.setVisibility(0);
            }
        }
        return false;
    }
}
