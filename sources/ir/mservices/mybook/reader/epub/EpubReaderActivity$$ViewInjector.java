package ir.mservices.mybook.reader.epub;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Spinner;
import butterknife.ButterKnife;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.epub.ui.OverlayImageFrame;
import ir.mservices.presentation.BookCoverImageView;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.AlphaAnimatingLayout;
import ir.mservices.presentation.views.BottomTranslateAnimatingLayout;
import ir.mservices.presentation.views.Button;
import ir.mservices.presentation.views.ZoomImageView;
import ir.taaghche.taaghche_epub.view.Triangle;

/* JADX INFO: loaded from: classes2.dex */
public class EpubReaderActivity$$ViewInjector {

    public class a implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public a(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.increaseBrightness();
        }
    }

    public class a0 implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public a0(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.openContentFragment();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public b(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onDecreaseLineSpacingClick();
        }
    }

    public class b0 implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public b0(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.imgLargeImageClick();
        }
    }

    public class c implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public c(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onIncreaseLineSpacingClick();
        }
    }

    public class c0 implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public c0(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onResetConfigurationClick();
        }
    }

    public class d implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public d(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onDecreaseFontSizeClick();
        }
    }

    public class d0 implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public d0(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.closeSetting();
        }
    }

    public class e implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public e(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onIncreaseFontSizeClick();
        }
    }

    public class e0 implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public e0(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.decreaseBrightness();
        }
    }

    public class f implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public f(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onJustifyClick();
        }
    }

    public class g implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public g(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onNotJustifyClick();
        }
    }

    public class h implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public h(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.switchToNightMode(view);
        }
    }

    public class i implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public i(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.switchToGrayMode(view);
        }
    }

    public class j implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public j(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.switchToSepiaMode(view);
        }
    }

    public class k implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public k(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.buyFullVersionClick();
        }
    }

    public class l implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public l(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.switchToWhiteMode(view);
        }
    }

    public class m implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public m(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.switchToNightMode(view);
        }
    }

    public class n implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public n(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.switchToGrayMode(view);
        }
    }

    public class o implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public o(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.switchToSepiaMode(view);
        }
    }

    public class p implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public p(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.switchToWhiteMode(view);
        }
    }

    public class q implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public q(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.jumpButtonClicked();
        }
    }

    public class r implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public r(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.jumpButtonClicked();
        }
    }

    public class s implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public s(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onFindPrev();
        }
    }

    public class t implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public t(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onFindNext();
        }
    }

    public class u implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public u(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.stopSearch();
        }
    }

    public class v implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public v(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onHomeClick();
        }
    }

    public class w implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public w(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.noteFrameClick();
        }
    }

    public class x implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public x(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.noteContentClick();
        }
    }

    public class y implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public y(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.onSettingClick();
        }
    }

    public class z implements View.OnClickListener {
        public final /* synthetic */ EpubReaderActivity a;

        public z(EpubReaderActivity epubReaderActivity) {
            this.a = epubReaderActivity;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.openSearchPanel();
        }
    }

    public static void inject(ButterKnife.Finder finder, EpubReaderActivity epubReaderActivity, Object obj) {
        epubReaderActivity.rootView = (ViewGroup) finder.findOptionalView(obj, R.id.fb_epub_root_view);
        epubReaderActivity.frameEpubView = finder.findOptionalView(obj, R.id.frameEpubView);
        epubReaderActivity.loadingPage = finder.findOptionalView(obj, R.id.loadingPage);
        epubReaderActivity.loadingPageLine = finder.findOptionalView(obj, R.id.loadingPageLine);
        epubReaderActivity.loadingPageCover = (BookCoverImageView) finder.findOptionalView(obj, R.id.loadingPageCover);
        epubReaderActivity.loadingPageText = (TextView) finder.findOptionalView(obj, R.id.loadingPageText);
        epubReaderActivity.loadingPageProgress = (LProgressWheel) finder.findOptionalView(obj, R.id.loadingPageProgress);
        epubReaderActivity.bigImageContainer = (FrameLayout) finder.findOptionalView(obj, R.id.frameBigImage);
        epubReaderActivity.imgBigImage = (ZoomImageView) finder.findOptionalView(obj, R.id.imgBigImage);
        epubReaderActivity.imgBackground = finder.findOptionalView(obj, R.id.bigImageBackground);
        epubReaderActivity.panelBottom = (AlphaAnimatingLayout) finder.findOptionalView(obj, R.id.epubReaderDownpanel);
        epubReaderActivity.panelBuyFrame = finder.findOptionalView(obj, R.id.epubTopPanelBuyFrame);
        View viewFindRequiredView = finder.findRequiredView(obj, R.id.epubTopPanelBuyFullVersion, "method 'buyFullVersionClick'");
        epubReaderActivity.btnPanelBuy = (Button) viewFindRequiredView;
        viewFindRequiredView.setOnClickListener(new k(epubReaderActivity));
        View viewFindRequiredView2 = finder.findRequiredView(obj, R.id.epubReaderHomeBtn, "method 'onHomeClick'");
        epubReaderActivity.homeBtn = (ImageButton) viewFindRequiredView2;
        viewFindRequiredView2.setOnClickListener(new v(epubReaderActivity));
        View viewFindRequiredView3 = finder.findRequiredView(obj, R.id.epubReaderSettingBtn, "method 'onSettingClick'");
        epubReaderActivity.settingBtn = (ImageButton) viewFindRequiredView3;
        viewFindRequiredView3.setOnClickListener(new y(epubReaderActivity));
        View viewFindRequiredView4 = finder.findRequiredView(obj, R.id.epubReaderSearchBtn, "method 'openSearchPanel'");
        epubReaderActivity.searchBtn = (ImageButton) viewFindRequiredView4;
        viewFindRequiredView4.setOnClickListener(new z(epubReaderActivity));
        View viewFindRequiredView5 = finder.findRequiredView(obj, R.id.epubReaderContentBtn, "method 'openContentFragment'");
        epubReaderActivity.contentBtn = (ImageButton) viewFindRequiredView5;
        viewFindRequiredView5.setOnClickListener(new a0(epubReaderActivity));
        View viewFindRequiredView6 = finder.findRequiredView(obj, R.id.imgLargeImage, "method 'imgLargeImageClick'");
        epubReaderActivity.imgLargeImage = (ImageView) viewFindRequiredView6;
        viewFindRequiredView6.setOnClickListener(new b0(epubReaderActivity));
        epubReaderActivity.fakeThemeImageView = (ImageView) finder.findOptionalView(obj, R.id.fakeThemeImageView);
        epubReaderActivity.settingPanel = (BottomTranslateAnimatingLayout) finder.findOptionalView(obj, R.id.epubSettingPanel);
        View viewFindRequiredView7 = finder.findRequiredView(obj, R.id.epubSettingResetConfiguration, "method 'onResetConfigurationClick'");
        epubReaderActivity.settingReset = (ImageView) viewFindRequiredView7;
        viewFindRequiredView7.setOnClickListener(new c0(epubReaderActivity));
        epubReaderActivity.settingTitle = (TextView) finder.findOptionalView(obj, R.id.epubReaderSettingTitle);
        View viewFindRequiredView8 = finder.findRequiredView(obj, R.id.epubSettingCloseBtn, "method 'closeSetting'");
        epubReaderActivity.settingClose = (ImageView) viewFindRequiredView8;
        viewFindRequiredView8.setOnClickListener(new d0(epubReaderActivity));
        View viewFindRequiredView9 = finder.findRequiredView(obj, R.id.epubReaderDecreaseBrightness, "method 'decreaseBrightness'");
        epubReaderActivity.decreaseBrightnessImage = (ImageView) viewFindRequiredView9;
        viewFindRequiredView9.setOnClickListener(new e0(epubReaderActivity));
        epubReaderActivity.settingBrightnessSeekBar = (SeekBar) finder.findOptionalView(obj, R.id.epubReaderSettingBrightnessSeekBar);
        View viewFindRequiredView10 = finder.findRequiredView(obj, R.id.epubReaderIncreaseBrightness, "method 'increaseBrightness'");
        epubReaderActivity.increaseBrightnessImage = (ImageView) viewFindRequiredView10;
        viewFindRequiredView10.setOnClickListener(new a(epubReaderActivity));
        View viewFindRequiredView11 = finder.findRequiredView(obj, R.id.epubReaderSettingDecreaseLineSpacing, "method 'onDecreaseLineSpacingClick'");
        epubReaderActivity.decreaseLineSpacing = (ImageView) viewFindRequiredView11;
        viewFindRequiredView11.setOnClickListener(new b(epubReaderActivity));
        epubReaderActivity.fontSizeTextView = (TextView) finder.findOptionalView(obj, R.id.epubReaderSettingFontSize);
        View viewFindRequiredView12 = finder.findRequiredView(obj, R.id.epubReaderSettingIncreaseLineSpacing, "method 'onIncreaseLineSpacingClick'");
        epubReaderActivity.increaseLineSpacing = (ImageView) viewFindRequiredView12;
        viewFindRequiredView12.setOnClickListener(new c(epubReaderActivity));
        View viewFindRequiredView13 = finder.findRequiredView(obj, R.id.epubReaderSettingDecreaseFontSize, "method 'onDecreaseFontSizeClick'");
        epubReaderActivity.decreaseFontSize = (ImageView) viewFindRequiredView13;
        viewFindRequiredView13.setOnClickListener(new d(epubReaderActivity));
        epubReaderActivity.fontLineSpaceTextView = (TextView) finder.findOptionalView(obj, R.id.epubReaderSettingFontLineSpace);
        View viewFindRequiredView14 = finder.findRequiredView(obj, R.id.epubReaderSettingIncreaseFontSize, "method 'onIncreaseFontSizeClick'");
        epubReaderActivity.increaseFontSize = (ImageView) viewFindRequiredView14;
        viewFindRequiredView14.setOnClickListener(new e(epubReaderActivity));
        epubReaderActivity.justifyTitle = (TextView) finder.findOptionalView(obj, R.id.epubSettingParagraphTitle);
        View viewFindRequiredView15 = finder.findRequiredView(obj, R.id.epubSettingjustify, "method 'onJustifyClick'");
        epubReaderActivity.justifyBtn = (ImageView) viewFindRequiredView15;
        viewFindRequiredView15.setOnClickListener(new f(epubReaderActivity));
        View viewFindRequiredView16 = finder.findRequiredView(obj, R.id.epubSettingNotJustify, "method 'onNotJustifyClick'");
        epubReaderActivity.notJustifyBtn = (ImageView) viewFindRequiredView16;
        viewFindRequiredView16.setOnClickListener(new g(epubReaderActivity));
        epubReaderActivity.fontTitle = (TextView) finder.findOptionalView(obj, R.id.epubSettingFontTitle);
        epubReaderActivity.fontSpinner = (Spinner) finder.findOptionalView(obj, R.id.epubSettingFontSpinner);
        epubReaderActivity.themeRow = finder.findOptionalView(obj, R.id.epubSettingChangeThemeRow);
        epubReaderActivity.themeTitle = (TextView) finder.findOptionalView(obj, R.id.epubSettingThemeTitle);
        View viewFindRequiredView17 = finder.findRequiredView(obj, R.id.switchToNightMode, "method 'switchToNightMode'");
        epubReaderActivity.nightMode = (OverlayImageFrame) viewFindRequiredView17;
        viewFindRequiredView17.setOnClickListener(new h(epubReaderActivity));
        View viewFindRequiredView18 = finder.findRequiredView(obj, R.id.switchToGrayMode, "method 'switchToGrayMode'");
        epubReaderActivity.grayMode = (OverlayImageFrame) viewFindRequiredView18;
        viewFindRequiredView18.setOnClickListener(new i(epubReaderActivity));
        View viewFindRequiredView19 = finder.findRequiredView(obj, R.id.switchToSepiaMode, "method 'switchToSepiaMode'");
        epubReaderActivity.sepiaMode = (OverlayImageFrame) viewFindRequiredView19;
        viewFindRequiredView19.setOnClickListener(new j(epubReaderActivity));
        View viewFindRequiredView20 = finder.findRequiredView(obj, R.id.switchToWhiteMode, "method 'switchToWhiteMode'");
        epubReaderActivity.whiteMode = (OverlayImageFrame) viewFindRequiredView20;
        viewFindRequiredView20.setOnClickListener(new l(epubReaderActivity));
        epubReaderActivity.themeRowInEnglish = finder.findOptionalView(obj, R.id.epubSettingChangeThemeRowInEnglish);
        View viewFindRequiredView21 = finder.findRequiredView(obj, R.id.switchToNightModeInEnglish, "method 'switchToNightMode'");
        epubReaderActivity.nightModeInEnglish = (OverlayImageFrame) viewFindRequiredView21;
        viewFindRequiredView21.setOnClickListener(new m(epubReaderActivity));
        View viewFindRequiredView22 = finder.findRequiredView(obj, R.id.switchToGrayModeInEnglish, "method 'switchToGrayMode'");
        epubReaderActivity.grayModeInEnglish = (OverlayImageFrame) viewFindRequiredView22;
        viewFindRequiredView22.setOnClickListener(new n(epubReaderActivity));
        View viewFindRequiredView23 = finder.findRequiredView(obj, R.id.switchToSepiaModeInEnglish, "method 'switchToSepiaMode'");
        epubReaderActivity.sepiaModeInEnglish = (OverlayImageFrame) viewFindRequiredView23;
        viewFindRequiredView23.setOnClickListener(new o(epubReaderActivity));
        View viewFindRequiredView24 = finder.findRequiredView(obj, R.id.switchToWhiteModeInEnglish, "method 'switchToWhiteMode'");
        epubReaderActivity.whiteModeInEnglish = (OverlayImageFrame) viewFindRequiredView24;
        viewFindRequiredView24.setOnClickListener(new p(epubReaderActivity));
        epubReaderActivity.settingPageNumber = (TextView) finder.findOptionalView(obj, R.id.epubSettingPageNumber);
        epubReaderActivity.divider1 = finder.findOptionalView(obj, R.id.divider1);
        epubReaderActivity.divider2 = finder.findOptionalView(obj, R.id.divider2);
        epubReaderActivity.divider3 = finder.findOptionalView(obj, R.id.divider3);
        epubReaderActivity.divider4 = finder.findOptionalView(obj, R.id.divider4);
        epubReaderActivity.divider5 = finder.findOptionalView(obj, R.id.divider5);
        epubReaderActivity.divider6 = finder.findOptionalView(obj, R.id.divider6);
        epubReaderActivity.panelTop = (AlphaAnimatingLayout) finder.findOptionalView(obj, R.id.epubReaderUpPanel);
        epubReaderActivity.linearEpubPageInfoBackground = (LinearLayout) finder.findOptionalView(obj, R.id.linearEpubPageInfoBackground);
        epubReaderActivity.frameEpubPageInfoContainer = finder.findOptionalView(obj, R.id.frameEpubPageInfoContainer);
        epubReaderActivity.txtTocInfo = (TextView) finder.findOptionalView(obj, R.id.txtEpubTOCInfo);
        epubReaderActivity.txtTocPageNo = (TextView) finder.findOptionalView(obj, R.id.txtEpubTOCPageNo);
        epubReaderActivity.seekBar = (SeekBar) finder.findOptionalView(obj, R.id.epubReaderNavigation);
        View viewFindRequiredView25 = finder.findRequiredView(obj, R.id.epubReaderUndoPageIcon, "method 'jumpButtonClicked'");
        epubReaderActivity.nextPageIcon = (ImageView) viewFindRequiredView25;
        viewFindRequiredView25.setOnClickListener(new q(epubReaderActivity));
        View viewFindRequiredView26 = finder.findRequiredView(obj, R.id.epubReaderRedoPageIcon, "method 'jumpButtonClicked'");
        epubReaderActivity.previousPageIcon = (ImageView) viewFindRequiredView26;
        viewFindRequiredView26.setOnClickListener(new r(epubReaderActivity));
        epubReaderActivity.searchButtonsPanel = (AlphaAnimatingLayout) finder.findOptionalView(obj, R.id.epubReaderSearchBtnsPanel);
        View viewFindRequiredView27 = finder.findRequiredView(obj, R.id.epubReaderPrevSearch, "method 'onFindPrev'");
        epubReaderActivity.imgPrevSearch = (ImageButton) viewFindRequiredView27;
        viewFindRequiredView27.setOnClickListener(new s(epubReaderActivity));
        View viewFindRequiredView28 = finder.findRequiredView(obj, R.id.epubReaderNextSearch, "method 'onFindNext'");
        epubReaderActivity.imgNextSearch = (ImageButton) viewFindRequiredView28;
        viewFindRequiredView28.setOnClickListener(new t(epubReaderActivity));
        View viewFindRequiredView29 = finder.findRequiredView(obj, R.id.epubReaderStopSearch, "method 'stopSearch'");
        epubReaderActivity.imgStopSearch = (ImageButton) viewFindRequiredView29;
        viewFindRequiredView29.setOnClickListener(new u(epubReaderActivity));
        epubReaderActivity.centerBrightnessView = finder.findOptionalView(obj, R.id.linearBrightness);
        epubReaderActivity.centerBrightnessSeekBar = (SeekBar) finder.findOptionalView(obj, R.id.epubReaderCenterBrightnessSeekBar);
        View viewFindOptionalView = finder.findOptionalView(obj, R.id.npFrame);
        epubReaderActivity.npFrame = viewFindOptionalView;
        if (viewFindOptionalView != null) {
            viewFindOptionalView.setOnClickListener(new w(epubReaderActivity));
        }
        epubReaderActivity.npInnerFrame = finder.findOptionalView(obj, R.id.npInnerFrame);
        epubReaderActivity.npInnerFrameBackground = finder.findOptionalView(obj, R.id.npInnerFrameBackground);
        epubReaderActivity.npPointerContainer = finder.findOptionalView(obj, R.id.npPointerContainer);
        epubReaderActivity.npOuterTriangle = (Triangle) finder.findOptionalView(obj, R.id.npOuterPointer);
        epubReaderActivity.npInnerTriangle = (Triangle) finder.findOptionalView(obj, R.id.npInnerPointer);
        epubReaderActivity.npBorder = finder.findOptionalView(obj, R.id.npBorder);
        View viewFindOptionalView2 = finder.findOptionalView(obj, R.id.npNoteContent);
        epubReaderActivity.npTxtNote = (TextView) viewFindOptionalView2;
        if (viewFindOptionalView2 != null) {
            viewFindOptionalView2.setOnClickListener(new x(epubReaderActivity));
        }
    }

    public static void reset(EpubReaderActivity epubReaderActivity) {
        epubReaderActivity.rootView = null;
        epubReaderActivity.frameEpubView = null;
        epubReaderActivity.loadingPage = null;
        epubReaderActivity.loadingPageLine = null;
        epubReaderActivity.loadingPageCover = null;
        epubReaderActivity.loadingPageText = null;
        epubReaderActivity.loadingPageProgress = null;
        epubReaderActivity.bigImageContainer = null;
        epubReaderActivity.imgBigImage = null;
        epubReaderActivity.imgBackground = null;
        epubReaderActivity.panelBottom = null;
        epubReaderActivity.panelBuyFrame = null;
        epubReaderActivity.btnPanelBuy = null;
        epubReaderActivity.homeBtn = null;
        epubReaderActivity.settingBtn = null;
        epubReaderActivity.searchBtn = null;
        epubReaderActivity.contentBtn = null;
        epubReaderActivity.imgLargeImage = null;
        epubReaderActivity.fakeThemeImageView = null;
        epubReaderActivity.settingPanel = null;
        epubReaderActivity.settingReset = null;
        epubReaderActivity.settingTitle = null;
        epubReaderActivity.settingClose = null;
        epubReaderActivity.decreaseBrightnessImage = null;
        epubReaderActivity.settingBrightnessSeekBar = null;
        epubReaderActivity.increaseBrightnessImage = null;
        epubReaderActivity.decreaseLineSpacing = null;
        epubReaderActivity.fontSizeTextView = null;
        epubReaderActivity.increaseLineSpacing = null;
        epubReaderActivity.decreaseFontSize = null;
        epubReaderActivity.fontLineSpaceTextView = null;
        epubReaderActivity.increaseFontSize = null;
        epubReaderActivity.justifyTitle = null;
        epubReaderActivity.justifyBtn = null;
        epubReaderActivity.notJustifyBtn = null;
        epubReaderActivity.fontTitle = null;
        epubReaderActivity.fontSpinner = null;
        epubReaderActivity.themeRow = null;
        epubReaderActivity.themeTitle = null;
        epubReaderActivity.nightMode = null;
        epubReaderActivity.grayMode = null;
        epubReaderActivity.sepiaMode = null;
        epubReaderActivity.whiteMode = null;
        epubReaderActivity.themeRowInEnglish = null;
        epubReaderActivity.nightModeInEnglish = null;
        epubReaderActivity.grayModeInEnglish = null;
        epubReaderActivity.sepiaModeInEnglish = null;
        epubReaderActivity.whiteModeInEnglish = null;
        epubReaderActivity.settingPageNumber = null;
        epubReaderActivity.divider1 = null;
        epubReaderActivity.divider2 = null;
        epubReaderActivity.divider3 = null;
        epubReaderActivity.divider4 = null;
        epubReaderActivity.divider5 = null;
        epubReaderActivity.divider6 = null;
        epubReaderActivity.panelTop = null;
        epubReaderActivity.linearEpubPageInfoBackground = null;
        epubReaderActivity.frameEpubPageInfoContainer = null;
        epubReaderActivity.txtTocInfo = null;
        epubReaderActivity.txtTocPageNo = null;
        epubReaderActivity.seekBar = null;
        epubReaderActivity.nextPageIcon = null;
        epubReaderActivity.previousPageIcon = null;
        epubReaderActivity.searchButtonsPanel = null;
        epubReaderActivity.imgPrevSearch = null;
        epubReaderActivity.imgNextSearch = null;
        epubReaderActivity.imgStopSearch = null;
        epubReaderActivity.centerBrightnessView = null;
        epubReaderActivity.centerBrightnessSeekBar = null;
        epubReaderActivity.npFrame = null;
        epubReaderActivity.npInnerFrame = null;
        epubReaderActivity.npInnerFrameBackground = null;
        epubReaderActivity.npPointerContainer = null;
        epubReaderActivity.npOuterTriangle = null;
        epubReaderActivity.npInnerTriangle = null;
        epubReaderActivity.npBorder = null;
        epubReaderActivity.npTxtNote = null;
    }
}
