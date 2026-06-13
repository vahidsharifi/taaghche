package ir.mservices.mybook.reader.epub;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ScaleXSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.work.impl.background.systemalarm.CommandHandler;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import carbon.widget.LinearLayout;
import com.google.android.exoplayer2.C;
import defpackage.Cdo;
import defpackage.a21;
import defpackage.ae2;
import defpackage.ak2;
import defpackage.as0;
import defpackage.bp2;
import defpackage.bs0;
import defpackage.cm;
import defpackage.cm2;
import defpackage.cs0;
import defpackage.de2;
import defpackage.dg1;
import defpackage.dr0;
import defpackage.ds0;
import defpackage.e91;
import defpackage.ea0;
import defpackage.fm1;
import defpackage.fr0;
import defpackage.g60;
import defpackage.gr0;
import defpackage.ha0;
import defpackage.hc0;
import defpackage.he0;
import defpackage.hr0;
import defpackage.hs0;
import defpackage.i91;
import defpackage.ib1;
import defpackage.ij3;
import defpackage.is0;
import defpackage.iw3;
import defpackage.j91;
import defpackage.jp;
import defpackage.k91;
import defpackage.k92;
import defpackage.kc3;
import defpackage.l20;
import defpackage.l8;
import defpackage.l80;
import defpackage.ma0;
import defpackage.mt1;
import defpackage.my0;
import defpackage.ne3;
import defpackage.ns0;
import defpackage.nu;
import defpackage.oa3;
import defpackage.oi3;
import defpackage.om;
import defpackage.or0;
import defpackage.p12;
import defpackage.p71;
import defpackage.pa;
import defpackage.pq0;
import defpackage.pq2;
import defpackage.pr0;
import defpackage.py2;
import defpackage.q91;
import defpackage.qk2;
import defpackage.qm3;
import defpackage.qs0;
import defpackage.rt0;
import defpackage.sn1;
import defpackage.t6;
import defpackage.t81;
import defpackage.tf3;
import defpackage.th;
import defpackage.tr0;
import defpackage.up2;
import defpackage.ur0;
import defpackage.vr2;
import defpackage.vw3;
import defpackage.w1;
import defpackage.wv2;
import defpackage.x73;
import defpackage.xx2;
import defpackage.yd2;
import defpackage.yl3;
import defpackage.yr0;
import defpackage.z11;
import defpackage.zd2;
import defpackage.zn;
import defpackage.zr0;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.ui.EpubContentDialogFragment;
import ir.mservices.mybook.reader.epub.ui.EpubNoteDialogFragment;
import ir.mservices.mybook.reader.epub.ui.EpubSearchViewDialogFragment;
import ir.mservices.mybook.reader.epub.ui.OverlayImageFrame;
import ir.mservices.mybook.reader.epub.ui.SendQuoteFragment;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.AlphaAnimatingLayout;
import ir.mservices.presentation.views.BottomTranslateAnimatingLayout;
import ir.mservices.presentation.views.Button;
import ir.mservices.presentation.views.ZoomImageView;
import ir.taaghche.native_libs.StringUIntPair;
import ir.taaghche.native_libs.epub_engine.Epub;
import ir.taaghche.native_libs.native_libsJNI;
import ir.taaghche.taaghche_epub.view.EpubReaderView;
import ir.taaghche.taaghche_epub.view.Triangle;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NonConstantResourceId"})
public class EpubReaderActivity extends ib1 implements EpubContentDialogFragment.f, EpubSearchViewDialogFragment.h, EpubNoteDialogFragment.b {
    public static final /* synthetic */ int z0 = 0;
    public oa3 A;
    public fr0 D;
    public ea0 E;
    public EpubReaderView F;
    public EpubReaderView G;
    public n H;
    public EpubSearchViewDialogFragment M;
    public Bitmap N;
    public AnimationSet O;
    public AnimationSet P;
    public AlphaAnimation Q;
    public AlphaAnimation R;
    public AnimationSet S;
    public py2 a0;
    public py2 b0;

    @Optional
    @InjectView(R.id.frameBigImage)
    public FrameLayout bigImageContainer;

    @Optional
    @InjectView(R.id.epubTopPanelBuyFullVersion)
    public Button btnPanelBuy;
    public dr0 c0;

    @Optional
    @InjectView(R.id.epubReaderCenterBrightnessSeekBar)
    public SeekBar centerBrightnessSeekBar;

    @Optional
    @InjectView(R.id.linearBrightness)
    public View centerBrightnessView;

    @Optional
    @InjectView(R.id.epubReaderContentBtn)
    public ImageButton contentBtn;
    public oi3 d;
    public zn d0;

    @Optional
    @InjectView(R.id.epubReaderDecreaseBrightness)
    public ImageView decreaseBrightnessImage;

    @Optional
    @InjectView(R.id.epubReaderSettingDecreaseFontSize)
    public ImageView decreaseFontSize;

    @Optional
    @InjectView(R.id.epubReaderSettingDecreaseLineSpacing)
    public ImageView decreaseLineSpacing;

    @Optional
    @InjectView(R.id.divider1)
    public View divider1;

    @Optional
    @InjectView(R.id.divider2)
    public View divider2;

    @Optional
    @InjectView(R.id.divider3)
    public View divider3;

    @Optional
    @InjectView(R.id.divider4)
    public View divider4;

    @Optional
    @InjectView(R.id.divider5)
    public View divider5;

    @Optional
    @InjectView(R.id.divider6)
    public View divider6;
    public g60 e;
    public int e0;
    public xx2 f;

    @Optional
    @InjectView(R.id.fakeThemeImageView)
    public ImageView fakeThemeImageView;

    @Optional
    @InjectView(R.id.epubReaderSettingFontLineSpace)
    public TextView fontLineSpaceTextView;

    @Optional
    @InjectView(R.id.epubReaderSettingFontSize)
    public TextView fontSizeTextView;

    @Optional
    @InjectView(R.id.epubSettingFontSpinner)
    public Spinner fontSpinner;

    @Optional
    @InjectView(R.id.epubSettingFontTitle)
    public TextView fontTitle;

    @Optional
    @InjectView(R.id.frameEpubPageInfoContainer)
    public View frameEpubPageInfoContainer;

    @Optional
    @InjectView(R.id.frameEpubView)
    public View frameEpubView;
    public om g;

    @Optional
    @InjectView(R.id.switchToGrayMode)
    public OverlayImageFrame grayMode;

    @Optional
    @InjectView(R.id.switchToGrayModeInEnglish)
    public OverlayImageFrame grayModeInEnglish;
    public rt0 h;
    public PowerManager.WakeLock h0;

    @Optional
    @InjectView(R.id.epubReaderHomeBtn)
    public ImageButton homeBtn;

    @Optional
    @InjectView(R.id.bigImageBackground)
    public View imgBackground;

    @Optional
    @InjectView(R.id.imgBigImage)
    public ZoomImageView imgBigImage;

    @Optional
    @InjectView(R.id.imgLargeImage)
    public ImageView imgLargeImage;

    @Optional
    @InjectView(R.id.epubReaderNextSearch)
    public ImageButton imgNextSearch;

    @Optional
    @InjectView(R.id.epubReaderPrevSearch)
    public ImageButton imgPrevSearch;

    @Optional
    @InjectView(R.id.epubReaderStopSearch)
    public ImageButton imgStopSearch;

    @Optional
    @InjectView(R.id.epubReaderIncreaseBrightness)
    public ImageView increaseBrightnessImage;

    @Optional
    @InjectView(R.id.epubReaderSettingIncreaseFontSize)
    public ImageView increaseFontSize;

    @Optional
    @InjectView(R.id.epubReaderSettingIncreaseLineSpacing)
    public ImageView increaseLineSpacing;

    @Optional
    @InjectView(R.id.epubSettingjustify)
    public ImageView justifyBtn;

    @Optional
    @InjectView(R.id.epubSettingParagraphTitle)
    public TextView justifyTitle;
    public OverlayImageFrame k;
    public Cdo k0;
    public e91 l0;

    @Optional
    @InjectView(R.id.linearEpubPageInfoBackground)
    public LinearLayout linearEpubPageInfoBackground;

    @Optional
    @InjectView(R.id.loadingPage)
    public View loadingPage;

    @Optional
    @InjectView(R.id.loadingPageCover)
    public BookCoverImageView loadingPageCover;

    @Optional
    @InjectView(R.id.loadingPageLine)
    public View loadingPageLine;

    @Optional
    @InjectView(R.id.loadingPageProgress)
    public LProgressWheel loadingPageProgress;

    @Optional
    @InjectView(R.id.loadingPageText)
    public TextView loadingPageText;
    public j91 m0;
    public Date n;

    @Optional
    @InjectView(R.id.epubReaderUndoPageIcon)
    public ImageView nextPageIcon;

    @Optional
    @InjectView(R.id.switchToNightMode)
    public OverlayImageFrame nightMode;

    @Optional
    @InjectView(R.id.switchToNightModeInEnglish)
    public OverlayImageFrame nightModeInEnglish;

    @Optional
    @InjectView(R.id.epubSettingNotJustify)
    public ImageView notJustifyBtn;

    @Optional
    @InjectView(R.id.npBorder)
    public View npBorder;

    @Optional
    @InjectView(R.id.npFrame)
    public View npFrame;

    @Optional
    @InjectView(R.id.npInnerFrame)
    public View npInnerFrame;

    @Optional
    @InjectView(R.id.npInnerFrameBackground)
    public View npInnerFrameBackground;

    @Optional
    @InjectView(R.id.npInnerPointer)
    public Triangle npInnerTriangle;

    @Optional
    @InjectView(R.id.npOuterPointer)
    public Triangle npOuterTriangle;

    @Optional
    @InjectView(R.id.npPointerContainer)
    public View npPointerContainer;

    @Optional
    @InjectView(R.id.npNoteContent)
    public TextView npTxtNote;
    public up2 o;

    @Optional
    @InjectView(R.id.epubReaderDownpanel)
    public AlphaAnimatingLayout panelBottom;

    @Optional
    @InjectView(R.id.epubTopPanelBuyFrame)
    public View panelBuyFrame;

    @Optional
    @InjectView(R.id.epubReaderUpPanel)
    public AlphaAnimatingLayout panelTop;

    @Optional
    @InjectView(R.id.epubReaderRedoPageIcon)
    public ImageView previousPageIcon;
    public z11 q;
    public int q0;
    public int r0;

    @Optional
    @InjectView(R.id.fb_epub_root_view)
    public ViewGroup rootView;
    public int s0;

    @Optional
    @InjectView(R.id.epubReaderSearchBtn)
    public ImageButton searchBtn;

    @Optional
    @InjectView(R.id.epubReaderSearchBtnsPanel)
    public AlphaAnimatingLayout searchButtonsPanel;

    @Optional
    @InjectView(R.id.epubReaderNavigation)
    public SeekBar seekBar;

    @Optional
    @InjectView(R.id.switchToSepiaMode)
    public OverlayImageFrame sepiaMode;

    @Optional
    @InjectView(R.id.switchToSepiaModeInEnglish)
    public OverlayImageFrame sepiaModeInEnglish;

    @Optional
    @InjectView(R.id.epubReaderSettingBrightnessSeekBar)
    public SeekBar settingBrightnessSeekBar;

    @Optional
    @InjectView(R.id.epubReaderSettingBtn)
    public ImageButton settingBtn;

    @Optional
    @InjectView(R.id.epubSettingCloseBtn)
    public ImageView settingClose;

    @Optional
    @InjectView(R.id.epubSettingPageNumber)
    public TextView settingPageNumber;

    @Optional
    @InjectView(R.id.epubSettingPanel)
    public BottomTranslateAnimatingLayout settingPanel;

    @Optional
    @InjectView(R.id.epubSettingResetConfiguration)
    public ImageView settingReset;

    @Optional
    @InjectView(R.id.epubReaderSettingTitle)
    public TextView settingTitle;
    public View t0;

    @Optional
    @InjectView(R.id.epubSettingChangeThemeRow)
    public View themeRow;

    @Optional
    @InjectView(R.id.epubSettingChangeThemeRowInEnglish)
    public View themeRowInEnglish;

    @Optional
    @InjectView(R.id.epubSettingThemeTitle)
    public TextView themeTitle;

    @Optional
    @InjectView(R.id.txtEpubTOCInfo)
    public TextView txtTocInfo;

    @Optional
    @InjectView(R.id.txtEpubTOCPageNo)
    public TextView txtTocPageNo;
    public EpubNoteDialogFragment u0;
    public EpubReaderViewModel v0;

    @Optional
    @InjectView(R.id.switchToWhiteMode)
    public OverlayImageFrame whiteMode;

    @Optional
    @InjectView(R.id.switchToWhiteModeInEnglish)
    public OverlayImageFrame whiteModeInEnglish;
    public EpubContentDialogFragment y;
    public SendQuoteFragment z;
    public int i = 0;
    public String j = "Sepia";
    public ij3 l = null;
    public long m = 0;
    public boolean p = false;
    public String r = "";
    public boolean s = false;
    public yd2 B = null;
    public yd2 C = null;
    public yl3.c I = null;
    public String J = "";
    public boolean K = false;
    public boolean L = false;
    public boolean T = true;
    public boolean U = false;
    public long V = 0;
    public final g W = new g();
    public final j X = new j();
    public k Y = new k();
    public l Z = new l();
    public boolean f0 = true;
    public boolean g0 = false;
    public boolean i0 = true;
    public boolean j0 = false;
    public boolean n0 = false;
    public boolean o0 = false;
    public boolean p0 = false;
    public m w0 = new m();
    public Handler x0 = new Handler();
    public i y0 = new i();

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            EpubReaderActivity.this.loadingPage.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ de2 a;
        public final /* synthetic */ e91 b;
        public final /* synthetic */ Cdo c;

        public b(de2 de2Var, e91 e91Var, Cdo cdo) {
            this.a = de2Var;
            this.b = e91Var;
            this.c = cdo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            de2 de2Var = this.a;
            e91 e91Var = this.b;
            Cdo cdo = this.c;
            int i = EpubReaderActivity.z0;
            epubReaderActivity.T(de2Var, e91Var, cdo);
        }
    }

    public class c implements pr0 {
        public c() {
        }

        @Override // defpackage.pr0
        public final int a(qs0 qs0Var) {
            fr0 fr0Var = EpubReaderActivity.this.D;
            return fr0Var.i(fr0Var.k(qs0Var).g) + 1;
        }

        @Override // defpackage.pr0
        public final int b(ak2 ak2Var) {
            return EpubReaderActivity.this.D.m(ak2Var);
        }
    }

    public class d implements hr0 {
        public d() {
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            epubReaderActivity.o0 = false;
            if (Build.VERSION.SDK_INT < 23) {
                epubReaderActivity.npFrame.setVisibility(4);
            }
        }
    }

    public class f implements Animation.AnimationListener {
        public f() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            EpubReaderActivity.this.npFrame.setVisibility(8);
            EpubReaderActivity.this.f0();
            EpubReaderActivity.this.H.f();
            EpubReaderActivity.this.o0 = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class g extends qm3 {
        public g() {
        }
    }

    public class h implements Callback<cm2> {
        public h() {
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
        }

        @Override // retrofit.Callback
        public final void success(cm2 cm2Var, Response response) {
            ArrayList<pq2> arrayList;
            cm2 cm2Var2 = cm2Var;
            if ((Build.VERSION.SDK_INT >= 17 ? EpubReaderActivity.this.isDestroyed() : EpubReaderActivity.this.isFinishing()) || cm2Var2 == null || (arrayList = cm2Var2.lastPositions) == null || arrayList.size() <= 0) {
                return;
            }
            ArrayList<pq2> arrayList2 = cm2Var2.lastPositions;
            arrayList2.add(0, new pq2(EpubReaderActivity.this.getString(R.string.this_device), EpubReaderActivity.this.d0.getBook().getEpubLastReadPage()));
            for (pq2 pq2Var : arrayList2) {
                pq2Var.device = String.format("ادامه از %s", pq2Var.device);
            }
            l20 l20Var = new l20();
            Bundle bundle = new Bundle();
            bundle.putSerializable("KEY_LIST", arrayList2);
            l20Var.setArguments(bundle);
            l20Var.g = new ir.mservices.mybook.reader.epub.a(this, arrayList2, l20Var);
            l20Var.show(EpubReaderActivity.this.getSupportFragmentManager(), (String) null);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            long j = (jCurrentTimeMillis - epubReaderActivity.V) / 1000;
            epubReaderActivity.getClass();
            EpubReaderActivity.this.x0.postDelayed(this, 500L);
        }
    }

    public class j implements k91 {
        public j() {
        }

        public final String a() {
            ak2 ak2VarH = EpubReaderActivity.this.l0.h();
            ak2 ak2VarF = EpubReaderActivity.this.l0.f();
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            return EpubReaderActivity.this.e0((Spannable) epubReaderActivity.D.n(epubReaderActivity.H.f.g, ak2VarH.b, ak2VarH.c, ak2VarF.b, ak2VarF.c)).trim().replaceAll("\\s*$", "");
        }

        public final boolean b(int i) {
            if (EpubReaderActivity.this.d0.getBook().isSample()) {
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                th.h(epubReaderActivity, R.string.no_highlight_on_sample_book, epubReaderActivity, 0);
                return false;
            }
            if (!wv2.l()) {
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                th.h(epubReaderActivity2, R.string.highlight_not_saved_in_logout_mode, epubReaderActivity2, 0);
                return false;
            }
            EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
            Cdo cdo = epubReaderActivity3.k0;
            if (cdo == null) {
                ak2 ak2VarH = epubReaderActivity3.l0.h();
                ak2 ak2VarF = EpubReaderActivity.this.l0.f();
                EpubReaderActivity epubReaderActivity4 = EpubReaderActivity.this;
                epubReaderActivity4.k0 = new Cdo(epubReaderActivity4.H.f.g, ak2VarH.b, ak2VarH.c, ak2VarF.b, ak2VarF.c);
                EpubReaderActivity.this.k0.setColorIndex(i);
                EpubReaderActivity.this.k0.setCreationDate(new Date());
                EpubReaderActivity epubReaderActivity5 = EpubReaderActivity.this;
                ((he0) epubReaderActivity5.d.c).e(epubReaderActivity5.e0, epubReaderActivity5.k0);
                bp2 bp2Var = nu.e;
                if (bp2Var != null) {
                    bp2Var.c("reader_highlight", null);
                }
            } else {
                if (cdo.getColorIndex() == i) {
                    return true;
                }
                EpubReaderActivity.this.k0.setColorIndex(i);
                EpubReaderActivity epubReaderActivity6 = EpubReaderActivity.this;
                ((he0) epubReaderActivity6.d.c).d0(epubReaderActivity6.k0);
                bp2 bp2Var2 = nu.e;
                if (bp2Var2 != null) {
                    bp2Var2.c("reader_highlight_change_color", null);
                }
            }
            EpubReaderActivity epubReaderActivity7 = EpubReaderActivity.this;
            epubReaderActivity7.l0.a(epubReaderActivity7.l.j()[i]);
            EpubReaderActivity epubReaderActivity8 = EpubReaderActivity.this;
            de2 epubReaderView = epubReaderActivity8.H.d.getEpubReaderView();
            EpubReaderActivity epubReaderActivity9 = EpubReaderActivity.this;
            epubReaderActivity8.T(epubReaderView, epubReaderActivity9.l0, epubReaderActivity9.k0);
            EpubReaderActivity epubReaderActivity10 = EpubReaderActivity.this;
            epubReaderActivity10.c0.f = i;
            epubReaderActivity10.m0.f = false;
            epubReaderActivity10.l0.u(epubReaderActivity10.k0.getId());
            EpubReaderActivity.this.l0.m();
            EpubReaderActivity.this.l0();
            return true;
        }

        public final void c(String str, boolean z, boolean z2, boolean z3) {
            iw3 iw3Var = new iw3();
            boolean z4 = EpubReaderActivity.this.c0.e.equalsIgnoreCase("Night") || EpubReaderActivity.this.c0.e.equalsIgnoreCase("Gray");
            Bundle bundle = new Bundle();
            bundle.putString("URL", str);
            bundle.putBoolean("IS_DARK", z4);
            bundle.putBoolean("IS_JAVASCRIPT_ENABLE", z);
            bundle.putBoolean("IS_REDIRECT_ENABLE", z2);
            bundle.putBoolean("IS_TOUCH_ENABLE", z3);
            iw3Var.setArguments(bundle);
            iw3Var.show(EpubReaderActivity.this.getSupportFragmentManager(), "");
        }
    }

    public class k implements gr0 {

        public class a implements View.OnLayoutChangeListener {
            public final /* synthetic */ de2 a;
            public final /* synthetic */ yd2 b;

            public a(de2 de2Var, yd2 yd2Var) {
                this.a = de2Var;
                this.b = yd2Var;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.removeOnLayoutChangeListener(this);
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                de2 de2Var = this.a;
                yd2 yd2Var = this.b;
                int i9 = EpubReaderActivity.z0;
                epubReaderActivity.S(de2Var, yd2Var, true);
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                if (epubReaderActivity2.c0.g) {
                    sn1.a(this.a, epubReaderActivity2.b0());
                }
            }
        }

        public k() {
        }

        public final void a(de2 de2Var, yd2 yd2Var) {
            if (EpubReaderActivity.this.h0.isHeld()) {
                EpubReaderActivity.this.h0.release();
            }
            EpubReaderActivity.this.h0.acquire(CommandHandler.WORK_PROCESSING_TIME_IN_MS);
            EpubReaderActivity.N(EpubReaderActivity.this, de2Var, fm1.g(yd2Var), false);
            EpubReaderActivity.O(EpubReaderActivity.this, de2Var, yd2Var, false);
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            epubReaderActivity.settingPageNumber.setText(epubReaderActivity.U(yd2Var, true));
            EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
            if (epubReaderActivity2.s) {
                epubReaderActivity2.F.g(epubReaderActivity2.r);
                EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
                epubReaderActivity3.G.g(epubReaderActivity3.r);
                EpubReaderActivity.this.s = false;
            }
            if (EpubReaderActivity.this.g0 || de2Var.getLayout() == null) {
                de2Var.addOnLayoutChangeListener(new a(de2Var, yd2Var));
            } else {
                EpubReaderActivity.this.S(de2Var, yd2Var, false);
                EpubReaderActivity epubReaderActivity4 = EpubReaderActivity.this;
                if (epubReaderActivity4.c0.g) {
                    sn1.a(de2Var, epubReaderActivity4.b0());
                }
            }
            EpubReaderActivity.this.g0 = false;
        }

        public final void b(de2 de2Var) {
            EpubReaderView epubReaderView = (EpubReaderView) de2Var.getContainer();
            int size = epubReaderView.a.size();
            while (true) {
                size--;
                if (size < 0) {
                    return;
                }
                int iKeyAt = epubReaderView.a.keyAt(size);
                epubReaderView.j.removeView(epubReaderView.a.get(iKeyAt).b);
                epubReaderView.a.delete(iKeyAt);
            }
        }
    }

    public class l implements l8 {
        public l() {
        }

        public final void a() {
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            epubReaderActivity.C = null;
            epubReaderActivity.K = false;
        }

        public final void b() {
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            int i = EpubReaderActivity.z0;
            epubReaderActivity.d0();
        }
    }

    public class m implements i91 {
        public m() {
        }
    }

    public class n extends zd2 {
        public n(or0 or0Var, EpubReaderView epubReaderView, EpubReaderView epubReaderView2, boolean z, l8 l8Var) {
            super(or0Var, epubReaderView, epubReaderView2, z, l8Var);
        }

        @Override // defpackage.zd2
        public final boolean a() {
            if (yl3.a()) {
                return false;
            }
            j91 j91Var = EpubReaderActivity.this.m0;
            if (j91Var != null && j91Var.f()) {
                EpubReaderActivity.this.f0();
                return false;
            }
            EpubReaderActivity.this.f0();
            if (EpubReaderActivity.this.panelTop.o()) {
                EpubReaderActivity.this.o0(true);
            }
            EpubReaderActivity.this.K = true;
            return true;
        }
    }

    public class o implements Runnable {
        public final /* synthetic */ boolean a;

        public class a extends py2 {
            public a(qm3 qm3Var) {
                super(qm3Var);
            }

            @Override // defpackage.py2, defpackage.mm3
            public final boolean e(float f, float f2) {
                e91 e91Var = EpubReaderActivity.this.l0;
                if (e91Var != null && !e91Var.n) {
                    if (e91Var.o()) {
                        EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                        EpubReaderActivity.M(epubReaderActivity, null, epubReaderActivity.c0.f);
                    } else {
                        EpubReaderActivity.this.f0();
                    }
                }
                if (!this.a) {
                    return false;
                }
                b();
                return true;
            }
        }

        public class b extends py2 {
            public b(qm3 qm3Var) {
                super(qm3Var, true);
            }

            @Override // defpackage.py2, defpackage.mm3
            public final boolean e(float f, float f2) {
                e91 e91Var = EpubReaderActivity.this.l0;
                if (e91Var != null && !e91Var.n) {
                    if (e91Var.o()) {
                        EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                        EpubReaderActivity.M(epubReaderActivity, null, epubReaderActivity.c0.f);
                    } else {
                        EpubReaderActivity.this.f0();
                    }
                }
                if (!this.a) {
                    return false;
                }
                b();
                return true;
            }
        }

        public o(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.a) {
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                int i = EpubReaderActivity.z0;
                int i2 = !qk2.q(epubReaderActivity) ? new Rect().top : 0;
                if (i2 != 0) {
                    ((RelativeLayout.LayoutParams) epubReaderActivity.panelTop.getLayoutParams()).setMargins(0, i2, 0, 0);
                }
                EpubReaderActivity.this.v0.c.setValue(Boolean.FALSE);
            }
            EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
            epubReaderActivity2.k0(epubReaderActivity2.l);
            EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
            epubReaderActivity3.getClass();
            g gVar = epubReaderActivity3.W;
            epubReaderActivity3.a0 = new a(gVar);
            b bVar = new b(gVar);
            epubReaderActivity3.b0 = bVar;
            epubReaderActivity3.F.b(bVar);
            EpubReaderActivity epubReaderActivity4 = EpubReaderActivity.this;
            epubReaderActivity4.G.b(epubReaderActivity4.b0);
            EpubReaderActivity epubReaderActivity5 = EpubReaderActivity.this;
            epubReaderActivity5.F.b(epubReaderActivity5.a0);
            EpubReaderActivity epubReaderActivity6 = EpubReaderActivity.this;
            epubReaderActivity6.G.b(epubReaderActivity6.a0);
            new p(EpubReaderActivity.this).executeOnExecutor(p.d, EpubReaderActivity.this.d0.getStoragePath(), EpubReaderActivity.this.d0.getWrappedKeyBase64());
        }
    }

    public static class p extends AsyncTask<Object, Void, Void> {
        public static final BlockingQueue<Runnable> b;
        public static final a c;
        public static final ThreadPoolExecutor d;
        public WeakReference<EpubReaderActivity> a;

        public class a implements ThreadFactory {
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(@NonNull Runnable runnable) {
                StringBuilder sbA = p12.a("TG_AsyncTask #");
                sbA.append(this.a.getAndIncrement());
                return new Thread(runnable, sbA.toString());
            }
        }

        static {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(128);
            b = linkedBlockingQueue;
            a aVar = new a();
            c = aVar;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(Math.max(2, Math.min(iAvailableProcessors - 1, 4)), (iAvailableProcessors * 2) + 1, 30L, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            d = threadPoolExecutor;
        }

        public p(EpubReaderActivity epubReaderActivity) {
            this.a = new WeakReference<>(epubReaderActivity);
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Object[] objArr) {
            int i = EpubReaderActivity.z0;
            StringBuilder sbA = p12.a("EpubReaderActivity:doInBackground:");
            sbA.append(objArr[0]);
            pa.c(sbA.toString());
            if (this.a.get() == null) {
                return null;
            }
            fr0 fr0Var = this.a.get().D;
            Epub epub = new Epub((String) objArr[0], (String) objArr[1], fr0Var.b);
            Epub.d = epub;
            fr0Var.a = epub;
            native_libsJNI.F67900defe2b69ffff462c417c0df9e1a(epub.a, epub);
            Epub epub2 = fr0Var.a;
            if (epub2 == null || epub2.j()) {
                return null;
            }
            try {
                fm1.n();
                Epub epub3 = fr0Var.a;
                epub3.getClass();
                epub3.c = Epub.d.c();
                fr0Var.h = new long[(int) fr0Var.a.c().b()];
                fr0Var.i = new int[(int) fr0Var.a.c().b()];
                fr0Var.a();
                return null;
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r4) {
            boolean zIsDestroyed = this.a.get() != null ? Build.VERSION.SDK_INT >= 17 ? this.a.get().isDestroyed() : this.a.get().isFinishing() : true;
            if ((Build.VERSION.SDK_INT < 17 || !zIsDestroyed) && this.a.get() != null) {
                EpubReaderActivity epubReaderActivity = this.a.get();
                epubReaderActivity.j0 = true;
                if (epubReaderActivity.d0.getBook().isOldEpubPortion()) {
                    new q(epubReaderActivity).execute(Integer.valueOf(Integer.parseInt(epubReaderActivity.d0.getBook().getEpubLastReadPage())));
                } else {
                    epubReaderActivity.Y();
                    epubReaderActivity.c0();
                }
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
        }
    }

    public static class q extends AsyncTask<Integer, Void, StringUIntPair> {
        public WeakReference<EpubReaderActivity> a;

        public q(EpubReaderActivity epubReaderActivity) {
            this.a = new WeakReference<>(epubReaderActivity);
        }

        @Override // android.os.AsyncTask
        public final StringUIntPair doInBackground(Integer[] numArr) {
            int iIntValue = numArr[0].intValue();
            int i = EpubReaderActivity.z0;
            System.currentTimeMillis();
            Epub epub = Epub.d;
            epub.getClass();
            StringUIntPair stringUIntPair = new StringUIntPair(native_libsJNI.Fac50bd6e1a33ccccd1dfd2266c829cbf(epub.a, epub, iIntValue), true);
            System.currentTimeMillis();
            return stringUIntPair;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(StringUIntPair stringUIntPair) {
            StringUIntPair stringUIntPair2 = stringUIntPair;
            boolean zIsDestroyed = this.a.get() != null ? Build.VERSION.SDK_INT >= 17 ? this.a.get().isDestroyed() : this.a.get().isFinishing() : true;
            if ((Build.VERSION.SDK_INT < 17 || !zIsDestroyed) && this.a.get() != null) {
                EpubReaderActivity epubReaderActivity = this.a.get();
                int i = EpubReaderActivity.z0;
                epubReaderActivity.getClass();
                epubReaderActivity.H.e(new yd2(Epub.d.h(stringUIntPair2.a()), native_libsJNI.Fcac36d3c88f8930f04aa3a00f913b336(stringUIntPair2.a, stringUIntPair2), 0));
                epubReaderActivity.Y();
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
        }
    }

    public static WindowInsets F(EpubReaderActivity epubReaderActivity, final WindowInsetsControllerCompat windowInsetsControllerCompat, View view, WindowInsets windowInsets) {
        epubReaderActivity.getClass();
        epubReaderActivity.v0.c.observe(epubReaderActivity, new Observer() { // from class: rr0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WindowInsetsControllerCompat windowInsetsControllerCompat2 = windowInsetsControllerCompat;
                int i2 = EpubReaderActivity.z0;
                if (((Boolean) obj).booleanValue()) {
                    windowInsetsControllerCompat2.show(WindowInsetsCompat.Type.statusBars());
                } else {
                    windowInsetsControllerCompat2.hide(WindowInsetsCompat.Type.statusBars());
                }
            }
        });
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void G(EpubReaderActivity epubReaderActivity) {
        fr0 fr0Var = epubReaderActivity.D;
        n nVar = epubReaderActivity.H;
        yd2 yd2VarC = nVar.f;
        de2 epubReaderView = nVar.d.getEpubReaderView();
        fr0Var.getClass();
        System.currentTimeMillis();
        ae2 ae2Var = fr0Var.c;
        if (ae2Var.f(yd2VarC)) {
            cm cmVarF = yd2VarC.f();
            ak2 ak2Var = yd2VarC.b;
            int lineEnd = cmVarF.c.getLineEnd(cmVarF.c.getLineForOffset(ak2Var.c));
            if (cmVarF.a()) {
                lineEnd = cmVarF.d.length();
            }
            yd2VarC = ae2Var.c(new ak2(ak2Var.a, ak2Var.b, lineEnd), cmVarF, false);
        }
        ((k) fr0Var.e).b(epubReaderView);
        epubReaderView.setContent(yd2VarC.a);
        System.currentTimeMillis();
        ((k) fr0Var.e).a(epubReaderView, yd2VarC);
        epubReaderActivity.H.g(yd2VarC);
        epubReaderActivity.d0();
        if (epubReaderActivity.panelTop.o()) {
            epubReaderActivity.o0(true);
        }
        epubReaderActivity.C = null;
    }

    public static void H(EpubReaderActivity epubReaderActivity) {
        e91 e91Var = epubReaderActivity.l0;
        if (e91Var != null) {
            e91Var.r();
        }
        j91 j91Var = epubReaderActivity.m0;
        if (j91Var != null) {
            j91Var.d();
        }
        Cdo cdo = epubReaderActivity.k0;
        if (cdo != null) {
            dg1 dg1Var = epubReaderActivity.d.c;
            int id = cdo.getId();
            he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                io.realm.l lVarB = he0Var.a.b();
                try {
                    try {
                        vr2 vr2VarM0 = lVarB.m0(Cdo.class);
                        vr2VarM0.h("id", Integer.valueOf(id));
                        Cdo cdo2 = (Cdo) vr2VarM0.p();
                        if (cdo2 == null) {
                            lVarB.close();
                        } else {
                            lVarB.beginTransaction();
                            if (cdo2.hasServerId()) {
                                cdo2.setChangesCommitted(false);
                                cdo2.setState(1);
                            } else {
                                cdo2.deleteFromRealm();
                            }
                            lVarB.g();
                            lVarB.close();
                        }
                    } catch (Exception e2) {
                        pa.d(e2);
                        pa.i(e2);
                        e2.printStackTrace();
                        lVarB.a();
                    }
                } finally {
                    lVarB.close();
                }
            }
            epubReaderActivity.H.d.l(epubReaderActivity.k0.getId());
            epubReaderActivity.k0 = null;
        }
        epubReaderActivity.l0 = null;
    }

    public static void I(EpubReaderActivity epubReaderActivity, int i2) {
        Spannable spannable = (Spannable) epubReaderActivity.H.d.getEpubReaderView().getText();
        q91[] q91VarArr = (q91[]) spannable.getSpans(0, spannable.length(), q91.class);
        q91 q91Var = null;
        for (int i3 = 0; i3 < q91VarArr.length; i3++) {
            if (q91VarArr[i3].a == i2) {
                q91Var = q91VarArr[i3];
            } else {
                int spanStart = spannable.getSpanStart(q91VarArr[i3]);
                int spanEnd = spannable.getSpanEnd(q91VarArr[i3]);
                q91 q91Var2 = new q91(epubReaderActivity.Q(q91VarArr[i3].b, 75));
                q91Var2.a = q91VarArr[i3].a;
                spannable.removeSpan(q91VarArr[i3]);
                spannable.setSpan(q91Var2, spanStart, spanEnd, 33);
            }
        }
        EpubReaderView epubReaderView = epubReaderActivity.H.d;
        epubReaderActivity.Q(-7829368, 50);
        for (int i4 = 0; i4 < epubReaderView.a.size(); i4++) {
            int iKeyAt = epubReaderView.a.keyAt(i4);
            if (iKeyAt != i2) {
                epubReaderView.a.get(iKeyAt).b.setStrokeColor(epubReaderView.c(epubReaderView.i(epubReaderView.a.get(iKeyAt).a)));
                epubReaderView.a.get(iKeyAt).b.setColor(epubReaderView.c(epubReaderView.a.get(iKeyAt).a));
            }
        }
        if (q91Var != null) {
            epubReaderActivity.l0.a(q91Var.b);
        }
    }

    public static void J(EpubReaderActivity epubReaderActivity, Cdo cdo, boolean z) {
        epubReaderActivity.o0 = true;
        int colorIndex = cdo == null ? epubReaderActivity.c0.f : cdo.getColorIndex();
        epubReaderActivity.npOuterTriangle.setColor(epubReaderActivity.R(epubReaderActivity.l.j()[colorIndex]));
        epubReaderActivity.npInnerTriangle.setColor(epubReaderActivity.l.j()[colorIndex]);
        epubReaderActivity.npInnerFrameBackground.setBackgroundColor(epubReaderActivity.Q(epubReaderActivity.l.j()[colorIndex], 245));
        epubReaderActivity.npBorder.setBackgroundColor(epubReaderActivity.R(epubReaderActivity.l.j()[colorIndex]));
        epubReaderActivity.npTxtNote.setTextColor(epubReaderActivity.l.n());
        epubReaderActivity.npTxtNote.setTextSize((epubReaderActivity.E.d * 8.0f) / 10.0f);
        epubReaderActivity.npTxtNote.setTypeface(ma0.m(epubReaderActivity.r) ? Typeface.DEFAULT : a21.a(epubReaderActivity, epubReaderActivity.r));
        int[] iArr = new int[3];
        epubReaderActivity.l0.d.a(iArr);
        epubReaderActivity.s0 = iArr[0] - (epubReaderActivity.npPointerContainer.getWidth() / 2);
        ((FrameLayout.LayoutParams) epubReaderActivity.npPointerContainer.getLayoutParams()).setMargins(epubReaderActivity.s0, 0, 0, 0);
        if (!z) {
            String note = (cdo == null || cdo.getNote() == null) ? "" : cdo.getNote();
            TextPaint paint = epubReaderActivity.npTxtNote.getPaint();
            int iJ = qk2.j(epubReaderActivity);
            ea0 ea0Var = epubReaderActivity.E;
            int dimension = (int) (epubReaderActivity.getResources().getDimension(R.dimen.note_popup_pointer_height) + new StaticLayout(note, paint, iJ - (ea0Var.j + ea0Var.l), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight());
            ea0 ea0Var2 = epubReaderActivity.E;
            int i2 = ea0Var2.j + ea0Var2.l + dimension;
            if (iArr[2] <= (qk2.i(epubReaderActivity) * 2) / 3 || i2 <= qk2.i(epubReaderActivity) - iArr[2]) {
                epubReaderActivity.q0 = 0;
                epubReaderActivity.p0 = false;
                epubReaderActivity.r0 = iArr[2];
                ((FrameLayout.LayoutParams) epubReaderActivity.npInnerFrame.getLayoutParams()).setMargins(0, iArr[2], 0, 0);
                epubReaderActivity.npInnerFrame.requestLayout();
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, qk2.i(epubReaderActivity) - iArr[2], 0.0f);
                translateAnimation.setDuration(300L);
                translateAnimation.setFillAfter(true);
                translateAnimation.setAnimationListener(new ds0(epubReaderActivity));
                epubReaderActivity.npInnerFrame.startAnimation(translateAnimation);
            } else {
                epubReaderActivity.p0 = true;
                int i3 = qk2.i(epubReaderActivity) - iArr[2];
                epubReaderActivity.q0 = (qk2.i(epubReaderActivity) / 3) - i3;
                epubReaderActivity.r0 = qk2.i(epubReaderActivity) - (epubReaderActivity.q0 + i3);
                ((FrameLayout.LayoutParams) epubReaderActivity.npInnerFrame.getLayoutParams()).setMargins(0, epubReaderActivity.r0, 0, 0);
                epubReaderActivity.npInnerFrame.requestLayout();
                TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 0.0f, -epubReaderActivity.q0);
                translateAnimation2.setDuration(300 - r3);
                translateAnimation2.setStartOffset((int) ((i3 * 300.0f) / (epubReaderActivity.q0 + i3)));
                translateAnimation2.setFillAfter(true);
                translateAnimation2.setInterpolator(new LinearInterpolator());
                epubReaderActivity.frameEpubView.startAnimation(translateAnimation2);
                TranslateAnimation translateAnimation3 = new TranslateAnimation(0.0f, 0.0f, i3 + epubReaderActivity.q0, 0.0f);
                translateAnimation3.setDuration(300L);
                translateAnimation3.setInterpolator(new LinearInterpolator());
                translateAnimation3.setFillAfter(true);
                translateAnimation3.setAnimationListener(new cs0(epubReaderActivity));
                epubReaderActivity.npInnerFrame.startAnimation(translateAnimation3);
            }
        } else if (iArr[2] < qk2.i(epubReaderActivity) / 3) {
            epubReaderActivity.r0 = iArr[2];
            epubReaderActivity.p0 = false;
            epubReaderActivity.q0 = 0;
            ((FrameLayout.LayoutParams) epubReaderActivity.npInnerFrame.getLayoutParams()).setMargins(0, epubReaderActivity.r0, 0, 0);
            epubReaderActivity.npInnerFrame.requestLayout();
            TranslateAnimation translateAnimation4 = new TranslateAnimation(0.0f, 0.0f, qk2.i(epubReaderActivity) - epubReaderActivity.r0, 0.0f);
            translateAnimation4.setDuration(300L);
            translateAnimation4.setFillAfter(true);
            translateAnimation4.setInterpolator(new LinearInterpolator());
            translateAnimation4.setAnimationListener(new as0(epubReaderActivity, cdo));
            epubReaderActivity.npInnerFrame.startAnimation(translateAnimation4);
        } else {
            epubReaderActivity.r0 = qk2.i(epubReaderActivity) / 3;
            epubReaderActivity.p0 = true;
            int i4 = qk2.i(epubReaderActivity) - iArr[2];
            epubReaderActivity.q0 = -(epubReaderActivity.r0 - iArr[2]);
            TranslateAnimation translateAnimation5 = new TranslateAnimation(0.0f, 0.0f, 0.0f, -epubReaderActivity.q0);
            translateAnimation5.setDuration(300 - r4);
            translateAnimation5.setStartOffset((int) ((i4 * 300.0f) / ((qk2.i(epubReaderActivity) * 2) / 3)));
            translateAnimation5.setInterpolator(new LinearInterpolator());
            translateAnimation5.setFillAfter(true);
            epubReaderActivity.frameEpubView.startAnimation(translateAnimation5);
            ((FrameLayout.LayoutParams) epubReaderActivity.npInnerFrame.getLayoutParams()).setMargins(0, epubReaderActivity.r0, 0, 0);
            epubReaderActivity.npInnerFrame.requestLayout();
            TranslateAnimation translateAnimation6 = new TranslateAnimation(0.0f, 0.0f, (qk2.i(epubReaderActivity) * 2) / 3, 0.0f);
            translateAnimation6.setDuration(300L);
            translateAnimation6.setFillAfter(true);
            translateAnimation6.setInterpolator(new LinearInterpolator());
            translateAnimation6.setAnimationListener(new bs0(epubReaderActivity, cdo));
            epubReaderActivity.npInnerFrame.startAnimation(translateAnimation6);
        }
        epubReaderActivity.npFrame.setVisibility(0);
        epubReaderActivity.npTxtNote.setText(cdo != null ? cdo.getNote() : "");
    }

    public static void K(EpubReaderActivity epubReaderActivity) {
        Cdo cdoX = ((he0) epubReaderActivity.d.c).x(epubReaderActivity.e0, epubReaderActivity.H.f.c);
        if (cdoX != null) {
            epubReaderActivity.g0();
            epubReaderActivity.H.e(new yd2(cdoX.getChapterIndex(), cdoX.getStartAtomId(), cdoX.getStartOffset()));
        }
    }

    public static void L(EpubReaderActivity epubReaderActivity) {
        Cdo cdoA = ((he0) epubReaderActivity.d.c).A(epubReaderActivity.e0, epubReaderActivity.H.f.b);
        if (cdoA != null) {
            epubReaderActivity.g0();
            epubReaderActivity.H.e(new yd2(cdoA.getChapterIndex(), cdoA.getStartAtomId(), cdoA.getStartOffset()));
        }
    }

    public static void M(EpubReaderActivity epubReaderActivity, Cdo cdo, int i2) {
        j91 j91Var = epubReaderActivity.m0;
        if (j91Var != null) {
            j91Var.d();
        }
        if (epubReaderActivity.l0.o()) {
            int iMin = Math.min(epubReaderActivity.H.d.getWidth(), epubReaderActivity.H.d.getHeight());
            ea0 ea0Var = epubReaderActivity.E;
            j91 j91Var2 = new j91(epubReaderActivity.H.d, epubReaderActivity.l, ea0Var, iMin - (ea0Var.l * 2), epubReaderActivity.X, cdo == null);
            epubReaderActivity.m0 = j91Var2;
            j91Var2.e();
            j91Var2.e = i2;
            j91Var2.l[i2].a();
            int[] iArr = new int[3];
            int[] iArr2 = new int[3];
            epubReaderActivity.l0.c.a(iArr);
            epubReaderActivity.l0.d.a(iArr2);
            int iA = iArr[1] == iArr2[1] ? defpackage.d.a(iArr2[0], iArr[0], 2, iArr[0]) : epubReaderActivity.H.d.getWidth() / 2;
            if (cdo != null) {
                epubReaderActivity.l0();
            }
            j91 j91Var3 = epubReaderActivity.m0;
            int i3 = iArr[1];
            j91Var3.m = iA;
            j91Var3.n = i3;
            if (j91Var3.d.isShowing()) {
                j91Var3.d.update(j91Var3.b(), j91Var3.c(), j91Var3.q, -1);
            } else {
                j91Var3.d.showAtLocation(j91Var3.b, 0, j91Var3.b(), j91Var3.c());
            }
            ((FrameLayout.LayoutParams) j91Var3.a.highlightMenuTriangle.getLayoutParams()).leftMargin = j91Var3.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void N(ir.mservices.mybook.reader.epub.EpubReaderActivity r10, defpackage.de2 r11, defpackage.qs0 r12, boolean r13) {
        /*
            dr0 r0 = r10.c0
            int r0 = r0.h
            r1 = 1
            r2 = 2
            if (r0 == 0) goto L22
            if (r0 == r1) goto L18
            if (r0 == r2) goto Ld
            goto L1f
        Ld:
            zn r10 = r10.d0
            jp r10 = r10.getBook()
            java.lang.String r10 = r10.getTitle()
            goto L53
        L18:
            if (r12 == 0) goto L1f
            java.lang.String r10 = r12.a
            if (r10 == 0) goto L1f
            goto L53
        L1f:
            java.lang.String r10 = ""
            goto L53
        L22:
            if (r12 == 0) goto L49
            java.lang.String r0 = r12.a
            if (r0 == 0) goto L49
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            zn r10 = r10.d0
            jp r10 = r10.getBook()
            java.lang.String r10 = r10.getTitle()
            r0.append(r10)
            java.lang.String r10 = "  |  "
            r0.append(r10)
            java.lang.String r10 = r12.a
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            goto L53
        L49:
            zn r10 = r10.d0
            jp r10 = r10.getBook()
            java.lang.String r10 = r10.getTitle()
        L53:
            if (r13 == 0) goto L90
            eg1 r11 = r11.getContainer()
            ir.taaghche.taaghche_epub.view.EpubReaderView r11 = (ir.taaghche.taaghche_epub.view.EpubReaderView) r11
            r11.getClass()
            android.view.animation.ScaleAnimation r12 = new android.view.animation.ScaleAnimation
            android.widget.TextView r13 = r11.l
            int r13 = r13.getWidth()
            int r13 = r13 / r2
            float r8 = (float) r13
            android.widget.TextView r13 = r11.l
            int r13 = r13.getHeight()
            int r13 = r13 / r2
            float r9 = (float) r13
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 0
            r3 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2 = 100
            r12.setDuration(r2)
            r12.setFillAfter(r1)
            ms0 r13 = new ms0
            r13.<init>(r11, r10)
            r12.setAnimationListener(r13)
            android.widget.TextView r10 = r11.l
            r10.startAnimation(r12)
            goto L97
        L90:
            eg1 r11 = r11.getContainer()
            r11.setHeader(r10)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.mybook.reader.epub.EpubReaderActivity.N(ir.mservices.mybook.reader.epub.EpubReaderActivity, de2, qs0, boolean):void");
    }

    public static void O(EpubReaderActivity epubReaderActivity, de2 de2Var, yd2 yd2Var, boolean z) {
        int i2 = epubReaderActivity.c0.i;
        String strA = i2 != 0 ? i2 != 1 ? "" : epubReaderActivity.f0 ? tf3.a(epubReaderActivity.D.l(yd2Var)) : String.valueOf(epubReaderActivity.D.l(yd2Var)) : epubReaderActivity.U(yd2Var, epubReaderActivity.f0);
        if (!z) {
            de2Var.getContainer().setFooter(strA);
            return;
        }
        EpubReaderView epubReaderView = (EpubReaderView) de2Var.getContainer();
        epubReaderView.getClass();
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, epubReaderView.m.getWidth() / 2, epubReaderView.m.getHeight() / 2);
        scaleAnimation.setDuration(100L);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setAnimationListener(new ns0(epubReaderView, strA));
        epubReaderView.m.startAnimation(scaleAnimation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void P(ir.mservices.mybook.reader.epub.EpubReaderActivity r11) {
        /*
            fr0 r0 = r11.D
            ir.mservices.mybook.reader.epub.EpubReaderActivity$n r1 = r11.H
            yd2 r1 = r1.f
            ae2 r0 = r0.c
            boolean r0 = r0.g(r1)
            if (r0 == 0) goto L10
            goto Lac
        L10:
            fr0 r0 = r11.D
            ir.mservices.mybook.reader.epub.EpubReaderActivity$n r1 = r11.H
            yd2 r2 = r1.f
            ir.taaghche.taaghche_epub.view.EpubReaderView r1 = r1.d
            de2 r1 = r1.getEpubReaderView()
            r0.getClass()
            java.lang.System.currentTimeMillis()
            ae2 r3 = r0.c
            boolean r4 = r3.g(r2)
            r5 = 1
            r4 = r4 ^ r5
            if (r4 != 0) goto L2d
            goto L80
        L2d:
            cm r4 = r2.f()
            ak2 r6 = r2.b
            android.text.StaticLayout r7 = r4.c
            int r8 = r6.c
            int r7 = r7.getLineForOffset(r8)
            int r8 = r6.c
            android.text.Spannable r9 = r4.d
            int r9 = r9.length()
            r10 = 0
            if (r8 != r9) goto L4d
            int r6 = r6.c
            if (r6 <= 0) goto L4d
            int r7 = r7 + 1
            goto L60
        L4d:
            if (r7 != 0) goto L60
            dm r6 = r3.a
            cm r4 = r6.f(r4)
            if (r4 != 0) goto L58
            goto L80
        L58:
            android.text.StaticLayout r2 = r4.c
            int r2 = r2.getLineCount()
            r6 = 1
            goto L62
        L60:
            r2 = r7
            r6 = 0
        L62:
            android.text.StaticLayout r7 = r4.c
            int r2 = r2 - r5
            int r2 = r7.getLineStart(r2)
            boolean r7 = r4.a()
            if (r7 == 0) goto L70
            goto L71
        L70:
            r10 = r2
        L71:
            ak2 r2 = new ak2
            xd r7 = r4.b
            int r7 = r7.e
            long r8 = r4.a
            r2.<init>(r7, r8, r10)
            yd2 r2 = r3.c(r2, r4, r6)
        L80:
            gr0 r3 = r0.e
            ir.mservices.mybook.reader.epub.EpubReaderActivity$k r3 = (ir.mservices.mybook.reader.epub.EpubReaderActivity.k) r3
            r3.b(r1)
            java.lang.CharSequence r3 = r2.a
            r1.setContent(r3)
            java.lang.System.currentTimeMillis()
            gr0 r0 = r0.e
            ir.mservices.mybook.reader.epub.EpubReaderActivity$k r0 = (ir.mservices.mybook.reader.epub.EpubReaderActivity.k) r0
            r0.a(r1, r2)
            ir.mservices.mybook.reader.epub.EpubReaderActivity$n r0 = r11.H
            r0.g(r2)
            r11.d0()
            ir.mservices.presentation.views.AlphaAnimatingLayout r0 = r11.panelTop
            boolean r0 = r0.o()
            if (r0 == 0) goto La9
            r11.o0(r5)
        La9:
            r0 = 0
            r11.C = r0
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.mybook.reader.epub.EpubReaderActivity.P(ir.mservices.mybook.reader.epub.EpubReaderActivity):void");
    }

    public static ij3 V(String str) {
        return str.equalsIgnoreCase("Night") ? new k92() : str.equalsIgnoreCase("Gray") ? new p71() : str.equalsIgnoreCase("Sepia") ? new x73() : new vw3();
    }

    public final int Q(int i2, int i3) {
        return Color.argb(i3, Math.min(Color.red(i2), 255), Math.min(Color.green(i2), 255), Math.min(Color.blue(i2), 255));
    }

    public final int R(int i2) {
        return Color.argb(Color.alpha(i2), Math.min(Math.round(Color.red(i2) * 0.9f), 255), Math.min(Math.round(Color.green(i2) * 0.9f), 255), Math.min(Math.round(Color.blue(i2) * 0.9f), 255));
    }

    public final void S(de2 de2Var, yd2 yd2Var, boolean z) {
        io.realm.l lVar;
        Cdo[] cdoArr;
        Cdo[] cdoArr2;
        yd2 yd2Var2 = yd2Var;
        dg1 dg1Var = this.d.c;
        int i2 = this.e0;
        int i3 = yd2Var2.g;
        long j2 = yd2Var2.b.b;
        long j3 = yd2Var2.c.b;
        he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            if (wv2.l()) {
                int iE = he0Var.e.e();
                io.realm.l lVarB = he0Var.a.b();
                try {
                    vr2 vr2VarM0 = lVarB.m0(Cdo.class);
                    vr2VarM0.h("bookId", Integer.valueOf(i2));
                    vr2VarM0.h("accountId", Integer.valueOf(iE));
                    vr2VarM0.h(Cdo.COL_CHAPTER_INDEX, Integer.valueOf(i3));
                    vr2VarM0.h("state", 0);
                    vr2VarM0.a();
                    lVar = lVarB;
                    try {
                        vr2VarM0.b(Cdo.COL_START_ATOM_ID, j2, j3);
                        vr2VarM0.y();
                        vr2VarM0.b(Cdo.COL_END_ATOM_ID, j2, j3);
                        vr2VarM0.y();
                        vr2VarM0.a();
                        vr2VarM0.a();
                        vr2VarM0.w();
                        vr2VarM0.q(Cdo.COL_START_ATOM_ID, j2);
                        vr2VarM0.f();
                        vr2VarM0.q(Cdo.COL_END_ATOM_ID, j3);
                        vr2VarM0.f();
                        vr2VarM0.f();
                        List listA0 = lVar.a0(vr2VarM0.m());
                        Cdo[] cdoArr3 = new Cdo[listA0.size()];
                        listA0.toArray(cdoArr3);
                        lVar.close();
                        cdoArr = cdoArr3;
                    } catch (Throwable th) {
                        th = th;
                        if (lVar != null) {
                            try {
                                lVar.close();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    lVar = lVarB;
                }
            } else {
                cdoArr = new Cdo[0];
            }
        }
        int length = cdoArr.length;
        int i4 = 0;
        while (i4 < length) {
            Cdo cdo = cdoArr[i4];
            if ((cdo.getEndAtomId() != yd2Var2.b.b || cdo.getEndOffset() > yd2Var2.b.c) && (cdo.getStartAtomId() != yd2Var2.c.b || cdo.getStartOffset() < yd2Var2.c.c)) {
                e91 e91Var = new e91(de2Var, null);
                int id = cdo.getId();
                long startAtomId = cdo.getStartAtomId();
                int startOffset = cdo.getStartOffset();
                long endAtomId = cdo.getEndAtomId();
                int endOffset = cdo.getEndOffset();
                q91 q91Var = new q91(this.l.j()[cdo.getColorIndex()]);
                q91Var.a = id;
                cdoArr2 = cdoArr;
                e91Var.s(yd2Var, startAtomId, startOffset, endAtomId, endOffset, q91Var);
                if (z) {
                    de2Var.post(new b(de2Var, e91Var, cdo));
                } else {
                    T(de2Var, e91Var, cdo);
                }
            } else {
                cdoArr2 = cdoArr;
            }
            i4++;
            yd2Var2 = yd2Var;
            cdoArr = cdoArr2;
        }
    }

    public final void T(de2 de2Var, e91 e91Var, Cdo cdo) {
        int iA;
        if (ma0.m(cdo.getNote())) {
            ((EpubReaderView) de2Var.getContainer()).l(cdo.getId());
            return;
        }
        int[] iArr = {-1, -1, -1};
        if (e91Var != null) {
            e91Var.c.a(iArr);
            iA = defpackage.d.a(iArr[2], iArr[1], 2, iArr[1]);
        } else {
            iA = -1;
        }
        ((EpubReaderView) de2Var.getContainer()).a(cdo.getId(), this.l.j()[cdo.getColorIndex()], iA, this.E.j, e91Var);
    }

    public final String U(yd2 yd2Var, boolean z) {
        return z ? tf3.b(String.format(Locale.getDefault(), "%d   %s   %d", Integer.valueOf(this.D.l(yd2Var)), getString(R.string.from), Integer.valueOf(this.D.f))) : String.format(Locale.getDefault(), "%d   %s   %d", Integer.valueOf(this.D.l(yd2Var)), getString(R.string.of), Integer.valueOf(this.D.f));
    }

    public final void W() {
        if (this.U) {
            return;
        }
        this.U = true;
        if (this.T) {
            this.imgBackground.startAnimation(this.R);
            this.imgBigImage.setBitmap(this.N);
            this.imgBigImage.startAnimation(this.P);
        } else {
            this.imgBackground.startAnimation(this.R);
            this.imgBigImage.setBitmap(this.N);
            this.imgBigImage.startAnimation(this.S);
        }
    }

    public final void X() {
        View view = this.t0;
        if (view == null || !this.n0) {
            return;
        }
        this.rootView.removeView(view);
        this.n0 = false;
    }

    public final void Y() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.loadingPage.getWidth() * (this.f0 ? 1 : -1), 0.0f, 0.0f);
        translateAnimation.setDuration(410L);
        translateAnimation.setStartOffset(30L);
        translateAnimation.setAnimationListener(new a());
        this.loadingPageLine.setVisibility(0);
        this.loadingPage.startAnimation(translateAnimation);
    }

    public final void Z(boolean z) {
        if (this.o0 && z) {
            return;
        }
        this.o0 = true;
        if (!z) {
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
            translateAnimation.setDuration(0L);
            translateAnimation.setFillAfter(true);
            this.frameEpubView.startAnimation(translateAnimation);
            this.npFrame.clearAnimation();
            this.npFrame.setVisibility(8);
            this.o0 = false;
            return;
        }
        this.npFrame.setVisibility(0);
        if (this.p0) {
            int height = (this.q0 * 300) / this.npInnerFrame.getHeight();
            TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, -this.q0, 0.0f);
            translateAnimation2.setDuration(height);
            translateAnimation2.setInterpolator(new LinearInterpolator());
            translateAnimation2.setFillAfter(true);
            this.frameEpubView.startAnimation(translateAnimation2);
        }
        TranslateAnimation translateAnimation3 = new TranslateAnimation(0.0f, 0.0f, 0.0f, this.npInnerFrame.getHeight());
        translateAnimation3.setDuration(300L);
        translateAnimation3.setFillAfter(true);
        translateAnimation3.setInterpolator(new LinearInterpolator());
        translateAnimation3.setAnimationListener(new f());
        this.npInnerFrame.startAnimation(translateAnimation3);
        this.q0 = 0;
    }

    public final void a0(Intent intent, boolean z) {
        ea0 ea0VarF;
        String strO;
        zn znVarQ = ((he0) this.d.c).q(intent.getExtras().getInt("id"));
        this.d0 = znVarQ;
        this.e0 = znVarQ.getBook().getId();
        this.f0 = this.d0.getBook().isRtl();
        StringBuilder sbA = p12.a("EpubReaderActivity:initialize:");
        sbA.append(this.d0.getBook().getTitle());
        pa.c(sbA.toString());
        try {
            String str = Build.MANUFACTURER;
            String str2 = Build.MODEL;
            if ((!ma0.m(str2) && !ma0.m(str) && "samsung".equalsIgnoreCase(str) && (str2.startsWith("GT-N") || str2.startsWith("SM-N") || str2.startsWith("SM-P"))) || this.d0.getBook().isSubscribed(this.e.d().id)) {
                getWindow().setFlags(8192, 8192);
            }
        } catch (Exception e2) {
            pa.d(e2);
            pa.i(e2);
            e2.printStackTrace();
        }
        this.h.d(new ne3(this.e0, 1, this.d0.getBook().isSample(), this.d0.getBook().isBorrowed()));
        EpubNoteDialogFragment epubNoteDialogFragment = this.u0;
        if (epubNoteDialogFragment != null) {
            try {
                epubNoteDialogFragment.txtNote.setEnabled(false);
            } catch (Exception unused) {
            }
            epubNoteDialogFragment.f = false;
            epubNoteDialogFragment.w2();
        }
        Z(false);
        dr0 dr0Var = new dr0(getApplicationContext(), this.f0);
        this.c0 = dr0Var;
        ij3 ij3VarV = V(dr0Var.e);
        this.l = ij3VarV;
        if (ij3VarV instanceof vw3) {
            this.k = this.f0 ? this.whiteMode : this.whiteModeInEnglish;
        } else if (ij3VarV instanceof x73) {
            this.k = this.f0 ? this.sepiaMode : this.sepiaModeInEnglish;
        } else if (ij3VarV instanceof p71) {
            this.k = this.f0 ? this.grayMode : this.grayModeInEnglish;
        } else if (ij3VarV instanceof k92) {
            this.k = this.f0 ? this.nightMode : this.nightModeInEnglish;
        }
        if (this.f0) {
            String str3 = this.c0.d;
            this.r = str3;
            this.F.g(str3);
            this.G.g(this.r);
            this.fontSpinner.setOnItemSelectedListener(new ur0(this));
            z11 z11Var = new z11(this, this.l);
            this.q = z11Var;
            this.fontSpinner.setAdapter((SpinnerAdapter) z11Var);
            this.fontSpinner.setSelection(z11.c(this.r), false);
            this.F.g(this.r);
            this.G.g(this.r);
        } else {
            this.F.setFontTypeface(Typeface.DEFAULT);
            this.G.setFontTypeface(Typeface.DEFAULT);
            this.themeRow.setVisibility(8);
            this.divider4.setVisibility(8);
            this.fontSpinner.setVisibility(8);
            this.themeRowInEnglish.setVisibility(0);
            this.fontTitle.setText(getResources().getString(R.string.epub_theme));
            this.notJustifyBtn.setScaleX(-1.0f);
        }
        this.settingPanel.getLayoutParams().width = Math.min(qk2.j(this), qk2.i(this));
        n0();
        try {
            ea0VarF = t81.f(this, this.f0);
        } catch (Exception e3) {
            pa.d(e3);
            pa.i(e3);
            ea0VarF = null;
        }
        ea0 ea0Var = new ea0(ea0VarF);
        this.E = ea0Var;
        ea0Var.b(this.c0.b);
        this.E.a(this.c0.c);
        ea0 ea0Var2 = this.E;
        ea0Var2.b = this.f0;
        this.fontSizeTextView.setText(tf3.a(ea0Var2.d));
        this.fontLineSpaceTextView.setText(tf3.a(this.E.e));
        try {
            strO = my0.o(getResources().openRawResource(R.raw.epubstyle));
        } catch (IOException e4) {
            pa.d(e4);
            pa.i(e4);
            strO = "";
        }
        k kVar = this.Y;
        ea0 ea0Var3 = this.E;
        int iJ = qk2.j(this);
        ea0 ea0Var4 = this.E;
        int i2 = iJ - (ea0Var4.j + ea0Var4.l);
        int i3 = qk2.i(this) - qk2.c(131.0f, this);
        ea0 ea0Var5 = this.E;
        fr0 fr0Var = new fr0(kVar, strO, ea0Var3, i2, i3 - (ea0Var5.m + ea0Var5.k));
        this.D = fr0Var;
        fr0Var.c(this, this.l);
        if (this.f0) {
            this.D.b(this, this.c0.d);
        }
        if (z) {
            this.F.m(this.b0);
            this.G.m(this.b0);
            this.F.m(this.a0);
            this.G.m(this.a0);
            EpubContentDialogFragment epubContentDialogFragment = this.y;
            if (epubContentDialogFragment != null) {
                epubContentDialogFragment.close();
            }
            oa3 oa3Var = this.A;
            if (oa3Var != null) {
                oa3Var.dismissAllowingStateLoss();
            }
            SendQuoteFragment sendQuoteFragment = this.z;
            if (sendQuoteFragment != null) {
                sendQuoteFragment.dismiss();
            }
            if (this.panelTop.o()) {
                o0(true);
            }
            j91 j91Var = this.m0;
            if (j91Var != null) {
                j91Var.d();
            }
            e91 e91Var = this.l0;
            if (e91Var != null) {
                e91Var.m();
            }
            EpubNoteDialogFragment epubNoteDialogFragment2 = this.u0;
            if (epubNoteDialogFragment2 != null && epubNoteDialogFragment2.isVisible()) {
                this.u0.dismiss();
            }
            if (this.searchButtonsPanel.o()) {
                this.searchButtonsPanel.p();
            }
            yl3.c cVar = this.I;
            if (cVar != null && cVar.isShown()) {
                ((yl3.d) this.I).c();
            }
            this.bigImageContainer.setVisibility(8);
            n nVar = this.H;
            fr0 fr0Var2 = this.D;
            boolean z2 = this.f0;
            l lVar = this.Z;
            nVar.b = fr0Var2;
            nVar.c = lVar;
            nVar.i = z2;
            if (t6.b(nVar.j) != 0) {
                nVar.a = new kc3(z2);
            } else {
                nVar.a = new kc3(z2);
            }
            nVar.d.g.remove(nVar.m);
            nVar.d.h.remove(nVar.k);
            nVar.e.g.remove(nVar.m);
            nVar.e.h.remove(nVar.k);
            nVar.d();
        } else {
            this.H = new n(this.D, this.F, this.G, this.f0, this.Z);
        }
        if (this.f0) {
            this.seekBar.setRotationY(180.0f);
        } else {
            this.seekBar.setRotationY(0.0f);
        }
        this.seekBar.setOnTouchListener(new is0(this));
        this.settingBrightnessSeekBar.setOnSeekBarChangeListener(new tr0(this));
        this.B = null;
        m0();
        BookCoverImageView bookCoverImageView = this.loadingPageCover;
        bookCoverImageView.setForeground(ContextCompat.getDrawable(bookCoverImageView.U, R.color.transparent));
        this.loadingPageCover.y(this.g.b(this.d0.getBook().isAudioBook(), this.d0.getBook().getId(), this.d0.getBook().getCoverUri()), this.d0.getBook().isShowOverlay());
        if (!this.d0.getBook().matchWithFilter(1) && this.d0.getBook().matchWithFilter(2)) {
            this.loadingPageCover.C();
            this.loadingPageCover.l0 = qk2.c(150.0f, this);
        } else {
            this.loadingPageCover.A();
        }
        this.loadingPage.setVisibility(0);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -qk2.j(this), 0.0f, 0.0f);
        translateAnimation.setDuration(0L);
        translateAnimation.setFillAfter(true);
        if (this.d0.getBook().getCurrentPrice(this.f.e()) == 0.0f) {
            this.btnPanelBuy.setText(getResources().getString(R.string.download_full_version));
        } else {
            this.btnPanelBuy.setText(getResources().getString(R.string.buy_full_version));
        }
        this.panelTop.post(new o(z));
        pa.e(this, getResources().getString(R.string.epub_reader), "EpubReaderActivity");
    }

    public final boolean b0() {
        yd2 yd2Var;
        ak2 ak2Var;
        int i2;
        n nVar = this.H;
        return nVar == null || (yd2Var = nVar.f) == null || (ak2Var = yd2Var.c) == null || !((i2 = ak2Var.c) == 0 || i2 == yd2Var.c().d.length());
    }

    @OnClick({R.id.epubTopPanelBuyFullVersion})
    public void buyFullVersionClick() {
        if (this.d0.getBook().isSample()) {
            super.onBackPressed();
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.putExtra("FIRST_FRAGMENT", 1004);
            intent.putExtra("FRAGMENT_BOOK_DETAILS_ECOMMERCE_LIST", "epubReader");
            intent.putExtras(this.d0.getBook().serialize(new Bundle()));
            startActivity(intent);
        }
    }

    public final void c0() {
        yd2 readPortionPage = this.d0.getBook().getReadPortionPage();
        if (readPortionPage == null) {
            readPortionPage = new yd2(0, 0L, 0);
        }
        try {
            pa.c("EpubReaderActivity:loadLastReadingPage:" + readPortionPage.toString());
            this.H.e(readPortionPage);
        } catch (Exception e2) {
            pa.d(e2);
            pa.i(e2);
            if (((int) this.D.a.c().b()) == 0) {
                e2.printStackTrace();
                if (new File(this.d0.getStoragePath()).exists()) {
                    new File(this.d0.getStoragePath()).delete();
                }
                g60 g60Var = this.e;
                int i2 = this.e0;
                g60Var.a.edit().putBoolean("CORRUPTED" + i2, true).apply();
                super.onBackPressed();
                return;
            }
            this.H.e(readPortionPage.g < ((int) this.D.a.c().b()) ? new yd2(readPortionPage.g, 0L, 0) : new yd2(0, 0L, 0));
        }
        this.p = true;
    }

    @OnClick({R.id.epubSettingCloseBtn})
    public void closeSetting() {
        p0();
    }

    public final void d0() {
        int iE;
        int iE2;
        int iJ;
        int[] iArr;
        int i2;
        int[] iArr2;
        if (this.j0) {
            this.j0 = false;
            try {
                if (wv2.m() && !this.d0.getBook().isSample()) {
                    this.d.b.Y(this.d0.getBook().getId(), new h());
                }
            } catch (Exception e2) {
                pa.d(e2);
                pa.i(e2);
                e2.printStackTrace();
            }
        }
        m0();
        SeekBar seekBar = this.seekBar;
        fr0 fr0Var = this.D;
        yd2 yd2Var = this.H.f;
        seekBar.setProgress(fr0Var.o(yd2Var) ? 100 : fr0Var.p(yd2Var) ? 0 : (int) ((fr0Var.l(yd2Var) / fr0Var.f) * 100.0f));
        fr0 fr0Var2 = this.D;
        boolean z = fr0Var2.k;
        boolean z2 = true;
        if (z) {
            yd2 yd2Var2 = this.H.f;
            if (!z) {
                throw new IllegalStateException("EpubController is not in search state.");
            }
            boolean z3 = (yd2Var2.d() == -1 && fr0Var2.e(yd2Var2) == null) ? false : true;
            fr0 fr0Var3 = this.D;
            yd2 yd2Var3 = this.H.f;
            if (!fr0Var3.k) {
                throw new IllegalStateException("EpubController is not in search state.");
            }
            boolean z4 = (yd2Var3.g() == -1 && fr0Var3.f(yd2Var3) == null) ? false : true;
            if (!(z3 && this.f0) && (!z4 || this.f0)) {
                this.imgNextSearch.setVisibility(4);
            } else {
                this.imgNextSearch.setVisibility(0);
            }
            if ((!z3 || this.f0) && !(z4 && this.f0)) {
                this.imgPrevSearch.setVisibility(4);
            } else {
                this.imgPrevSearch.setVisibility(0);
            }
            this.searchButtonsPanel.setVisibility(0);
        } else {
            this.searchButtonsPanel.setVisibility(8);
        }
        e91 e91Var = this.l0;
        if (e91Var != null) {
            if ((e91Var.m || e91Var.p) || !e91Var.n) {
                yd2 yd2Var4 = this.H.f;
                Layout layout = e91Var.q.getLayout();
                e91Var.q.getLocationInWindow(e91Var.s);
                e91Var.r = layout;
                e91Var.u = yd2Var4;
                e91Var.v = (Spannable) e91Var.q.getText();
                if (e91Var.m) {
                    if (e91Var.A) {
                        iE = e91Var.e(e91Var.k, yd2Var4);
                        iE2 = e91Var.k(layout, (Spannable) yd2Var4.a, e91Var.B, layout.getHeight() + 1, false);
                    } else {
                        iE = e91Var.k(layout, (Spannable) yd2Var4.a, e91Var.B, 1, true);
                        iE2 = e91Var.e(e91Var.l, yd2Var4);
                    }
                } else if (!e91Var.p) {
                    iE = e91Var.e(e91Var.k, yd2Var4);
                    iE2 = e91Var.e(e91Var.l, yd2Var4);
                } else if (e91Var.A) {
                    if (e91Var.e(e91Var.g, yd2Var4) == -1) {
                        int iK = e91Var.k(layout, (Spannable) yd2Var4.a, e91Var.B, e91Var.q.getHeight() + 1, true);
                        int[] iArr3 = {iK, iK + 1};
                        e91Var.t((Spannable) yd2Var4.a, iK, iArr3);
                        iJ = e91Var.j(e91Var.r, e91Var.v, iArr3[0], true);
                        ak2 ak2VarG = e91Var.g(iJ, iJ < e91Var.v.length());
                        if (e91Var.g.b(ak2VarG) >= 0) {
                            e91Var.k = ak2VarG;
                            e91Var.c(e91Var.v, iArr3);
                            iArr2 = iArr3;
                            i2 = -1;
                        } else {
                            int iK2 = e91Var.k(layout, (Spannable) yd2Var4.a, e91Var.B, e91Var.q.getHeight() + 1, false);
                            int[] iArr4 = {iK2 - 1, iK2};
                            e91Var.t((Spannable) yd2Var4.a, iK2, iArr4);
                            int iJ2 = e91Var.j(e91Var.r, e91Var.v, iArr4[1], false);
                            e91Var.l = e91Var.g(iJ2, false);
                            e91Var.b(e91Var.v, iArr4);
                            iArr2 = iArr4;
                            i2 = iJ2;
                            iJ = -1;
                        }
                        e91Var.e = iArr2[0];
                        e91Var.f = iArr2[1];
                        iE = iJ;
                        iE2 = i2;
                    } else {
                        iE = e91Var.e(e91Var.g, yd2Var4);
                        e91Var.e = iE;
                        int iK3 = e91Var.k(layout, (Spannable) yd2Var4.a, e91Var.B, layout.getHeight() + 1, false);
                        e91Var.f = e91Var.e(e91Var.h, yd2Var4);
                        int i3 = iK3 - 1;
                        int[] iArr5 = {i3, iK3};
                        e91Var.t((Spannable) yd2Var4.a, i3, iArr5);
                        iE2 = e91Var.j(e91Var.r, e91Var.v, iArr5[1], false);
                        if (iE > iE2) {
                            iE = iArr5[0];
                            iE2 = e91Var.f;
                        }
                        e91Var.l = e91Var.g(iE2, false);
                    }
                } else if (e91Var.e(e91Var.h, yd2Var4) == -1) {
                    int iK4 = e91Var.k(layout, (Spannable) yd2Var4.a, e91Var.B, 1, false);
                    int[] iArr6 = {Math.max(0, iK4 - 1), Math.max(1, iK4)};
                    e91Var.t((Spannable) yd2Var4.a, iK4, iArr6);
                    int iJ3 = e91Var.j(e91Var.r, e91Var.v, iArr6[1], false);
                    ak2 ak2VarG2 = e91Var.g(iJ3, iJ3 == 0);
                    if (e91Var.h.b(ak2VarG2) < 0) {
                        e91Var.l = ak2VarG2;
                        e91Var.b(e91Var.v, iArr6);
                        iArr = iArr6;
                        i2 = iJ3;
                        iJ = -1;
                    } else {
                        int iK5 = e91Var.k(layout, (Spannable) yd2Var4.a, e91Var.B, 1, true);
                        int[] iArr7 = {iK5, iK5 + 1};
                        e91Var.t((Spannable) yd2Var4.a, iK5, iArr7);
                        iJ = e91Var.j(e91Var.r, e91Var.v, iArr7[0], true);
                        e91Var.k = e91Var.g(iJ, true);
                        e91Var.c(e91Var.v, iArr7);
                        iArr = iArr7;
                        i2 = -1;
                    }
                    e91Var.e = iArr[0];
                    e91Var.f = iArr[1];
                    iE = iJ;
                    iE2 = i2;
                } else {
                    int iE3 = e91Var.e(e91Var.h, yd2Var4);
                    e91Var.f = iE3;
                    int iK6 = e91Var.k(layout, (Spannable) yd2Var4.a, e91Var.B, 1, true);
                    e91Var.e = e91Var.e(e91Var.g, yd2Var4);
                    int[] iArr8 = {iK6, iK6 + 1};
                    e91Var.t((Spannable) yd2Var4.a, iK6, iArr8);
                    int iJ4 = e91Var.j(e91Var.r, e91Var.v, iArr8[0], true);
                    if (iJ4 > iE3) {
                        iE = e91Var.e;
                        iE2 = iArr8[1];
                    } else {
                        iE = iJ4;
                        iE2 = iE3;
                    }
                    e91Var.l = e91Var.g(iE2, false);
                }
                if (iE == -1) {
                    e91Var.d(layout, 0, e91Var.t);
                    hc0 hc0Var = e91Var.c;
                    int[] iArr9 = e91Var.t;
                    hc0Var.e(iArr9[0], iArr9[1], iArr9[2]);
                    e91Var.c.b();
                    iE = 0;
                } else if (e91Var.o) {
                    e91Var.d(layout, iE, e91Var.t);
                    if (e91Var.c.c()) {
                        hc0 hc0Var2 = e91Var.c;
                        int[] iArr10 = e91Var.t;
                        hc0Var2.d(iArr10[0], iArr10[1], iArr10[2]);
                    } else {
                        hc0 hc0Var3 = e91Var.c;
                        int[] iArr11 = e91Var.t;
                        hc0Var3.f(iArr11[0], iArr11[1], iArr11[2]);
                    }
                } else {
                    e91Var.d(layout, iE, e91Var.t);
                    hc0 hc0Var4 = e91Var.c;
                    int[] iArr12 = e91Var.t;
                    hc0Var4.e(iArr12[0], iArr12[1], iArr12[2]);
                }
                if (iE2 == -1) {
                    iE2 = yd2Var4.a.length();
                    e91Var.d(layout, iE2, e91Var.t);
                    hc0 hc0Var5 = e91Var.d;
                    int[] iArr13 = e91Var.t;
                    hc0Var5.e(iArr13[0], iArr13[1], iArr13[2]);
                    e91Var.d.b();
                } else if (e91Var.o) {
                    e91Var.d(layout, iE2, e91Var.t);
                    if (e91Var.d.c()) {
                        hc0 hc0Var6 = e91Var.d;
                        int[] iArr14 = e91Var.t;
                        hc0Var6.d(iArr14[0], iArr14[1], iArr14[2]);
                    } else {
                        hc0 hc0Var7 = e91Var.d;
                        int[] iArr15 = e91Var.t;
                        hc0Var7.f(iArr15[0], iArr15[1], iArr15[2]);
                    }
                } else {
                    e91Var.d(layout, iE2, e91Var.t);
                    hc0 hc0Var8 = e91Var.d;
                    int[] iArr16 = e91Var.t;
                    hc0Var8.e(iArr16[0], iArr16[1], iArr16[2]);
                }
                if (!e91Var.m && !e91Var.p) {
                    z2 = false;
                }
                if (z2 || e91Var.o()) {
                    e91Var.n(iE, iE2);
                } else {
                    e91Var.i = 0;
                    e91Var.j = 0;
                }
                if (e91Var.m) {
                    if (e91Var.A) {
                        e91Var.l = e91Var.f();
                    } else {
                        e91Var.k = e91Var.h();
                    }
                }
            }
        }
    }

    @OnClick({R.id.epubReaderDecreaseBrightness})
    public void decreaseBrightness() {
        this.settingBrightnessSeekBar.setProgress(r0.getProgress() - 10);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        yl3.c cVar;
        yl3.c cVar2;
        int action = keyEvent.getAction();
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 24) {
            if (action != 0 || !this.H.c() || (cVar = this.I) == null || !cVar.isShown()) {
                return true;
            }
            ((yl3.d) this.I).c();
            return true;
        }
        if (keyCode != 25) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (action != 0 || !this.H.b() || (cVar2 = this.I) == null || !cVar2.isShown()) {
            return true;
        }
        ((yl3.d) this.I).c();
        return true;
    }

    public final String e0(Spannable spannable) {
        String string = spannable.toString();
        mt1[] mt1VarArr = (mt1[]) spannable.getSpans(0, spannable.length(), mt1.class);
        if (mt1VarArr != null && mt1VarArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int length = mt1VarArr.length - 1; length >= 0; length--) {
                if (mt1VarArr[length].l.contains("#")) {
                    int spanStart = spannable.getSpanStart(mt1VarArr[length]);
                    int spanEnd = spannable.getSpanEnd(mt1VarArr[length]);
                    arrayList.add(Integer.valueOf(spanStart));
                    arrayList2.add(Integer.valueOf(spanEnd));
                }
            }
            if (arrayList.size() > 0) {
                int size = arrayList.size();
                Integer[] numArr = new Integer[size];
                Integer[] numArr2 = new Integer[arrayList2.size()];
                arrayList.toArray(numArr);
                arrayList2.toArray(numArr2);
                for (int i2 = 0; i2 < size; i2++) {
                    for (int i3 = 1; i3 < size; i3++) {
                        int i4 = i3 - 1;
                        if (numArr[i4].intValue() < numArr[i3].intValue()) {
                            int iIntValue = numArr[i4].intValue();
                            numArr[i4] = numArr[i3];
                            numArr[i3] = Integer.valueOf(iIntValue);
                            int iIntValue2 = numArr2[i4].intValue();
                            numArr2[i4] = numArr2[i3];
                            numArr2[i3] = Integer.valueOf(iIntValue2);
                        }
                    }
                }
                for (int i5 = 0; i5 < size; i5++) {
                    string = string.substring(0, numArr[i5].intValue()) + ((Object) string.subSequence(numArr2[i5].intValue(), string.length()));
                }
            }
        }
        return string;
    }

    public final void f0() {
        e91 e91Var = this.l0;
        if (e91Var != null && !e91Var.n) {
            e91Var.r();
        }
        j91 j91Var = this.m0;
        if (j91Var != null) {
            j91Var.d();
        }
        this.l0 = null;
        this.m0 = null;
        this.k0 = null;
    }

    public final void g0() {
        this.C = null;
        this.B = this.H.f;
    }

    public final void h0(int i2) {
        if (i2 < 1) {
            i2 = 1;
        } else if (i2 > 100) {
            i2 = 100;
        }
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.screenBrightness = i2 / 100.0f;
        getWindow().setAttributes(attributes);
    }

    public final void i0(ij3 ij3Var, View view) {
        ha0 ha0VarP = qk2.p(view);
        if (this.fakeThemeImageView.getVisibility() != 0 && Build.VERSION.SDK_INT >= 21) {
            float measuredWidth = this.rootView.getMeasuredWidth();
            float measuredHeight = this.rootView.getMeasuredHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) measuredWidth, (int) measuredHeight, Bitmap.Config.ARGB_8888);
            this.rootView.draw(new Canvas(bitmapCreateBitmap));
            this.fakeThemeImageView.setImageBitmap(bitmapCreateBitmap);
            this.fakeThemeImageView.setVisibility(0);
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(this.rootView, (ha0VarP.c / 2) + ha0VarP.a, (ha0VarP.d / 2) + ha0VarP.b, 0.0f, (float) Math.hypot(measuredWidth, measuredHeight));
            animatorCreateCircularReveal.setDuration(400L);
            animatorCreateCircularReveal.addListener(new hs0(this));
            animatorCreateCircularReveal.start();
        }
        this.l = ij3Var;
        this.D.c(this, ij3Var);
        k0(ij3Var);
        this.c0.e = ij3Var.o();
    }

    @OnClick({R.id.imgLargeImage})
    public void imgLargeImageClick() {
        this.imgLargeImage.setVisibility(8);
    }

    @OnClick({R.id.epubReaderIncreaseBrightness})
    public void increaseBrightness() {
        SeekBar seekBar = this.settingBrightnessSeekBar;
        seekBar.setProgress(seekBar.getProgress() + 10);
    }

    public final void j0(Cdo cdo, int i2, int i3) {
        EpubNoteDialogFragment epubNoteDialogFragment = new EpubNoteDialogFragment();
        this.u0 = epubNoteDialogFragment;
        epubNoteDialogFragment.p = this;
        String str = this.j;
        String str2 = this.r;
        int colorIndex = cdo == null ? this.c0.f : cdo.getColorIndex();
        float f2 = (this.E.d * 8.0f) / 10.0f;
        String note = cdo == null ? "" : cdo.getNote();
        Bundle bundle = new Bundle();
        bundle.putString("THEME_KEY", str);
        bundle.putInt("CURRENT_COLOR_INDEX_KEY", colorIndex);
        bundle.putString("NOTE_KEY", note);
        bundle.putString("FONT_KEY", str2);
        bundle.putInt("TOP_MARGIN_KEY", i2);
        bundle.putFloat("TEXT_SIZE_KEY", f2);
        bundle.putInt("POINTER_LEFT_KEY", i3);
        epubNoteDialogFragment.setArguments(bundle);
        this.u0.show(getSupportFragmentManager(), "");
        MyBookApplication.l(new e(), 100L);
    }

    @OnClick({R.id.epubReaderRedoPageIcon, R.id.epubReaderUndoPageIcon})
    public void jumpButtonClicked() {
        yd2 yd2Var = this.B;
        if (yd2Var != null) {
            n nVar = this.H;
            yd2 yd2Var2 = nVar.f;
            nVar.e(yd2Var);
            this.B = yd2Var2;
        }
        m0();
    }

    public final void k0(ij3 ij3Var) {
        this.j = ij3Var.o();
        this.rootView.setBackgroundColor(ij3Var.k(this));
        Rect bounds = this.seekBar.getProgressDrawable().getBounds();
        Rect bounds2 = this.centerBrightnessSeekBar.getProgressDrawable().getBounds();
        Rect bounds3 = this.settingBrightnessSeekBar.getProgressDrawable().getBounds();
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().setStatusBarColor(ij3Var.z());
            getWindow().setNavigationBarColor(ij3Var.r());
        }
        this.F.h(ij3Var);
        this.G.h(ij3Var);
        this.F.d(this.E);
        this.G.d(this.E);
        n nVar = this.H;
        float fD = ij3Var.d(this);
        kc3 kc3Var = nVar.a;
        kc3Var.getClass();
        if (fD >= 0.0f) {
            kc3Var.c = fD;
        }
        this.panelTop.setBackgroundColor(ij3Var.c(this));
        this.homeBtn.setColorFilter(ij3Var.h(this));
        this.settingBtn.setColorFilter(ij3Var.h(this));
        this.searchBtn.setColorFilter(ij3Var.h(this));
        this.contentBtn.setColorFilter(ij3Var.h(this));
        this.btnPanelBuy.setBackground(ij3Var.s(this));
        this.btnPanelBuy.setTextColor(ij3Var.q(this));
        this.settingPanel.setBackgroundColor(ij3Var.c(this));
        this.settingReset.setColorFilter(ij3Var.B(this));
        this.settingTitle.setTextColor(ij3Var.h(this));
        this.settingClose.setColorFilter(ij3Var.B(this));
        this.decreaseBrightnessImage.setColorFilter(ij3Var.B(this));
        this.increaseBrightnessImage.setColorFilter(ij3Var.B(this));
        this.settingBrightnessSeekBar.setProgressDrawable(ij3Var.u(this));
        this.settingBrightnessSeekBar.setThumb(ij3Var.e(this));
        this.decreaseLineSpacing.setColorFilter(ij3Var.h(this));
        this.fontSizeTextView.setTextColor(ij3Var.B(this));
        this.increaseLineSpacing.setColorFilter(ij3Var.h(this));
        this.decreaseFontSize.setColorFilter(ij3Var.h(this));
        this.fontLineSpaceTextView.setTextColor(ij3Var.B(this));
        this.increaseFontSize.setColorFilter(ij3Var.h(this));
        this.justifyTitle.setTextColor(ij3Var.B(this));
        this.justifyBtn.setColorFilter(ij3Var.h(this));
        this.notJustifyBtn.setColorFilter(ij3Var.h(this));
        n0();
        this.fontTitle.setTextColor(ij3Var.B(this));
        if (this.f0) {
            this.fontSpinner.setBackground(ContextCompat.getDrawable(this, ij3Var.x()));
            this.fontSpinner.setPopupBackgroundDrawable(ContextCompat.getDrawable(this, ij3Var.L()));
            z11 z11Var = this.q;
            z11Var.b = ij3Var;
            z11Var.notifyDataSetChanged();
        }
        this.themeTitle.setTextColor(ij3Var.B(this));
        this.settingPageNumber.setTextColor(ij3Var.B(this));
        this.divider1.setBackgroundColor(ij3Var.N(this));
        this.divider2.setBackgroundColor(ij3Var.N(this));
        this.divider3.setBackgroundColor(ij3Var.N(this));
        this.divider4.setBackgroundColor(ij3Var.N(this));
        this.divider5.setBackgroundColor(ij3Var.N(this));
        this.divider6.setBackgroundColor(ij3Var.N(this));
        if (this.f0) {
            this.nightMode.a();
            this.whiteMode.a();
            this.sepiaMode.a();
            this.grayMode.a();
        } else {
            this.nightModeInEnglish.a();
            this.whiteModeInEnglish.a();
            this.sepiaModeInEnglish.a();
            this.grayModeInEnglish.a();
        }
        OverlayImageFrame overlayImageFrame = this.k;
        overlayImageFrame.b.setImageDrawable(ij3Var.t(this));
        this.k.b.setVisibility(0);
        this.seekBar.setProgressDrawable(ij3Var.J(this));
        this.seekBar.setThumb(ij3Var.p(this));
        this.linearEpubPageInfoBackground.setBackgroundColor(ij3Var.c(this));
        this.linearEpubPageInfoBackground.setStroke(ij3Var.H(this));
        this.txtTocInfo.setTextColor(ij3Var.h(this));
        this.txtTocPageNo.setTextColor(ij3Var.h(this));
        this.nextPageIcon.setImageResource(ij3Var.K());
        this.previousPageIcon.setImageResource(ij3Var.C());
        this.loadingPage.setBackgroundColor(ij3Var.A(this));
        this.loadingPageText.setTextColor(ij3Var.g(this));
        this.loadingPageProgress.setBarColor(ij3Var.g(this));
        this.centerBrightnessSeekBar.setProgressDrawable(ij3Var.u(this));
        this.centerBrightnessView.setVisibility(8);
        this.centerBrightnessView.setBackgroundDrawable(ij3Var.m(this));
        this.centerBrightnessView.setVisibility(4);
        this.searchButtonsPanel.setBackgroundColor(ij3Var.c(this));
        this.imgNextSearch.setColorFilter(ij3Var.h(this));
        this.imgPrevSearch.setColorFilter(ij3Var.h(this));
        this.imgStopSearch.setColorFilter(ij3Var.h(this));
        this.seekBar.getProgressDrawable().setBounds(bounds);
        this.centerBrightnessSeekBar.getProgressDrawable().setBounds(bounds2);
        this.settingBrightnessSeekBar.getProgressDrawable().setBounds(bounds3);
    }

    public final void l0() {
        boolean z = false;
        boolean z2 = ((he0) this.d.c).x(this.e0, this.H.f.c) != null;
        boolean z3 = ((he0) this.d.c).A(this.e0, this.H.f.b) != null;
        boolean z4 = (z2 && this.f0) || (z3 && !this.f0);
        if ((z2 && !this.f0) || (z3 && this.f0)) {
            z = true;
        }
        j91 j91Var = this.m0;
        if (j91Var != null) {
            j91Var.h = z4;
            j91Var.i = z;
            j91Var.g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m0() {
        /*
            r14 = this;
            yd2 r0 = r14.B
            r1 = 4
            if (r0 != 0) goto L11
            android.widget.ImageView r0 = r14.previousPageIcon
            r0.setVisibility(r1)
            android.widget.ImageView r0 = r14.nextPageIcon
            r0.setVisibility(r1)
            goto L78
        L11:
            ir.mservices.mybook.reader.epub.EpubReaderActivity$n r2 = r14.H
            yd2 r2 = r2.f
            int r3 = r0.g
            int r4 = r2.g
            r5 = 1
            r6 = 0
            if (r3 != r4) goto L31
            ak2 r7 = r0.b
            long r8 = r7.b
            ak2 r10 = r2.b
            long r11 = r10.b
            int r13 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r13 != 0) goto L31
            int r7 = r7.c
            int r8 = r10.c
            if (r7 != r8) goto L31
            r7 = 1
            goto L32
        L31:
            r7 = 0
        L32:
            if (r7 == 0) goto L3f
            android.widget.ImageView r0 = r14.previousPageIcon
            r0.setVisibility(r1)
            android.widget.ImageView r0 = r14.nextPageIcon
            r0.setVisibility(r1)
            goto L78
        L3f:
            if (r4 >= r3) goto L42
            goto L5f
        L42:
            if (r4 <= r3) goto L45
            goto L5e
        L45:
            ak2 r2 = r2.b
            long r3 = r2.b
            ak2 r0 = r0.b
            long r7 = r0.b
            int r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r9 >= 0) goto L52
            goto L5f
        L52:
            int r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r9 <= 0) goto L57
            goto L5e
        L57:
            int r0 = r0.c
            int r2 = r2.c
            if (r0 >= r2) goto L5e
            goto L5f
        L5e:
            r5 = 0
        L5f:
            boolean r0 = r14.f0
            if (r5 != r0) goto L6e
            android.widget.ImageView r0 = r14.nextPageIcon
            r0.setVisibility(r6)
            android.widget.ImageView r0 = r14.previousPageIcon
            r0.setVisibility(r1)
            goto L78
        L6e:
            android.widget.ImageView r0 = r14.nextPageIcon
            r0.setVisibility(r1)
            android.widget.ImageView r0 = r14.previousPageIcon
            r0.setVisibility(r6)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.mybook.reader.epub.EpubReaderActivity.m0():void");
    }

    public final void n0() {
        ij3 ij3Var = this.l;
        if (ij3Var == null) {
            return;
        }
        if (this.c0.g) {
            this.justifyBtn.setBackground(ContextCompat.getDrawable(this, ij3Var.L()));
            this.notJustifyBtn.setBackground(null);
        } else {
            this.notJustifyBtn.setBackground(ContextCompat.getDrawable(this, ij3Var.L()));
            this.justifyBtn.setBackground(null);
        }
    }

    @OnClick({R.id.npNoteContent})
    @Optional
    public void noteContentClick() {
        e91 e91Var;
        if (this.o0 || (e91Var = this.l0) == null) {
            return;
        }
        this.o0 = true;
        int[] iArr = new int[3];
        e91Var.d.a(iArr);
        if (iArr[2] >= qk2.i(this) / 3) {
            int i2 = this.q0;
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -i2, (-i2) - (this.r0 - (qk2.i(this) / 3)));
            translateAnimation.setDuration(300L);
            translateAnimation.setFillAfter(true);
            this.frameEpubView.startAnimation(translateAnimation);
        }
        Cdo cdo = this.k0;
        int[] iArr2 = new int[3];
        this.l0.d.a(iArr2);
        if (this.r0 < qk2.i(this) / 3) {
            j0(cdo, this.r0, this.s0);
            return;
        }
        int i3 = qk2.i(this) / 3;
        int i4 = this.r0 - i3;
        int i5 = iArr2[2];
        this.r0 = i5;
        this.p0 = true;
        int i6 = this.q0;
        this.q0 = -(i3 - i5);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, -i6, -this.q0);
        translateAnimation2.setDuration(300L);
        translateAnimation2.setFillAfter(true);
        this.frameEpubView.startAnimation(translateAnimation2);
        ((FrameLayout.LayoutParams) this.npInnerFrame.getLayoutParams()).setMargins(0, i3, 0, 0);
        this.npInnerFrame.requestLayout();
        TranslateAnimation translateAnimation3 = new TranslateAnimation(0.0f, 0.0f, i4, 0.0f);
        translateAnimation3.setDuration(300L);
        translateAnimation3.setFillAfter(true);
        translateAnimation3.setAnimationListener(new zr0(this, cdo, i3));
        this.npInnerFrame.startAnimation(translateAnimation3);
    }

    @OnClick({R.id.npFrame})
    @Optional
    public void noteFrameClick() {
        Z(true);
    }

    public final void o0(boolean z) {
        if (this.settingPanel.getVisibility() == 0) {
            p0();
        }
        if (z) {
            this.v0.c.setValue(Boolean.valueOf(this.panelTop.getVisibility() != 0));
        }
        this.panelBottom.p();
        this.panelTop.p();
        if (!this.d0.getBook().isSample() || this.settingPanel.getVisibility() == 0) {
            this.panelBuyFrame.setVisibility(8);
        } else {
            this.panelBuyFrame.setVisibility(this.panelTop.getVisibility());
        }
        if (this.panelTop.o()) {
            return;
        }
        this.C = null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.npFrame.getVisibility() == 0) {
            Z(true);
            return;
        }
        if (this.n0) {
            X();
            return;
        }
        yl3.c cVar = this.I;
        if (cVar != null && cVar.isShown()) {
            ((yl3.d) this.I).c();
            return;
        }
        if (this.bigImageContainer.getVisibility() == 0) {
            W();
            return;
        }
        j91 j91Var = this.m0;
        if (j91Var != null && j91Var.f()) {
            f0();
            return;
        }
        if (this.searchButtonsPanel.getVisibility() == 0) {
            stopSearch();
            return;
        }
        if (this.panelTop.o() || this.panelBottom.o()) {
            this.m = System.currentTimeMillis();
            o0(true);
        } else if (System.currentTimeMillis() - this.m <= C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            super.onBackPressed();
        } else {
            Toast.makeText(this, getString(R.string.ask_exit), 0).show();
            this.m = System.currentTimeMillis();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        EpubNoteDialogFragment epubNoteDialogFragment = this.u0;
        if (epubNoteDialogFragment != null) {
            try {
                epubNoteDialogFragment.txtNote.setEnabled(false);
            } catch (Exception unused) {
            }
            epubNoteDialogFragment.f = false;
            epubNoteDialogFragment.w2();
        }
        Z(false);
        yl3.c cVar = this.I;
        if (cVar != null && cVar.isShown()) {
            ((yl3.d) this.I).c();
        }
        EpubReaderView.y = qk2.j(this) / 4.0f;
        fr0 fr0Var = this.D;
        int iJ = qk2.j(this);
        ea0 ea0Var = this.E;
        int i2 = iJ - (ea0Var.j + ea0Var.l);
        int i3 = qk2.i(this) - qk2.c(131.0f, this);
        ea0 ea0Var2 = this.E;
        int i4 = i3 - (ea0Var2.m + ea0Var2.k);
        ea0 ea0Var3 = fr0Var.n;
        ea0Var3.r = i2;
        ea0Var3.s = i4;
        if (this.C == null) {
            this.C = this.H.f;
        }
        this.g0 = true;
        this.H.g(this.D.r(this.C, this.H.d.getEpubReaderView()));
        if (this.bigImageContainer.getVisibility() == 0) {
            this.imgBigImage.setBitmap(this.N);
            this.T = true ^ this.T;
        }
        f0();
        X();
        d0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.v0 = (EpubReaderViewModel) new ViewModelProvider(this).get(EpubReaderViewModel.class);
        MyBookApplication.o.h();
        setContentView(R.layout.activity_main_newreader);
        getWindow().setBackgroundDrawable(null);
        ButterKnife.inject(this);
        final View decorView = getWindow().getDecorView();
        AlphaAnimatingLayout alphaAnimatingLayout = this.panelTop;
        int iN = qk2.n(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(layoutParams.leftMargin, iN, layoutParams.rightMargin, layoutParams.bottomMargin);
        alphaAnimatingLayout.setLayoutParams(layoutParams);
        final WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (insetsController != null) {
            insetsController.setSystemBarsBehavior(2);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        if (i2 >= 20) {
            decorView.setSystemUiVisibility(1280);
            getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: qr0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return EpubReaderActivity.F(this.a, insetsController, view, windowInsets);
                }
            });
        } else {
            decorView.setSystemUiVisibility(4);
            this.v0.c.observe(this, new Observer() { // from class: sr0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    EpubReaderActivity epubReaderActivity = this.a;
                    View view = decorView;
                    int i3 = EpubReaderActivity.z0;
                    epubReaderActivity.getClass();
                    if (!((Boolean) obj).booleanValue()) {
                        epubReaderActivity.getWindow().getDecorView().setSystemUiVisibility(4);
                    } else {
                        epubReaderActivity.getWindow().clearFlags(4);
                        view.setSystemUiVisibility(1280);
                    }
                }
            });
        }
        try {
            this.h0 = ((PowerManager) getSystemService("power")).newWakeLock(10, "taaghche:EpubReaderWakeLock");
            this.F = (EpubReaderView) findViewById(R.id.epubReaderViewFront);
            this.G = (EpubReaderView) findViewById(R.id.epubReaderViewBehind);
            qk2.y(this.F);
            qk2.y(this.G);
            EpubReaderView.y = qk2.j(this) / 4;
            a0(getIntent(), false);
            this.V = System.currentTimeMillis();
            this.x0.postDelayed(this.y0, 0L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            this.d0.getBook().isSample();
        } catch (Exception e3) {
            pa.d(e3);
            pa.i(e3);
        }
    }

    @OnClick({R.id.epubReaderSettingDecreaseFontSize})
    public void onDecreaseFontSizeClick() {
        if (this.C == null) {
            this.C = this.H.f;
        }
        ea0 ea0Var = this.D.n;
        int i2 = ea0Var.d;
        int i3 = i2 - 1;
        if (i3 <= ea0Var.g && i3 >= ea0Var.f) {
            ea0Var.b(i3);
            i2 = i3;
        }
        dr0 dr0Var = this.c0;
        if (dr0Var.b != i2) {
            dr0Var.b = i2;
            this.F.d(this.E);
            this.G.d(this.E);
            this.H.e(this.C);
        }
        this.fontSizeTextView.setText(tf3.a(i2));
    }

    @OnClick({R.id.epubReaderSettingDecreaseLineSpacing})
    public void onDecreaseLineSpacingClick() {
        if (this.C == null) {
            this.C = this.H.f;
        }
        ea0 ea0Var = this.D.n;
        int i2 = ea0Var.e;
        int i3 = i2 - 2;
        if (i3 >= 0) {
            ea0Var.a(i3);
            i2 = i3;
        }
        dr0 dr0Var = this.c0;
        if (dr0Var.c != i2) {
            dr0Var.c = i2;
            this.F.d(this.E);
            this.G.d(this.E);
            this.H.e(this.C);
        }
        this.fontLineSpaceTextView.setText(tf3.a(i2));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.D.d();
        try {
            if (this.f0) {
                String str = this.r;
                bp2 bp2Var = nu.e;
                if (bp2Var != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("final_value", str);
                    bp2Var.c("reader_change_font", bundle);
                }
            }
            int i2 = this.E.d;
            bp2 bp2Var2 = nu.e;
            if (bp2Var2 != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("final_value", i2);
                bp2Var2.c("reader_change_fontsize", bundle2);
            }
            int i3 = this.E.e;
            bp2 bp2Var3 = nu.e;
            if (bp2Var3 != null) {
                Bundle bundle3 = new Bundle();
                bundle3.putInt("final_value", i3);
                bp2Var3.c("reader_change_linespace", bundle3);
            }
            boolean z = this.c0.g;
            bp2 bp2Var4 = nu.e;
            if (bp2Var4 != null) {
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("isJustified", z);
                bp2Var4.c("reader_justify", bundle4);
            }
            String str2 = this.c0.e;
            bp2 bp2Var5 = nu.e;
            if (bp2Var5 != null) {
                Bundle bundle5 = new Bundle();
                bundle5.putString("final_value", str2);
                bp2Var5.c("reader_theme", bundle5);
            }
            int progress = this.settingBrightnessSeekBar.getMax() == 0 ? 0 : this.settingBrightnessSeekBar.getProgress() / this.settingBrightnessSeekBar.getMax();
            bp2 bp2Var6 = nu.e;
            if (bp2Var6 != null) {
                Bundle bundle6 = new Bundle();
                bundle6.putInt("percent", progress);
                bp2Var6.c("reader_change_brightness", bundle6);
            }
        } catch (Exception unused) {
        }
        super.onDestroy();
    }

    @OnClick({R.id.epubReaderNextSearch})
    public void onFindNext() {
        yd2 yd2VarS;
        fr0 fr0Var = this.D;
        if (fr0Var.k) {
            if (this.f0) {
                n nVar = this.H;
                yd2VarS = fr0Var.q(nVar.f, nVar.d.getEpubReaderView());
            } else {
                n nVar2 = this.H;
                yd2VarS = fr0Var.s(nVar2.f, nVar2.d.getEpubReaderView());
            }
            this.H.g(yd2VarS);
            if (this.panelTop.o()) {
                o0(true);
            }
            d0();
        }
    }

    @OnClick({R.id.epubReaderPrevSearch})
    public void onFindPrev() {
        yd2 yd2VarQ;
        fr0 fr0Var = this.D;
        if (fr0Var.k) {
            if (this.f0) {
                n nVar = this.H;
                yd2VarQ = fr0Var.s(nVar.f, nVar.d.getEpubReaderView());
            } else {
                n nVar2 = this.H;
                yd2VarQ = fr0Var.q(nVar2.f, nVar2.d.getEpubReaderView());
            }
            this.H.g(yd2VarQ);
            if (this.panelTop.o()) {
                o0(true);
            }
            d0();
        }
    }

    @OnClick({R.id.epubReaderHomeBtn})
    public void onHomeClick() {
        bp2 bp2Var = nu.e;
        if (bp2Var != null) {
            bp2Var.c("reader_click_header_back", null);
        }
        if (this.searchButtonsPanel.getVisibility() == 0) {
            onBackPressed();
        } else {
            super.onBackPressed();
        }
    }

    @OnClick({R.id.epubReaderSettingIncreaseFontSize})
    public void onIncreaseFontSizeClick() {
        if (this.C == null) {
            this.C = this.H.f;
        }
        ea0 ea0Var = this.D.n;
        int i2 = ea0Var.d;
        int i3 = i2 + 1;
        if (i3 <= ea0Var.g && i3 >= ea0Var.f) {
            ea0Var.b(i3);
            i2 = i3;
        }
        dr0 dr0Var = this.c0;
        if (dr0Var.b != i2) {
            dr0Var.b = i2;
            this.F.d(this.E);
            this.G.d(this.E);
            this.H.e(this.C);
        }
        this.fontSizeTextView.setText(tf3.a(i2));
    }

    @OnClick({R.id.epubReaderSettingIncreaseLineSpacing})
    public void onIncreaseLineSpacingClick() {
        if (this.C == null) {
            this.C = this.H.f;
        }
        ea0 ea0Var = this.D.n;
        int i2 = ea0Var.e + 2;
        ea0Var.a(i2);
        dr0 dr0Var = this.c0;
        if (dr0Var.c != i2) {
            dr0Var.c = i2;
            this.F.d(this.E);
            this.G.d(this.E);
            this.H.e(this.C);
        }
        this.fontLineSpaceTextView.setText(tf3.a(i2));
    }

    @OnClick({R.id.epubSettingjustify})
    public void onJustifyClick() {
        if (!this.c0.g) {
            sn1.a(this.H.d.getEpubReaderView(), b0());
        }
        this.c0.g = true;
        n0();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (this.p) {
            fr0 fr0Var = this.D;
            if (fr0Var != null) {
                fr0Var.d();
            }
            a0(intent, true);
        }
    }

    @OnClick({R.id.epubSettingNotJustify})
    public void onNotJustifyClick() {
        if (this.c0.g) {
            de2 epubReaderView = this.H.d.getEpubReaderView();
            Pattern pattern = sn1.a;
            Spannable spannable = (Spannable) epubReaderView.getText();
            if (spannable.length() != 0) {
                SpannableString spannableString = new SpannableString(spannable);
                for (ScaleXSpan scaleXSpan : (ScaleXSpan[]) spannableString.getSpans(0, spannableString.length(), ScaleXSpan.class)) {
                    spannableString.removeSpan(scaleXSpan);
                }
                epubReaderView.setText(spannableString);
            }
        }
        this.c0.g = false;
        n0();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        zn znVar;
        dr0 dr0Var = this.c0;
        dr0Var.a.edit().putString("THEME", dr0Var.e).putInt("HIGHLIGHT_COLOR_INDEX_KEY", dr0Var.f).putBoolean("JUSTIFY_KEY", dr0Var.g).putInt("HEADER_FORMAT_KEY", dr0Var.h).putInt("FOOTER_FORMAT_KEY", dr0Var.i).apply();
        if (dr0Var.j) {
            dr0Var.a.edit().putInt("FONT_SIZE", dr0Var.b).putInt("LINE_SPACE", dr0Var.c).putString("FONT_FAMILY", dr0Var.d).apply();
        } else {
            dr0Var.a.edit().putInt("EN_FONT_SIZE", dr0Var.b).putInt("EN_LINE_SPACE", dr0Var.c).putString("EN_FONT_FAMILY", dr0Var.d).apply();
        }
        if (this.h0.isHeld()) {
            this.h0.release();
        }
        try {
            jp jpVarP = ((he0) this.d.c).p(this.e0);
            jpVarP.getTitle();
            Date date = new Date(new Date().getTime() - this.n.getTime());
            jpVarP.updateLastReadPage(this.D.l(this.H.f), this.D.f);
            jpVarP.setLastOpenedDate();
            jpVarP.setEpubLastPage(this.H.f);
            ((he0) this.d.c).b0(jpVarP);
            if (this.o != null && (znVar = this.d0) != null && !znVar.getBook().isSample()) {
                this.o.stopRecord(jpVarP.getEpubLastReadPage(), date.getTime() / 1000);
                ((he0) this.d.c).f(this.o);
                this.o = null;
            }
        } catch (Exception e2) {
            pa.d(e2);
            pa.i(e2);
        }
        super.onPause();
        this.x0.removeCallbacks(this.y0);
        this.h.e(new pq0(((he0) this.d.c).p(this.e0).getId(), 1));
    }

    @OnClick({R.id.epubSettingResetConfiguration})
    public void onResetConfigurationClick() {
        bp2 bp2Var = nu.e;
        if (bp2Var != null) {
            bp2Var.c("reader_change_reset_setting", null);
        }
        if (this.C == null) {
            this.C = this.H.f;
        }
        ea0 ea0Var = this.E;
        ea0 ea0Var2 = ea0Var.a;
        if (ea0Var2 == null) {
            ea0Var.d = 20;
            ea0Var.e = 8;
        } else {
            ea0Var.d = ea0Var2.d;
            ea0Var.e = ea0Var2.e;
        }
        ea0Var.c = "NazanintarEpub";
        int i2 = ea0Var.d;
        l80.c = i2;
        dr0 dr0Var = this.c0;
        dr0Var.b = i2;
        dr0Var.c = ea0Var.e;
        dr0Var.d = "NazanintarEpub";
        this.r = "NazanintarEpub";
        dr0Var.g = true;
        n0();
        this.F.d(this.E);
        this.G.d(this.E);
        this.H.e(this.C);
        if (this.f0) {
            this.fontSpinner.setSelection(z11.c(this.r), false);
        }
        this.fontSizeTextView.setText(tf3.a(this.E.d));
        this.fontLineSpaceTextView.setText(tf3.a(this.E.e));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.h0.acquire(CommandHandler.WORK_PROCESSING_TIME_IN_MS);
        this.n = new Date();
        int i2 = this.e.d().id;
        zn znVar = this.d0;
        if (znVar != null && !znVar.getBook().isSample() && i2 != -1) {
            this.o = new up2.a(i2, this.d0.getBook().getId()).openPage(this.d0.getBook().getEpubLastReadPage()).type(this.d0.getFileType()).build();
        }
        if (this.i0) {
            this.i0 = false;
        } else {
            if (this.panelTop.o()) {
                return;
            }
            this.v0.c.setValue(Boolean.FALSE);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @OnClick({R.id.epubReaderSettingBtn})
    public void onSettingClick() {
        bp2 bp2Var = nu.e;
        if (bp2Var != null) {
            bp2Var.c("reader_click_header_setting", null);
        }
        p0();
    }

    @OnClick({R.id.epubReaderContentBtn})
    public void openContentFragment() {
        bp2 bp2Var = nu.e;
        if (bp2Var != null) {
            bp2Var.c("reader_click_header_tableofcontent", null);
        }
        EpubContentDialogFragment epubContentDialogFragment = new EpubContentDialogFragment();
        this.y = epubContentDialogFragment;
        epubContentDialogFragment.s = this;
        if (this.f0) {
            int i2 = this.e0;
            String title = this.d0.getBook().getTitle();
            String str = this.j;
            String str2 = this.r;
            boolean z = this.f0;
            Bundle bundle = new Bundle();
            bundle.putString("CURRENT_THEME", str);
            bundle.putString("CURRENT_FONT", str2);
            bundle.putBoolean("IS_RTL", z);
            bundle.putInt("BOOK_ID", i2);
            bundle.putString("BOOK_TITLE", title);
            bundle.putBoolean("USE_TYPEFACE", false);
            epubContentDialogFragment.setArguments(bundle);
        } else {
            int i3 = this.e0;
            String title2 = this.d0.getBook().getTitle();
            String str3 = this.j;
            boolean z2 = this.f0;
            Bundle bundle2 = new Bundle();
            bundle2.putString("CURRENT_THEME", str3);
            bundle2.putBoolean("IS_RTL", z2);
            bundle2.putInt("BOOK_ID", i3);
            bundle2.putString("BOOK_TITLE", title2);
            bundle2.putBoolean("USE_TYPEFACE", true);
            epubContentDialogFragment.setArguments(bundle2);
        }
        EpubContentDialogFragment epubContentDialogFragment2 = this.y;
        yd2 yd2Var = this.H.f;
        c cVar = new c();
        d dVar = new d();
        epubContentDialogFragment2.h = yd2Var;
        epubContentDialogFragment2.g = cVar;
        epubContentDialogFragment2.q = dVar;
        epubContentDialogFragment2.show(getSupportFragmentManager(), (String) null);
    }

    @OnClick({R.id.epubReaderSearchBtn})
    public void openSearchPanel() {
        int i2 = this.i;
        this.i = i2 + 1;
        if (i2 == 0) {
            bp2 bp2Var = nu.e;
            if (bp2Var != null) {
                bp2Var.c("reader_click_header_search", null);
            }
            o0(false);
            if (this.M == null) {
                this.M = new EpubSearchViewDialogFragment();
            }
            EpubSearchViewDialogFragment epubSearchViewDialogFragment = this.M;
            epubSearchViewDialogFragment.s = this;
            epubSearchViewDialogFragment.p = new yr0(this);
            String str = this.D.m;
            int i3 = this.e0;
            String str2 = this.j;
            boolean z = this.f0;
            String str3 = z ? this.r : null;
            Bundle bundle = new Bundle();
            bundle.putString("HINT", "");
            bundle.putString("FIRST_STRING", str);
            bundle.putInt("BOOK_ID", i3);
            bundle.putString("CURRENT_THEME", str2);
            bundle.putString("CURRENT_FONT", str3);
            bundle.putBoolean("IS_RTL", z);
            bundle.putBoolean("USE_TYPEFACE", ma0.m(str3));
            epubSearchViewDialogFragment.setArguments(bundle);
            this.M.show(getSupportFragmentManager(), "");
            new Handler().postDelayed(new w1(this, 4), 1000L);
        }
    }

    public final void p0() {
        int i2;
        int i3;
        this.settingPanel.p();
        if (this.settingPanel.getVisibility() == 0) {
            int i4 = (int) (getWindow().getAttributes().screenBrightness * 100.0f);
            try {
                i2 = (Settings.System.getInt(getContentResolver(), "screen_brightness") * 100) / 255;
                i3 = Settings.System.getInt(getContentResolver(), "screen_brightness_mode");
            } catch (Settings.SettingNotFoundException e2) {
                pa.d(e2);
                pa.i(e2);
                i2 = 50;
                i3 = 1;
            }
            if (i3 == 1) {
                if (i4 >= 0) {
                    this.settingBrightnessSeekBar.setProgress(i4);
                }
            } else if (i4 >= 0) {
                this.settingBrightnessSeekBar.setProgress(i4);
            } else {
                this.settingBrightnessSeekBar.setProgress(i2);
            }
        }
    }

    @OnClick({R.id.epubReaderStopSearch})
    public void stopSearch() {
        this.D.t();
        this.searchButtonsPanel.p();
        f0();
        fr0 fr0Var = this.D;
        n nVar = this.H;
        this.H.g(fr0Var.r(nVar.f, nVar.d.getEpubReaderView()));
        if (this.panelTop.o()) {
            o0(true);
        }
        d0();
    }

    @OnClick({R.id.switchToGrayMode, R.id.switchToGrayModeInEnglish})
    public void switchToGrayMode(View view) {
        this.k = (OverlayImageFrame) view;
        i0(new p71(), view);
        this.H.f();
    }

    @OnClick({R.id.switchToNightMode, R.id.switchToNightModeInEnglish})
    public void switchToNightMode(View view) {
        this.k = (OverlayImageFrame) view;
        i0(new k92(), view);
        this.H.f();
    }

    @OnClick({R.id.switchToSepiaMode, R.id.switchToSepiaModeInEnglish})
    public void switchToSepiaMode(View view) {
        this.k = (OverlayImageFrame) view;
        i0(new x73(), view);
        this.H.f();
    }

    @OnClick({R.id.switchToWhiteMode, R.id.switchToWhiteModeInEnglish})
    public void switchToWhiteMode(View view) {
        this.k = (OverlayImageFrame) view;
        i0(new vw3(), view);
        this.H.f();
    }
}
