package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView;
import android.widget.Toast;
import androidx.constraintlayout.motion.widget.Key;
import defpackage.ap;
import defpackage.hl1;
import defpackage.v0;
import defpackage.v62;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.showGenreBox.GenreBoxViewHolder;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.ProfilePagerFragment;
import ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsInsertCommentViewHolder;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w51 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w51(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                GenreBoxViewHolder genreBoxViewHolder = (GenreBoxViewHolder) this.b;
                GenreBoxViewHolder.a aVar = (GenreBoxViewHolder.a) this.c;
                genreBoxViewHolder.getClass();
                if (aVar != null) {
                    final ButtonWithLoading buttonWithLoading = genreBoxViewHolder.btnIgnore;
                    ap.b bVar = ((ap.a) aVar).a;
                    if (bVar != null) {
                        lo loVar = (lo) bVar;
                        to toVar = loVar.a;
                        vt1 vt1Var = loVar.b;
                        final View view2 = loVar.c;
                        int i2 = loVar.d;
                        boolean z = to.l0;
                        z6.b(toVar.c.a, "OVERLAY_KEY", true);
                        if (vt1Var.e.getBookData().getBooks().length != 0) {
                            int i3 = buttonWithLoading.getLayoutParams().height;
                            toVar.requireActivity().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, Key.TRANSLATION_X, 0.0f, -r7.widthPixels);
                            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(qk2.c(i3, toVar.h), ap.e(false, false));
                            valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qo
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    View view3 = view2;
                                    View view4 = buttonWithLoading;
                                    boolean z2 = to.l0;
                                    ((AbsListView.LayoutParams) view3.getLayoutParams()).height = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    view4.requestLayout();
                                }
                            });
                            valueAnimatorOfFloat.addListener(new uo(buttonWithLoading));
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, Key.ALPHA, 0.0f, 1.0f);
                            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                            objectAnimatorOfFloat2.setDuration(500L);
                            objectAnimatorOfFloat2.addListener(new vo(toVar, i2, vt1Var));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playSequentially(objectAnimatorOfFloat, valueAnimatorOfFloat, objectAnimatorOfFloat2);
                            animatorSet.start();
                        }
                    }
                }
                break;
            case 1:
                MainActivity mainActivity = (MainActivity) this.b;
                gr3 gr3Var = (gr3) this.c;
                int i4 = MainActivity.s0;
                mainActivity.i.d(new ow0(gr3Var.b));
                break;
            case 2:
                v0 v0Var = (v0) this.b;
                g1 g1Var = (g1) this.c;
                v0.c cVar = v0.H;
                v0Var.getClass();
                hl hlVar = new hl();
                hlVar.y = v0Var;
                ha0 ha0VarP = qk2.p(v0Var.s.accountProfileImage);
                String strK = ap.k(g1Var.profileImageUri);
                String strC = wv2.c(g1Var.profileImageUri, 0, 800);
                Bundle bundle = new Bundle();
                bundle.putBoolean("ROUND", true);
                bundle.putString("BOOK_ID", strK);
                bundle.putBoolean("checkCacheSignature", true);
                bundle.putString("BIG_IMAGE_URL", strC);
                bundle.putSerializable("COORDINATE", ha0VarP);
                hlVar.setArguments(bundle);
                hlVar.show(v0Var.h.getSupportFragmentManager(), v0Var.getResources().getString(R.string.profile));
                break;
            case 3:
                v62.b bVar2 = (v62.b) this.b;
                bVar2.a.Q(v62.this.getResources().getString(R.string.remove_from_notif_confirm), v62.this.getResources().getString(R.string.remove), v62.this.getResources().getString(R.string.cancel), new w62(bVar2, (d92) this.c, i));
                break;
            case 4:
                BookDetailsInsertCommentViewHolder bookDetailsInsertCommentViewHolder = (BookDetailsInsertCommentViewHolder) this.b;
                g1 g1Var2 = (g1) this.c;
                bookDetailsInsertCommentViewHolder.b.b1(ProfilePagerFragment.C, g1Var2.id, g1Var2.profileImageUri, g1Var2.nickname, g1Var2.isVerified);
                break;
            case 5:
                fk1 fk1Var = (fk1) this.b;
                jl1 jl1Var = (jl1) this.c;
                int i5 = hh3.b;
                kb.f(fk1Var, "$listener");
                kb.f(jl1Var, "$item");
                fk1Var.h(new hl1.a(jl1Var));
                break;
            default:
                NewPDFReaderActivity newPDFReaderActivity = (NewPDFReaderActivity) this.b;
                EditText editText = (EditText) this.c;
                newPDFReaderActivity.i.dismiss();
                try {
                    newPDFReaderActivity.p.c(Integer.valueOf(String.valueOf(editText.getText())).intValue());
                } catch (Exception unused) {
                    Toast.makeText(newPDFReaderActivity, R.string.invalid_number, 0).show();
                    return;
                }
                break;
        }
    }
}
