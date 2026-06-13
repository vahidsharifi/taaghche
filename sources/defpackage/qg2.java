package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBindings;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import defpackage.bh2;
import defpackage.dk;
import ir.mservices.mybook.R;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class qg2 extends mc1 implements dk.a {
    public static final /* synthetic */ int o = 0;
    public xk0 g;
    public tg2 h;
    public ArrayList<wk0> i;
    public bh2.a j;
    public int l;
    public float m;
    public Map<Integer, View> n = new LinkedHashMap();
    public final fi3 k = (fi3) t81.o(new a());

    public static final class a extends fp1 implements w31<AudioPlayerService> {
        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final AudioPlayerService invoke() {
            FragmentActivity activity = qg2.this.getActivity();
            kb.d(activity, "null cannot be cast to non-null type ir.taaghche.player.ui.activity.AudioPlayerActivity");
            AudioPlayerService audioPlayerService = ((AudioPlayerActivity) activity).M;
            kb.c(audioPlayerService);
            return audioPlayerService;
        }
    }

    public static final float y2(qg2 qg2Var, int i) {
        qg2Var.getClass();
        return (i / 10.0f) + 0.5f;
    }

    public final void A2(int i) {
        tg2 tg2Var = this.h;
        if (tg2Var == null) {
            kb.m("speedItemsRvAdapter");
            throw null;
        }
        tg2Var.d = i;
        if (tg2Var == null) {
            kb.m("speedItemsRvAdapter");
            throw null;
        }
        tg2Var.notifyItemChanged(i);
        tg2 tg2Var2 = this.h;
        if (tg2Var2 == null) {
            kb.m("speedItemsRvAdapter");
            throw null;
        }
        ArrayList<wk0> arrayList = this.i;
        if (arrayList == null) {
            kb.m("speedList");
            throw null;
        }
        tg2Var2.p(arrayList);
        this.l = i;
    }

    public final void B2(int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 24) {
            xk0 xk0Var = this.g;
            if (xk0Var != null) {
                ((AppCompatSeekBar) xk0Var.a.findViewById(R.id.seekbarDialog)).setProgress(i, z);
                return;
            } else {
                kb.m("binding");
                throw null;
            }
        }
        xk0 xk0Var2 = this.g;
        if (xk0Var2 != null) {
            ((AppCompatSeekBar) xk0Var2.a.findViewById(R.id.seekbarDialog)).setProgress(i);
        } else {
            kb.m("binding");
            throw null;
        }
    }

    public final void C2(float f) {
        if (f == 0.8f) {
            A2(0);
            return;
        }
        if (f == 1.0f) {
            A2(1);
            return;
        }
        if (f == 1.2f) {
            A2(2);
            return;
        }
        if (f == 1.5f) {
            A2(3);
            return;
        }
        if (f == 2.0f) {
            A2(4);
        } else {
            A2(-1);
        }
    }

    public final void D2(float f) {
        xk0 xk0Var = this.g;
        if (xk0Var == null) {
            kb.m("binding");
            throw null;
        }
        xk0Var.c.setText(zp3.j(String.valueOf(f)));
        xk0 xk0Var2 = this.g;
        if (xk0Var2 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatTextView) xk0Var2.a.findViewById(R.id.txtPlaybackSeekbarStarVal)).setText(zp3.j(String.valueOf(f)));
        double d = f;
        if (d > 1.0d || d < 1.0d) {
            xk0 xk0Var3 = this.g;
            if (xk0Var3 != null) {
                xk0Var3.b.setVisibility(4);
                return;
            } else {
                kb.m("binding");
                throw null;
            }
        }
        xk0 xk0Var4 = this.g;
        if (xk0Var4 != null) {
            xk0Var4.b.setVisibility(0);
        } else {
            kb.m("binding");
            throw null;
        }
    }

    @Override // dk.a
    public final void i1(int i, View view) {
        ArrayList<wk0> arrayList = this.i;
        if (arrayList == null) {
            kb.m("speedList");
            throw null;
        }
        float f = arrayList.get(i).b;
        z2(f);
        A2(i);
        ug1.i(RemoteConfigComponent.DEFAULTS_FILE_NAME, f);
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
        this.n.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kb.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        Context contextRequireContext = requireContext();
        kb.e(contextRequireContext, "requireContext()");
        z2(contextRequireContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.bh2
    public final void u2() {
        this.n.clear();
    }

    @Override // defpackage.bh2
    public final View v2() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("ArgsActiveTrack") : null;
            kb.d(serializable, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookFile");
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.dialog_playback_speed, (ViewGroup) null, false);
        int i = R.id.clPlaybackSpeedContainer;
        if (((ConstraintLayout) ViewBindings.findChildViewById(viewInflate, R.id.clPlaybackSpeedContainer)) != null) {
            i = R.id.layoutPlusMinus;
            View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, R.id.layoutPlusMinus);
            if (viewFindChildViewById != null) {
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.imgPlaybackMinus);
                int i2 = R.id.txtPlayebackSeekbarStartCross;
                if (appCompatImageView == null) {
                    i2 = R.id.imgPlaybackMinus;
                } else if (((AppCompatImageView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.imgPlaybackPlus)) == null) {
                    i2 = R.id.imgPlaybackPlus;
                } else if (((AppCompatSeekBar) ViewBindings.findChildViewById(viewFindChildViewById, R.id.seekbarDialog)) == null) {
                    i2 = R.id.seekbarDialog;
                } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.txtPlaybackSeekbarEndVal)) == null) {
                    i2 = R.id.txtPlaybackSeekbarEndVal;
                } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.txtPlaybackSeekbarStarVal)) == null) {
                    i2 = R.id.txtPlaybackSeekbarStarVal;
                } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.txtPlayebackSeekbarEndCross)) == null) {
                    i2 = R.id.txtPlayebackSeekbarEndCross;
                } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewFindChildViewById, R.id.txtPlayebackSeekbarStartCross)) != null) {
                    if (((LinearLayoutCompat) ViewBindings.findChildViewById(viewInflate, R.id.llSpeedContainer)) == null) {
                        i = R.id.llSpeedContainer;
                    } else if (((RecyclerView) ViewBindings.findChildViewById(viewInflate, R.id.rvPlaybackSpeed)) == null) {
                        i = R.id.rvPlaybackSpeed;
                    } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtDialogPlaybackSpeedTitle)) == null) {
                        i = R.id.txtDialogPlaybackSpeedTitle;
                    } else if (((AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtSpeedCross)) != null) {
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtSpeedName);
                        if (appCompatTextView != null) {
                            i = R.id.txtSpeedVal;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, R.id.txtSpeedVal);
                            if (appCompatTextView2 != null) {
                                View viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, R.id.vPlaybackLineBottom);
                                if (viewFindChildViewById2 != null) {
                                    i = R.id.vPlaybackLineTop;
                                    View viewFindChildViewById3 = ViewBindings.findChildViewById(viewInflate, R.id.vPlaybackLineTop);
                                    if (viewFindChildViewById3 != null) {
                                        this.g = new xk0(viewInflate, appCompatTextView, appCompatTextView2, viewFindChildViewById2, viewFindChildViewById3);
                                        kb.e(viewInflate, "binding.root");
                                        viewInflate.setVisibility(4);
                                        Context contextRequireContext = requireContext();
                                        kb.e(contextRequireContext, "requireContext()");
                                        this.m = contextRequireContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f);
                                        Context contextRequireContext2 = requireContext();
                                        kb.e(contextRequireContext2, "requireContext()");
                                        this.l = contextRequireContext2.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getInt("PlaybackSpeedIndexKey", 1);
                                        ArrayList<wk0> arrayList = new ArrayList<>();
                                        this.i = arrayList;
                                        String string = getString(R.string.playback_speed_0_8);
                                        kb.e(string, "getString(R.string.playback_speed_0_8)");
                                        arrayList.add(new wk0(string, 0.8f));
                                        ArrayList<wk0> arrayList2 = this.i;
                                        if (arrayList2 == null) {
                                            kb.m("speedList");
                                            throw null;
                                        }
                                        String string2 = getString(R.string.playback_speed_1_0);
                                        kb.e(string2, "getString(R.string.playback_speed_1_0)");
                                        arrayList2.add(new wk0(string2, 1.0f));
                                        ArrayList<wk0> arrayList3 = this.i;
                                        if (arrayList3 == null) {
                                            kb.m("speedList");
                                            throw null;
                                        }
                                        String string3 = getString(R.string.playback_speed_1_2);
                                        kb.e(string3, "getString(R.string.playback_speed_1_2)");
                                        arrayList3.add(new wk0(string3, 1.2f));
                                        ArrayList<wk0> arrayList4 = this.i;
                                        if (arrayList4 == null) {
                                            kb.m("speedList");
                                            throw null;
                                        }
                                        String string4 = getString(R.string.playback_speed_1_5);
                                        kb.e(string4, "getString(R.string.playback_speed_1_5)");
                                        arrayList4.add(new wk0(string4, 1.5f));
                                        ArrayList<wk0> arrayList5 = this.i;
                                        if (arrayList5 == null) {
                                            kb.m("speedList");
                                            throw null;
                                        }
                                        String string5 = getString(R.string.playback_speed_2_0);
                                        kb.e(string5, "getString(R.string.playback_speed_2_0)");
                                        arrayList5.add(new wk0(string5, 2.0f));
                                        D2(this.m);
                                        B2((int) ((this.m * 10) - 5), false);
                                        xk0 xk0Var = this.g;
                                        if (xk0Var == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        ((AppCompatImageView) xk0Var.a.findViewById(R.id.imgPlaybackPlus)).setOnClickListener(new lg3(this, 8));
                                        xk0 xk0Var2 = this.g;
                                        if (xk0Var2 == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        ((AppCompatImageView) xk0Var2.a.findViewById(R.id.imgPlaybackMinus)).setOnClickListener(new ul3(this, 6));
                                        xk0 xk0Var3 = this.g;
                                        if (xk0Var3 == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        ((AppCompatSeekBar) xk0Var3.a.findViewById(R.id.seekbarDialog)).setMax(25);
                                        xk0 xk0Var4 = this.g;
                                        if (xk0Var4 == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        ((AppCompatTextView) xk0Var4.a.findViewById(R.id.txtPlaybackSeekbarEndVal)).setText(zp3.j(String.valueOf((25 / 10.0f) + 0.5f)));
                                        xs2 xs2Var = new xs2();
                                        ys2 ys2Var = new ys2();
                                        xk0 xk0Var5 = this.g;
                                        if (xk0Var5 == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        ((AppCompatSeekBar) xk0Var5.a.findViewById(R.id.seekbarDialog)).setOnSeekBarChangeListener(new rg2(xs2Var, this, ys2Var));
                                        xk0 xk0Var6 = this.g;
                                        if (xk0Var6 == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        ((AppCompatTextView) xk0Var6.a.findViewById(R.id.txtCancelDialog)).setOnClickListener(new br1(this, 9));
                                        xk0 xk0Var7 = this.g;
                                        if (xk0Var7 == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        int i3 = 7;
                                        ((AppCompatTextView) xk0Var7.a.findViewById(R.id.txtConfirmDialog)).setOnClickListener(new xx(this, i3));
                                        if (this.i == null) {
                                            kb.m("speedList");
                                            throw null;
                                        }
                                        if (!r0.isEmpty()) {
                                            xk0 xk0Var8 = this.g;
                                            if (xk0Var8 == null) {
                                                kb.m("binding");
                                                throw null;
                                            }
                                            xk0Var8.a.post(new py1(this, i3));
                                        }
                                        xk0 xk0Var9 = this.g;
                                        if (xk0Var9 == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        ((AppCompatImageView) xk0Var9.a.findViewById(R.id.imgPlaybackPlus)).setContentDescription(getString(R.string.increase_speed));
                                        xk0 xk0Var10 = this.g;
                                        if (xk0Var10 == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        ((AppCompatImageView) xk0Var10.a.findViewById(R.id.imgPlaybackMinus)).setContentDescription(getString(R.string.decrease_speed));
                                        xk0 xk0Var11 = this.g;
                                        if (xk0Var11 == null) {
                                            kb.m("binding");
                                            throw null;
                                        }
                                        View view = xk0Var11.a;
                                        kb.e(view, "binding.root");
                                        return view;
                                    }
                                } else {
                                    i = R.id.vPlaybackLineBottom;
                                }
                            }
                        } else {
                            i = R.id.txtSpeedName;
                        }
                    } else {
                        i = R.id.txtSpeedCross;
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(viewFindChildViewById.getResources().getResourceName(i2)));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.bh2
    public final void w2(mc mcVar) {
        xk0 xk0Var = this.g;
        if (xk0Var == null) {
            kb.m("binding");
            throw null;
        }
        ((ConstraintLayout) xk0Var.a.findViewById(R.id.clPlaybackSpeedContainer)).setBackground(mcVar.x0(requireContext()));
        xk0 xk0Var2 = this.g;
        if (xk0Var2 == null) {
            kb.m("binding");
            throw null;
        }
        xk0Var2.a.findViewById(R.id.vPlaybackLineTop).setBackgroundColor(mcVar.r1(requireContext()));
        xk0 xk0Var3 = this.g;
        if (xk0Var3 == null) {
            kb.m("binding");
            throw null;
        }
        xk0Var3.a.findViewById(R.id.vPlaybackLineBottom).setBackgroundColor(mcVar.r1(requireContext()));
        xk0 xk0Var4 = this.g;
        if (xk0Var4 == null) {
            kb.m("binding");
            throw null;
        }
        xk0Var4.a.findViewById(R.id.vSeprator).setBackgroundColor(mcVar.r1(requireContext()));
        int iH1 = mcVar.H1(requireContext());
        TextView[] textViewArr = new TextView[7];
        xk0 xk0Var5 = this.g;
        if (xk0Var5 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[0] = (AppCompatTextView) xk0Var5.a.findViewById(R.id.txtDialogPlaybackSpeedTitle);
        xk0 xk0Var6 = this.g;
        if (xk0Var6 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[1] = (AppCompatTextView) xk0Var6.a.findViewById(R.id.txtSpeedVal);
        xk0 xk0Var7 = this.g;
        if (xk0Var7 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[2] = (AppCompatTextView) xk0Var7.a.findViewById(R.id.txtSpeedCross);
        xk0 xk0Var8 = this.g;
        if (xk0Var8 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[3] = (AppCompatTextView) xk0Var8.a.findViewById(R.id.txtPlaybackSeekbarStarVal);
        xk0 xk0Var9 = this.g;
        if (xk0Var9 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[4] = (AppCompatTextView) xk0Var9.a.findViewById(R.id.txtPlayebackSeekbarStartCross);
        xk0 xk0Var10 = this.g;
        if (xk0Var10 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[5] = (AppCompatTextView) xk0Var10.a.findViewById(R.id.txtPlaybackSeekbarEndVal);
        xk0 xk0Var11 = this.g;
        if (xk0Var11 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr[6] = (AppCompatTextView) xk0Var11.a.findViewById(R.id.txtPlayebackSeekbarEndCross);
        zp3.m(iH1, textViewArr);
        int iV = mcVar.v(requireContext());
        TextView[] textViewArr2 = new TextView[1];
        xk0 xk0Var12 = this.g;
        if (xk0Var12 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr2[0] = (AppCompatTextView) xk0Var12.a.findViewById(R.id.txtSpeedName);
        zp3.m(iV, textViewArr2);
        int iY = mcVar.Y(requireContext());
        TextView[] textViewArr3 = new TextView[1];
        xk0 xk0Var13 = this.g;
        if (xk0Var13 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr3[0] = (AppCompatTextView) xk0Var13.a.findViewById(R.id.txtConfirmDialog);
        zp3.m(iY, textViewArr3);
        int iY2 = mcVar.Y(requireContext());
        TextView[] textViewArr4 = new TextView[1];
        xk0 xk0Var14 = this.g;
        if (xk0Var14 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr4[0] = (AppCompatTextView) xk0Var14.a.findViewById(R.id.txtConfirmDialog);
        zp3.m(iY2, textViewArr4);
        int iO1 = mcVar.o1(requireContext());
        TextView[] textViewArr5 = new TextView[1];
        xk0 xk0Var15 = this.g;
        if (xk0Var15 == null) {
            kb.m("binding");
            throw null;
        }
        textViewArr5[0] = (AppCompatTextView) xk0Var15.a.findViewById(R.id.txtCancelDialog);
        zp3.m(iO1, textViewArr5);
        int iO12 = mcVar.o1(requireContext());
        ImageView[] imageViewArr = new ImageView[2];
        xk0 xk0Var16 = this.g;
        if (xk0Var16 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr[0] = (AppCompatImageView) xk0Var16.a.findViewById(R.id.imgPlaybackPlus);
        xk0 xk0Var17 = this.g;
        if (xk0Var17 == null) {
            kb.m("binding");
            throw null;
        }
        imageViewArr[1] = (AppCompatImageView) xk0Var17.a.findViewById(R.id.imgPlaybackMinus);
        for (int i = 0; i < 2; i++) {
            ImageView imageView = imageViewArr[i];
            if (imageView != null) {
                imageView.setColorFilter(iO12);
            }
        }
        if (Build.VERSION.SDK_INT >= 21) {
            xk0 xk0Var18 = this.g;
            if (xk0Var18 == null) {
                kb.m("binding");
                throw null;
            }
            ((AppCompatImageView) xk0Var18.a.findViewById(R.id.imgPlaybackMinus)).setBackground(mcVar.Z1(requireContext()));
            xk0 xk0Var19 = this.g;
            if (xk0Var19 == null) {
                kb.m("binding");
                throw null;
            }
            ((AppCompatImageView) xk0Var19.a.findViewById(R.id.imgPlaybackPlus)).setBackground(mcVar.Z1(requireContext()));
        }
    }

    public final void z2(float f) {
        this.m = f;
        AudioPlayerService audioPlayerService = (AudioPlayerService) this.k.getValue();
        Float fValueOf = Float.valueOf(f);
        audioPlayerService.getClass();
        if (fValueOf != null) {
            audioPlayerService.m().a(fValueOf.floatValue());
        }
        B2((int) ((10 * f) - 5), true);
        D2(f);
    }
}
