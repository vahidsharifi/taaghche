package com.radaee.util;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.github.gcacace.signaturepad.views.SignaturePad;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class CaptureSignature extends Activity {
    public static final String FIT_SIGNATURE_BITMAP = "FIT_SIGNATURE_BITMAP";
    public static final String SIGNATURE_PAD_DESCR = "SIGNATURE_PAD_DESCR";
    private Button mClearButton;
    private Button mSaveButton;
    private SignaturePad mSignaturePad;

    public static class CaptureSignatureListener {
        private static OnSignatureCapturedListener mListener;
        private static Bitmap mSignature;

        public interface OnSignatureCapturedListener {
            void OnSignatureCaptured(Bitmap bitmap);
        }

        public static void OnSignatureCaptured(Bitmap bitmap) {
            OnSignatureCapturedListener onSignatureCapturedListener = mListener;
            if (onSignatureCapturedListener != null) {
                onSignatureCapturedListener.OnSignatureCaptured(bitmap);
            }
        }

        public static Bitmap getSignature() {
            return mSignature;
        }

        public static void setListener(OnSignatureCapturedListener onSignatureCapturedListener) {
            mListener = onSignatureCapturedListener;
        }

        public static void setSignature(Bitmap bitmap) {
            mSignature = bitmap;
        }
    }

    public class a implements SignaturePad.b {
        public a() {
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CaptureSignature.this.mSignaturePad.c();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Bitmap bitmapCreateBitmap;
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            SignaturePad signaturePad = CaptureSignature.this.mSignaturePad;
            if (CaptureSignature.this.getIntent().getBooleanExtra(CaptureSignature.FIT_SIGNATURE_BITMAP, false)) {
                signaturePad.e();
                int height = signaturePad.s.getHeight();
                int width = signaturePad.s.getWidth();
                int i = Integer.MAX_VALUE;
                boolean z5 = false;
                int i2 = Integer.MAX_VALUE;
                for (int i3 = 0; i3 < width; i3++) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= height) {
                            z4 = false;
                            break;
                        } else {
                            if (signaturePad.s.getPixel(i3, i4) != 0) {
                                i2 = i3;
                                z5 = true;
                                z4 = true;
                                break;
                            }
                            i4++;
                        }
                    }
                    if (z4) {
                        break;
                    }
                }
                if (z5) {
                    for (int i5 = 0; i5 < height; i5++) {
                        int i6 = i2;
                        while (true) {
                            if (i6 >= width) {
                                z3 = false;
                                break;
                            } else {
                                if (signaturePad.s.getPixel(i6, i5) != 0) {
                                    i = i5;
                                    z3 = true;
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (z3) {
                            break;
                        }
                    }
                    int i7 = Integer.MIN_VALUE;
                    int i8 = Integer.MIN_VALUE;
                    for (int i9 = width - 1; i9 >= i2; i9--) {
                        int i10 = i;
                        while (true) {
                            if (i10 >= height) {
                                z2 = false;
                                break;
                            } else {
                                if (signaturePad.s.getPixel(i9, i10) != 0) {
                                    i8 = i9;
                                    z2 = true;
                                    break;
                                }
                                i10++;
                            }
                        }
                        if (z2) {
                            break;
                        }
                    }
                    for (int i11 = height - 1; i11 >= i; i11--) {
                        int i12 = i2;
                        while (true) {
                            if (i12 > i8) {
                                z = false;
                                break;
                            } else {
                                if (signaturePad.s.getPixel(i12, i11) != 0) {
                                    i7 = i11;
                                    z = true;
                                    break;
                                }
                                i12++;
                            }
                        }
                        if (z) {
                            break;
                        }
                    }
                    bitmapCreateBitmap = Bitmap.createBitmap(signaturePad.s, i2, i, i8 - i2, i7 - i);
                } else {
                    bitmapCreateBitmap = null;
                }
            } else {
                bitmapCreateBitmap = signaturePad.getTransparentSignatureBitmap();
            }
            CaptureSignatureListener.OnSignatureCaptured(bitmapCreateBitmap);
            CaptureSignature.this.finish();
        }
    }

    private void adjustWindowSize() {
        if (getResources().getBoolean(R.bool.landscape_only)) {
            return;
        }
        int i = (int) (getResources().getConfiguration().smallestScreenWidthDp * getResources().getDisplayMetrics().density * 0.9f);
        View decorView = getWindow().getDecorView();
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) decorView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        getWindowManager().updateViewLayout(decorView, layoutParams);
    }

    private void initLayout() {
        this.mClearButton = (Button) findViewById(R.id.clear_button);
        this.mSaveButton = (Button) findViewById(R.id.save_button);
        ((TextView) findViewById(R.id.signature_pad_description)).setText(getIntent().getStringExtra(SIGNATURE_PAD_DESCR));
        SignaturePad signaturePad = (SignaturePad) findViewById(R.id.signature_pad);
        this.mSignaturePad = signaturePad;
        signaturePad.setMinWidth(3.0f);
        this.mSignaturePad.setMaxWidth(3.0f);
        this.mSignaturePad.setOnSignedListener(new a());
        if (CaptureSignatureListener.getSignature() != null) {
            this.mSignaturePad.setSignatureBitmap(CaptureSignatureListener.getSignature());
        }
        this.mClearButton.setOnClickListener(new b());
        this.mSaveButton.setOnClickListener(new c());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        adjustWindowSize();
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.signature_pad);
        if (getResources().getBoolean(R.bool.landscape_only)) {
            setRequestedOrientation(0);
        }
        initLayout();
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        if (bundle.getParcelable("signatureBitmap") != null) {
            this.mSignaturePad.setSignatureBitmap((Bitmap) bundle.getParcelable("signatureBitmap"));
        }
        super.onRestoreInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable("signatureBitmap", this.mSignaturePad.getTransparentSignatureBitmap());
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (getResources().getBoolean(R.bool.landscape_only)) {
            i = R.style.AppBaseTheme;
        }
        super.setTheme(i);
    }
}
