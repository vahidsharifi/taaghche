package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.yc2;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;
import ir.mservices.presentation.SwitchButton;
import ir.mservices.presentation.recyclerview.layoutmanager.BaseLinearLayoutManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class py1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ py1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ArrayList<zn> arrayList;
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                mainActivity.L(4);
                mainActivity.V(new dy());
                return;
            case 1:
                AddPhoneDialogFragment addPhoneDialogFragment = ((d4) this.b).a;
                int i2 = addPhoneDialogFragment.l;
                if (i2 == -1) {
                    addPhoneDialogFragment.edtAddPhoneTxt.requestFocus();
                    return;
                } else {
                    if (i2 == 1 || i2 == 2) {
                        addPhoneDialogFragment.edtOtpInputLayout.requestFocus();
                        return;
                    }
                    return;
                }
            case 2:
                je.a((je) this.b);
                return;
            case 3:
                SwitchButton.a((SwitchButton) this.b);
                return;
            case 4:
                lm3 lm3Var = (lm3) this.b;
                while (true) {
                    float f = lm3Var.a;
                    if (f < 5.0f) {
                        return;
                    }
                    try {
                        lm3Var.a = (int) (f - 5.0f);
                        lm3Var.b += 2.0f;
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                break;
            case 5:
                o33 o33Var = (o33) this.b;
                kb.f(o33Var, "this$0");
                int i3 = o33.B;
                m80.f(LifecycleOwnerKt.getLifecycleScope(o33Var), null, 0, new g33(o33Var, null), 3);
                int iE = o33Var.U2().c.e();
                int i4 = iE != -1 ? iE : 0;
                y23 y23Var = ic.a;
                if (y23Var != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("user_id", i4);
                    y23Var.c("sch_click_removeHistory", bundle);
                    return;
                }
                return;
            case 6:
                hl.this.dismissAllowingStateLoss();
                return;
            case 7:
                qg2 qg2Var = (qg2) this.b;
                int i5 = qg2.o;
                kb.f(qg2Var, "this$0");
                xk0 xk0Var = qg2Var.g;
                if (xk0Var == null) {
                    kb.m("binding");
                    throw null;
                }
                tg2 tg2Var = new tg2(qg2Var, ((RecyclerView) xk0Var.a.findViewById(R.id.rvPlaybackSpeed)).getMeasuredWidth());
                qg2Var.h = tg2Var;
                int i6 = qg2Var.l;
                if (i6 != -1) {
                    tg2Var.d = i6;
                }
                Context contextRequireContext = qg2Var.requireContext();
                kb.e(contextRequireContext, "requireContext()");
                BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(contextRequireContext, 2, false, false);
                xk0 xk0Var2 = qg2Var.g;
                if (xk0Var2 == null) {
                    kb.m("binding");
                    throw null;
                }
                RecyclerView recyclerView = (RecyclerView) xk0Var2.a.findViewById(R.id.rvPlaybackSpeed);
                kb.e(recyclerView, "binding.root.rvPlaybackSpeed");
                tg2 tg2Var2 = qg2Var.h;
                if (tg2Var2 == null) {
                    kb.m("speedItemsRvAdapter");
                    throw null;
                }
                recyclerView.setLayoutManager(baseLinearLayoutManager);
                recyclerView.setItemViewCacheSize(30);
                recyclerView.setHasFixedSize(true);
                recyclerView.setAdapter(tg2Var2);
                tg2 tg2Var3 = qg2Var.h;
                if (tg2Var3 == null) {
                    kb.m("speedItemsRvAdapter");
                    throw null;
                }
                ArrayList<wk0> arrayList2 = qg2Var.i;
                if (arrayList2 == null) {
                    kb.m("speedList");
                    throw null;
                }
                tg2Var3.p(arrayList2);
                xk0 xk0Var3 = qg2Var.g;
                if (xk0Var3 == null) {
                    kb.m("binding");
                    throw null;
                }
                View view = xk0Var3.a;
                kb.e(view, "binding.root");
                view.setVisibility(0);
                return;
            case 8:
                wt2 wt2Var = (wt2) this.b;
                kb.f(wt2Var, "this$0");
                wt2Var.a.a();
                return;
            default:
                om omVar = (om) this.b;
                he0 he0Var = (he0) omVar.e;
                synchronized (he0Var) {
                    arrayList = new ArrayList();
                    l lVarB = he0Var.a.b();
                    try {
                        try {
                            vr2 vr2VarM0 = lVarB.m0(zn.class);
                            vr2VarM0.h("type", 6);
                            wr2 wr2VarM = vr2VarM0.m();
                            lVarB.beginTransaction();
                            yc2.a aVar = new yc2.a();
                            while (aVar.hasNext()) {
                                zn znVar = (zn) aVar.next();
                                if (znVar.getBook() == null) {
                                    vr2 vr2VarM02 = lVarB.m0(zn.class);
                                    vr2VarM02.h("id", Integer.valueOf(znVar.getId()));
                                    ((zn) vr2VarM02.p()).deleteFromRealm();
                                } else {
                                    arrayList.add((zn) lVarB.Z(znVar));
                                }
                            }
                            lVarB.g();
                        } finally {
                            lVarB.close();
                        }
                    } catch (Exception e2) {
                        pa.d(e2);
                        pa.i(e2);
                        lVarB.a();
                        e2.printStackTrace();
                    }
                    break;
                }
                try {
                    for (zn znVar2 : arrayList) {
                        if (znVar2.getBook() != null) {
                            omVar.a.put(znVar2.getBook().getId(), Uri.parse(znVar2.getStoragePath()));
                        }
                        break;
                    }
                    return;
                } catch (Exception e3) {
                    pa.d(e3);
                    pa.i(e3);
                    e3.printStackTrace();
                    return;
                }
        }
    }
}
