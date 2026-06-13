package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ExoPlayer;
import defpackage.cw3;
import defpackage.oh2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.checkInBox.CheckInBoxHolder;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.actionbar.CheckInActionbar;
import ir.taaghche.core.utils.StorageNotFoundException;
import ir.taaghche.generics.base.MservicesActivity;
import ir.taaghche.generics.base.d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ty implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ty(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList, java.util.List<md3>] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList, java.util.List<md3>] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 1;
        switch (this.a) {
            case 0:
                uy uyVar = (uy) this.b;
                int i2 = uy.k;
                kb.f(uyVar, "this$0");
                w31<jq3> w31Var = uyVar.h;
                if (w31Var == null) {
                    kb.m("onConfirm");
                    throw null;
                }
                w31Var.invoke();
                uyVar.dismiss();
                return;
            case 1:
                xq1 xq1Var = (xq1) this.b;
                int i3 = xq1.K;
                xq1Var.I2(false, null);
                return;
            case 2:
                ds3 ds3Var = (ds3) this.b;
                int i4 = ds3.C;
                ds3Var.dismissAllowingStateLoss();
                MservicesActivity mservicesActivity = ds3Var.h;
                if (mservicesActivity instanceof MainActivity) {
                    ((MainActivity) mservicesActivity).D0(new zr3(ds3Var), null);
                    return;
                }
                return;
            case 3:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                if (sendCommentNewFragment.C == 1) {
                    sendCommentNewFragment.C = 0;
                } else {
                    sendCommentNewFragment.C = 1;
                }
                sendCommentNewFragment.V2();
                return;
            case 4:
                je jeVar = (je) this.b;
                int i5 = je.r;
                jeVar.getClass();
                hl hlVar = new hl();
                hlVar.y = jeVar;
                hlVar.y2(jeVar.d.b(jeVar.j.isAudioBook(), jeVar.j.getId(), jeVar.j.getCoverUri()).toString(), ma0.d(jeVar.j.getCoverUri()), qk2.p(jeVar.q.bookDetailsBookCover), false);
                hlVar.show(jeVar.i.getSupportFragmentManager(), "safdfdsad");
                return;
            case 5:
                w00 w00Var = (w00) this.b;
                w00Var.T.post(w00Var.U);
                List<zc> list = w00Var.O;
                if (list == null || list.size() <= 0) {
                    return;
                }
                CheckInBoxHolder checkInBoxHolder = w00Var.S.checkInBoxHolder;
                checkInBoxHolder.getClass();
                if (ap.p()) {
                    checkInBoxHolder.c.removeOnScrollListener(checkInBoxHolder.h);
                } else {
                    checkInBoxHolder.c.removeOnScrollListener(checkInBoxHolder.i);
                }
                RecyclerView recyclerView = checkInBoxHolder.c;
                if (recyclerView != null) {
                    recyclerView.smoothScrollToPosition(0);
                }
                new Handler().postDelayed(new m90(checkInBoxHolder, i), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                return;
            case 6:
                d10 d10Var = (d10) this.b;
                int i6 = d10.i;
                d10Var.dismissAllowingStateLoss();
                return;
            case 7:
                final es1 es1Var = (es1) this.b;
                int i7 = es1.x0;
                MservicesActivity mservicesActivity2 = es1Var.h;
                ArrayList arrayList = new ArrayList();
                for (final int i8 = 0; i8 < es1Var.n0.size(); i8++) {
                    arrayList.add(new d.C0154d(((md3) es1Var.n0.get(i8)).title, ((md3) es1Var.n0.get(i8)).id == es1Var.o0.id, new View.OnClickListener() { // from class: ds1
                        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<md3>] */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            es1 es1Var2 = es1Var;
                            md3 md3Var = (md3) es1Var2.n0.get(i8);
                            if (es1Var2.o0.id == md3Var.id) {
                                return;
                            }
                            es1Var2.o0 = md3Var;
                            pk2 pk2Var = es1Var2.v0;
                            pk2Var.a.edit().putString("PREFS_LIBRARY_SORT_FIELD_NEW", new y71().h(md3Var)).apply();
                            TextView textView = es1Var2.Y;
                            if (textView != null) {
                                textView.setText(es1Var2.o0.title);
                            }
                            es1Var2.o3();
                        }
                    }));
                }
                mservicesActivity2.P(arrayList);
                return;
            case 8:
                cw3 cw3Var = (cw3) this.b;
                cw3.a aVar = cw3.E;
                kb.f(cw3Var, "this$0");
                if (cw3Var.z) {
                    cw3Var.h.R(cw3Var.getString(R.string.webview_back_confirm_is_typing), cw3Var.getString(R.string.send_msg), cw3Var.getString(R.string.exit), new View.OnClickListener() { // from class: aw3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            cw3.a aVar2 = cw3.E;
                        }
                    }, new ud2(cw3Var, 8));
                    return;
                } else {
                    cw3Var.a();
                    return;
                }
            case 9:
                oa3 oa3Var = (oa3) this.b;
                int i9 = oa3.m;
                kb.f(oa3Var, "this$0");
                Bitmap bitmapX2 = oa3Var.x2();
                Context contextRequireContext = oa3Var.requireContext();
                kb.e(contextRequireContext, "requireContext()");
                kb.c(bitmapX2);
                try {
                    File fileE = my0.e(contextRequireContext);
                    try {
                        fileE.createNewFile();
                        FileOutputStream fileOutputStream = new FileOutputStream(fileE);
                        bitmapX2.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.close();
                        try {
                            Uri uriForFile = FileProvider.getUriForFile(contextRequireContext, contextRequireContext.getString(R.string.file_provider_authority), fileE);
                            Intent intent = new Intent("android.intent.action.SEND");
                            intent.putExtra("android.intent.extra.STREAM", uriForFile);
                            intent.setType("image/*");
                            contextRequireContext.startActivity(Intent.createChooser(intent, contextRequireContext.getResources().getString(R.string.share)));
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        return;
                    }
                } catch (StorageNotFoundException e3) {
                    e3.printStackTrace();
                    return;
                }
            case 10:
                CheckInActionbar.a aVar2 = ((CheckInActionbar) this.b).f0;
                if (aVar2 != null) {
                    aVar2.b();
                    return;
                }
                return;
            case 11:
                gf gfVar = (gf) this.b;
                int i10 = gf.o;
                kb.f(gfVar, "this$0");
                pq1 pq1Var = gfVar.l;
                if (pq1Var != null) {
                    pq1Var.j();
                    return;
                } else {
                    kb.m("buyFullVersionViewController");
                    throw null;
                }
            default:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar3 = oh2.H;
                kb.f(oh2Var, "this$0");
                oh2Var.p3();
                return;
        }
    }
}
