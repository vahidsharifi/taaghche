package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.common.collect.h;
import defpackage.aj0;
import defpackage.hy2;
import defpackage.qb2;
import defpackage.xq1;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.dialogfragments.AddEmailDialogFragment;
import ir.mservices.mybook.dialogfragments.AddPhoneDialogFragment;
import ir.mservices.mybook.dialogfragments.ChangeUsernameDialogFragment;
import ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel;
import ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel;
import ir.mservices.mybook.fragments.AboutUsFragment;
import ir.mservices.mybook.fragments.BookMarksFragment;
import ir.mservices.mybook.fragments.ProfilePagerFragment;
import ir.mservices.mybook.fragments.QuoteCommentsListFragment;
import ir.mservices.mybook.fragments.SendCommentNewFragment;
import ir.mservices.mybook.invitation.history.InvitationHistoryViewModel;
import ir.mservices.mybook.invitation.link.InvitationLinkViewModel;
import ir.mservices.mybook.invitation.main.InvitationViewModel;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.EpubReaderViewModel;
import ir.mservices.mybook.reader.epub.ui.SendQuoteFragment;
import ir.mservices.mybook.reader.epub.ui.shareText.SharedTextViewModel;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;
import ir.mservices.mybook.reader.pdf.NewPDFReaderViewModel;
import ir.mservices.mybook.readingtime.receiver.alarm.ReminderAlarmFireReceiver;
import ir.mservices.mybook.readingtime.receiver.alarm.ReminderBootCompleteReceiver;
import ir.mservices.mybook.readingtime.receiver.alarm.ReminderNotificationEventReceiver;
import ir.mservices.mybook.readingtime.service.ReminderAlarmService;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel;
import ir.mservices.mybook.readingtime.viewmodel.ReadingTimeViewModel;
import ir.mservices.mybook.selectgenre.SelectGenreViewModel;
import ir.mservices.mybook.slider.IntroSliderActivity;
import ir.mservices.mybook.slider.IntroSliderViewModel;
import ir.mservices.mybook.splash.SplashActivity;
import ir.mservices.mybook.splash.SplashViewModel;
import ir.mservices.mybook.transaction.TransactionViewModel;
import ir.mservices.mybook.widget.TextWidgetProvider;
import ir.mservices.mybook.widget.TextWidgetService;
import ir.taaghche.apiprovider.di.ApiUrl;
import ir.taaghche.core.session.ConnectivityMonitor;
import ir.taaghche.features.search.main.SearchViewModel;
import ir.taaghche.generics.gcm.MyGcmListenerService;
import ir.taaghche.generics.gcm.RegistrationIntentService;
import ir.taaghche.player.base.fragment.PlayerBaseFragmentViewModel;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivityViewModel;
import ir.taaghche.player.ui.bottomsheet.PlayerDialogFragmentViewModel;
import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;
import ir.taaghche.register.RegisterActivity;
import ir.taaghche.register.RegisterActivityViewModel;
import ir.taaghche.register.bottomSheet.BottomSheetViewModel;
import ir.taaghche.register.changePass.ChangePasswordFragment;
import ir.taaghche.register.changePass.ChangePasswordViewModel;
import ir.taaghche.register.login.LoginFragment;
import ir.taaghche.register.login.LoginViewModel;
import ir.taaghche.register.otp.OtpFragment;
import ir.taaghche.register.otp.OtpViewModel;
import ir.taaghche.register.pass.PasswordFragment;
import ir.taaghche.register.pass.PasswordViewModel;
import ir.taaghche.register.webView.RegisterWebViewFragment;
import ir.taaghche.register.webView.RegisterWebViewViewModel;
import ir.taaghche.worker.myworkers.HighlightPullWorker;
import ir.taaghche.worker.myworkers.KeepUpdateWorker;
import ir.taaghche.worker.myworkers.RefreshBookLinksWorker;
import ir.taaghche.worker.myworkers.SyncLibraryWorkManager;
import ir.taaghche.worker.myworkers.readingtime.AddOfflineReminderWorker;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class vc0 {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class a implements y1 {
        public final j a;
        public final d b;
        public Activity c;

        public a(j jVar, d dVar) {
            this.a = jVar;
            this.b = dVar;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class b extends g62 {
        public final j a;
        public final d b;
        public final b c = this;

        public b(j jVar, d dVar) {
            this.a = jVar;
            this.b = dVar;
        }

        @Override // aj0.a
        public final aj0.c a() {
            int i = com.google.common.collect.i.c;
            Object[] objArr = new Object[27];
            objArr[0] = "ir.taaghche.player.ui.activity.AudioPlayerActivityViewModel";
            objArr[1] = "ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel";
            objArr[2] = "ir.taaghche.register.bottomSheet.BottomSheetViewModel";
            objArr[3] = "ir.taaghche.register.changePass.ChangePasswordViewModel";
            objArr[4] = "ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel";
            objArr[5] = "ir.mservices.mybook.reader.epub.EpubReaderViewModel";
            System.arraycopy(new String[]{"ir.mservices.mybook.slider.IntroSliderViewModel", "ir.mservices.mybook.invitation.history.InvitationHistoryViewModel", "ir.mservices.mybook.invitation.link.InvitationLinkViewModel", "ir.mservices.mybook.invitation.main.InvitationViewModel", "ir.taaghche.register.login.LoginViewModel", "ir.mservices.mybook.reader.pdf.NewPDFReaderViewModel", "ir.taaghche.register.otp.OtpViewModel", "ir.taaghche.register.pass.PasswordViewModel", "ir.taaghche.player.base.fragment.PlayerBaseFragmentViewModel", "ir.taaghche.player.ui.bottomsheet.PlayerDialogFragmentViewModel", "ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel", "ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel", "ir.mservices.mybook.readingtime.viewmodel.ReadingTimeViewModel", "ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel", "ir.taaghche.register.RegisterActivityViewModel", "ir.taaghche.register.webView.RegisterWebViewViewModel", "ir.taaghche.features.search.main.SearchViewModel", "ir.mservices.mybook.selectgenre.SelectGenreViewModel", "ir.mservices.mybook.reader.epub.ui.shareText.SharedTextViewModel", "ir.mservices.mybook.splash.SplashViewModel", "ir.mservices.mybook.transaction.TransactionViewModel"}, 0, objArr, 6, 21);
            return new aj0.c(com.google.common.collect.i.l(27, objArr), new k(this.a, this.b));
        }

        @Override // defpackage.jt2
        public final void b(RegisterActivity registerActivity) {
            registerActivity.a = this.a.y0.get();
            registerActivity.j = this.a.R0.get();
        }

        @Override // defpackage.iz1
        public final void c(MainActivity mainActivity) {
            mainActivity.a = this.a.I0.get();
            mainActivity.b = this.a.F0.get();
            mainActivity.c = this.a.N0.get();
            mainActivity.d = this.a.D0.get();
            mainActivity.e = this.a.z0.get();
            mainActivity.f = this.a.G0.get();
            mainActivity.g = this.a.H0.get();
            mainActivity.h = this.a.m();
            mainActivity.i = this.a.y0.get();
            mainActivity.j = new ConnectivityMonitor();
            mainActivity.W = this.a.Q0.get();
        }

        @Override // defpackage.h92
        public final void d(NewPDFReaderActivity newPDFReaderActivity) {
            newPDFReaderActivity.d = this.a.I0.get();
            newPDFReaderActivity.e = this.a.z0.get();
            newPDFReaderActivity.f = this.a.H0.get();
            newPDFReaderActivity.g = this.a.y0.get();
        }

        @Override // defpackage.js0
        public final void e(EpubReaderActivity epubReaderActivity) {
            epubReaderActivity.d = this.a.I0.get();
            epubReaderActivity.e = this.a.z0.get();
            epubReaderActivity.f = this.a.H0.get();
            epubReaderActivity.g = this.a.F0.get();
            epubReaderActivity.h = this.a.y0.get();
        }

        @Override // defpackage.qd3
        public final void f(SplashActivity splashActivity) {
            new ConnectivityMonitor();
        }

        @Override // defpackage.zj1
        public final void g(IntroSliderActivity introSliderActivity) {
            introSliderActivity.d = this.a.y0.get();
            introSliderActivity.i = new ConnectivityMonitor();
        }

        @Override // s21.a
        public final r21 h() {
            return new f(this.a, this.b, this.c);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class c implements n2 {
        public final j a;

        public c(j jVar) {
            this.a = jVar;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class d extends h62 {
        public final j a;
        public final d b = this;
        public ul2<q2> c = km0.b(new a());

        public static final class a<T> implements ul2<T> {
            @Override // defpackage.ul2
            public final T get() {
                return (T) new gy2();
            }
        }

        public d(j jVar) {
            this.a = jVar;
        }

        @Override // p2.c
        public final q2 a() {
            return this.c.get();
        }

        @Override // z1.a
        public final y1 b() {
            return new a(this.a, this.b);
        }
    }

    public static final class e {
        public h61 a;
        public defpackage.l b;
        public da c;
        public qc d;
        public h61 e;
        public h61 f;
        public nu g;
        public t81 h;
        public by2 i;
        public fm1 j;
        public lu k;
        public xv2 l;

        public final e a(qc qcVar) {
            this.d = qcVar;
            return this;
        }

        public final k62 b() {
            if (this.a == null) {
                this.a = new h61();
            }
            if (this.b == null) {
                this.b = new defpackage.l();
            }
            if (this.c == null) {
                this.c = new da();
            }
            ic.d(this.d, qc.class);
            if (this.e == null) {
                this.e = new h61();
            }
            if (this.f == null) {
                this.f = new h61();
            }
            if (this.g == null) {
                this.g = new nu();
            }
            if (this.h == null) {
                this.h = new t81();
            }
            if (this.i == null) {
                this.i = new by2();
            }
            if (this.j == null) {
                this.j = new fm1();
            }
            if (this.k == null) {
                this.k = new lu();
            }
            if (this.l == null) {
                this.l = new xv2();
            }
            return new j(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class f implements r21 {
        public final j a;
        public final d b;
        public final b c;
        public Fragment d;

        public f(j jVar, d dVar, b bVar) {
            this.a = jVar;
            this.b = dVar;
            this.c = bVar;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class g extends i62 {
        public final j a;
        public final b b;

        public g(j jVar, b bVar) {
            this.a = jVar;
            this.b = bVar;
        }

        @Override // defpackage.e10
        public final void A() {
        }

        @Override // defpackage.ss0
        public final void A0() {
        }

        @Override // defpackage.ut2
        public final void B(RegisterWebViewFragment registerWebViewFragment) {
            registerWebViewFragment.a = this.a.G0.get();
            this.a.I0.get();
            this.a.m();
            this.a.z0.get();
            registerWebViewFragment.k = this.a.D0.get();
            registerWebViewFragment.l = this.a.y0.get();
        }

        @Override // defpackage.if2
        public final void B0(PasswordFragment passwordFragment) {
            passwordFragment.a = this.a.G0.get();
        }

        @Override // defpackage.m63
        public final void C(g63 g63Var) {
            g63Var.h = this.a.y0.get();
        }

        @Override // defpackage.kh2
        public final void C0() {
        }

        @Override // defpackage.es3
        public final void D(ds3 ds3Var) {
            ds3Var.p = this.a.I0.get();
        }

        @Override // defpackage.z51
        public final void D0() {
        }

        @Override // defpackage.bf
        public final void E(af afVar) {
            afVar.a = this.a.I0.get();
            this.a.N0.get();
            afVar.b = this.a.F0.get();
            afVar.c = this.a.z0.get();
            afVar.d = this.a.H0.get();
            afVar.e = this.a.D0.get();
            afVar.f = this.a.G0.get();
            afVar.g = this.a.y0.get();
            afVar.s0 = this.a.I0.get();
            afVar.t0 = this.a.F0.get();
            afVar.u0 = this.a.N0.get();
            afVar.v0 = this.a.G0.get();
            afVar.w0 = this.a.y0.get();
        }

        @Override // defpackage.fk0
        public final void E0(ek0 ek0Var) {
            ek0Var.a = this.a.I0.get();
            this.a.N0.get();
            ek0Var.b = this.a.F0.get();
            ek0Var.c = this.a.z0.get();
            ek0Var.d = this.a.H0.get();
            ek0Var.e = this.a.D0.get();
            ek0Var.f = this.a.G0.get();
            ek0Var.g = this.a.y0.get();
            ek0Var.s0 = this.a.I0.get();
            ek0Var.t0 = this.a.F0.get();
            ek0Var.u0 = this.a.N0.get();
            ek0Var.v0 = this.a.G0.get();
            ek0Var.w0 = this.a.y0.get();
        }

        @Override // defpackage.l73
        public final void F(k73 k73Var) {
            k73Var.a = this.a.I0.get();
            this.a.N0.get();
            k73Var.b = this.a.F0.get();
            k73Var.c = this.a.z0.get();
            k73Var.d = this.a.H0.get();
            k73Var.e = this.a.D0.get();
            k73Var.f = this.a.G0.get();
            k73Var.g = this.a.y0.get();
        }

        @Override // defpackage.bp0
        public final void F0(ap0 ap0Var) {
            ap0Var.a = this.a.I0.get();
            this.a.N0.get();
            ap0Var.b = this.a.F0.get();
            ap0Var.c = this.a.z0.get();
            ap0Var.d = this.a.H0.get();
            ap0Var.e = this.a.D0.get();
            ap0Var.f = this.a.G0.get();
            ap0Var.g = this.a.y0.get();
            ap0Var.s0 = this.a.I0.get();
            ap0Var.t0 = this.a.F0.get();
            ap0Var.u0 = this.a.N0.get();
            ap0Var.v0 = this.a.G0.get();
            ap0Var.w0 = this.a.y0.get();
        }

        @Override // defpackage.cy
        public final void G(by byVar) {
            byVar.a = this.a.I0.get();
            this.a.N0.get();
            byVar.b = this.a.F0.get();
            byVar.c = this.a.z0.get();
            byVar.d = this.a.H0.get();
            byVar.e = this.a.D0.get();
            byVar.f = this.a.G0.get();
            byVar.g = this.a.y0.get();
            byVar.s0 = this.a.I0.get();
            byVar.t0 = this.a.F0.get();
            byVar.u0 = this.a.N0.get();
            byVar.v0 = this.a.G0.get();
            byVar.w0 = this.a.y0.get();
        }

        @Override // defpackage.ei2
        public final void G0() {
        }

        @Override // defpackage.hn2
        public final void H(QuoteCommentsListFragment quoteCommentsListFragment) {
            quoteCommentsListFragment.a = this.a.I0.get();
            this.a.N0.get();
            quoteCommentsListFragment.b = this.a.F0.get();
            quoteCommentsListFragment.c = this.a.z0.get();
            quoteCommentsListFragment.d = this.a.H0.get();
            quoteCommentsListFragment.e = this.a.D0.get();
            quoteCommentsListFragment.f = this.a.G0.get();
            quoteCommentsListFragment.g = this.a.y0.get();
        }

        @Override // defpackage.ls1
        public final void H0(ks1 ks1Var) {
            ks1Var.a = this.a.I0.get();
            this.a.N0.get();
            ks1Var.b = this.a.F0.get();
            ks1Var.c = this.a.z0.get();
            ks1Var.d = this.a.H0.get();
            ks1Var.e = this.a.D0.get();
            ks1Var.f = this.a.G0.get();
            ks1Var.g = this.a.y0.get();
            ks1Var.s0 = this.a.I0.get();
            ks1Var.t0 = this.a.F0.get();
            ks1Var.u0 = this.a.N0.get();
            ks1Var.v0 = this.a.G0.get();
            ks1Var.w0 = this.a.y0.get();
            ks1Var.G0 = this.a.I0.get();
        }

        @Override // defpackage.kg
        public final void I() {
        }

        @Override // defpackage.pw3
        public final void I0(mw3 mw3Var) {
            mw3Var.a = this.a.I0.get();
            this.a.N0.get();
            mw3Var.b = this.a.F0.get();
            mw3Var.c = this.a.z0.get();
            mw3Var.d = this.a.H0.get();
            mw3Var.e = this.a.D0.get();
            mw3Var.f = this.a.G0.get();
            mw3Var.g = this.a.y0.get();
        }

        @Override // defpackage.vy
        public final void J() {
        }

        @Override // defpackage.cz0
        public final void J0(bz0 bz0Var) {
            bz0Var.a = this.a.I0.get();
            this.a.N0.get();
            bz0Var.b = this.a.F0.get();
            bz0Var.c = this.a.z0.get();
            bz0Var.d = this.a.H0.get();
            bz0Var.e = this.a.D0.get();
            bz0Var.f = this.a.G0.get();
            bz0Var.g = this.a.y0.get();
            bz0Var.O = this.a.G0.get();
            bz0Var.q0 = this.a.y0.get();
            bz0Var.r0 = new ConnectivityMonitor();
        }

        @Override // defpackage.er0
        public final void K() {
        }

        @Override // defpackage.w80
        public final void K0() {
        }

        @Override // defpackage.o20
        public final void L(n20 n20Var) {
            n20Var.i = this.a.G0.get();
            n20Var.j = this.a.z0.get();
        }

        @Override // defpackage.b92
        public final void L0(a92 a92Var) {
            a92Var.a = this.a.I0.get();
            this.a.N0.get();
            a92Var.b = this.a.F0.get();
            a92Var.c = this.a.z0.get();
            a92Var.d = this.a.H0.get();
            a92Var.e = this.a.D0.get();
            a92Var.f = this.a.G0.get();
            a92Var.g = this.a.y0.get();
        }

        @Override // defpackage.z80
        public final void M(y80 y80Var) {
            y80Var.a = this.a.I0.get();
            this.a.N0.get();
            y80Var.b = this.a.F0.get();
            y80Var.c = this.a.z0.get();
            y80Var.d = this.a.H0.get();
            y80Var.e = this.a.D0.get();
            y80Var.f = this.a.G0.get();
            y80Var.g = this.a.y0.get();
        }

        @Override // defpackage.z33
        public final void M0(o33 o33Var) {
            o33Var.a = this.a.I0.get();
            this.a.N0.get();
            o33Var.b = this.a.F0.get();
            o33Var.c = this.a.z0.get();
            o33Var.d = this.a.H0.get();
            o33Var.e = this.a.D0.get();
            o33Var.f = this.a.G0.get();
            o33Var.g = this.a.y0.get();
            o33Var.p = this.a.I0.get();
        }

        @Override // defpackage.vv2
        public final void N(uv2 uv2Var) {
            uv2Var.a = this.a.I0.get();
            this.a.N0.get();
            uv2Var.b = this.a.F0.get();
            uv2Var.c = this.a.z0.get();
            uv2Var.d = this.a.H0.get();
            uv2Var.e = this.a.D0.get();
            uv2Var.f = this.a.G0.get();
            uv2Var.g = this.a.y0.get();
        }

        @Override // defpackage.t73
        public final void N0(SendQuoteFragment sendQuoteFragment) {
            sendQuoteFragment.j = this.a.I0.get();
        }

        @Override // defpackage.yr1
        public final void O(xr1 xr1Var) {
            xr1Var.a = this.a.I0.get();
            this.a.N0.get();
            xr1Var.b = this.a.F0.get();
            xr1Var.c = this.a.z0.get();
            xr1Var.d = this.a.H0.get();
            xr1Var.e = this.a.D0.get();
            xr1Var.f = this.a.G0.get();
            xr1Var.g = this.a.y0.get();
            xr1Var.s0 = this.a.I0.get();
            xr1Var.t0 = this.a.F0.get();
            xr1Var.u0 = this.a.N0.get();
            xr1Var.v0 = this.a.G0.get();
            xr1Var.w0 = this.a.y0.get();
        }

        @Override // defpackage.y62
        public final void O0(v62 v62Var) {
            v62Var.a = this.a.I0.get();
            this.a.N0.get();
            v62Var.b = this.a.F0.get();
            v62Var.c = this.a.z0.get();
            v62Var.d = this.a.H0.get();
            v62Var.e = this.a.D0.get();
            v62Var.f = this.a.G0.get();
            v62Var.g = this.a.y0.get();
        }

        @Override // defpackage.p3
        public final void P(AddEmailDialogFragment addEmailDialogFragment) {
            addEmailDialogFragment.i = this.a.I0.get();
            addEmailDialogFragment.j = this.a.y0.get();
        }

        @Override // defpackage.ps0
        public final void P0() {
        }

        @Override // defpackage.fr1
        public final void Q(xq1 xq1Var) {
            xq1Var.p = this.a.I0.get();
            xq1Var.q = this.a.F0.get();
            xq1Var.r = this.a.z0.get();
            xq1Var.s = this.a.o();
            this.a.G0.get();
            xq1Var.y = this.a.y0.get();
        }

        @Override // defpackage.nr0
        public final void Q0() {
        }

        @Override // defpackage.ee1
        public final void R(de1 de1Var) {
            de1Var.a = this.a.I0.get();
            this.a.N0.get();
            de1Var.b = this.a.F0.get();
            de1Var.c = this.a.z0.get();
            de1Var.d = this.a.H0.get();
            de1Var.e = this.a.D0.get();
            de1Var.f = this.a.G0.get();
            de1Var.g = this.a.y0.get();
        }

        @Override // defpackage.tj0
        public final void R0(qj0 qj0Var) {
            this.a.h.getClass();
            qj0Var.i = new sj0();
        }

        @Override // defpackage.g73
        public final void S(SendCommentNewFragment sendCommentNewFragment) {
            sendCommentNewFragment.a = this.a.I0.get();
            this.a.N0.get();
            sendCommentNewFragment.b = this.a.F0.get();
            sendCommentNewFragment.c = this.a.z0.get();
            sendCommentNewFragment.d = this.a.H0.get();
            sendCommentNewFragment.e = this.a.D0.get();
            sendCommentNewFragment.f = this.a.G0.get();
            sendCommentNewFragment.g = this.a.y0.get();
        }

        @Override // defpackage.c10
        public final void S0(w00 w00Var) {
            w00Var.a = this.a.I0.get();
            this.a.N0.get();
            w00Var.b = this.a.F0.get();
            w00Var.c = this.a.z0.get();
            w00Var.d = this.a.H0.get();
            w00Var.e = this.a.D0.get();
            w00Var.f = this.a.G0.get();
            w00Var.g = this.a.y0.get();
            w00Var.p = this.a.y0.get();
        }

        @Override // defpackage.wo
        public final void T(to toVar) {
            toVar.a = this.a.I0.get();
            this.a.N0.get();
            toVar.b = this.a.F0.get();
            toVar.c = this.a.z0.get();
            toVar.d = this.a.H0.get();
            toVar.e = this.a.D0.get();
            toVar.f = this.a.G0.get();
            toVar.g = this.a.y0.get();
            toVar.O = this.a.G0.get();
        }

        @Override // defpackage.mn3
        public final void T0(ln3 ln3Var) {
            ln3Var.a = this.a.I0.get();
            this.a.N0.get();
            ln3Var.b = this.a.F0.get();
            ln3Var.c = this.a.z0.get();
            ln3Var.d = this.a.H0.get();
            ln3Var.e = this.a.D0.get();
            ln3Var.f = this.a.G0.get();
            ln3Var.g = this.a.y0.get();
        }

        @Override // defpackage.gw3
        public final void U(cw3 cw3Var) {
            cw3Var.a = this.a.I0.get();
            this.a.N0.get();
            cw3Var.b = this.a.F0.get();
            cw3Var.c = this.a.z0.get();
            cw3Var.d = this.a.H0.get();
            cw3Var.e = this.a.D0.get();
            cw3Var.f = this.a.G0.get();
            cw3Var.g = this.a.y0.get();
            cw3Var.p = this.a.I0.get();
            cw3Var.q = this.a.m();
        }

        @Override // defpackage.ui3
        public final void U0(ti3 ti3Var) {
            ti3Var.a = this.a.I0.get();
            this.a.N0.get();
            ti3Var.b = this.a.F0.get();
            ti3Var.c = this.a.z0.get();
            ti3Var.d = this.a.H0.get();
            ti3Var.e = this.a.D0.get();
            ti3Var.f = this.a.G0.get();
            ti3Var.g = this.a.y0.get();
            ti3Var.N = new ConnectivityMonitor();
        }

        @Override // defpackage.pn2
        public final void V(on2 on2Var) {
            on2Var.a = this.a.I0.get();
            this.a.N0.get();
            on2Var.b = this.a.F0.get();
            on2Var.c = this.a.z0.get();
            on2Var.d = this.a.H0.get();
            on2Var.e = this.a.D0.get();
            on2Var.f = this.a.G0.get();
            on2Var.g = this.a.y0.get();
        }

        @Override // defpackage.hl2
        public final void V0(ProfilePagerFragment profilePagerFragment) {
            profilePagerFragment.a = this.a.I0.get();
            this.a.N0.get();
            profilePagerFragment.b = this.a.F0.get();
            profilePagerFragment.c = this.a.z0.get();
            profilePagerFragment.d = this.a.H0.get();
            profilePagerFragment.e = this.a.D0.get();
            profilePagerFragment.f = this.a.G0.get();
            profilePagerFragment.g = this.a.y0.get();
        }

        @Override // defpackage.jh3
        public final void W(ih3 ih3Var) {
            ih3Var.a = this.a.I0.get();
            this.a.N0.get();
            ih3Var.b = this.a.F0.get();
            ih3Var.c = this.a.z0.get();
            ih3Var.d = this.a.H0.get();
            ih3Var.e = this.a.D0.get();
            ih3Var.f = this.a.G0.get();
            ih3Var.g = this.a.y0.get();
            ih3Var.s0 = this.a.I0.get();
            ih3Var.t0 = this.a.F0.get();
            ih3Var.u0 = this.a.N0.get();
            ih3Var.v0 = this.a.G0.get();
            ih3Var.w0 = this.a.y0.get();
        }

        @Override // defpackage.ey
        public final void W0(dy dyVar) {
            dyVar.a = this.a.I0.get();
            this.a.N0.get();
            dyVar.b = this.a.F0.get();
            dyVar.c = this.a.z0.get();
            dyVar.d = this.a.H0.get();
            dyVar.e = this.a.D0.get();
            dyVar.f = this.a.G0.get();
            dyVar.g = this.a.y0.get();
        }

        @Override // defpackage.qu2
        public final void X(ju2 ju2Var) {
            this.a.g.getClass();
            ju2Var.f = new ru2();
        }

        @Override // defpackage.uh2
        public final void Y(oh2 oh2Var) {
            this.a.j.getClass();
            oh2Var.z = new vh2();
        }

        @Override // defpackage.cl1
        public final void Z(bl1 bl1Var) {
            bl1Var.a = this.a.I0.get();
            this.a.N0.get();
            bl1Var.b = this.a.F0.get();
            bl1Var.c = this.a.z0.get();
            bl1Var.d = this.a.H0.get();
            bl1Var.e = this.a.D0.get();
            bl1Var.f = this.a.G0.get();
            bl1Var.g = this.a.y0.get();
            this.a.I0.get();
        }

        @Override // aj0.b
        public final aj0.c a() {
            return this.b.a();
        }

        @Override // defpackage.sg2
        public final void a0() {
        }

        @Override // defpackage.o52
        public final void b() {
        }

        @Override // defpackage.j53
        public final void b0(i53 i53Var) {
            i53Var.n = this.a.I0.get();
        }

        @Override // defpackage.h10
        public final void c(g10 g10Var) {
            g10Var.a = this.a.I0.get();
            this.a.N0.get();
            g10Var.b = this.a.F0.get();
            g10Var.c = this.a.z0.get();
            g10Var.d = this.a.H0.get();
            g10Var.e = this.a.D0.get();
            g10Var.f = this.a.G0.get();
            g10Var.g = this.a.y0.get();
        }

        @Override // defpackage.v63
        public final void c0(u63 u63Var) {
            u63Var.a = this.a.I0.get();
            this.a.N0.get();
            u63Var.b = this.a.F0.get();
            u63Var.c = this.a.z0.get();
            u63Var.d = this.a.H0.get();
            u63Var.e = this.a.D0.get();
            u63Var.f = this.a.G0.get();
            u63Var.g = this.a.y0.get();
        }

        @Override // defpackage.nz
        public final void d(ChangeUsernameDialogFragment changeUsernameDialogFragment) {
            changeUsernameDialogFragment.i = this.a.I0.get();
            changeUsernameDialogFragment.j = this.a.y0.get();
        }

        @Override // defpackage.d60
        public final void d0(c60 c60Var) {
            c60Var.a = this.a.I0.get();
            this.a.N0.get();
            c60Var.b = this.a.F0.get();
            c60Var.c = this.a.z0.get();
            c60Var.d = this.a.H0.get();
            c60Var.e = this.a.D0.get();
            c60Var.f = this.a.G0.get();
            c60Var.g = this.a.y0.get();
        }

        @Override // defpackage.bs1
        public final void e(as1 as1Var) {
            as1Var.a = this.a.I0.get();
            this.a.N0.get();
            as1Var.b = this.a.F0.get();
            as1Var.c = this.a.z0.get();
            as1Var.d = this.a.H0.get();
            as1Var.e = this.a.D0.get();
            as1Var.f = this.a.G0.get();
            as1Var.g = this.a.y0.get();
            as1Var.s0 = this.a.I0.get();
            as1Var.t0 = this.a.F0.get();
            as1Var.u0 = this.a.N0.get();
            as1Var.v0 = this.a.G0.get();
            as1Var.w0 = this.a.y0.get();
            as1Var.B0 = this.a.z0.get();
            as1Var.C0 = this.a.O0.get();
        }

        @Override // defpackage.lw1
        public final void e0(LoginFragment loginFragment) {
            loginFragment.a = this.a.G0.get();
        }

        @Override // defpackage.ri2
        public final void f(ii2 ii2Var) {
            this.a.k.getClass();
            ii2Var.z = new ti2();
            this.a.k.getClass();
            ii2Var.A = new je0();
            this.a.k.getClass();
            ii2Var.B = new yi2();
        }

        @Override // defpackage.er1
        public final void f0(xq1.h hVar) {
            hVar.p = this.a.I0.get();
            hVar.q = this.a.F0.get();
            hVar.r = this.a.N0.get();
        }

        @Override // defpackage.st3
        public final void g() {
        }

        @Override // defpackage.sw0
        public final void g0(qw0 qw0Var) {
            qw0Var.a = this.a.I0.get();
            this.a.N0.get();
            qw0Var.b = this.a.F0.get();
            qw0Var.c = this.a.z0.get();
            qw0Var.d = this.a.H0.get();
            qw0Var.e = this.a.D0.get();
            qw0Var.f = this.a.G0.get();
            qw0Var.g = this.a.y0.get();
        }

        @Override // defpackage.mk0
        public final void h(jk0 jk0Var) {
            this.a.i.getClass();
            jk0Var.k = new lk0();
        }

        @Override // defpackage.ik0
        public final void h0(gk0 gk0Var) {
            gk0Var.p = this.a.I0.get();
            gk0Var.q = this.a.F0.get();
            gk0Var.r = this.a.z0.get();
            gk0Var.s = this.a.o();
            this.a.G0.get();
            gk0Var.y = this.a.y0.get();
        }

        @Override // defpackage.mp0
        public final void i(lp0 lp0Var) {
            lp0Var.r = this.a.I0.get();
        }

        @Override // defpackage.jd2
        public final void i0(OtpFragment otpFragment) {
            otpFragment.a = this.a.G0.get();
        }

        @Override // defpackage.dh3
        public final void j(ch3 ch3Var) {
            ch3Var.a = this.a.I0.get();
            this.a.N0.get();
            ch3Var.b = this.a.F0.get();
            ch3Var.c = this.a.z0.get();
            ch3Var.d = this.a.H0.get();
            ch3Var.e = this.a.D0.get();
            ch3Var.f = this.a.G0.get();
            ch3Var.g = this.a.y0.get();
            ch3Var.O = this.a.G0.get();
        }

        @Override // defpackage.gs2
        public final void j0(fs2 fs2Var) {
            fs2Var.p = this.a.I0.get();
            fs2Var.q = this.a.F0.get();
            fs2Var.r = this.a.z0.get();
            fs2Var.s = this.a.o();
            this.a.G0.get();
            fs2Var.y = this.a.y0.get();
            fs2Var.P = this.a.G0.get();
        }

        @Override // defpackage.vo0
        public final void k() {
        }

        @Override // defpackage.l10
        public final void k0() {
        }

        @Override // defpackage.az
        public final void l(zy zyVar) {
            zyVar.p = this.a.H0.get();
        }

        @Override // defpackage.jr3
        public final void l0(hr3 hr3Var) {
            hr3Var.q = this.a.I0.get();
            hr3Var.r = this.a.z0.get();
            hr3Var.s = this.a.N0.get();
        }

        @Override // defpackage.cr
        public final void m() {
        }

        @Override // defpackage.xf2
        public final void m0() {
        }

        @Override // defpackage.h40
        public final void n() {
        }

        @Override // defpackage.mt2
        public final void n0(lt2 lt2Var) {
            lt2Var.i = this.a.R0.get();
        }

        @Override // defpackage.jw3
        public final void o() {
        }

        @Override // defpackage.c
        public final void o0(AboutUsFragment aboutUsFragment) {
            aboutUsFragment.a = this.a.I0.get();
            this.a.N0.get();
            aboutUsFragment.b = this.a.F0.get();
            aboutUsFragment.c = this.a.z0.get();
            aboutUsFragment.d = this.a.H0.get();
            aboutUsFragment.e = this.a.D0.get();
            aboutUsFragment.f = this.a.G0.get();
            aboutUsFragment.g = this.a.y0.get();
        }

        @Override // defpackage.ez2
        public final void p(dz2 dz2Var) {
            dz2Var.a = this.a.I0.get();
            this.a.N0.get();
            dz2Var.b = this.a.F0.get();
            dz2Var.c = this.a.z0.get();
            dz2Var.d = this.a.H0.get();
            dz2Var.e = this.a.D0.get();
            dz2Var.f = this.a.G0.get();
            dz2Var.g = this.a.y0.get();
            this.a.I0.get();
            dz2Var.p = this.a.y0.get();
        }

        @Override // defpackage.m13
        public final void p0(l13 l13Var) {
            l13Var.a = this.a.I0.get();
            this.a.N0.get();
            l13Var.b = this.a.F0.get();
            l13Var.c = this.a.z0.get();
            l13Var.d = this.a.H0.get();
            l13Var.e = this.a.D0.get();
            l13Var.f = this.a.G0.get();
            l13Var.g = this.a.y0.get();
            l13Var.s0 = this.a.I0.get();
            l13Var.t0 = this.a.F0.get();
            l13Var.u0 = this.a.N0.get();
            l13Var.v0 = this.a.G0.get();
            l13Var.w0 = this.a.y0.get();
        }

        @Override // defpackage.tb0
        public final void q(qb0 qb0Var) {
            qb0Var.l = this.a.I0.get();
        }

        @Override // defpackage.ih2
        public final void q0() {
        }

        @Override // defpackage.uj3
        public final void r(tj3 tj3Var) {
            tj3Var.a = this.a.I0.get();
            this.a.N0.get();
            tj3Var.b = this.a.F0.get();
            tj3Var.c = this.a.z0.get();
            tj3Var.d = this.a.H0.get();
            tj3Var.e = this.a.D0.get();
            tj3Var.f = this.a.G0.get();
            tj3Var.g = this.a.y0.get();
        }

        @Override // defpackage.qp
        public final void r0(pp ppVar) {
            ppVar.a = this.a.I0.get();
            this.a.N0.get();
            ppVar.b = this.a.F0.get();
            ppVar.c = this.a.z0.get();
            ppVar.d = this.a.H0.get();
            ppVar.e = this.a.D0.get();
            ppVar.f = this.a.G0.get();
            ppVar.g = this.a.y0.get();
        }

        @Override // defpackage.hz
        public final void s(ChangePasswordFragment changePasswordFragment) {
            changePasswordFragment.a = this.a.G0.get();
        }

        @Override // defpackage.gj2
        public final void s0() {
        }

        @Override // defpackage.pa3
        public final void t() {
        }

        @Override // defpackage.il
        public final void t0() {
        }

        @Override // defpackage.jr0
        public final void u(ir0 ir0Var) {
            ir0Var.s = this.a.I0.get();
        }

        @Override // defpackage.q73
        public final void u0() {
        }

        @Override // defpackage.d1
        public final void v(v0 v0Var) {
            v0Var.a = this.a.I0.get();
            this.a.N0.get();
            v0Var.b = this.a.F0.get();
            v0Var.c = this.a.z0.get();
            v0Var.d = this.a.H0.get();
            v0Var.e = this.a.D0.get();
            v0Var.f = this.a.G0.get();
            v0Var.g = this.a.y0.get();
        }

        @Override // defpackage.k4
        public final void v0(AddPhoneDialogFragment addPhoneDialogFragment) {
            addPhoneDialogFragment.i = this.a.I0.get();
            addPhoneDialogFragment.j = this.a.y0.get();
        }

        @Override // defpackage.is3
        public final void w() {
        }

        @Override // defpackage.m20
        public final void w0() {
        }

        @Override // defpackage.gs1
        public final void x(es1 es1Var) {
            es1Var.a = this.a.I0.get();
            this.a.N0.get();
            es1Var.b = this.a.F0.get();
            es1Var.c = this.a.z0.get();
            es1Var.d = this.a.H0.get();
            es1Var.e = this.a.D0.get();
            es1Var.f = this.a.G0.get();
            es1Var.g = this.a.y0.get();
            es1Var.s0 = this.a.I0.get();
            es1Var.t0 = this.a.F0.get();
            es1Var.u0 = this.a.N0.get();
            es1Var.v0 = this.a.G0.get();
            es1Var.w0 = this.a.y0.get();
        }

        @Override // defpackage.fp
        public final void x0(BookMarksFragment bookMarksFragment) {
            bookMarksFragment.f = this.a.I0.get();
        }

        @Override // defpackage.pk1
        public final void y(nk1 nk1Var) {
            nk1Var.a = this.a.I0.get();
            this.a.N0.get();
            nk1Var.b = this.a.F0.get();
            nk1Var.c = this.a.z0.get();
            nk1Var.d = this.a.H0.get();
            nk1Var.e = this.a.D0.get();
            nk1Var.f = this.a.G0.get();
            nk1Var.g = this.a.y0.get();
            this.a.I0.get();
        }

        @Override // defpackage.r10
        public final void y0(q10 q10Var) {
            q10Var.g = this.a.y0.get();
        }

        @Override // defpackage.lw3
        public final void z(kw3 kw3Var) {
            kw3Var.a = this.a.I0.get();
            this.a.N0.get();
            kw3Var.b = this.a.F0.get();
            kw3Var.c = this.a.z0.get();
            kw3Var.d = this.a.H0.get();
            kw3Var.e = this.a.D0.get();
            kw3Var.f = this.a.G0.get();
            kw3Var.g = this.a.y0.get();
        }

        @Override // defpackage.ik1
        public final void z0(hk1 hk1Var) {
            hk1Var.a = this.a.I0.get();
            this.a.N0.get();
            hk1Var.b = this.a.F0.get();
            hk1Var.c = this.a.z0.get();
            hk1Var.d = this.a.H0.get();
            hk1Var.e = this.a.D0.get();
            hk1Var.f = this.a.G0.get();
            hk1Var.g = this.a.y0.get();
            this.a.I0.get();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class h implements q83 {
        public final j a;

        public h(j jVar) {
            this.a = jVar;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class i extends j62 {
        public final j a;

        public i(j jVar) {
            this.a = jVar;
        }

        @Override // defpackage.yt2
        public final void a(RegistrationIntentService registrationIntentService) {
            registrationIntentService.d = this.a.D0.get();
        }

        @Override // defpackage.fu2
        public final void b(ReminderAlarmService reminderAlarmService) {
            j jVar = this.a;
            fm1 fm1Var = jVar.f;
            Application applicationA = sc.a(jVar.d);
            fm1Var.getClass();
            reminderAlarmService.d = new s4(applicationA);
            reminderAlarmService.e = this.a.o();
        }

        @Override // defpackage.nk3
        public final void c(TextWidgetService textWidgetService) {
            textWidgetService.d = this.a.I0.get();
            textWidgetService.e = this.a.F0.get();
            textWidgetService.f = this.a.G0.get();
        }

        @Override // defpackage.s62
        public final void d(MyGcmListenerService myGcmListenerService) {
            myGcmListenerService.d = this.a.D0.get();
        }

        @Override // defpackage.of
        public final void e(AudioPlayerService audioPlayerService) {
            audioPlayerService.d = this.a.N0.get();
            audioPlayerService.e = this.a.z0.get();
            audioPlayerService.f = this.a.I0.get();
            audioPlayerService.g = this.a.o();
            this.a.F0.get();
            audioPlayerService.h = this.a.D0.get();
            j jVar = this.a;
            h61 h61Var = jVar.l;
            Application applicationA = sc.a(jVar.d);
            h61Var.getClass();
            audioPlayerService.i = new nt(applicationA);
            this.a.l.getClass();
            audioPlayerService.j = new vs3();
            audioPlayerService.k = this.a.y0.get();
        }
    }

    public static final class j extends k62 {
        public ul2<cj0> C0;
        public ul2<kx3> D0;
        public ul2<Object> E0;
        public ul2<om> F0;
        public ul2<pk2> G0;
        public ul2<xx2> H0;
        public ul2<oi3> I0;
        public ul2<Object> J0;
        public ul2<Object> K0;
        public ul2<Object> L0;
        public ul2<o62> M0;
        public ul2<rm0> N0;
        public ul2<ps1> O0;
        public ul2<f1> P0;
        public ul2<e1> Q0;
        public ul2<pt2> R0;
        public ul2<hy2> S0;
        public ul2<g53> T0;
        public ul2<r82> U0;
        public final h61 a;
        public final da b;
        public final defpackage.l c;
        public final qc d;
        public final xv2 e;
        public final fm1 f;
        public final lu g;
        public final h61 h;
        public final nu i;
        public final t81 j;
        public final by2 k;
        public final h61 l;
        public final j m = this;
        public ul2<c72> n = wc0.c(this, 1);
        public ul2<String> o = wc0.c(this, 7);
        public ul2<KeyStore> p = wc0.c(this, 6);
        public ul2<X509TrustManager> q = wc0.c(this, 5);
        public ul2<SSLSocketFactory> r = wc0.c(this, 8);
        public ul2<Boolean> s = wc0.c(this, 9);
        public ul2<Long> t = wc0.c(this, 10);
        public ul2<Long> u = wc0.c(this, 11);
        public ul2<Long> v = wc0.c(this, 12);
        public ul2<Long> w = wc0.c(this, 13);
        public ul2<Long> x = wc0.c(this, 14);
        public ul2<qb2> y = wc0.c(this, 4);
        public ul2<i03> z = wc0.c(this, 15);
        public ul2<a81> A = wc0.c(this, 16);
        public ul2<hy2> B = wc0.c(this, 3);
        public ul2<ip> C = wc0.c(this, 2);
        public ul2<hy2> D = wc0.c(this, 18);
        public ul2<u10> E = wc0.c(this, 17);
        public ul2<hy2> F = wc0.c(this, 20);
        public ul2<la0> G = wc0.c(this, 19);
        public ul2<hy2> H = wc0.c(this, 22);
        public ul2<p91> I = wc0.c(this, 21);
        public ul2<hy2> J = wc0.c(this, 24);
        public ul2<ge1> K = wc0.c(this, 23);
        public ul2<hy2> L = wc0.c(this, 26);
        public ul2<ms1> M = wc0.c(this, 25);
        public ul2<hy2> N = wc0.c(this, 28);
        public ul2<vc2> O = wc0.c(this, 27);
        public ul2<nj1> P = wc0.c(this, 32);
        public ul2<qb2> Q = wc0.c(this, 31);
        public ul2<hy2> R = wc0.c(this, 30);
        public ul2<vf2> S = wc0.c(this, 29);
        public ul2<hy2> T = wc0.c(this, 34);
        public ul2<ek2> U = wc0.c(this, 33);
        public ul2<hy2> V = wc0.c(this, 36);
        public ul2<pw1> W = wc0.c(this, 35);
        public ul2<hy2> X = wc0.c(this, 38);
        public ul2<rn2> Y = wc0.c(this, 37);
        public ul2<hy2> Z = wc0.c(this, 40);
        public ul2<my2> a0 = wc0.c(this, 39);
        public ul2<hy2> b0 = wc0.c(this, 42);
        public ul2<qi3> c0 = wc0.c(this, 41);
        public ul2<hy2> d0 = wc0.c(this, 44);
        public ul2<wm3> e0 = wc0.c(this, 43);
        public ul2<hy2> f0 = wc0.c(this, 46);
        public ul2<pr1> g0 = wc0.c(this, 45);
        public ul2<hy2> h0 = wc0.c(this, 48);
        public ul2<ua3> i0 = wc0.c(this, 47);
        public ul2<hy2> j0 = wc0.c(this, 50);
        public ul2<ll1> k0 = wc0.c(this, 49);
        public ul2<hy2> l0 = wc0.c(this, 52);
        public ul2<ph1> m0 = wc0.c(this, 51);
        public ul2<hy2> n0 = wc0.c(this, 54);
        public ul2<nq2> o0 = wc0.c(this, 53);
        public ul2<hy2> p0 = wc0.c(this, 56);
        public ul2<jh> q0 = wc0.c(this, 55);
        public ul2<hy2> r0 = wc0.c(this, 58);
        public ul2<jl2> s0 = wc0.c(this, 57);
        public ul2<hy2> t0 = wc0.c(this, 60);
        public ul2<a33> u0 = wc0.c(this, 59);
        public ul2<hy2> v0 = wc0.c(this, 62);
        public ul2<os2> w0 = wc0.c(this, 61);
        public ul2<Object> x0 = pb3.a(new a(this, 0));
        public ul2<rt0> y0 = wc0.c(this, 66);
        public ul2<g60> z0 = wc0.c(this, 65);
        public ul2<rx2> A0 = wc0.c(this, 64);
        public ul2<dr2> B0 = wc0.c(this, 67);

        /* JADX INFO: loaded from: classes2.dex */
        public static final class a<T> implements ul2<T> {
            public final j a;
            public final int b;

            /* JADX INFO: renamed from: vc0$j$a$a, reason: collision with other inner class name */
            public class C0196a implements WorkerAssistedFactory {
                public C0196a() {
                }

                @Override // androidx.hilt.work.WorkerAssistedFactory
                public final ListenableWorker create(Context context, WorkerParameters workerParameters) {
                    j jVar = a.this.a;
                    AddOfflineReminderWorker addOfflineReminderWorker = new AddOfflineReminderWorker(context, workerParameters);
                    addOfflineReminderWorker.c = jVar.m();
                    return addOfflineReminderWorker;
                }
            }

            public class b implements WorkerAssistedFactory {
                public b() {
                }

                @Override // androidx.hilt.work.WorkerAssistedFactory
                public final ListenableWorker create(Context context, WorkerParameters workerParameters) {
                    j jVar = a.this.a;
                    HighlightPullWorker highlightPullWorker = new HighlightPullWorker(context, workerParameters);
                    highlightPullWorker.c = jVar.n();
                    highlightPullWorker.d = jVar.o();
                    highlightPullWorker.e = jVar.z0.get();
                    highlightPullWorker.f = jVar.D0.get();
                    return highlightPullWorker;
                }
            }

            public class c implements WorkerAssistedFactory {
                public c() {
                }

                @Override // androidx.hilt.work.WorkerAssistedFactory
                public final ListenableWorker create(Context context, WorkerParameters workerParameters) {
                    j jVar = a.this.a;
                    KeepUpdateWorker keepUpdateWorker = new KeepUpdateWorker(context, workerParameters);
                    keepUpdateWorker.c = jVar.I0.get();
                    keepUpdateWorker.d = jVar.z0.get();
                    return keepUpdateWorker;
                }
            }

            public class d implements WorkerAssistedFactory {
                public d() {
                }

                @Override // androidx.hilt.work.WorkerAssistedFactory
                public final ListenableWorker create(Context context, WorkerParameters workerParameters) {
                    j jVar = a.this.a;
                    RefreshBookLinksWorker refreshBookLinksWorker = new RefreshBookLinksWorker(context, workerParameters);
                    refreshBookLinksWorker.c = jVar.I0.get();
                    refreshBookLinksWorker.d = jVar.H0.get();
                    return refreshBookLinksWorker;
                }
            }

            public class e implements WorkerAssistedFactory {
                public e() {
                }

                @Override // androidx.hilt.work.WorkerAssistedFactory
                public final ListenableWorker create(Context context, WorkerParameters workerParameters) {
                    j jVar = a.this.a;
                    SyncLibraryWorkManager syncLibraryWorkManager = new SyncLibraryWorkManager(context, workerParameters);
                    syncLibraryWorkManager.b = jVar.y0.get();
                    Context context2 = jVar.d.a;
                    ic.e(context2);
                    syncLibraryWorkManager.c = new vh0(new sh0(context2, jVar.A0.get(), jVar.i0.get(), new fm1()), new qh0(new fm1(), new oh0(new th0(), new bj0(), new kh0())));
                    syncLibraryWorkManager.d = jVar.z0.get();
                    syncLibraryWorkManager.e = jVar.F0.get();
                    return syncLibraryWorkManager;
                }
            }

            public a(j jVar, int i) {
                this.a = jVar;
                this.b = i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, xv2] */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14 */
            /* JADX WARN: Type inference failed for: r2v15 */
            /* JADX WARN: Type inference failed for: r2v16 */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v20, types: [java.security.KeyStore] */
            /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r4v164 */
            /* JADX WARN: Type inference failed for: r4v165 */
            /* JADX WARN: Type inference failed for: r4v166 */
            /* JADX WARN: Type inference failed for: r4v167 */
            /* JADX WARN: Type inference failed for: r4v168 */
            /* JADX WARN: Type inference failed for: r4v169 */
            /* JADX WARN: Type inference failed for: r4v18 */
            /* JADX WARN: Type inference failed for: r4v19, types: [java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r4v21 */
            /* JADX WARN: Type inference failed for: r4v28 */
            @Override // defpackage.ul2
            public final T get() throws Throwable {
                InputStream inputStreamOpenRawResource;
                InputStream inputStream;
                T t = (T) 30000L;
                ?? r4 = "keyStore";
                switch (this.b) {
                    case 0:
                        return (T) new C0196a();
                    case 1:
                        this.a.a.getClass();
                        return (T) new c72();
                    case 2:
                        j jVar = this.a;
                        return (T) ((ip) rc.a(jVar.b, jVar.B.get(), "retrofit", ip.class, "retrofit.create(BookService::class.java)"));
                    case 3:
                        j jVar2 = this.a;
                        defpackage.l lVar = jVar2.c;
                        qb2 qb2Var = jVar2.y.get();
                        i03 i03Var = this.a.z.get();
                        a81 a81Var = this.a.A.get();
                        ApiUrl apiUrlL = j.l(this.a);
                        lVar.getClass();
                        kb.f(qb2Var, "client");
                        kb.f(i03Var, "rxConverter");
                        kb.f(a81Var, "gson");
                        hy2.b bVar = new hy2.b();
                        bVar.c(apiUrlL.getBookBase() + '/');
                        bVar.a(i03Var);
                        return (T) gr.b(bVar, a81Var, qb2Var);
                    case 4:
                        j jVar3 = this.a;
                        h61 h61Var = jVar3.a;
                        sc.a(jVar3.d);
                        c72 c72Var = this.a.n.get();
                        X509TrustManager x509TrustManager = this.a.q.get();
                        SSLSocketFactory sSLSocketFactory = this.a.r.get();
                        boolean zBooleanValue = this.a.s.get().booleanValue();
                        long jLongValue = this.a.t.get().longValue();
                        long jLongValue2 = this.a.u.get().longValue();
                        long jLongValue3 = this.a.v.get().longValue();
                        this.a.w.get().longValue();
                        this.a.x.get().longValue();
                        h61Var.getClass();
                        kb.f(c72Var, "interceptor");
                        kb.f(x509TrustManager, "trustManager");
                        kb.f(sSLSocketFactory, "socketFactory");
                        SSLContext sSLContext = SSLContext.getInstance("SSL");
                        sSLContext.init(null, new TrustManager[]{x509TrustManager}, new SecureRandom());
                        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                        qb2.b bVar2 = new qb2.b(new qb2());
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        bVar2.x = ps3.d(jLongValue);
                        bVar2.y = ps3.d(jLongValue);
                        bVar2.z = ps3.d(jLongValue2);
                        bVar2.b(jLongValue3);
                        bVar2.n = new HostnameVerifier() { // from class: p8
                            @Override // javax.net.ssl.HostnameVerifier
                            public final boolean verify(String str, SSLSession sSLSession) {
                                return true;
                            }
                        };
                        bVar2.c(socketFactory, x509TrustManager);
                        bVar2.a(c72Var);
                        if (zBooleanValue) {
                            of1 of1Var = new of1();
                            of1Var.c = 4;
                            bVar2.a(of1Var);
                        }
                        return (T) new qb2(bVar2);
                    case 5:
                        j jVar4 = this.a;
                        h61 h61Var2 = jVar4.a;
                        KeyStore keyStore = jVar4.p.get();
                        h61Var2.getClass();
                        kb.f(keyStore, "keyStore");
                        try {
                            return (T) new r8(keyStore);
                        } catch (Exception e2) {
                            throw new RuntimeException(e2);
                        }
                    case 6:
                        j jVar5 = this.a;
                        ?? r2 = jVar5.e;
                        Application applicationA = sc.a(jVar5.d);
                        String str = this.a.o.get();
                        r2.getClass();
                        try {
                            try {
                                try {
                                    r2 = (T) KeyStore.getInstance(KeyStore.getDefaultType());
                                } catch (KeyStoreException e3) {
                                    e = e3;
                                    e.printStackTrace();
                                    ic.e((Object) r2);
                                    return (T) r2;
                                }
                            } catch (KeyStoreException e4) {
                                e = e4;
                                r2 = 0;
                                e.printStackTrace();
                                ic.e((Object) r2);
                                return (T) r2;
                            }
                            break;
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            inputStreamOpenRawResource = applicationA.getResources().openRawResource(R.raw.taaghche_keystore);
                            try {
                                r2.load(inputStreamOpenRawResource, str.toCharArray());
                                inputStream = inputStreamOpenRawResource;
                                r4 = inputStreamOpenRawResource;
                            } catch (IOException e5) {
                                e = e5;
                                e.printStackTrace();
                                r4 = inputStreamOpenRawResource;
                                if (inputStreamOpenRawResource != null) {
                                    inputStream = inputStreamOpenRawResource;
                                }
                                ic.e((Object) r2);
                                return (T) r2;
                            } catch (NoSuchAlgorithmException e6) {
                                e = e6;
                                e.printStackTrace();
                                r4 = inputStreamOpenRawResource;
                                if (inputStreamOpenRawResource != null) {
                                    inputStream = inputStreamOpenRawResource;
                                }
                                ic.e((Object) r2);
                                return (T) r2;
                            } catch (CertificateException e7) {
                                e = e7;
                                e.printStackTrace();
                                inputStream = inputStreamOpenRawResource;
                                r4 = inputStreamOpenRawResource;
                                if (inputStreamOpenRawResource != null) {
                                }
                                ic.e((Object) r2);
                                return (T) r2;
                            }
                            break;
                        } catch (IOException e8) {
                            e = e8;
                            inputStreamOpenRawResource = null;
                        } catch (NoSuchAlgorithmException e9) {
                            e = e9;
                            inputStreamOpenRawResource = null;
                        } catch (CertificateException e10) {
                            e = e10;
                            inputStreamOpenRawResource = null;
                        } catch (Throwable th2) {
                            th = th2;
                            r4 = 0;
                            Throwable th3 = th;
                            if (r4 == 0) {
                                throw th3;
                            }
                            try {
                                r4.close();
                                throw th3;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                                throw th3;
                            }
                        }
                        if (inputStreamOpenRawResource != null) {
                            try {
                                inputStream.close();
                                r4 = inputStream;
                            } catch (IOException e12) {
                                e12.printStackTrace();
                                r4 = inputStream;
                            }
                            break;
                        }
                        ic.e((Object) r2);
                        return (T) r2;
                    case 7:
                        this.a.a.getClass();
                        return "123456";
                    case 8:
                        j jVar6 = this.a;
                        h61 h61Var3 = jVar6.a;
                        KeyStore keyStore2 = jVar6.p.get();
                        h61Var3.getClass();
                        kb.f(keyStore2, "keyStore");
                        try {
                            TrustManager[] trustManagerArr = {new q8(keyStore2)};
                            SSLContext sSLContext2 = SSLContext.getInstance("SSL");
                            sSLContext2.init(null, trustManagerArr, new SecureRandom());
                            T t2 = (T) sSLContext2.getSocketFactory();
                            kb.e(t2, "sslSocketFactory");
                            return t2;
                        } catch (Exception e13) {
                            throw new RuntimeException(e13);
                        }
                    case 9:
                        this.a.a.getClass();
                        return (T) Boolean.FALSE;
                    case 10:
                        this.a.a.getClass();
                        return t;
                    case 11:
                        this.a.a.getClass();
                        return t;
                    case 12:
                        this.a.a.getClass();
                        return t;
                    case 13:
                        this.a.a.getClass();
                        return (T) 10485760L;
                    case 14:
                        this.a.a.getClass();
                        return (T) 104857600L;
                    case 15:
                        this.a.a.getClass();
                        return (T) new i03();
                    case 16:
                        this.a.a.getClass();
                        return (T) new a81(new y71());
                    case 17:
                        j jVar7 = this.a;
                        return (T) ((u10) rc.a(jVar7.b, jVar7.D.get(), "retrofit", u10.class, "retrofit.create(CheckInService::class.java)"));
                    case 18:
                        j jVar8 = this.a;
                        defpackage.l lVar2 = jVar8.c;
                        qb2 qb2Var2 = jVar8.y.get();
                        i03 i03Var2 = this.a.z.get();
                        a81 a81Var2 = this.a.A.get();
                        j.l(this.a);
                        lVar2.getClass();
                        kb.f(qb2Var2, "client");
                        kb.f(i03Var2, "rxConverter");
                        kb.f(a81Var2, "gson");
                        hy2.b bVar3 = new hy2.b();
                        bVar3.c("https://api.taaghche.ir/mybook/checkin/");
                        bVar3.a(i03Var2);
                        bVar3.b(a81Var2);
                        bVar3.e(qb2Var2);
                        return (T) bVar3.d();
                    case 19:
                        j jVar9 = this.a;
                        return (T) ((la0) rc.a(jVar9.b, jVar9.F.get(), "retrofit", la0.class, "retrofit.create(CoreService::class.java)"));
                    case 20:
                        j jVar10 = this.a;
                        defpackage.l lVar3 = jVar10.c;
                        qb2 qb2Var3 = jVar10.y.get();
                        i03 i03Var3 = this.a.z.get();
                        a81 a81Var3 = this.a.A.get();
                        j.l(this.a);
                        lVar3.getClass();
                        kb.f(qb2Var3, "client");
                        kb.f(i03Var3, "rxConverter");
                        kb.f(a81Var3, "gson");
                        hy2.b bVar4 = new hy2.b();
                        bVar4.c("https://base.taaghche.com/v2/config/");
                        bVar4.a(i03Var3);
                        bVar4.b(a81Var3);
                        bVar4.e(qb2Var3);
                        return (T) bVar4.d();
                    case 21:
                        j jVar11 = this.a;
                        return (T) ((p91) rc.a(jVar11.b, jVar11.H.get(), "retrofit", p91.class, "retrofit.create(HighlightService::class.java)"));
                    case 22:
                        j jVar12 = this.a;
                        defpackage.l lVar4 = jVar12.c;
                        qb2 qb2Var4 = jVar12.y.get();
                        i03 i03Var4 = this.a.z.get();
                        a81 a81Var4 = this.a.A.get();
                        ApiUrl apiUrlL2 = j.l(this.a);
                        lVar4.getClass();
                        kb.f(qb2Var4, "client");
                        kb.f(i03Var4, "rxConverter");
                        kb.f(a81Var4, "gson");
                        hy2.b bVar5 = new hy2.b();
                        bVar5.c(apiUrlL2.getHighlightBase() + '/');
                        bVar5.a(i03Var4);
                        return (T) gr.b(bVar5, a81Var4, qb2Var4);
                    case 23:
                        j jVar13 = this.a;
                        return (T) ((ge1) rc.a(jVar13.b, jVar13.J.get(), "retrofit", ge1.class, "retrofit.create(HotPhraseService::class.java)"));
                    case 24:
                        j jVar14 = this.a;
                        defpackage.l lVar5 = jVar14.c;
                        qb2 qb2Var5 = jVar14.y.get();
                        i03 i03Var5 = this.a.z.get();
                        a81 a81Var5 = this.a.A.get();
                        ApiUrl apiUrlL3 = j.l(this.a);
                        lVar5.getClass();
                        kb.f(qb2Var5, "client");
                        kb.f(i03Var5, "rxConverter");
                        kb.f(a81Var5, "gson");
                        hy2.b bVar6 = new hy2.b();
                        bVar6.c(apiUrlL3.getHotPhraseBase() + '/');
                        bVar6.a(i03Var5);
                        return (T) gr.b(bVar6, a81Var5, qb2Var5);
                    case 25:
                        j jVar15 = this.a;
                        return (T) ((ms1) rc.a(jVar15.b, jVar15.L.get(), "retrofit", ms1.class, "retrofit.create(LibraryService::class.java)"));
                    case 26:
                        j jVar16 = this.a;
                        defpackage.l lVar6 = jVar16.c;
                        qb2 qb2Var6 = jVar16.y.get();
                        i03 i03Var6 = this.a.z.get();
                        a81 a81Var6 = this.a.A.get();
                        ApiUrl apiUrlL4 = j.l(this.a);
                        lVar6.getClass();
                        kb.f(qb2Var6, "client");
                        kb.f(i03Var6, "rxConverter");
                        kb.f(a81Var6, "gson");
                        hy2.b bVar7 = new hy2.b();
                        bVar7.c(apiUrlL4.getLibraryBase() + '/');
                        bVar7.a(i03Var6);
                        return (T) gr.b(bVar7, a81Var6, qb2Var6);
                    case 27:
                        j jVar17 = this.a;
                        return (T) ((vc2) rc.a(jVar17.b, jVar17.N.get(), "retrofit", vc2.class, "retrofit.create(OrderService::class.java)"));
                    case 28:
                        j jVar18 = this.a;
                        defpackage.l lVar7 = jVar18.c;
                        qb2 qb2Var7 = jVar18.y.get();
                        i03 i03Var7 = this.a.z.get();
                        a81 a81Var7 = this.a.A.get();
                        ApiUrl apiUrlL5 = j.l(this.a);
                        lVar7.getClass();
                        kb.f(qb2Var7, "client");
                        kb.f(i03Var7, "rxConverter");
                        kb.f(a81Var7, "gson");
                        hy2.b bVar8 = new hy2.b();
                        bVar8.c(apiUrlL5.getOrderBase() + '/');
                        bVar8.a(i03Var7);
                        return (T) gr.b(bVar8, a81Var7, qb2Var7);
                    case 29:
                        j jVar19 = this.a;
                        return (T) ((vf2) rc.a(jVar19.b, jVar19.R.get(), "retrofit", vf2.class, "retrofit.create(PayService::class.java)"));
                    case 30:
                        j jVar20 = this.a;
                        defpackage.l lVar8 = jVar20.c;
                        qb2 qb2Var8 = jVar20.Q.get();
                        i03 i03Var8 = this.a.z.get();
                        a81 a81Var8 = this.a.A.get();
                        c72 c72Var2 = this.a.n.get();
                        lVar8.getClass();
                        kb.f(qb2Var8, "client");
                        kb.f(i03Var8, "rxConverter");
                        kb.f(a81Var8, "gson");
                        kb.f(c72Var2, "interceptor");
                        hy2.b bVar9 = new hy2.b();
                        bVar9.c(c72Var2.f + '/');
                        bVar9.a(i03Var8);
                        return (T) gr.b(bVar9, a81Var8, qb2Var8);
                    case 31:
                        j jVar21 = this.a;
                        h61 h61Var4 = jVar21.a;
                        nj1 nj1Var = jVar21.P.get();
                        X509TrustManager x509TrustManager2 = this.a.q.get();
                        SSLSocketFactory sSLSocketFactory2 = this.a.r.get();
                        boolean zBooleanValue2 = this.a.s.get().booleanValue();
                        long jLongValue4 = this.a.t.get().longValue();
                        long jLongValue5 = this.a.u.get().longValue();
                        long jLongValue6 = this.a.v.get().longValue();
                        h61Var4.getClass();
                        kb.f(nj1Var, "interceptor");
                        kb.f(x509TrustManager2, "trustManager");
                        kb.f(sSLSocketFactory2, "socketFactory");
                        SSLContext sSLContext3 = SSLContext.getInstance("SSL");
                        sSLContext3.init(null, new TrustManager[]{x509TrustManager2}, new SecureRandom());
                        SSLSocketFactory socketFactory2 = sSLContext3.getSocketFactory();
                        qb2.b bVar10 = new qb2.b(new qb2());
                        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                        bVar10.x = ps3.d(jLongValue4);
                        bVar10.y = ps3.d(jLongValue4);
                        bVar10.z = ps3.d(jLongValue5);
                        bVar10.b(jLongValue6);
                        bVar10.n = new HostnameVerifier() { // from class: p8
                            @Override // javax.net.ssl.HostnameVerifier
                            public final boolean verify(String str2, SSLSession sSLSession) {
                                return true;
                            }
                        };
                        bVar10.c(socketFactory2, x509TrustManager2);
                        if (!zBooleanValue2) {
                            return (T) new qb2(bVar10);
                        }
                        bVar10.a(nj1Var);
                        return (T) new qb2(bVar10);
                    case 32:
                        j jVar22 = this.a;
                        h61 h61Var5 = jVar22.a;
                        T t3 = (T) ((c72) jVar22.n.get());
                        h61Var5.getClass();
                        kb.f(t3, "myServiceInterceptor");
                        return t3;
                    case 33:
                        j jVar23 = this.a;
                        return (T) os0.a(jVar23.b, jVar23.T.get());
                    case 34:
                        j jVar24 = this.a;
                        return (T) s8.a(jVar24.c, jVar24.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 35:
                        j jVar25 = this.a;
                        return (T) rj0.b(jVar25.b, jVar25.V.get());
                    case 36:
                        j jVar26 = this.a;
                        return (T) ca.b(jVar26.c, jVar26.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 37:
                        j jVar27 = this.a;
                        return (T) os0.c(jVar27.b, jVar27.X.get());
                    case 38:
                        j jVar28 = this.a;
                        return (T) os0.d(jVar28.c, jVar28.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 39:
                        j jVar29 = this.a;
                        return (T) sc.c(jVar29.b, jVar29.Z.get());
                    case 40:
                        j jVar30 = this.a;
                        return (T) os0.e(jVar30.c, jVar30.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 41:
                        j jVar31 = this.a;
                        return (T) ba.b(jVar31.b, jVar31.b0.get());
                    case 42:
                        j jVar32 = this.a;
                        return (T) tc.c(jVar32.c, jVar32.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 43:
                        j jVar33 = this.a;
                        return (T) un3.a(jVar33.b, jVar33.d0.get());
                    case 44:
                        j jVar34 = this.a;
                        return (T) aa.d(jVar34.c, jVar34.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 45:
                        j jVar35 = this.a;
                        return (T) ca.a(jVar35.b, jVar35.f0.get());
                    case 46:
                        j jVar36 = this.a;
                        return (T) v8.b(jVar36.c, jVar36.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 47:
                        j jVar37 = this.a;
                        return (T) ak1.c(jVar37.b, jVar37.h0.get());
                    case 48:
                        j jVar38 = this.a;
                        return (T) sc.d(jVar38.c, jVar38.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 49:
                        j jVar39 = this.a;
                        return (T) kk0.a(jVar39.b, jVar39.j0.get());
                    case 50:
                        j jVar40 = this.a;
                        return (T) rj0.a(jVar40.c, jVar40.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 51:
                        j jVar41 = this.a;
                        return (T) v8.a(jVar41.b, jVar41.l0.get());
                    case 52:
                        j jVar42 = this.a;
                        return (T) ak1.a(jVar42.c, jVar42.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 53:
                        j jVar43 = this.a;
                        return (T) v8.d(jVar43.b, jVar43.n0.get());
                    case 54:
                        j jVar44 = this.a;
                        return (T) u8.b(jVar44.c, jVar44.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 55:
                        j jVar45 = this.a;
                        return (T) ba.a(jVar45.b, jVar45.p0.get());
                    case 56:
                        j jVar46 = this.a;
                        return (T) aa.a(jVar46.c, jVar46.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 57:
                        j jVar47 = this.a;
                        return (T) u8.a(jVar47.b, jVar47.r0.get());
                    case 58:
                        j jVar48 = this.a;
                        return (T) t8.a(jVar48.c, jVar48.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 59:
                        j jVar49 = this.a;
                        return (T) tc.b(jVar49.b, jVar49.t0.get());
                    case 60:
                        j jVar50 = this.a;
                        return (T) v8.e(jVar50.c, jVar50.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 61:
                        j jVar51 = this.a;
                        return (T) w20.b(jVar51.b, jVar51.v0.get());
                    case 62:
                        j jVar52 = this.a;
                        return (T) ca.e(jVar52.c, jVar52.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 63:
                        return (T) new b();
                    case 64:
                        j jVar53 = this.a;
                        return (T) sc.b(jVar53.e, jVar53.m(), this.a.z0.get(), this.a.y0.get());
                    case 65:
                        j jVar54 = this.a;
                        return (T) tc.a(jVar54.e, sc.a(jVar54.d), this.a.y0.get());
                    case 66:
                        return (T) new rt0();
                    case 67:
                        j jVar55 = this.a;
                        return (T) v8.c(jVar55.e, sc.a(jVar55.d), this.a.z0.get());
                    case 68:
                        Application applicationA2 = sc.a(this.a.d);
                        this.a.z0.get();
                        return (T) new cj0(applicationA2);
                    case 69:
                        return (T) new c();
                    case 70:
                        j jVar56 = this.a;
                        return (T) w20.a(jVar56.e, jVar56.m(), sc.a(this.a.d), this.a.n(), this.a.o(), this.a.B0.get(), this.a.F0.get(), this.a.z0.get(), this.a.G0.get(), this.a.H0.get(), this.a.y0.get());
                    case 71:
                        j jVar57 = this.a;
                        return (T) ca.c(jVar57.e, sc.a(jVar57.d), this.a.n(), this.a.o());
                    case 72:
                        j jVar58 = this.a;
                        return (T) aa.b(jVar58.e, sc.a(jVar58.d));
                    case 73:
                        j jVar59 = this.a;
                        return (T) ak1.b(jVar59.e, sc.a(jVar59.d));
                    case 74:
                        return (T) new d();
                    case 75:
                        return (T) new e();
                    case 76:
                        return (T) new o62(sc.a(this.a.d), this.a.I0.get(), this.a.F0.get(), this.a.y0.get());
                    case 77:
                        return (T) new f1(this.a.z0.get(), this.a.o(), this.a.G0.get(), this.a.O0.get(), this.a.D0.get());
                    case 78:
                        j jVar60 = this.a;
                        return (T) os0.b(jVar60.e, sc.a(jVar60.d), this.a.I0.get(), this.a.F0.get(), this.a.G0.get());
                    case 79:
                        return (T) new pt2();
                    case 80:
                        j jVar61 = this.a;
                        return (T) aa.c(jVar61.b, jVar61.S0.get());
                    case 81:
                        j jVar62 = this.a;
                        return (T) w20.c(jVar62.c, jVar62.y.get(), this.a.z.get(), this.a.A.get(), j.l(this.a));
                    case 82:
                        j jVar63 = this.a;
                        return (T) ca.d(jVar63.b, jVar63.B.get());
                    default:
                        throw new AssertionError(this.b);
                }
            }
        }

        public j(h61 h61Var, defpackage.l lVar, da daVar, qc qcVar, h61 h61Var2, h61 h61Var3, nu nuVar, t81 t81Var, by2 by2Var, fm1 fm1Var, lu luVar, xv2 xv2Var) {
            this.a = h61Var;
            this.b = daVar;
            this.c = lVar;
            this.d = qcVar;
            this.e = xv2Var;
            this.f = fm1Var;
            this.g = luVar;
            this.h = h61Var3;
            this.i = nuVar;
            this.j = t81Var;
            this.k = by2Var;
            this.l = h61Var2;
            a aVar = new a(this, 68);
            this.C0 = aVar;
            this.D0 = km0.b(aVar);
            this.E0 = pb3.a(new a(this, 63));
            this.F0 = wc0.c(this, 71);
            this.G0 = wc0.c(this, 72);
            this.H0 = wc0.c(this, 73);
            this.I0 = wc0.c(this, 70);
            this.J0 = pb3.a(new a(this, 69));
            this.K0 = pb3.a(new a(this, 74));
            this.L0 = pb3.a(new a(this, 75));
            a aVar2 = new a(this, 76);
            this.M0 = aVar2;
            this.N0 = km0.b(aVar2);
            this.O0 = wc0.c(this, 78);
            a aVar3 = new a(this, 77);
            this.P0 = aVar3;
            this.Q0 = km0.b(aVar3);
            this.R0 = wc0.c(this, 79);
            this.S0 = wc0.c(this, 81);
            this.T0 = wc0.c(this, 80);
            this.U0 = wc0.c(this, 82);
        }

        public static ApiUrl l(j jVar) {
            h61 h61Var = jVar.a;
            c72 c72Var = jVar.n.get();
            h61Var.getClass();
            kb.f(c72Var, "myServiceInterceptor");
            ApiUrl apiUrl = c72Var.a;
            ic.e(apiUrl);
            return apiUrl;
        }

        @Override // r83.a
        public final q83 a() {
            return new h(this.m);
        }

        @Override // defpackage.du2
        public final void b(ReminderAlarmFireReceiver reminderAlarmFireReceiver) {
            reminderAlarmFireReceiver.c = o();
            reminderAlarmFireReceiver.d = this.z0.get();
            fm1 fm1Var = this.f;
            Application applicationA = sc.a(this.d);
            fm1Var.getClass();
            reminderAlarmFireReceiver.e = new s4(applicationA);
            reminderAlarmFireReceiver.f = this.y0.get();
        }

        @Override // defpackage.q12
        public final void c() {
        }

        @Override // defpackage.ba2
        public final void d() {
        }

        @Override // defpackage.hu2
        public final void e(ReminderBootCompleteReceiver reminderBootCompleteReceiver) {
            reminderBootCompleteReceiver.c = o();
        }

        @Override // defpackage.mk3
        public final void f(TextWidgetProvider textWidgetProvider) {
            textWidgetProvider.c = this.I0.get();
            textWidgetProvider.d = this.N0.get();
        }

        @Override // t21.a
        public final Set<Boolean> g() {
            int i = com.google.common.collect.i.c;
            return com.google.common.collect.k.j;
        }

        @Override // defpackage.f62
        public final void h(MyBookApplication myBookApplication) {
            ul2<Object> ul2Var = this.x0;
            ul2<Object> ul2Var2 = this.E0;
            ul2<Object> ul2Var3 = this.J0;
            ul2<Object> ul2Var4 = this.K0;
            ul2<Object> ul2Var5 = this.L0;
            b50.b("ir.taaghche.worker.myworkers.readingtime.AddOfflineReminderWorker", ul2Var);
            b50.b("ir.taaghche.worker.myworkers.HighlightPullWorker", ul2Var2);
            b50.b("ir.taaghche.worker.myworkers.KeepUpdateWorker", ul2Var3);
            b50.b("ir.taaghche.worker.myworkers.RefreshBookLinksWorker", ul2Var4);
            b50.b("ir.taaghche.worker.myworkers.SyncLibraryWorkManager", ul2Var5);
            myBookApplication.f = WorkerFactoryModule_ProvideFactoryFactory.provideFactory(au2.j(5, new Object[]{"ir.taaghche.worker.myworkers.readingtime.AddOfflineReminderWorker", ul2Var, "ir.taaghche.worker.myworkers.HighlightPullWorker", ul2Var2, "ir.taaghche.worker.myworkers.KeepUpdateWorker", ul2Var3, "ir.taaghche.worker.myworkers.RefreshBookLinksWorker", ul2Var4, "ir.taaghche.worker.myworkers.SyncLibraryWorkManager", ul2Var5}));
            myBookApplication.g = this.I0.get();
            myBookApplication.h = this.z0.get();
            myBookApplication.i = this.N0.get();
            myBookApplication.j = this.G0.get();
            this.H0.get();
            myBookApplication.k = this.D0.get();
            myBookApplication.l = this.A0.get();
            myBookApplication.m = this.y0.get();
        }

        @Override // defpackage.tu2
        public final void i(ReminderNotificationEventReceiver reminderNotificationEventReceiver) {
            reminderNotificationEventReceiver.c = this.z0.get();
        }

        @Override // defpackage.g80
        public final void j() {
        }

        @Override // p2.a
        public final n2 k() {
            return new c(this.m);
        }

        public final w8 m() {
            return new w8(this.n.get(), km0.a(this.C), km0.a(this.E), km0.a(this.G), km0.a(this.I), km0.a(this.K), km0.a(this.M), km0.a(this.O), km0.a(this.S), km0.a(this.U), km0.a(this.W), km0.a(this.Y), km0.a(this.a0), km0.a(this.c0), km0.a(this.e0), km0.a(this.g0), km0.a(this.i0), km0.a(this.k0), km0.a(this.m0), km0.a(this.o0), km0.a(this.q0), km0.a(this.s0), km0.a(this.u0), km0.a(this.w0));
        }

        public final v9 n() {
            return new v9(sc.a(this.d), m(), this.A0.get(), this.z0.get(), this.y0.get());
        }

        public final he0 o() {
            sc.a(this.d);
            return new he0(this.B0.get(), this.z0.get(), this.y0.get());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class k implements mu3 {
        public final j a;
        public final d b;
        public SavedStateHandle c;
        public nu3 d;

        public k(j jVar, d dVar) {
            this.a = jVar;
            this.b = dVar;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class l extends l62 {
        public ul2<TransactionViewModel> A;
        public ul2<AudioPlayerActivityViewModel> a;
        public ul2<AudioPlayerFragmentViewModel> b;
        public ul2<BottomSheetViewModel> c;
        public ul2<ChangePasswordViewModel> d;
        public ul2<ChooseProfileAvatarViewModel> e;
        public ul2<EpubReaderViewModel> f;
        public ul2<IntroSliderViewModel> g;
        public ul2<InvitationHistoryViewModel> h;
        public ul2<InvitationLinkViewModel> i;
        public ul2<InvitationViewModel> j;
        public ul2<LoginViewModel> k;
        public ul2<NewPDFReaderViewModel> l;
        public ul2<OtpViewModel> m;
        public ul2<PasswordViewModel> n;
        public ul2<PlayerBaseFragmentViewModel> o;
        public ul2<PlayerDialogFragmentViewModel> p;
        public ul2<ReadingDeskViewModel> q;
        public ul2<ReadingReportViewModel> r;
        public ul2<ReadingTimeViewModel> s;
        public ul2<RecommendationFeedbackBottomSheetViewModel> t;
        public ul2<RegisterActivityViewModel> u;
        public ul2<RegisterWebViewViewModel> v;
        public ul2<SearchViewModel> w;
        public ul2<SelectGenreViewModel> x;
        public ul2<SharedTextViewModel> y;
        public ul2<SplashViewModel> z;

        public static final class a<T> implements ul2<T> {
            public final j a;
            public final int b;

            public a(j jVar, int i) {
                this.a = jVar;
                this.b = i;
            }

            @Override // defpackage.ul2
            public final T get() {
                switch (this.b) {
                    case 0:
                        return (T) new AudioPlayerActivityViewModel(sc.a(this.a.d));
                    case 1:
                        return (T) new AudioPlayerFragmentViewModel(sc.a(this.a.d), this.a.o(), this.a.I0.get(), this.a.N0.get(), this.a.G0.get(), this.a.F0.get(), this.a.z0.get(), this.a.y0.get());
                    case 2:
                        return (T) new BottomSheetViewModel(sc.a(this.a.d), this.a.z0.get());
                    case 3:
                        return (T) new ChangePasswordViewModel(sc.a(this.a.d), this.a.m(), this.a.z0.get(), this.a.D0.get());
                    case 4:
                        return (T) new ChooseProfileAvatarViewModel(sc.a(this.a.d), this.a.n(), this.a.o(), this.a.m(), this.a.D0.get(), this.a.N0.get(), this.a.F0.get(), this.a.z0.get(), this.a.G0.get());
                    case 5:
                        return (T) new EpubReaderViewModel(sc.a(this.a.d));
                    case 6:
                        return (T) new IntroSliderViewModel(sc.a(this.a.d), this.a.I0.get(), this.a.G0.get());
                    case 7:
                        return (T) new InvitationHistoryViewModel(sc.a(this.a.d), this.a.m(), this.a.n());
                    case 8:
                        return (T) new InvitationLinkViewModel(sc.a(this.a.d), this.a.I0.get());
                    case 9:
                        return (T) new InvitationViewModel(sc.a(this.a.d));
                    case 10:
                        return (T) new LoginViewModel(sc.a(this.a.d), this.a.m(), this.a.z0.get(), this.a.G0.get(), this.a.D0.get(), this.a.n(), this.a.o(), this.a.y0.get());
                    case 11:
                        return (T) new NewPDFReaderViewModel(sc.a(this.a.d));
                    case 12:
                        return (T) new OtpViewModel(sc.a(this.a.d), this.a.m(), this.a.z0.get(), this.a.D0.get(), this.a.n(), this.a.o(), this.a.G0.get(), this.a.n(), this.a.y0.get());
                    case 13:
                        return (T) new PasswordViewModel(sc.a(this.a.d), this.a.m(), this.a.z0.get(), this.a.D0.get(), this.a.n(), this.a.o(), this.a.G0.get(), this.a.y0.get());
                    case 14:
                        return (T) new PlayerBaseFragmentViewModel(sc.a(this.a.d));
                    case 15:
                        return (T) new PlayerDialogFragmentViewModel(sc.a(this.a.d), this.a.F0.get());
                    case 16:
                        return (T) new ReadingDeskViewModel(this.a.n(), this.a.o(), this.a.m(), this.a.I0.get(), this.a.N0.get(), this.a.F0.get(), this.a.z0.get(), this.a.D0.get(), this.a.y0.get(), sc.a(this.a.d));
                    case 17:
                        return (T) new ReadingReportViewModel(this.a.n(), this.a.o(), this.a.m(), this.a.D0.get(), this.a.N0.get(), this.a.F0.get(), this.a.z0.get(), this.a.y0.get(), sc.a(this.a.d));
                    case 18:
                        return (T) new ReadingTimeViewModel(this.a.n(), this.a.o(), this.a.m(), this.a.D0.get(), this.a.N0.get(), this.a.F0.get(), this.a.z0.get(), this.a.y0.get(), sc.a(this.a.d));
                    case 19:
                        return (T) new RecommendationFeedbackBottomSheetViewModel(sc.a(this.a.d), this.a.m(), this.a.z0.get(), this.a.D0.get());
                    case 20:
                        return (T) new RegisterActivityViewModel(sc.a(this.a.d), this.a.m(), this.a.I0.get(), this.a.z0.get(), this.a.G0.get());
                    case 21:
                        return (T) new RegisterWebViewViewModel(sc.a(this.a.d), this.a.m(), this.a.z0.get(), this.a.D0.get(), this.a.n());
                    case 22:
                        return (T) new SearchViewModel(sc.a(this.a.d), new ui0(new ti0(this.a.T0.get(), new fm1()), new mi0(new fm1(), new ii0()), new ri0(new fm1(), new ni0())), new o7((hp) new sg0(this.a.U0.get(), new fm1())), this.a.z0.get(), this.a.F0.get());
                    case 23:
                        return (T) new SelectGenreViewModel(sc.a(this.a.d), this.a.I0.get());
                    case 24:
                        return (T) new SharedTextViewModel(sc.a(this.a.d));
                    case 25:
                        return (T) new SplashViewModel(sc.a(this.a.d), this.a.I0.get(), this.a.G0.get(), this.a.y0.get());
                    case 26:
                        return (T) new TransactionViewModel(sc.a(this.a.d), new p64(new bi0(this.a.m())));
                    default:
                        throw new AssertionError(this.b);
                }
            }
        }

        public l(j jVar, d dVar) {
            this.a = new a(jVar, 0);
            this.b = new a(jVar, 1);
            this.c = new a(jVar, 2);
            this.d = new a(jVar, 3);
            this.e = new a(jVar, 4);
            this.f = new a(jVar, 5);
            this.g = new a(jVar, 6);
            this.h = new a(jVar, 7);
            this.i = new a(jVar, 8);
            this.j = new a(jVar, 9);
            this.k = new a(jVar, 10);
            this.l = new a(jVar, 11);
            this.m = new a(jVar, 12);
            this.n = new a(jVar, 13);
            this.o = new a(jVar, 14);
            this.p = new a(jVar, 15);
            this.q = new a(jVar, 16);
            this.r = new a(jVar, 17);
            this.s = new a(jVar, 18);
            this.t = new a(jVar, 19);
            this.u = new a(jVar, 20);
            this.v = new a(jVar, 21);
            this.w = new a(jVar, 22);
            this.x = new a(jVar, 23);
            this.y = new a(jVar, 24);
            this.z = new a(jVar, 25);
            this.A = new a(jVar, 26);
        }

        @Override // v91.a
        public final Map<String, ul2<ViewModel>> a() {
            b50.c(27, "expectedSize");
            h.a aVar = new h.a(27);
            aVar.c("ir.taaghche.player.ui.activity.AudioPlayerActivityViewModel", this.a);
            aVar.c("ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel", this.b);
            aVar.c("ir.taaghche.register.bottomSheet.BottomSheetViewModel", this.c);
            aVar.c("ir.taaghche.register.changePass.ChangePasswordViewModel", this.d);
            aVar.c("ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel", this.e);
            aVar.c("ir.mservices.mybook.reader.epub.EpubReaderViewModel", this.f);
            aVar.c("ir.mservices.mybook.slider.IntroSliderViewModel", this.g);
            aVar.c("ir.mservices.mybook.invitation.history.InvitationHistoryViewModel", this.h);
            aVar.c("ir.mservices.mybook.invitation.link.InvitationLinkViewModel", this.i);
            aVar.c("ir.mservices.mybook.invitation.main.InvitationViewModel", this.j);
            aVar.c("ir.taaghche.register.login.LoginViewModel", this.k);
            aVar.c("ir.mservices.mybook.reader.pdf.NewPDFReaderViewModel", this.l);
            aVar.c("ir.taaghche.register.otp.OtpViewModel", this.m);
            aVar.c("ir.taaghche.register.pass.PasswordViewModel", this.n);
            aVar.c("ir.taaghche.player.base.fragment.PlayerBaseFragmentViewModel", this.o);
            aVar.c("ir.taaghche.player.ui.bottomsheet.PlayerDialogFragmentViewModel", this.p);
            aVar.c("ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel", this.q);
            aVar.c("ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel", this.r);
            aVar.c("ir.mservices.mybook.readingtime.viewmodel.ReadingTimeViewModel", this.s);
            aVar.c("ir.mservices.mybook.dialogfragments.recommendationfeedback.RecommendationFeedbackBottomSheetViewModel", this.t);
            aVar.c("ir.taaghche.register.RegisterActivityViewModel", this.u);
            aVar.c("ir.taaghche.register.webView.RegisterWebViewViewModel", this.v);
            aVar.c("ir.taaghche.features.search.main.SearchViewModel", this.w);
            aVar.c("ir.mservices.mybook.selectgenre.SelectGenreViewModel", this.x);
            aVar.c("ir.mservices.mybook.reader.epub.ui.shareText.SharedTextViewModel", this.y);
            aVar.c("ir.mservices.mybook.splash.SplashViewModel", this.z);
            aVar.c("ir.mservices.mybook.transaction.TransactionViewModel", this.A);
            return aVar.a();
        }
    }

    public static e a() {
        return new e();
    }
}
