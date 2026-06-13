package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.ju2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.LayoutReadingTimeBinding;
import ir.mservices.mybook.databinding.LayoutReminderTimePickerBinding;
import ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel;
import ir.mservices.presentation.SwitchButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class yp2 {
    public final mq2 a;
    public final ReadingReportViewModel b;
    public final n70 c;
    public LayoutReadingTimeBinding d;
    public int e;

    public static final class a implements iu2 {
        public a() {
        }

        @Override // defpackage.iu2
        public final void a() {
        }

        @Override // defpackage.iu2
        public final void b() {
            Context context = yp2.this.a.getContext();
            kb.e(context, "parentLayout.context");
            if (context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getBoolean("keyFirstReminderSet", false)) {
                return;
            }
            yp2.this.b(false);
        }
    }

    public static final class b extends fp1 implements m41<String, Bundle, jq3> {
        public b() {
            super(2);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final jq3 mo4invoke(String str, Bundle bundle) {
            uu2 uu2VarA;
            MaterialCardView root;
            SwitchButton switchButton;
            String str2 = str;
            Bundle bundle2 = bundle;
            kb.f(str2, "key");
            kb.f(bundle2, "bundle");
            if (kb.a(str2, "ir.mservices.book.readingtime.ui.view.ReminderBottomSheetBundleKeys") && bundle2.getBoolean("ir.mservices.mybook.readingtime.ui.bottomsheet.ResultBundleKey")) {
                yp2.this.i();
                LayoutReadingTimeBinding layoutReadingTimeBinding = yp2.this.d;
                if (((layoutReadingTimeBinding == null || (root = layoutReadingTimeBinding.getRoot()) == null || (switchButton = (SwitchButton) root.findViewById(R.id.sbToggleActiveReminder)) == null || !switchButton.isChecked()) ? false : true) && (uu2VarA = yp2.this.b.a()) != null) {
                    yp2.this.g(uu2VarA);
                }
            }
            return jq3.a;
        }
    }

    public static final class c implements Callback<ql3> {
        public c() {
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
        }

        @Override // retrofit.Callback
        public final void success(ql3 ql3Var, Response response) {
            ql3 ql3Var2 = ql3Var;
            if (ql3Var2 == null || ql3Var2.getReadingTime() == null) {
                return;
            }
            yp2 yp2Var = yp2.this;
            yp2Var.e = ql3Var2.getReadingTime().getTotal();
            yp2Var.d();
        }
    }

    public yp2(mq2 mq2Var, ReadingReportViewModel readingReportViewModel) {
        kb.f(mq2Var, "parentLayout");
        this.a = mq2Var;
        this.b = readingReportViewModel;
        this.c = new n70();
        this.e = -1;
    }

    public final void a(boolean z) {
        uu2 uu2VarA = this.b.a();
        if (uu2VarA != null) {
            if (z) {
                Context context = this.a.getContext();
                kb.e(context, "parentLayout.context");
                context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyReminderActive", true).apply();
                f(true);
                ReadingReportViewModel readingReportViewModel = this.b;
                Context context2 = this.a.getContext();
                kb.e(context2, "parentLayout.context");
                readingReportViewModel.b(context2, uu2VarA, true);
                int i = this.b.g.d().id;
                Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = calendar.get(12);
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                sb.append(':');
                sb.append(i3);
                String string = sb.toString();
                bp2 bp2Var = kx0.f;
                if (bp2Var != null) {
                    bp2Var.c("dsk_alarm_activated", ze.c("keyAlarmActivatedUserId", i, "keyAlarmActivatedClickTime", string));
                    return;
                }
                return;
            }
            Context context3 = this.a.getContext();
            kb.e(context3, "parentLayout.context");
            context3.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyReminderActive", false).apply();
            f(false);
            ReadingReportViewModel readingReportViewModel2 = this.b;
            Context context4 = this.a.getContext();
            kb.e(context4, "parentLayout.context");
            readingReportViewModel2.b(context4, uu2VarA, false);
            int i4 = this.b.g.d().id;
            Calendar calendar2 = Calendar.getInstance(Locale.ENGLISH);
            calendar2.setTimeInMillis(System.currentTimeMillis());
            int i5 = calendar2.get(11);
            int i6 = calendar2.get(12);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i5);
            sb2.append(':');
            sb2.append(i6);
            String string2 = sb2.toString();
            bp2 bp2Var2 = kx0.f;
            if (bp2Var2 != null) {
                bp2Var2.c("dsk_alarm_deactivated", ze.c("keyAlarmDeactivatedUserId", i4, "keyAlarmDeactivatedClickTime", string2));
            }
        }
    }

    public final void b(boolean z) {
        MaterialCardView root;
        MaterialCardView root2;
        SwitchButton switchButton;
        MaterialCardView root3;
        MaterialCardView root4;
        SwitchButton switchButton2;
        SwitchButton switchButton3 = null;
        boolean z2 = false;
        if (!z) {
            LayoutReadingTimeBinding layoutReadingTimeBinding = this.d;
            if ((layoutReadingTimeBinding == null || (root2 = layoutReadingTimeBinding.getRoot()) == null || (switchButton = (SwitchButton) root2.findViewById(R.id.sbToggleActiveReminder)) == null || !switchButton.isChecked()) ? false : true) {
                LayoutReadingTimeBinding layoutReadingTimeBinding2 = this.d;
                if (layoutReadingTimeBinding2 != null && (root = layoutReadingTimeBinding2.getRoot()) != null) {
                    switchButton3 = (SwitchButton) root.findViewById(R.id.sbToggleActiveReminder);
                }
                if (switchButton3 == null) {
                    return;
                }
                switchButton3.setChecked(false);
                return;
            }
            return;
        }
        LayoutReadingTimeBinding layoutReadingTimeBinding3 = this.d;
        if (layoutReadingTimeBinding3 != null && (root4 = layoutReadingTimeBinding3.getRoot()) != null && (switchButton2 = (SwitchButton) root4.findViewById(R.id.sbToggleActiveReminder)) != null && !switchButton2.isChecked()) {
            z2 = true;
        }
        if (z2) {
            LayoutReadingTimeBinding layoutReadingTimeBinding4 = this.d;
            if (layoutReadingTimeBinding4 != null && (root3 = layoutReadingTimeBinding4.getRoot()) != null) {
                switchButton3 = (SwitchButton) root3.findViewById(R.id.sbToggleActiveReminder);
            }
            if (switchButton3 == null) {
                return;
            }
            switchButton3.setChecked(true);
        }
    }

    public final void c() {
        ju2.a aVar = ju2.q;
        if (ju2.r) {
            return;
        }
        FragmentManager supportFragmentManager = this.a.getParentActivity().getSupportFragmentManager();
        ju2 ju2Var = new ju2();
        ju2Var.setArguments(new Bundle());
        kb.e(supportFragmentManager, "it");
        ju2Var.show(supportFragmentManager, ju2Var.getTag());
        ju2Var.o = new a();
        FragmentKt.setFragmentResultListener(ju2Var, "ir.mservices.book.readingtime.ui.view.ReminderBottomSheetBundleKeys", new b());
    }

    public final void d() {
        MaterialCardView root;
        SwitchButton switchButton;
        MaterialCardView root2;
        MaterialCardView materialCardView;
        MaterialCardView root3;
        MaterialCardView materialCardView2;
        MaterialCardView root4;
        MaterialCardView materialCardView3;
        MaterialCardView root5;
        MaterialCardView root6;
        MaterialCardView root7;
        this.d = this.a.getReadingTimeBinding();
        LayoutReminderTimePickerBinding.inflate(LayoutInflater.from(this.a.getContext()));
        LayoutReadingTimeBinding layoutReadingTimeBinding = this.d;
        if (layoutReadingTimeBinding != null && (root4 = layoutReadingTimeBinding.getRoot()) != null && (materialCardView3 = (MaterialCardView) root4.findViewById(R.id.cvReadingReportCard)) != null) {
            if (materialCardView3.getChildCount() > 0) {
                materialCardView3.removeAllViews();
            }
            if (wv2.m()) {
                int i = this.e;
                if (i < 0) {
                    View viewInflate = LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_reading_report_nothing_ever, (ViewGroup) materialCardView3, false);
                    String string = this.a.getContext().getResources().getString(R.string.loading_reading_reports);
                    kb.e(string, "parentLayout.context.res….loading_reading_reports)");
                    ((AppCompatTextView) viewInflate.findViewById(R.id.txtNoReportEver)).setText(string);
                    materialCardView3.addView(viewInflate);
                } else {
                    if (i == 0) {
                        ReadingReportViewModel readingReportViewModel = this.b;
                        if (readingReportViewModel.d.k() + readingReportViewModel.d.m() > 0) {
                            materialCardView3.addView(LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_reading_report_nothing_today, (ViewGroup) materialCardView3, false));
                        } else {
                            materialCardView3.addView(LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_reading_report_nothing_ever, (ViewGroup) materialCardView3, false));
                        }
                    } else {
                        if (1 <= i && i < 60) {
                            materialCardView3.addView(LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_reading_report_info, (ViewGroup) materialCardView3, false));
                            LayoutReadingTimeBinding layoutReadingTimeBinding2 = this.d;
                            if (layoutReadingTimeBinding2 != null && (root7 = layoutReadingTimeBinding2.getRoot()) != null) {
                                ((AppCompatTextView) root7.findViewById(R.id.txtReadingReportPartIValue)).setVisibility(8);
                                ((AppCompatTextView) root7.findViewById(R.id.txtReadingReportPartIText)).setVisibility(8);
                                ((AppCompatTextView) root7.findViewById(R.id.txtReadingReportAndText)).setVisibility(8);
                                ((AppCompatTextView) root7.findViewById(R.id.txtReadingReportPartIIText)).setText(this.a.getContext().getString(R.string.reading_time_seconds));
                                ((AppCompatTextView) root7.findViewById(R.id.txtReadingReportPartIIValue)).setText(zp3.b(this.e));
                            }
                        } else {
                            if (60 <= i && i < 3600) {
                                materialCardView3.addView(LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_reading_report_info, (ViewGroup) materialCardView3, false));
                                int i2 = this.e;
                                String strB = zp3.b(i2 / SettingsJsonConstants.SETTINGS_CACHE_DURATION_DEFAULT);
                                String strB2 = zp3.b((i2 / 60) % 60);
                                String strB3 = zp3.b(i2 % 60);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(strB3);
                                arrayList.add(strB2);
                                arrayList.add(strB);
                                LayoutReadingTimeBinding layoutReadingTimeBinding3 = this.d;
                                if (layoutReadingTimeBinding3 != null && (root6 = layoutReadingTimeBinding3.getRoot()) != null) {
                                    ((AppCompatTextView) root6.findViewById(R.id.txtReadingReportPartIValue)).setVisibility(0);
                                    ((AppCompatTextView) root6.findViewById(R.id.txtReadingReportPartIText)).setVisibility(0);
                                    ((AppCompatTextView) root6.findViewById(R.id.txtReadingReportPartIText)).setText(this.a.getContext().getString(R.string.reading_time_minutes));
                                    ((AppCompatTextView) root6.findViewById(R.id.txtReadingReportPartIIText)).setText(this.a.getContext().getString(R.string.reading_time_seconds));
                                    ((AppCompatTextView) root6.findViewById(R.id.txtReadingReportPartIValue)).setText((CharSequence) arrayList.get(1));
                                    ((AppCompatTextView) root6.findViewById(R.id.txtReadingReportPartIIValue)).setText((CharSequence) arrayList.get(0));
                                }
                            } else {
                                materialCardView3.addView(LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_reading_report_info, (ViewGroup) materialCardView3, false));
                                int i3 = this.e;
                                String strB4 = zp3.b(i3 / SettingsJsonConstants.SETTINGS_CACHE_DURATION_DEFAULT);
                                String strB5 = zp3.b((i3 / 60) % 60);
                                String strB6 = zp3.b(i3 % 60);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(strB6);
                                arrayList2.add(strB5);
                                arrayList2.add(strB4);
                                LayoutReadingTimeBinding layoutReadingTimeBinding4 = this.d;
                                if (layoutReadingTimeBinding4 != null && (root5 = layoutReadingTimeBinding4.getRoot()) != null) {
                                    ((AppCompatTextView) root5.findViewById(R.id.txtReadingReportPartIValue)).setVisibility(0);
                                    ((AppCompatTextView) root5.findViewById(R.id.txtReadingReportPartIText)).setVisibility(0);
                                    ((AppCompatTextView) root5.findViewById(R.id.txtReadingReportPartIText)).setText(this.a.getContext().getString(R.string.reading_time_hours));
                                    ((AppCompatTextView) root5.findViewById(R.id.txtReadingReportPartIIText)).setText(this.a.getContext().getString(R.string.reading_time_minutes));
                                    ((AppCompatTextView) root5.findViewById(R.id.txtReadingReportPartIValue)).setText((CharSequence) arrayList2.get(2));
                                    ((AppCompatTextView) root5.findViewById(R.id.txtReadingReportPartIIValue)).setText((CharSequence) arrayList2.get(1));
                                }
                            }
                        }
                    }
                }
            } else {
                View viewInflate2 = LayoutInflater.from(this.a.getContext()).inflate(R.layout.layout_reading_report_nothing_ever, (ViewGroup) materialCardView3, false);
                String string2 = this.a.getContext().getResources().getString(R.string.network_connection_error);
                kb.e(string2, "parentLayout.context.res…network_connection_error)");
                ((AppCompatTextView) viewInflate2.findViewById(R.id.txtNoReportEver)).setText(string2);
                materialCardView3.addView(viewInflate2);
            }
        }
        LayoutReadingTimeBinding layoutReadingTimeBinding5 = this.d;
        if (layoutReadingTimeBinding5 != null && (root3 = layoutReadingTimeBinding5.getRoot()) != null && (materialCardView2 = (MaterialCardView) root3.findViewById(R.id.cvReadingReportCard)) != null) {
            materialCardView2.setOnClickListener(new jm3(this, 5));
        }
        LayoutReadingTimeBinding layoutReadingTimeBinding6 = this.d;
        if (layoutReadingTimeBinding6 != null && (root2 = layoutReadingTimeBinding6.getRoot()) != null && (materialCardView = (MaterialCardView) root2.findViewById(R.id.cvReadingReminderCard)) != null) {
            materialCardView.setOnClickListener(new im3(this, 4));
        }
        LayoutReadingTimeBinding layoutReadingTimeBinding7 = this.d;
        if (layoutReadingTimeBinding7 != null && (root = layoutReadingTimeBinding7.getRoot()) != null && (switchButton = (SwitchButton) root.findViewById(R.id.sbToggleActiveReminder)) != null) {
            switchButton.setOnCheckedChangeListener(new ln2(this));
        }
        i();
        h();
    }

    public final void e() {
        ReadingReportViewModel readingReportViewModel = this.b;
        c cVar = new c();
        readingReportViewModel.getClass();
        if (wv2.m()) {
            v9 v9Var = readingReportViewModel.c;
            xa2<ox2<ql3>> xa2VarB = v9Var.b.i().b();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xa2VarB.i().d(v5.a()).h(c23.c).f(new w9(v9Var.c, v9Var.a.getApplicationContext(), cVar));
        }
    }

    public final void f(boolean z) {
        MaterialCardView root;
        AppCompatTextView appCompatTextView;
        MaterialCardView root2;
        AppCompatTextView appCompatTextView2;
        MaterialCardView root3;
        AppCompatTextView appCompatTextView3;
        MaterialCardView root4;
        AppCompatTextView appCompatTextView4;
        if (z) {
            LayoutReadingTimeBinding layoutReadingTimeBinding = this.d;
            if (layoutReadingTimeBinding != null && (root4 = layoutReadingTimeBinding.getRoot()) != null && (appCompatTextView4 = (AppCompatTextView) root4.findViewById(R.id.txtRemindingTime)) != null) {
                appCompatTextView4.setTextColor(qk3.b().H1(this.a.getContext()));
            }
            LayoutReadingTimeBinding layoutReadingTimeBinding2 = this.d;
            if (layoutReadingTimeBinding2 == null || (root3 = layoutReadingTimeBinding2.getRoot()) == null || (appCompatTextView3 = (AppCompatTextView) root3.findViewById(R.id.txtReminderRepeatDays)) == null) {
                return;
            }
            appCompatTextView3.setTextColor(qk3.b().o1(this.a.getContext()));
            return;
        }
        LayoutReadingTimeBinding layoutReadingTimeBinding3 = this.d;
        if (layoutReadingTimeBinding3 != null && (root2 = layoutReadingTimeBinding3.getRoot()) != null && (appCompatTextView2 = (AppCompatTextView) root2.findViewById(R.id.txtRemindingTime)) != null) {
            appCompatTextView2.setTextColor(qk3.b().v(this.a.getContext()));
        }
        LayoutReadingTimeBinding layoutReadingTimeBinding4 = this.d;
        if (layoutReadingTimeBinding4 == null || (root = layoutReadingTimeBinding4.getRoot()) == null || (appCompatTextView = (AppCompatTextView) root.findViewById(R.id.txtReminderRepeatDays)) == null) {
            return;
        }
        appCompatTextView.setTextColor(qk3.b().v(this.a.getContext()));
    }

    public final void g(uu2 uu2Var) {
        String strM;
        if (uu2Var.hasRepeating()) {
            Context context = this.a.getContext();
            kb.e(context, "parentLayout.context");
            strM = this.a.getContext().getResources().getString(R.string.reading_reminder_repeating_alarm_set_message, da.p(context, new ArrayList(uu2Var.getRepeatingDays())), da.q(uu2Var.getHour(), uu2Var.getMinute()));
        } else {
            Context context2 = this.a.getContext();
            kb.e(context2, "parentLayout.context");
            strM = da.m(context2, uu2Var);
        }
        kb.e(strM, "if (reminder.hasRepeatin…text, reminder)\n        }");
        Toast.makeText(this.a.getContext(), strM, 0).show();
    }

    public final void h() {
        Context context = this.a.getContext();
        kb.e(context, "parentLayout.context");
        f(context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getBoolean("keyReminderActive", false));
        LayoutReadingTimeBinding layoutReadingTimeBinding = this.d;
        if (layoutReadingTimeBinding != null) {
            new xp2().d(layoutReadingTimeBinding, this.a.getParentActivity());
        }
    }

    public final void i() {
        MaterialCardView root;
        MaterialCardView root2;
        MaterialCardView root3;
        MaterialCardView root4;
        MaterialCardView root5;
        uu2 uu2VarA = this.b.a();
        if (uu2VarA != null) {
            Context context = this.a.getContext();
            kb.e(context, "parentLayout.context");
            AppCompatTextView appCompatTextView = null;
            if (!context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getBoolean("keyFirstReminderSet", false)) {
                LayoutReadingTimeBinding layoutReadingTimeBinding = this.d;
                AppCompatTextView appCompatTextView2 = (layoutReadingTimeBinding == null || (root2 = layoutReadingTimeBinding.getRoot()) == null) ? null : (AppCompatTextView) root2.findViewById(R.id.txtRemindingTime);
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setVisibility(8);
                }
                LayoutReadingTimeBinding layoutReadingTimeBinding2 = this.d;
                if (layoutReadingTimeBinding2 != null && (root = layoutReadingTimeBinding2.getRoot()) != null) {
                    appCompatTextView = (AppCompatTextView) root.findViewById(R.id.txtReminderRepeatDays);
                }
                if (appCompatTextView != null) {
                    appCompatTextView.setText(this.a.getContext().getResources().getString(R.string.reading_no_reminder));
                }
                b(false);
                return;
            }
            Context context2 = this.a.getContext();
            kb.e(context2, "parentLayout.context");
            boolean z = context2.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getBoolean("keyReminderActive", false);
            LayoutReadingTimeBinding layoutReadingTimeBinding3 = this.d;
            AppCompatTextView appCompatTextView3 = (layoutReadingTimeBinding3 == null || (root5 = layoutReadingTimeBinding3.getRoot()) == null) ? null : (AppCompatTextView) root5.findViewById(R.id.txtRemindingTime);
            if (appCompatTextView3 != null) {
                appCompatTextView3.setVisibility(0);
            }
            LayoutReadingTimeBinding layoutReadingTimeBinding4 = this.d;
            AppCompatTextView appCompatTextView4 = (layoutReadingTimeBinding4 == null || (root4 = layoutReadingTimeBinding4.getRoot()) == null) ? null : (AppCompatTextView) root4.findViewById(R.id.txtRemindingTime);
            if (appCompatTextView4 != null) {
                String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(uu2VarA.getHour()), Integer.valueOf(uu2VarA.getMinute())}, 2));
                kb.e(str, "format(format, *args)");
                appCompatTextView4.setText(zp3.j(str));
            }
            LayoutReadingTimeBinding layoutReadingTimeBinding5 = this.d;
            if (layoutReadingTimeBinding5 != null && (root3 = layoutReadingTimeBinding5.getRoot()) != null) {
                appCompatTextView = (AppCompatTextView) root3.findViewById(R.id.txtReminderRepeatDays);
            }
            if (appCompatTextView != null) {
                Context context3 = this.a.getContext();
                kb.e(context3, "parentLayout.context");
                appCompatTextView.setText(da.p(context3, new ArrayList(uu2VarA.getRepeatingDays())));
            }
            b(z);
            f(z);
        }
    }
}
