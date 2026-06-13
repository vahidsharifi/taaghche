package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public class x73 implements ij3 {
    public int[] a = {Color.argb(255, 255, 176, 202), Color.argb(255, 217, 178, 255), Color.argb(255, 173, 216, 255), Color.argb(255, PsExtractor.AUDIO_STREAM, 237, 114), Color.argb(255, 255, 235, 107)};

    @Override // defpackage.ij3
    public int A(Context context) {
        return ContextCompat.getColor(context, R.color.epub_background_sepia);
    }

    @Override // defpackage.ij3
    public final int B(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_text_secondary_sepia);
    }

    @Override // defpackage.ij3
    public final int C() {
        return R.drawable.ic_epub_redo_dark;
    }

    @Override // defpackage.ij3
    public final int D() {
        return Color.argb(255, 17, 85, 69);
    }

    @Override // defpackage.ij3
    public final Drawable E(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.epub_shadow_light);
    }

    @Override // defpackage.ij3
    public final int F() {
        return Color.rgb(158, 204, 191);
    }

    @Override // defpackage.ij3
    public Drawable G(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_box_bg_gradient_sepia);
    }

    @Override // defpackage.ij3
    public int H(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_border_sepia);
    }

    @Override // defpackage.ij3
    public final int I(Context context) {
        return ContextCompat.getColor(context, R.color.green);
    }

    @Override // defpackage.ij3
    public Drawable J(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_reader_seekbar_sepia);
    }

    @Override // defpackage.ij3
    public final int K() {
        return R.drawable.ic_epub_undo_dark;
    }

    @Override // defpackage.ij3
    public int L() {
        return R.drawable.desgin_epub_justify_background_sepia;
    }

    @Override // defpackage.ij3
    public Drawable M(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_item_table_of_content_sepia);
    }

    @Override // defpackage.ij3
    public int N(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_divider_sepia);
    }

    @Override // defpackage.ij3
    public final int O() {
        return R.drawable.highlight_circles;
    }

    @Override // defpackage.ij3
    public final int P(Context context) {
        return I(context);
    }

    @Override // defpackage.ij3
    public int Q(Context context) {
        return ContextCompat.getColor(context, R.color.epub_title_sepia);
    }

    @Override // defpackage.ij3
    public final int R(Context context) {
        return ContextCompat.getColor(context, R.color.divider);
    }

    @Override // defpackage.ij3
    public final void a() {
    }

    @Override // defpackage.ij3
    public final int b(Context context) {
        return Q(context);
    }

    @Override // defpackage.ij3
    public int c(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_background_sepia);
    }

    @Override // defpackage.ij3
    public final float d(Context context) {
        return context.getResources().getDimension(R.dimen.epub_shadow_width);
    }

    @Override // defpackage.ij3
    public final Drawable e(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_reader_brightness_seekbar_thumb_sepia);
    }

    @Override // defpackage.ij3
    public final int f(Context context) {
        return I(context);
    }

    @Override // defpackage.ij3
    public int g(Context context) {
        return ContextCompat.getColor(context, R.color.epub_title_sepia);
    }

    @Override // defpackage.ij3
    public final int h(Context context) {
        return ContextCompat.getColor(context, R.color.epub_setting_text_primary_sepia);
    }

    @Override // defpackage.ij3
    public Drawable i(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.ic_expand_sepia);
    }

    @Override // defpackage.ij3
    public final int[] j() {
        return this.a;
    }

    @Override // defpackage.ij3
    public int k(Context context) {
        return ContextCompat.getColor(context, R.color.epub_background_sepia);
    }

    @Override // defpackage.ij3
    public int l() {
        return R.style.ToolTipLayoutSepiaStyle;
    }

    @Override // defpackage.ij3
    public final Drawable m(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_brightness_sepia);
    }

    @Override // defpackage.ij3
    public int n() {
        return Color.rgb(53, 38, 36);
    }

    @Override // defpackage.ij3
    public String o() {
        return "Sepia";
    }

    @Override // defpackage.ij3
    public final Drawable p(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.ic_seekbar_thumb);
    }

    @Override // defpackage.ij3
    public final int q(Context context) {
        return ContextCompat.getColor(context, R.color.epub_last_page_text_color_sepia);
    }

    @Override // defpackage.ij3
    public int r() {
        return Color.rgb(23, 14, 15);
    }

    @Override // defpackage.ij3
    public final Drawable s(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_buy_sepia);
    }

    @Override // defpackage.ij3
    public final Drawable t(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.ic_epub_selected_theme_green);
    }

    @Override // defpackage.ij3
    public final Drawable u(Context context) {
        return ContextCompat.getDrawable(context, R.drawable.design_epub_reader_brightness_seekbar_sepia);
    }

    @Override // defpackage.ij3
    public final int v() {
        return Color.argb(255, 0, 17, PsExtractor.VIDEO_STREAM_MASK);
    }

    @Override // defpackage.ij3
    public int w(Context context) {
        return ContextCompat.getColor(context, R.color.background_color_sepia);
    }

    @Override // defpackage.ij3
    public int x() {
        return R.drawable.desgin_epub_font_spinner;
    }

    @Override // defpackage.ij3
    public final int y(Context context) {
        return ViewCompat.MEASURED_STATE_MASK;
    }

    @Override // defpackage.ij3
    public int z() {
        return Color.rgb(23, 14, 15);
    }
}
