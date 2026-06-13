package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import defpackage.dk;
import io.adtrace.sdk.Constants;
import ir.mservices.mybook.R;
import ir.mservices.presentation.recyclerview.layoutmanager.BaseLinearLayoutManager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class jg extends aa1 implements dk.a {
    public vk0 g;
    public ArrayList<wk0> h;
    public lg i;
    public Map<Integer, View> j = new LinkedHashMap();

    @Override // dk.a
    public final void i1(int i, View view) {
        String str;
        ArrayList<wk0> arrayList = this.h;
        if (arrayList == null) {
            kb.m("timeList");
            throw null;
        }
        int i2 = (int) arrayList.get(i).b;
        gh2 gh2Var = ug1.a;
        if (gh2Var != null) {
            Bundle bundle = new Bundle();
            switch (i2) {
                case -2:
                    str = "endOfSection";
                    break;
                case 600000:
                    str = "10Mins";
                    break;
                case 900000:
                    str = "15Mins";
                    break;
                case Constants.THIRTY_MINUTES /* 1800000 */:
                    str = "30Mins";
                    break;
                case 2700000:
                    str = "45Mins";
                    break;
                case Constants.ONE_HOUR /* 3600000 */:
                    str = "60Mins";
                    break;
                case 5400000:
                    str = "90Mins";
                    break;
                default:
                    str = "off";
                    break;
            }
            bundle.putString("keyAutoTurnOffChangeValue", str);
            gh2Var.c("ply_auto_turn_off_change", bundle);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("ResultBundleKey", i2);
        FragmentKt.setFragmentResult(this, "TurnOffDialogListenerKey", bundle2);
        lg lgVar = this.i;
        if (lgVar == null) {
            kb.m("autoTurnOffRvAdapter");
            throw null;
        }
        lgVar.c = i;
        lgVar.notifyItemChanged(i);
        lg lgVar2 = this.i;
        if (lgVar2 == null) {
            kb.m("autoTurnOffRvAdapter");
            throw null;
        }
        ArrayList<wk0> arrayList2 = this.h;
        if (arrayList2 == null) {
            kb.m("timeList");
            throw null;
        }
        lgVar2.p(arrayList2);
        Context contextRequireContext = requireContext();
        kb.e(contextRequireContext, "requireContext()");
        contextRequireContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putInt("TurnOffAlarmIndexKey", i).apply();
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.bh2, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.j.clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.bh2
    public final void u2() {
        this.j.clear();
    }

    @Override // defpackage.bh2
    public final View v2() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("ArgsActiveTrack") : null;
            kb.d(serializable, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookFile");
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.dialog_auto_turn_off, (ViewGroup) null, false);
        int i = R.id.clAutoTurnOffDialogContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, R.id.clAutoTurnOffDialogContainer);
        if (linearLayout != null) {
            if (((RecyclerView) ViewBindings.findChildViewById(viewInflate, R.id.rvAutoTurnOff)) != null) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtDialogPlaybackSpeedTitle);
                if (appCompatTextView != null) {
                    this.g = new vk0((FrameLayout) viewInflate, linearLayout, appCompatTextView);
                    ArrayList<wk0> arrayList = new ArrayList<>();
                    this.h = arrayList;
                    String string = getString(R.string.alarm_off);
                    kb.e(string, "getString(R.string.alarm_off)");
                    arrayList.add(new wk0(string, -1.0f));
                    ArrayList<wk0> arrayList2 = this.h;
                    if (arrayList2 == null) {
                        kb.m("timeList");
                        throw null;
                    }
                    String string2 = getString(R.string.alarm_10_min);
                    kb.e(string2, "getString(R.string.alarm_10_min)");
                    arrayList2.add(new wk0(string2, 600000.0f));
                    ArrayList<wk0> arrayList3 = this.h;
                    if (arrayList3 == null) {
                        kb.m("timeList");
                        throw null;
                    }
                    String string3 = getString(R.string.alarm_15_min);
                    kb.e(string3, "getString(R.string.alarm_15_min)");
                    arrayList3.add(new wk0(string3, 900000.0f));
                    ArrayList<wk0> arrayList4 = this.h;
                    if (arrayList4 == null) {
                        kb.m("timeList");
                        throw null;
                    }
                    String string4 = getString(R.string.alarm_30_min);
                    kb.e(string4, "getString(R.string.alarm_30_min)");
                    arrayList4.add(new wk0(string4, 1800000.0f));
                    ArrayList<wk0> arrayList5 = this.h;
                    if (arrayList5 == null) {
                        kb.m("timeList");
                        throw null;
                    }
                    String string5 = getString(R.string.alarm_45_min);
                    kb.e(string5, "getString(R.string.alarm_45_min)");
                    arrayList5.add(new wk0(string5, 2700000.0f));
                    ArrayList<wk0> arrayList6 = this.h;
                    if (arrayList6 == null) {
                        kb.m("timeList");
                        throw null;
                    }
                    String string6 = getString(R.string.alarm_60_min);
                    kb.e(string6, "getString(R.string.alarm_60_min)");
                    arrayList6.add(new wk0(string6, 3600000.0f));
                    ArrayList<wk0> arrayList7 = this.h;
                    if (arrayList7 == null) {
                        kb.m("timeList");
                        throw null;
                    }
                    String string7 = getString(R.string.alarm_90_min);
                    kb.e(string7, "getString(R.string.alarm_90_min)");
                    arrayList7.add(new wk0(string7, 5400000.0f));
                    ArrayList<wk0> arrayList8 = this.h;
                    if (arrayList8 == null) {
                        kb.m("timeList");
                        throw null;
                    }
                    String string8 = getString(R.string.alarm_end_section);
                    kb.e(string8, "getString(R.string.alarm_end_section)");
                    arrayList8.add(new wk0(string8, -2.0f));
                    if (this.h == null) {
                        kb.m("timeList");
                        throw null;
                    }
                    if (!r0.isEmpty()) {
                        this.i = new lg(this);
                        Context contextRequireContext = requireContext();
                        kb.e(contextRequireContext, "requireContext()");
                        int i2 = contextRequireContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getInt("TurnOffAlarmIndexKey", 0);
                        if (i2 != -1) {
                            lg lgVar = this.i;
                            if (lgVar == null) {
                                kb.m("autoTurnOffRvAdapter");
                                throw null;
                            }
                            lgVar.c = i2;
                        }
                        Context contextRequireContext2 = requireContext();
                        kb.e(contextRequireContext2, "requireContext()");
                        BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(contextRequireContext2, 1, false, true);
                        vk0 vk0Var = this.g;
                        if (vk0Var == null) {
                            kb.m("binding");
                            throw null;
                        }
                        RecyclerView recyclerView = (RecyclerView) vk0Var.a.findViewById(R.id.rvAutoTurnOff);
                        kb.e(recyclerView, "binding.root.rvAutoTurnOff");
                        lg lgVar2 = this.i;
                        if (lgVar2 == null) {
                            kb.m("autoTurnOffRvAdapter");
                            throw null;
                        }
                        recyclerView.setLayoutManager(baseLinearLayoutManager);
                        recyclerView.setItemViewCacheSize(30);
                        recyclerView.setHasFixedSize(true);
                        recyclerView.setAdapter(lgVar2);
                        lg lgVar3 = this.i;
                        if (lgVar3 == null) {
                            kb.m("autoTurnOffRvAdapter");
                            throw null;
                        }
                        ArrayList<wk0> arrayList9 = this.h;
                        if (arrayList9 == null) {
                            kb.m("timeList");
                            throw null;
                        }
                        lgVar3.p(arrayList9);
                        vk0 vk0Var2 = this.g;
                        if (vk0Var2 == null) {
                            kb.m("binding");
                            throw null;
                        }
                        ((RecyclerView) vk0Var2.a.findViewById(R.id.rvAutoTurnOff)).smoothScrollToPosition(i2);
                    }
                    vk0 vk0Var3 = this.g;
                    if (vk0Var3 == null) {
                        kb.m("binding");
                        throw null;
                    }
                    FrameLayout frameLayout = vk0Var3.a;
                    kb.e(frameLayout, "binding.root");
                    return frameLayout;
                }
                i = R.id.txtDialogPlaybackSpeedTitle;
            } else {
                i = R.id.rvAutoTurnOff;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.bh2
    public final void w2(mc mcVar) {
        vk0 vk0Var = this.g;
        if (vk0Var == null) {
            kb.m("binding");
            throw null;
        }
        vk0Var.b.setBackground(mcVar.x0(requireContext()));
        int iH1 = mcVar.H1(requireContext());
        TextView[] textViewArr = new TextView[1];
        vk0 vk0Var2 = this.g;
        if (vk0Var2 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[0] = vk0Var2.c;
        for (int i = 0; i < 1; i++) {
            TextView textView = textViewArr[i];
            if (textView != null) {
                textView.setTextColor(iH1);
            }
        }
    }
}
