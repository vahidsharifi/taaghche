package ir.mservices.mybook.reader.pdf;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import com.google.android.exoplayer2.C;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.util.PDFThumbView;
import defpackage.a72;
import defpackage.dg1;
import defpackage.f5;
import defpackage.g60;
import defpackage.hc1;
import defpackage.he0;
import defpackage.i53;
import defpackage.jm3;
import defpackage.jp;
import defpackage.lu1;
import defpackage.mc;
import defpackage.ne3;
import defpackage.np;
import defpackage.oi3;
import defpackage.p12;
import defpackage.pa;
import defpackage.pq0;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.rt0;
import defpackage.st0;
import defpackage.tf3;
import defpackage.up2;
import defpackage.vq1;
import defpackage.vr2;
import defpackage.w51;
import defpackage.xx2;
import defpackage.z62;
import defpackage.zk1;
import defpackage.zn;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.fragments.PdfContentDialogFragment;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;
import ir.mservices.mybook.reader.pdf.layout.MyPDFLayoutView;
import ir.mservices.presentation.utils.CrashReportActivity;
import ir.mservices.presentation.views.AlphaAnimatingLayout;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TransactionAnimatingLayout;
import java.io.File;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class NewPDFReaderActivity extends hc1 implements i53.c {
    public static final /* synthetic */ int s = 0;

    @Optional
    @InjectView(R.id.pdfReaderBookMarkPageBtn)
    public ImageButton btnBookMarkPage;

    @Optional
    @InjectView(R.id.pdfTopPanelBuyFullVersion)
    public Button btnBuyFullVersion;

    @Optional
    @InjectView(R.id.pdfReaderDarkModeBtn)
    public ImageButton btnDarkMode;

    @Optional
    @InjectView(R.id.pdfReaderHomeBtn)
    public ImageButton btnHome;

    @Optional
    @InjectView(R.id.pdfReaderOrientationBtn)
    public ImageButton btnOrientation;

    @Optional
    @InjectView(R.id.pdfReaderSearchBtn)
    public ImageButton btnSearch;

    @Optional
    @InjectView(R.id.pdfReaderCancelSearch)
    public View cancelSearch;

    @Optional
    @InjectView(R.id.pdfReaderContentBtn)
    public ImageButton contentBtn;
    public oi3 d;
    public g60 e;
    public xx2 f;

    @Optional
    @InjectView(R.id.pdfTopPanelBuyFrame)
    public View frameBuy;
    public rt0 g;
    public LayoutInflater h;
    public Dialog i;
    public zn j;
    public Date m;
    public up2 n;

    @Optional
    @InjectView(R.id.pdfReaderNextSearch)
    public View nextSearch;
    public PdfContentDialogFragment o;
    public z62 p;

    @Optional
    @InjectView(R.id.pdfReaderPageCount)
    public TextView pageCount;

    @Optional
    @InjectView(R.id.pdfReaderDownpanel)
    public AlphaAnimatingLayout panelDown;

    @Optional
    @InjectView(R.id.pdfReaderUpPanel)
    public TransactionAnimatingLayout panelUp;

    @Optional
    @InjectView(R.id.pdf_layout)
    public MyPDFLayoutView pdfLayout;

    @Optional
    @InjectView(R.id.pdfReaderPrevSearch)
    public View prevSearch;
    public NewPDFReaderViewModel r;

    @Optional
    @InjectView(R.id.pdfReaderSearchBtnsPanel)
    public AlphaAnimatingLayout searchPanel;

    @Optional
    @InjectView(R.id.pdfReaderthumbs)
    public PDFThumbView thumbs;

    @Optional
    @InjectView(R.id.pdfReaderTitle)
    public TextView title;
    public boolean k = false;
    public long l = 0;
    public boolean q = true;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            NewPDFReaderActivity newPDFReaderActivity = NewPDFReaderActivity.this;
            int i = NewPDFReaderActivity.s;
            int i2 = !qk2.q(newPDFReaderActivity) ? new Rect().top : 0;
            if (i2 != 0) {
                ((RelativeLayout.LayoutParams) newPDFReaderActivity.panelUp.getLayoutParams()).setMargins(0, i2, 0, 0);
            }
            NewPDFReaderActivity.this.r.c.setValue(Boolean.FALSE);
        }
    }

    public static WindowInsets F(NewPDFReaderActivity newPDFReaderActivity, WindowInsetsControllerCompat windowInsetsControllerCompat, View view, WindowInsets windowInsets) {
        newPDFReaderActivity.getClass();
        newPDFReaderActivity.r.c.observe(newPDFReaderActivity, new zk1(windowInsetsControllerCompat, 1));
        return view.onApplyWindowInsets(windowInsets);
    }

    public final void G() {
        if (this.k) {
            this.btnBookMarkPage.setImageResource(R.drawable.ic_pdf_mark_selected);
        } else {
            this.btnBookMarkPage.setImageResource(R.drawable.ic_pdf_mark);
        }
    }

    public final void H() {
        z62 z62Var = this.p;
        if (z62Var == null) {
            return;
        }
        z62Var.getClass();
        if (Global.dark_mode) {
            this.btnDarkMode.setImageResource(R.drawable.ic_pdf_light_mode);
        } else {
            this.btnDarkMode.setImageResource(R.drawable.ic_pdf_dark_mode);
        }
    }

    public final void I() {
        z62 z62Var = this.p;
        if (z62Var == null) {
            return;
        }
        z62Var.getClass();
        if (Global.def_view == 0) {
            this.btnOrientation.setImageResource(R.drawable.ic_pdf_horizontal_orientation);
        } else {
            this.btnOrientation.setImageResource(R.drawable.ic_pdf_vertical_orientation);
        }
    }

    public final void J() {
        f5 f5VarA = f5.a(this);
        getResources().getString(R.string.pdf_reader);
        getResources().getString(R.string.pdf_setting);
        f5VarA.getClass();
    }

    public final void K(boolean z) {
        if (z) {
            if (this.panelUp.o()) {
                this.r.c.setValue(Boolean.FALSE);
            } else {
                z62 z62Var = this.p;
                z62Var.getClass();
                new Handler().postDelayed(new lu1(z62Var, 5), 100L);
                this.r.c.setValue(Boolean.TRUE);
            }
        }
        this.panelUp.p();
        this.panelDown.p();
    }

    @OnClick({R.id.pdfReaderBookMarkPageBtn})
    @Optional
    public void bookMarkPageListener() {
        l lVarB;
        boolean zAddBookmark = false;
        if (this.k) {
            dg1 dg1Var = this.d.c;
            int id = this.j.getId();
            int i = this.p.d + 1;
            he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                lVarB = he0Var.a.b();
                try {
                    try {
                        vr2 vr2VarM0 = lVarB.m0(zn.class);
                        vr2VarM0.h("id", Integer.valueOf(id));
                        zn znVar = (zn) vr2VarM0.p();
                        if (znVar != null) {
                            boolean zRemoveBookmark = znVar.removeBookmark(lVarB, i);
                            if (zRemoveBookmark) {
                                lVarB.beginTransaction();
                                vr2 vr2VarM02 = lVarB.m0(np.class);
                                vr2VarM02.h("file.id", Integer.valueOf(id));
                                vr2VarM02.h(np.COL_PAGE_NO, Integer.valueOf(i));
                                vr2VarM02.m().a();
                                lVarB.g();
                            }
                            lVarB.close();
                            zAddBookmark = zRemoveBookmark;
                        }
                    } catch (Exception e) {
                        pa.d(e);
                        pa.i(e);
                        e.printStackTrace();
                        lVarB.a();
                    }
                } finally {
                    lVarB.close();
                }
            }
            if (zAddBookmark) {
                f5 f5VarA = f5.a(this);
                getResources().getString(R.string.pdf_reader);
                getResources().getString(R.string.remove_book_mark_page);
                this.j.getBook().getTitle();
                f5VarA.getClass();
            }
        } else {
            dg1 dg1Var2 = this.d.c;
            int id2 = this.j.getId();
            int i2 = this.p.d + 1;
            he0 he0Var2 = (he0) dg1Var2;
            synchronized (he0Var2) {
                lVarB = he0Var2.a.b();
                try {
                    vr2 vr2VarM03 = lVarB.m0(zn.class);
                    vr2VarM03.h("id", Integer.valueOf(id2));
                    zn znVar2 = (zn) vr2VarM03.p();
                    if (znVar2 == null) {
                        lVarB.close();
                    } else {
                        zAddBookmark = znVar2.addBookmark(lVarB, i2, "");
                        lVarB.close();
                    }
                } catch (Throwable th) {
                    if (lVarB != null) {
                    }
                    throw th;
                }
            }
            if (zAddBookmark) {
                f5 f5VarA2 = f5.a(this);
                getResources().getString(R.string.pdf_reader);
                getResources().getString(R.string.book_mark_page);
                this.j.getBook().getTitle();
                f5VarA2.getClass();
            }
        }
        if (zAddBookmark) {
            this.k = !this.k;
            G();
        }
    }

    @OnClick({R.id.pdfTopPanelBuyFullVersion})
    @Optional
    public void buyFullVersionClick() {
        f5 f5VarA = f5.a(this);
        getResources().getString(R.string.pdf_reader);
        getResources().getString(R.string.buy_full_version);
        this.j.getBook().getTitle();
        f5VarA.getClass();
        if (this.j.getBook().isSample()) {
            super.onBackPressed();
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.putExtra("FIRST_FRAGMENT", 1004);
            intent.putExtra("FRAGMENT_BOOK_DETAILS_ECOMMERCE_LIST", "pdfReader");
            intent.putExtras(this.j.getBook().serialize(new Bundle()));
            startActivity(intent);
        }
    }

    @OnClick({R.id.pdfReaderCancelSearch})
    @Optional
    public void cancelSearchBtn() {
        z62 z62Var = this.p;
        if (z62Var == null) {
            return;
        }
        z62Var.a.PDFFindEnd();
        if (this.searchPanel.getVisibility() == 0) {
            this.searchPanel.p();
            K(true);
        }
    }

    @OnClick({R.id.pdfReaderDarkModeBtn})
    @Optional
    public void darkModeListener() {
        this.p.getClass();
        boolean z = !Global.dark_mode;
        z62 z62Var = this.p;
        z62Var.getClass();
        Global.dark_mode = z;
        z62Var.a.invalidate();
        try {
            SharedPreferences.Editor editorEdit = getSharedPreferences("ReaderOptions", 0).edit();
            editorEdit.putBoolean("darkMode", z);
            editorEdit.apply();
        } catch (Exception unused) {
        }
        H();
    }

    public final void init() {
        a72 a72Var;
        Document document;
        if (!new File(this.j.getStoragePath()).exists()) {
            Intent intent = new Intent(this, (Class<?>) CrashReportActivity.class);
            intent.putExtra("EPUB_READER_NOT_INSTALLED", true);
            intent.putExtra("APP_THEME", qk3.b());
            startActivity(intent);
            super.onBackPressed();
            return;
        }
        this.g.d(new ne3(this.j.getBook().getId(), 2, this.j.getBook().isSample(), this.j.getBook().isBorrowed()));
        MyPDFLayoutView myPDFLayoutView = this.pdfLayout;
        PDFThumbView pDFThumbView = this.thumbs;
        String str = null;
        try {
            a72Var = new a72(this.j.getStoragePath(), this.j.getWrappedKeyBase64());
        } catch (Exception unused) {
            Toast.makeText(this, "document stream could not be created", 1).show();
            finish();
            a72Var = null;
        }
        if (a72Var == null) {
            Toast.makeText(this, "document stream was null", 1).show();
            finish();
            document = null;
        } else {
            Document document2 = new Document();
            int iOpenStream = document2.OpenStream(a72Var, null);
            if (iOpenStream == -10) {
                str = "Access denied or invalid file path";
            } else if (iOpenStream == -3) {
                str = "Damaged or invalid format";
            } else if (iOpenStream == -2) {
                str = "Unknown encryption";
            } else if (iOpenStream == -1) {
                str = "Need input password";
            } else if (iOpenStream != 0) {
                str = "Unknown error";
            }
            if (str != null) {
                Toast.makeText(this, getResources().getString(R.string.reset_damage_file), 1).show();
                finish();
            }
            document = document2;
        }
        this.p = new z62(myPDFLayoutView, pDFThumbView, document, this.j.getBook().isRtl(), this.j.getBook().getLastReadPage(), this);
        if (this.j.getBook().isSample()) {
            this.frameBuy.setVisibility(0);
        } else {
            this.frameBuy.setVisibility(8);
        }
        if (this.j.getBook().getCurrentPrice(this.f.e()) == 0.0f) {
            this.btnBuyFullVersion.setText(getResources().getString(R.string.download_full_version));
        } else {
            this.btnBuyFullVersion.setText(getResources().getString(R.string.buy_full_version));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.searchPanel.getVisibility() == 0) {
            this.searchPanel.p();
            return;
        }
        if (this.panelDown.o() || this.panelUp.o()) {
            this.l = System.currentTimeMillis();
            K(true);
        } else if (System.currentTimeMillis() - this.l <= C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            super.onBackPressed();
        } else {
            Toast.makeText(this, getString(R.string.ask_exit), 0).show();
            this.l = System.currentTimeMillis();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MyBookApplication.o.h();
        super.onCreate(bundle);
        this.r = (NewPDFReaderViewModel) new ViewModelProvider(this).get(NewPDFReaderViewModel.class);
        this.j = ((he0) this.d.c).q(getIntent().getExtras().getInt("id"));
        setContentView(R.layout.radaee_pdf_reader);
        getWindow().setBackgroundDrawable(null);
        ButterKnife.inject(this);
        final View decorView = getWindow().getDecorView();
        TransactionAnimatingLayout transactionAnimatingLayout = this.panelUp;
        int iN = qk2.n(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(layoutParams.leftMargin, iN, layoutParams.rightMargin, layoutParams.bottomMargin);
        transactionAnimatingLayout.setLayoutParams(layoutParams);
        final WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (insetsController != null) {
            insetsController.setSystemBarsBehavior(2);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        if (i >= 20) {
            decorView.setSystemUiVisibility(1280);
            getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: f92
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return NewPDFReaderActivity.F(this.a, insetsController, view, windowInsets);
                }
            });
        } else {
            decorView.setSystemUiVisibility(4);
            this.r.c.observe(this, new Observer() { // from class: g92
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    NewPDFReaderActivity newPDFReaderActivity = this.a;
                    View view = decorView;
                    int i2 = NewPDFReaderActivity.s;
                    newPDFReaderActivity.getClass();
                    if (((Boolean) obj).booleanValue()) {
                        newPDFReaderActivity.getWindow().clearFlags(4);
                        view.setSystemUiVisibility(1280);
                    } else {
                        newPDFReaderActivity.getWindow().clearFlags(1280);
                        newPDFReaderActivity.getWindow().getDecorView().setSystemUiVisibility(4);
                    }
                }
            });
        }
        qk2.A(this.contentBtn, getResources().getString(R.string.table_of_content), getApplicationContext());
        qk2.A(this.btnSearch, getResources().getString(R.string.search), getApplicationContext());
        qk2.A(this.btnBookMarkPage, getResources().getString(R.string.book_mark_page), getApplicationContext());
        qk2.A(this.btnOrientation, getResources().getString(R.string.pages_oriation), getApplicationContext());
        qk2.A(this.btnDarkMode, getResources().getString(R.string.dark_light_mode), getApplicationContext());
        qk2.A(this.btnHome, getResources().getString(R.string.return_back), getApplicationContext());
        qk2.B(this.prevSearch, getResources().getString(R.string.previous), this);
        qk2.B(this.nextSearch, getResources().getString(R.string.next), this);
        qk2.B(this.cancelSearch, getResources().getString(R.string.close), this);
        this.panelUp.post(new a());
        Global.RadaeeContext radaeeContext = new Global.RadaeeContext(this);
        byte[] bArr = st0.a;
        int i2 = bArr[6696] & ExifInterface.MARKER;
        int i3 = bArr[6697] & ExifInterface.MARKER;
        int i4 = bArr[6698] & ExifInterface.MARKER;
        int i5 = bArr[6699] & ExifInterface.MARKER;
        int i6 = i2 >> 1;
        int i7 = i6 - 13;
        int i8 = (i2 / 43) + 0;
        int i9 = ((bArr[6700] & ExifInterface.MARKER) >> 2) + 3;
        int i10 = (i5 >> 1) + 2;
        int i11 = i10 - 4;
        int i12 = (i10 << 1) - 7;
        int i13 = ((i11 << 1) * 3) + 0;
        int i14 = i5 + 19;
        int i15 = (i8 << 4) - 10;
        int i16 = i9 - 4;
        int i17 = (i16 * 3) + 2;
        int i18 = (i17 / 3) - 3;
        int i19 = (i5 * 2) + 8;
        int i20 = (i3 >> 3) - 11;
        int i21 = (i13 / 2) - 5;
        int i22 = i19 + 9 + i11;
        String str = new String(new char[]{(char) (i20 + i7), (char) (i14 + i15), (char) i22, (char) ((i4 >> 1) + 0 + ((i21 / 2) - 7)), (char) ((i12 * 2) + 33 + i8), (char) (i18 + (((r21 >> 1) / 2) - 4)), (char) (i21 + (i6 - 30)), (char) (i6 + 12 + i9), (char) (i12 + i14 + 3), (char) (i10 + 3 + ((i7 << 1) - 25)), (char) (i10 + i19), (char) (i19 + 3 + i16), (char) (i6 + 26 + ((i8 << 1) * 2) + 5), (char) (((i4 >> 2) - 9) + i6 + 11), (char) (((r12 / 2) - 3) + i17), (char) (((i3 >> 4) - 2) + i13)});
        byte[] bArr2 = st0.a;
        int i23 = bArr2[3010] & ExifInterface.MARKER;
        int i24 = bArr2[3011] & ExifInterface.MARKER;
        int i25 = bArr2[3012] & ExifInterface.MARKER;
        int i26 = bArr2[3013] & ExifInterface.MARKER;
        int i27 = bArr2[3014] & ExifInterface.MARKER;
        int i28 = bArr2[3015] & ExifInterface.MARKER;
        int i29 = i23 * 2;
        int i30 = i29 + 2;
        int i31 = i23 >> 1;
        int i32 = i31 + 7;
        int i33 = (i24 >> 1) + 6;
        int i34 = i31 - 1;
        int i35 = ((i27 >> 4) / 8) + 0;
        int i36 = (i23 / 6) + 0;
        int i37 = (bArr2[3016] & ExifInterface.MARKER) - 87;
        int i38 = i29 + 12;
        int i39 = i34 + 10;
        int i40 = (i38 >> 2) + 5;
        int i41 = (i26 >> 1) - 10;
        int i42 = (i33 >> 2) - 3;
        int i43 = i32 << 1;
        int i44 = i43 - 2;
        int i45 = ((i35 << 3) * 7) + 2;
        int i46 = ((i45 >> 1) / 2) + 0;
        int i47 = (i40 << 1) + 29;
        int i48 = i32 + ((i36 << 4) - 6);
        String str2 = new String(new char[]{(char) (i36 + (i46 << 2) + 47), (char) (i43 + 39 + ((i25 >> 1) / 7) + 0), (char) (i47 + i46), (char) (i30 + ((i47 >> 1) - 6)), (char) ((i32 * 2) + 2 + i44), (char) i48, (char) ((i42 << 1) + 0 + i33), (char) ((i30 >> 1) + 23 + i35), (char) (((r35 << 1) - 23) + (i28 * 3) + 3), (char) ((i32 - 7) + i38), (char) ((i37 >> 1) + 11 + (i41 - 29)), (char) (i37 + (i36 / 2) + 0), (char) (i45 + i39 + 22), (char) (i39 + i34), (char) (i42 + i44 + 34), (char) (i40 + i29 + 6), (char) (i41 + (i44 - 5))});
        byte[] bArr3 = st0.a;
        byte b = bArr3[7927];
        int i49 = bArr3[7928] & ExifInterface.MARKER;
        int i50 = bArr3[7929] & ExifInterface.MARKER;
        int i51 = bArr3[7930] & ExifInterface.MARKER;
        int i52 = bArr3[7931] & ExifInterface.MARKER;
        int i53 = bArr3[7932] & ExifInterface.MARKER;
        int i54 = bArr3[7933] & ExifInterface.MARKER;
        int i55 = bArr3[7934] & ExifInterface.MARKER;
        int i56 = bArr3[7935] & ExifInterface.MARKER;
        byte b2 = bArr3[7936];
        int i57 = bArr3[7937] & ExifInterface.MARKER;
        int i58 = bArr3[7938] & ExifInterface.MARKER;
        int i59 = bArr3[7939] & ExifInterface.MARKER;
        int i60 = bArr3[7940] & ExifInterface.MARKER;
        int i61 = bArr3[7941] & ExifInterface.MARKER;
        int i62 = bArr3[7942] & ExifInterface.MARKER;
        byte b3 = bArr3[7943];
        int i63 = bArr3[7944] & ExifInterface.MARKER;
        int i64 = i52 >> 1;
        int i65 = i64 - 14;
        int i66 = (i60 >> 3) - 3;
        int i67 = i50 >> 5;
        int i68 = i67 + 1;
        int i69 = i56 >> 1;
        int i70 = i69 - 16;
        int i71 = i49 / 4;
        int i72 = i71 - 7;
        int i73 = i68 + 6;
        int i74 = i69 + 11;
        int i75 = ((i57 >> 1) / 3) - 4;
        int i76 = ((i74 >> 1) / 6) + 0;
        int i77 = (i56 >> 4) + 1;
        int i78 = (i50 >> 1) - 48;
        int i79 = ((bArr3[7946] & ExifInterface.MARKER) >> 2) - 12;
        int i80 = i51 - 4;
        int i81 = i80 - 5;
        int i82 = (i54 / 6) - 2;
        int i83 = i65 << 1;
        int i84 = (i56 / 3) - 4;
        int i85 = (i77 * 2) + 7;
        int i86 = (i63 >> 2) + 8;
        int i87 = (i81 >> 2) + 6;
        int i88 = ((i61 >> 1) / 4) + 0;
        int i89 = (i53 >> 1) - 30;
        int i90 = i61 - 54;
        int i91 = (i74 / 2) - 5;
        int i92 = (i82 >> 1) - 4;
        int i93 = i90 - 2;
        int i94 = i93 + 18;
        int i95 = i71 - 5;
        int i96 = (i85 * 2) + 9;
        int i97 = (i57 >> 3) + 0;
        int i98 = i96 - 24;
        int i99 = i84 + 12;
        int i100 = (i49 >> 3) - 10;
        int i101 = (i89 >> 2) + 9;
        int i102 = (i98 >> 1) - 5;
        int i103 = (i97 << 1) - 4;
        int i104 = (i86 / 4) - 1;
        int i105 = i78 - 9;
        int i106 = (i52 / 72) + 0;
        int i107 = i97 + 10;
        int i108 = (i59 << 3) + 13 + i82;
        int i109 = i75 + i97;
        int i110 = i87 + 0 + i78 + 4;
        int i111 = (i106 << 1) + 0 + i89;
        int i112 = i72 + i84;
        int i113 = ((i51 / 3) - 2) + i80;
        int i114 = i78 + i73;
        int i115 = i99 + i106;
        Global.Init(radaeeContext, 2, str, str2, new String(new char[]{(char) (i74 + ((i62 >> 1) / 31) + 0), (char) (i104 + i72 + 2), (char) ((i59 * 18) + 1 + i76), (char) ((i63 - 4) + i92), (char) i110, (char) (i102 + (i58 >> 2) + 5), (char) (i77 + i81), (char) (i100 + (i73 * 4) + 6), (char) ((((i54 >> 2) / 2) - 6) + i90), (char) (i98 + ((i91 >> 1) - 4)), (char) ((i92 / 3) + 0 + i70), (char) ((i67 - 2) + i105), (char) (i96 + (i81 >> 1) + 6), (char) (((r74 / 2) - 5) + i66), (char) i108, (char) (((((bArr3[7945] & ExifInterface.MARKER) >> 1) / 3) - 8) + i64 + 8), (char) ((i66 << 1) + 5 + (i76 << 2) + 3), (char) i115, (char) (i94 + ((i75 >> 2) / 3) + 0), (char) (i95 + (i95 >> 1) + 0), (char) (i65 + ((i88 << 1) - 5)), (char) (i97 + 13 + (i105 - 3)), (char) i111, (char) i112, (char) i114, (char) ((i51 - 20) + i86), (char) i113, (char) i109, (char) (i83 + 1 + ((i55 >> 4) / 2) + 0), (char) ((i60 / 11) + 0 + i79), (char) (i87 + i91), (char) (i93 + ((i51 >> 1) - 3)), (char) (((i62 >> 3) / 2) + 0 + i83 + 10), (char) (i100 + 13 + i85), (char) (i103 + i68), (char) (i101 + i51 + 13), (char) (i72 + 28 + (i60 / 8) + 0), (char) ((i86 * 2) + 24 + (i89 / 10) + 0), (char) (((i85 << 2) - 24) + i88), (char) (i72 + 0 + (i79 - 10)), (char) (((i55 / 4) - 7) + i107)}));
        init();
        this.h = LayoutInflater.from(this);
        try {
            this.j.getBook().isSample();
        } catch (Exception e) {
            pa.d(e);
            pa.i(e);
        }
        this.contentBtn.setColorFilter(ContextCompat.getColor(this, R.color.text_primary));
        this.btnSearch.setColorFilter(ContextCompat.getColor(this, R.color.text_primary));
        this.btnBookMarkPage.setColorFilter(ContextCompat.getColor(this, R.color.text_primary));
        this.btnOrientation.setColorFilter(ContextCompat.getColor(this, R.color.text_primary));
        this.btnDarkMode.setColorFilter(ContextCompat.getColor(this, R.color.text_primary));
        this.btnHome.setColorFilter(ContextCompat.getColor(this, R.color.text_primary));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        if (this.p != null) {
            f5 f5VarA = f5.a(this);
            getResources().getString(R.string.pdf_reader);
            getResources().getString(R.string.used_theme);
            this.p.getClass();
            f5VarA.getClass();
            f5 f5VarA2 = f5.a(this);
            getResources().getString(R.string.pdf_reader);
            getResources().getString(R.string.pdf_reader_orientation);
            this.p.getClass();
            f5VarA2.getClass();
        }
        z62 z62Var = this.p;
        if (z62Var != null) {
            MyPDFLayoutView myPDFLayoutView = z62Var.a;
            if (myPDFLayoutView != null) {
                Document documentPDFGetDoc = myPDFLayoutView.PDFGetDoc();
                z62Var.a.PDFClose();
                documentPDFGetDoc.Close();
            }
            PDFThumbView pDFThumbView = z62Var.b;
            if (pDFThumbView != null) {
                pDFThumbView.thumbClose();
            }
        }
        super.onDestroy();
    }

    @OnClick({R.id.pdfReaderNextSearch})
    @Optional
    public void onFindNext() {
        if (this.p == null) {
            return;
        }
        if (this.j.getBook().isRtl()) {
            this.p.a(null, 1);
        } else {
            this.p.a(null, -1);
        }
    }

    @OnClick({R.id.pdfReaderPrevSearch})
    @Optional
    public void onFindPrev() {
        if (this.p == null) {
            return;
        }
        if (this.j.getBook().isRtl()) {
            this.p.a(null, -1);
        } else {
            this.p.a(null, 1);
        }
    }

    @OnClick({R.id.pdfReaderHomeBtn})
    @Optional
    public void onHomeClick() {
        getResources().getString(R.string.return_back);
        J();
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 82) {
            K(true);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.j = ((he0) this.d.c).q(intent.getExtras().getInt("id"));
        init();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        zn znVar;
        jp jpVarP = ((he0) this.d.c).p(this.j.getBook().getId());
        try {
            Date date = new Date(new Date().getTime() - this.m.getTime());
            z62 z62Var = this.p;
            jpVarP.updateLastReadPage(z62Var.d + 1, z62Var.b());
            jpVarP.setLastOpenedDate();
            ((he0) this.d.c).b0(jpVarP);
            if (this.n != null && (znVar = this.j) != null && !znVar.getBook().isSample()) {
                this.n.stopRecord(String.valueOf(jpVarP.getLastReadPage()), date.getTime() / 1000);
                ((he0) this.d.c).f(this.n);
                this.n = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.g.e(new pq0(jpVarP.getId(), 2));
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.m = new Date();
        int i = this.e.d().id;
        zn znVar = this.j;
        if (znVar != null && !znVar.getBook().isSample() && i != -1) {
            this.n = new up2.a(i, this.j.getBook().getId()).openPage(String.valueOf(this.j.getBook().getLastReadPage())).type(this.j.getFileType()).build();
        }
        getWindow().addFlags(128);
        this.title.setText(this.j.getBook().getTitle());
        H();
        I();
        if (this.q) {
            this.q = false;
        } else {
            this.r.c.setValue(Boolean.valueOf(this.panelUp.getVisibility() == 0));
        }
        pa.e(this, getResources().getString(R.string.pdf_reader), "NewPDFReaderActivity");
    }

    @OnClick({R.id.pdfReaderContentBtn})
    @Optional
    public void openContentFragment() {
        this.o = new PdfContentDialogFragment();
        this.o.setArguments(this.j.serialize(new Bundle()));
        this.o.show(getSupportFragmentManager(), "saddfdsad");
    }

    @OnClick({R.id.pdfReaderOrientationBtn})
    @Optional
    public void orientationListener() {
        this.p.getClass();
        try {
            if (Global.def_view == 0) {
                this.p.d(6);
                SharedPreferences.Editor editorEdit = getSharedPreferences("ReaderOptions", 0).edit();
                editorEdit.putInt("defaultView", 6);
                editorEdit.apply();
            } else {
                this.p.d(0);
                SharedPreferences.Editor editorEdit2 = getSharedPreferences("ReaderOptions", 0).edit();
                editorEdit2.putInt("defaultView", 0);
                editorEdit2.apply();
            }
        } catch (Exception unused) {
        }
        I();
    }

    @OnClick({R.id.pdfReaderSearchBtn})
    @Optional
    public void searchBtnClick() {
        getResources().getString(R.string.search);
        J();
        K(false);
        i53 i53Var = new i53();
        i53Var.l = this;
        String string = getResources().getString(R.string.search);
        String string2 = getString(R.string.pdf_reader_search);
        Bundle bundle = new Bundle();
        bundle.putString("HINT", string);
        bundle.putString("FIRST_STRING", null);
        bundle.putString("ANALYTIC_NAME", string2);
        bundle.putBoolean("AUTO_COMPLETE", false);
        i53Var.setArguments(bundle);
        i53Var.show(getSupportFragmentManager(), (String) null);
    }

    @OnClick({R.id.pdfReaderPageCount})
    @Optional
    public void showGotoDialog() {
        if (isFinishing()) {
            return;
        }
        if (this.i == null) {
            this.i = new Dialog(this, android.R.style.Theme.Translucent.NoTitleBar);
            View viewInflate = this.h.inflate(R.layout.dialog_goto, (ViewGroup) null);
            this.i.requestWindowFeature(1);
            this.i.setContentView(viewInflate, new RelativeLayout.LayoutParams(-1, -1));
            this.i.setCancelable(true);
        }
        EditText editText = (EditText) this.i.findViewById(R.id.gotoDialogPage);
        StringBuilder sbA = p12.a("از صفحه 1 تا ");
        sbA.append(tf3.a(this.p.b()));
        editText.setHint(tf3.b(sbA.toString()));
        ButtonWithLoading buttonWithLoading = (ButtonWithLoading) this.i.findViewById(R.id.gotoDialogOkBtn);
        ButtonWithLoading buttonWithLoading2 = (ButtonWithLoading) this.i.findViewById(R.id.gotoDialogCancelBtn);
        View viewFindViewById = this.i.findViewById(R.id.main_layout);
        View viewFindViewById2 = this.i.findViewById(R.id.dialogFrame);
        mc mcVarB = qk3.b();
        viewFindViewById2.setBackground(mcVarB.F(this));
        editText.setTextColor(mcVarB.S(this));
        buttonWithLoading.setBackground(mcVarB.X1(this));
        buttonWithLoading2.setBackground(mcVarB.s2(this));
        editText.setText("");
        buttonWithLoading.setOnClickListener(new w51(this, editText, 6));
        int i = 3;
        buttonWithLoading2.setOnClickListener(new vq1(this, i));
        viewFindViewById.setOnClickListener(new jm3(this, i));
        this.i.show();
    }
}
