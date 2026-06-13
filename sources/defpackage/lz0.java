package defpackage;

import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import carbon.widget.EditText;
import carbon.widget.FloatingActionButton;
import carbon.widget.InputLayout;
import defpackage.fj2;
import defpackage.oh2;
import defpackage.xq1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.mybook.reader.epub.ui.EpubNoteDialogFragment;
import ir.mservices.presentation.TextView;
import ir.taaghche.generics.base.MservicesActivity;
import ir.taaghche.generics.base.d;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lz0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lz0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List<md3>] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ((FloatingActionButton) this.b).P.b();
                return;
            case 1:
                EditText editText = (EditText) this.b;
                int i = InputLayout.l0;
                editText.setText("");
                return;
            case 2:
                xq1.h hVar = (xq1.h) this.b;
                int i2 = xq1.h.D;
                hVar.C2();
                return;
            case 3:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                if (sendCommentNewFragment.layout3.getVisibility() != 0) {
                    if (sendCommentNewFragment.C == 0) {
                        sendCommentNewFragment.recommendTextL3.setVisibility(8);
                        sendCommentNewFragment.recommendImageL3.setImageDrawable(ContextCompat.getDrawable(sendCommentNewFragment.h, R.drawable.ic_circle_question));
                        sendCommentNewFragment.recommendImageL3.setColorFilter(qk3.b().Q1(sendCommentNewFragment.h));
                    } else {
                        sendCommentNewFragment.recommendTextL3.setVisibility(0);
                    }
                    sendCommentNewFragment.H = (sendCommentNewFragment.K * 2) + sendCommentNewFragment.H + sendCommentNewFragment.I;
                    sendCommentNewFragment.layout3.setAlpha(0.0f);
                    sendCommentNewFragment.layout3.setVisibility(0);
                    sendCommentNewFragment.Q2(sendCommentNewFragment.bookCoverL3);
                    sendCommentNewFragment.U2();
                    sendCommentNewFragment.layout3.post(new ry1(sendCommentNewFragment, 3));
                    return;
                }
                String str = sendCommentNewFragment.B.isAudioBookComment() ? "Audio" : "Text";
                int i3 = sendCommentNewFragment.B.id;
                int i4 = sendCommentNewFragment.c.d().id;
                xm xmVar = da.e;
                if (xmVar != null) {
                    Bundle bundleD = xmVar.d(i3, i4, str);
                    bundleD.putBoolean("is_user_owned", false);
                    xmVar.c("bd_submit_review", bundleD);
                }
                g51 g51Var = l.g;
                if (g51Var != null) {
                    g51Var.c("tg_review_submission", null);
                }
                qk2.s(sendCommentNewFragment.sendCommentEditTextL3);
                ArrayList arrayList = new ArrayList(sendCommentNewFragment.D.size());
                for (int i5 = 0; i5 < sendCommentNewFragment.D.size(); i5++) {
                    arrayList.add(sendCommentNewFragment.D.valueAt(i5));
                }
                sendCommentNewFragment.M2();
                sendCommentNewFragment.a.b.i(sendCommentNewFragment.B.bookId, sendCommentNewFragment.sendCommentEditTextL3.getText().toString(), sendCommentNewFragment.ratingBarL3.getRating(), sendCommentNewFragment.C, arrayList, new b73(sendCommentNewFragment));
                return;
            case 4:
                mw3 mw3Var = (mw3) this.b;
                int i6 = mw3.L;
                mw3Var.a();
                return;
            case 5:
                final as1 as1Var = (as1) this.b;
                int i7 = as1.T0;
                MservicesActivity mservicesActivity = as1Var.h;
                ArrayList arrayList2 = new ArrayList();
                for (final int i8 = 0; i8 < as1Var.Q0.size(); i8++) {
                    arrayList2.add(new d.C0154d(((md3) as1Var.Q0.get(i8)).title, ((md3) as1Var.Q0.get(i8)).id == as1Var.P0.id, new View.OnClickListener() { // from class: zr1
                        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<md3>] */
                        /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<md3>] */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            as1 as1Var2 = as1Var;
                            int i9 = i8;
                            md3 md3Var = (md3) as1Var2.Q0.get(i9);
                            if (as1Var2.P0.id != md3Var.id) {
                                as1Var2.P0 = md3Var;
                                TextView textView = as1Var2.K0;
                                if (textView != null) {
                                    textView.setText(md3Var.title);
                                }
                                as1Var2.o3();
                            }
                            String str2 = ((md3) as1Var2.Q0.get(i9)).title;
                            int iE = as1Var2.B0.e();
                            kr1 kr1Var = ic.b;
                            if (kr1Var != null) {
                                Bundle bundle = new Bundle();
                                bundle.putString("sort_type", str2);
                                bundle.putInt("user_id", iE);
                                kr1Var.c("lb_click_mainSort", bundle);
                            }
                        }
                    }));
                }
                mservicesActivity.P(arrayList2);
                return;
            case 6:
                EpubNoteDialogFragment epubNoteDialogFragment = (EpubNoteDialogFragment) this.b;
                int i9 = EpubNoteDialogFragment.y;
                epubNoteDialogFragment.getClass();
                epubNoteDialogFragment.x2(Integer.parseInt(view.getTag().toString()));
                return;
            case 7:
                ck0 ck0Var = (ck0) this.b;
                int i10 = ck0.z;
                kb.f(ck0Var, "this$0");
                if (!wv2.m()) {
                    ck0Var.d.g0(ck0Var.i);
                    return;
                }
                int i11 = ck0Var.c.i.d().id;
                jp jpVar = ck0Var.j;
                if (jpVar == null) {
                    kb.m("item");
                    throw null;
                }
                int id = jpVar.getId();
                Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i12 = calendar.get(11);
                int i13 = calendar.get(12);
                StringBuilder sb = new StringBuilder();
                sb.append(i12);
                sb.append(':');
                sb.append(i13);
                String string = sb.toString();
                bp2 bp2Var = kx0.f;
                if (bp2Var != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("keyAddToFinishedUserId", i11);
                    bundle.putInt("keyAddToFinishedBookId", id);
                    bundle.putString("keyAddToFinishedClickTime", string);
                    bp2Var.c("dsk_click_to_subscribe", bundle);
                }
                ck0Var.d.W();
                AudioPlayerActivity audioPlayerActivity = ck0Var.d;
                kb.d(audioPlayerActivity, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
                ((MainActivity) audioPlayerActivity).Z0(false, null);
                return;
            case 8:
                ln3 ln3Var = (ln3) this.b;
                int i14 = ln3.y;
                kb.f(ln3Var, "this$0");
                MservicesActivity mservicesActivity2 = ln3Var.h;
                kb.d(mservicesActivity2, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
                ((MainActivity) mservicesActivity2).L(4);
                return;
            case 9:
                fj2 fj2Var = (fj2) this.b;
                int i15 = fj2.m;
                kb.f(fj2Var, "this$0");
                fj2.a aVar = fj2Var.i;
                if (aVar != null) {
                    aVar.v1(fj2Var);
                    return;
                } else {
                    kb.m("callback");
                    throw null;
                }
            default:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar2 = oh2.H;
                kb.f(oh2Var, "this$0");
                FragmentManager parentFragmentManager = oh2Var.getParentFragmentManager();
                fj2 fj2Var2 = new fj2();
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("PlayerMoreBottomSheetFragment.ARGS_CLICK_LISTENER", oh2Var);
                fj2Var2.setArguments(bundle2);
                oh2Var.A = fj2Var2;
                fj2Var2.show(parentFragmentManager, oh2Var.getTag());
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    gh2Var.c("ply_info_select", new Bundle());
                    return;
                }
                return;
        }
    }
}
