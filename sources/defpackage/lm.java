package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.core.content.FileProvider;
import ir.mservices.mybook.R;
import ir.taaghche.core.utils.StorageNotFoundException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class lm {
    public String a;
    public Typeface b;
    public int c = 36;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h;
    public String i;
    public String j;
    public String k;
    public String l;

    public lm(String str, String str2, String str3, String str4, int i) {
        this.a = str4.replaceAll("\\s*$", "");
        this.h = i;
        this.i = str;
        this.j = str2;
        this.k = str3;
    }

    public final int a(CharSequence charSequence, StaticLayout staticLayout, Canvas canvas, Paint paint, int i, boolean z) {
        int i2 = 900 - this.h;
        int lineCount = staticLayout.getLineCount();
        int lineBottom = i;
        for (int i3 = 0; i3 < lineCount; i3++) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence.subSequence(staticLayout.getLineStart(i3), staticLayout.getLineEnd(i3)));
            if (spannableStringBuilder.length() != 0) {
                spannableStringBuilder.insert(0, (CharSequence) "\u202b");
            }
            if (z) {
                canvas.drawText(spannableStringBuilder, 0, spannableStringBuilder.length(), ((this.h + i2) - staticLayout.getLineWidth(i3)) / 2.0f, (staticLayout.getLineBottom(i3) + lineBottom) - staticLayout.getLineTop(i3), paint);
            } else {
                canvas.drawText(spannableStringBuilder, 0, spannableStringBuilder.length(), i2 - staticLayout.getLineWidth(i3), (staticLayout.getLineBottom(i3) + lineBottom) - staticLayout.getLineTop(i3), paint);
            }
            lineBottom += staticLayout.getLineBottom(i3) - staticLayout.getLineTop(i3);
        }
        return lineBottom;
    }

    public final StaticLayout b(CharSequence charSequence, TextPaint textPaint) {
        return new StaticLayout(charSequence, textPaint, 900 - (this.h * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    public final boolean c(Context context, int i) {
        if (this.b == null) {
            this.b = a21.a(context, "NazanintarEpub");
        }
        if (this.d == 0) {
            int iD = d(28);
            this.d = iD;
            this.f = (iD * 3) / 2;
        }
        if (this.e == 0) {
            this.e = d(24);
        }
        int i2 = this.h;
        int i3 = i2 / 2;
        this.g = ((((((900 - i3) - this.d) - i3) - i3) - this.e) - this.f) - (i2 / 3);
        Paint paint = new Paint(1);
        paint.setTypeface(this.b);
        paint.setTextSize(i);
        return this.g >= new StaticLayout(this.a, new TextPaint(paint), 900 - (this.h * 2), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getHeight();
    }

    public final int d(int i) {
        Paint paint = new Paint(1);
        paint.setTypeface(this.b);
        paint.setTextSize(i);
        return new StaticLayout(this.i, new TextPaint(paint), 900, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineBottom(0);
    }

    public final boolean e(Context context, Bitmap bitmap) {
        try {
            File fileE = my0.e(context);
            try {
                fileE.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(fileE);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
                fileOutputStream.close();
                try {
                    Uri uriForFile = FileProvider.getUriForFile(context, context.getString(R.string.file_provider_authority), fileE);
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.putExtra("android.intent.extra.STREAM", uriForFile);
                    intent.setType("image/*");
                    String str = this.l;
                    if (str != null && str.length() > 0) {
                        intent.putExtra("android.intent.extra.TEXT", this.l);
                    }
                    context.startActivity(Intent.createChooser(intent, context.getResources().getString(R.string.share)));
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                return false;
            }
        } catch (StorageNotFoundException e3) {
            e3.printStackTrace();
            return false;
        }
    }
}
