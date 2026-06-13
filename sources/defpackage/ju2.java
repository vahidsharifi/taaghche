package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import defpackage.no1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.BottomSheetReadingReminderBinding;
import ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel;
import ir.mservices.presentation.recyclerview.layoutmanager.BaseLinearLayoutManager;
import ir.mservices.presentation.recyclerview.layoutmanager.TimePickerLayoutManager;
import ir.mservices.presentation.views.timepicker.FarsiTimePickerEditText;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ju2 extends bd1 {
    public static final a q = new a();
    public static boolean r;
    public ru2 f;
    public BottomSheetReadingReminderBinding h;
    public TimePickerLayoutManager i;
    public TimePickerLayoutManager j;
    public uu2 l;
    public boolean m;
    public boolean n;
    public iu2 o;
    public Map<Integer, View> p = new LinkedHashMap();
    public final bq1 g = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(ReadingReportViewModel.class), new c(this), new d(this), new e(this));
    public final ArrayList<wu2> k = new ArrayList<>();

    public static final class a {
    }

    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ ju2 b;

        public b(View view, ju2 ju2Var) {
            this.a = view;
            this.b = ju2Var;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            Window window;
            View decorView;
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) this.b.getDialog();
            View viewFindViewById = (aVar == null || (window = aVar.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.findViewById(R.id.touch_outside);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(null);
            }
            View viewFindViewById2 = aVar != null ? aVar.findViewById(R.id.design_bottom_sheet) : null;
            kb.d(viewFindViewById2, "null cannot be cast to non-null type android.view.View");
            BottomSheetBehavior bottomSheetBehaviorG = BottomSheetBehavior.g(viewFindViewById2);
            kb.e(bottomSheetBehaviorG, "from(bottomSheet)");
            bottomSheetBehaviorG.m(3);
            bottomSheetBehaviorG.E = true;
            bottomSheetBehaviorG.k(false);
            bottomSheetBehaviorG.F = false;
        }
    }

    public static final class c extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.a.requireActivity().getViewModelStore();
            kb.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    public static final class d extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.a.requireActivity().getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    public static final class e extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.a.requireActivity().getDefaultViewModelProviderFactory();
            kb.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public static final void w2(ju2 ju2Var, boolean z) {
        if (!z) {
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding = ju2Var.h;
            if (bottomSheetReadingReminderBinding == null) {
                kb.m("binding");
                throw null;
            }
            View viewFindViewById = bottomSheetReadingReminderBinding.getRoot().findViewById(R.id.layoutTimeEditor);
            kb.e(viewFindViewById, "binding.root.layoutTimeEditor");
            mu2 mu2Var = new mu2(ju2Var);
            viewFindViewById.setAlpha(1.0f);
            viewFindViewById.animate().alpha(0.0f).setDuration(250L).setListener(new h7(viewFindViewById, mu2Var));
            return;
        }
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding2 = ju2Var.h;
        if (bottomSheetReadingReminderBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        View viewFindViewById2 = bottomSheetReadingReminderBinding2.getRoot().findViewById(R.id.layoutTimeEditor);
        kb.e(viewFindViewById2, "binding.root.layoutTimeEditor");
        lu2 lu2Var = new lu2(ju2Var);
        viewFindViewById2.setAlpha(0.0f);
        viewFindViewById2.setVisibility(0);
        viewFindViewById2.animate().alpha(1.0f).setDuration(250L).setListener(new g7(viewFindViewById2, lu2Var));
    }

    public static final void x2(ju2 ju2Var, boolean z) {
        String strD = zp3.d(ju2Var.A2());
        String strD2 = zp3.d(ju2Var.z2());
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding = ju2Var.h;
        if (bottomSheetReadingReminderBinding == null) {
            kb.m("binding");
            throw null;
        }
        ((FarsiTimePickerEditText) bottomSheetReadingReminderBinding.getRoot().findViewById(R.id.edtHourEditor)).setRawInputType(2);
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding2 = ju2Var.h;
        if (bottomSheetReadingReminderBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        ((FarsiTimePickerEditText) bottomSheetReadingReminderBinding2.getRoot().findViewById(R.id.edtMinuteEditor)).setRawInputType(2);
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding3 = ju2Var.h;
        if (bottomSheetReadingReminderBinding3 == null) {
            kb.m("binding");
            throw null;
        }
        ((FarsiTimePickerEditText) bottomSheetReadingReminderBinding3.getRoot().findViewById(R.id.edtHourEditor)).setText(strD2);
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding4 = ju2Var.h;
        if (bottomSheetReadingReminderBinding4 == null) {
            kb.m("binding");
            throw null;
        }
        ((FarsiTimePickerEditText) bottomSheetReadingReminderBinding4.getRoot().findViewById(R.id.edtMinuteEditor)).setText(strD);
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding5 = ju2Var.h;
        if (bottomSheetReadingReminderBinding5 == null) {
            kb.m("binding");
            throw null;
        }
        ((FarsiTimePickerEditText) bottomSheetReadingReminderBinding5.getRoot().findViewById(R.id.edtHourEditor)).a(new je0());
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding6 = ju2Var.h;
        if (bottomSheetReadingReminderBinding6 == null) {
            kb.m("binding");
            throw null;
        }
        ((FarsiTimePickerEditText) bottomSheetReadingReminderBinding6.getRoot().findViewById(R.id.edtMinuteEditor)).a(new t81());
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding7 = ju2Var.h;
        if (bottomSheetReadingReminderBinding7 == null) {
            kb.m("binding");
            throw null;
        }
        final ConstraintLayout root = bottomSheetReadingReminderBinding7.getRoot();
        final ku2 ku2Var = new ku2(ju2Var);
        root.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: lo1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                View view = root;
                no1.a aVar = ku2Var;
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                int height = view.getRootView().getHeight();
                double d2 = height - rect.bottom;
                double d3 = height;
                Double.isNaN(d3);
                Double.isNaN(d3);
                Double.isNaN(d3);
                if (d2 > d3 * 0.15d) {
                    if (aVar != null) {
                        aVar.b();
                    }
                } else if (aVar != null) {
                    aVar.a();
                }
            }
        });
        if (z) {
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding8 = ju2Var.h;
            if (bottomSheetReadingReminderBinding8 == null) {
                kb.m("binding");
                throw null;
            }
            FarsiTimePickerEditText farsiTimePickerEditText = (FarsiTimePickerEditText) bottomSheetReadingReminderBinding8.getRoot().findViewById(R.id.edtHourEditor);
            kb.e(farsiTimePickerEditText, "binding.root.edtHourEditor");
            if (farsiTimePickerEditText.requestFocus()) {
                qk2.z(farsiTimePickerEditText);
                return;
            }
            return;
        }
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding9 = ju2Var.h;
        if (bottomSheetReadingReminderBinding9 == null) {
            kb.m("binding");
            throw null;
        }
        FarsiTimePickerEditText farsiTimePickerEditText2 = (FarsiTimePickerEditText) bottomSheetReadingReminderBinding9.getRoot().findViewById(R.id.edtMinuteEditor);
        kb.e(farsiTimePickerEditText2, "binding.root.edtMinuteEditor");
        if (farsiTimePickerEditText2.requestFocus()) {
            qk2.z(farsiTimePickerEditText2);
        }
    }

    public final int A2() {
        if (!this.m) {
            TimePickerLayoutManager timePickerLayoutManager = this.j;
            if (timePickerLayoutManager != null) {
                return timePickerLayoutManager.findLastCompletelyVisibleItemPosition() % 60;
            }
            kb.m("minutePickerLayoutManager");
            throw null;
        }
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding = this.h;
        if (bottomSheetReadingReminderBinding == null) {
            kb.m("binding");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(String.valueOf(((FarsiTimePickerEditText) bottomSheetReadingReminderBinding.getRoot().findViewById(R.id.edtMinuteEditor)).getText()));
        kb.e(numValueOf, "valueOf(binding.root.edt…teEditor.text.toString())");
        return numValueOf.intValue();
    }

    public final ReadingReportViewModel B2() {
        return (ReadingReportViewModel) this.g.getValue();
    }

    @Override // defpackage.bd1, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        kb.f(context, "context");
        super.onAttach(context);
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
        setStyle(0, R.style.ReadingTimeBottomSheetDialogTheme);
        getArguments();
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBindingInflate = BottomSheetReadingReminderBinding.inflate(LayoutInflater.from(getContext()));
        kb.e(bottomSheetReadingReminderBindingInflate, "inflate(LayoutInflater.from(context))");
        this.h = bottomSheetReadingReminderBindingInflate;
        uu2 uu2VarA = B2().a();
        this.l = uu2VarA;
        if (uu2VarA != null) {
            this.k.add(new wu2(uu2.SATURDAY_NAME, 7, uu2VarA.getRepeatingDays().contains(7)));
            for (int i = 1; i < 7; i++) {
                String dayName = uu2.getDayName(i);
                ArrayList<wu2> arrayList = this.k;
                kb.e(dayName, "name");
                arrayList.add(new wu2(dayName, i, uu2VarA.getRepeatingDays().contains(Integer.valueOf(i))));
            }
        }
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding = this.h;
        if (bottomSheetReadingReminderBinding == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatTextView) bottomSheetReadingReminderBinding.getRoot().findViewById(R.id.txtConfirmReadingReminder)).setOnClickListener(new jm3(this, 4));
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding2 = this.h;
        if (bottomSheetReadingReminderBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatTextView) bottomSheetReadingReminderBinding2.getRoot().findViewById(R.id.txtCancelReadingReminder)).setOnClickListener(new im3(this, 3));
        ArrayList<wu2> arrayListY2 = y2(24);
        if (!arrayListY2.isEmpty()) {
            mb2 mb2Var = new mb2();
            this.i = new TimePickerLayoutManager(requireContext());
            zu2 zu2Var = new zu2(new ou2(this));
            TimePickerLayoutManager timePickerLayoutManager = this.i;
            if (timePickerLayoutManager == null) {
                kb.m("hourPickerLayoutManager");
                throw null;
            }
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding3 = this.h;
            if (bottomSheetReadingReminderBinding3 == null) {
                kb.m("binding");
                throw null;
            }
            RecyclerView recyclerView = (RecyclerView) bottomSheetReadingReminderBinding3.getRoot().findViewById(R.id.crvHourPicker);
            kb.e(recyclerView, "binding.root.crvHourPicker");
            recyclerView.setLayoutManager(timePickerLayoutManager);
            recyclerView.setItemViewCacheSize(30);
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(zu2Var);
            uu2 uu2Var = this.l;
            if (uu2Var != null) {
                recyclerView.scrollToPosition(uu2Var.getHour() + 1073741807);
            }
            zu2Var.p(arrayListY2);
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding4 = this.h;
            if (bottomSheetReadingReminderBinding4 == null) {
                kb.m("binding");
                throw null;
            }
            mb2Var.attachToRecyclerView((RecyclerView) bottomSheetReadingReminderBinding4.getRoot().findViewById(R.id.crvHourPicker));
        }
        ArrayList<wu2> arrayListY22 = y2(60);
        if (!arrayListY22.isEmpty()) {
            mb2 mb2Var2 = new mb2();
            this.j = new TimePickerLayoutManager(requireContext());
            zu2 zu2Var2 = new zu2(new pu2(this));
            TimePickerLayoutManager timePickerLayoutManager2 = this.j;
            if (timePickerLayoutManager2 == null) {
                kb.m("minutePickerLayoutManager");
                throw null;
            }
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding5 = this.h;
            if (bottomSheetReadingReminderBinding5 == null) {
                kb.m("binding");
                throw null;
            }
            RecyclerView recyclerView2 = (RecyclerView) bottomSheetReadingReminderBinding5.getRoot().findViewById(R.id.crvMinutePicker);
            kb.e(recyclerView2, "binding.root.crvMinutePicker");
            recyclerView2.setLayoutManager(timePickerLayoutManager2);
            recyclerView2.setItemViewCacheSize(30);
            recyclerView2.setHasFixedSize(true);
            recyclerView2.setAdapter(zu2Var2);
            uu2 uu2Var2 = this.l;
            if (uu2Var2 != null) {
                recyclerView2.scrollToPosition(uu2Var2.getMinute() + 1073741819);
            }
            zu2Var2.p(arrayListY22);
            BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding6 = this.h;
            if (bottomSheetReadingReminderBinding6 == null) {
                kb.m("binding");
                throw null;
            }
            mb2Var2.attachToRecyclerView((RecyclerView) bottomSheetReadingReminderBinding6.getRoot().findViewById(R.id.crvMinutePicker));
        }
        Context contextRequireContext = requireContext();
        kb.e(contextRequireContext, "requireContext()");
        BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(contextRequireContext, 2, true, false);
        xu2 xu2Var = new xu2(new nu2(this));
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding7 = this.h;
        if (bottomSheetReadingReminderBinding7 == null) {
            kb.m("binding");
            throw null;
        }
        RecyclerView recyclerView3 = (RecyclerView) bottomSheetReadingReminderBinding7.getRoot().findViewById(R.id.rvRemindingDays);
        kb.e(recyclerView3, "binding.root.rvRemindingDays");
        recyclerView3.setLayoutManager(baseLinearLayoutManager);
        recyclerView3.setItemViewCacheSize(30);
        recyclerView3.setHasFixedSize(true);
        recyclerView3.setAdapter(xu2Var);
        xu2Var.p(this.k);
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding8 = this.h;
        if (bottomSheetReadingReminderBinding8 == null) {
            kb.m("binding");
            throw null;
        }
        ConstraintLayout root = bottomSheetReadingReminderBinding8.getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.p.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kb.f(dialogInterface, "dialog");
        r = false;
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ru2 ru2Var = this.f;
        if (ru2Var == null) {
            kb.m("themeSyncer");
            throw null;
        }
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding = this.h;
        if (bottomSheetReadingReminderBinding == null) {
            kb.m("binding");
            throw null;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kb.e(fragmentActivityRequireActivity, "requireActivity()");
        ru2Var.d(bottomSheetReadingReminderBinding, fragmentActivityRequireActivity);
        if (Build.VERSION.SDK_INT >= 21) {
            Dialog dialog = getDialog();
            Window window = dialog != null ? dialog.getWindow() : null;
            if (window == null) {
                return;
            }
            window.setNavigationBarColor(qk3.b().Q0(getActivity()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        kb.f(view, Promotion.ACTION_VIEW);
        super.onViewCreated(view, bundle);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new b(view, this));
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager fragmentManager, String str) {
        kb.f(fragmentManager, "manager");
        super.show(fragmentManager, str);
        r = true;
    }

    public final ArrayList<wu2> y2(int i) {
        ArrayList<wu2> arrayList = new ArrayList<>();
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new wu2(zp3.d(i2), i2, false));
        }
        return arrayList;
    }

    public final int z2() {
        if (!this.m) {
            TimePickerLayoutManager timePickerLayoutManager = this.i;
            if (timePickerLayoutManager != null) {
                return timePickerLayoutManager.findLastCompletelyVisibleItemPosition() % 24;
            }
            kb.m("hourPickerLayoutManager");
            throw null;
        }
        BottomSheetReadingReminderBinding bottomSheetReadingReminderBinding = this.h;
        if (bottomSheetReadingReminderBinding == null) {
            kb.m("binding");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(String.valueOf(((FarsiTimePickerEditText) bottomSheetReadingReminderBinding.getRoot().findViewById(R.id.edtHourEditor)).getText()));
        kb.e(numValueOf, "valueOf(binding.root.edt…urEditor.text.toString())");
        return numValueOf.intValue();
    }
}
