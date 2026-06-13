package defpackage;

import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import ir.mservices.mybook.R;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class rh2 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ xs2 a;
    public final /* synthetic */ oh2 b;
    public final /* synthetic */ ys2 c;

    public /* synthetic */ class a extends z41 implements w31<jq3> {
        public a(Object obj) {
            super(0, obj, oh2.class, "syncSeekbarPosition", "syncSeekbarPosition()V");
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            ((oh2) this.b).q3();
            return jq3.a;
        }
    }

    public rh2(xs2 xs2Var, oh2 oh2Var, ys2 ys2Var) {
        this.a = xs2Var;
        this.b = oh2Var;
        this.c = ys2Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            c31 c31Var = this.b.B;
            kb.c(c31Var);
            AppCompatTextView appCompatTextView = (AppCompatTextView) c31Var.a.findViewById(R.id.txtSeekbarCurrentTime);
            long j = i;
            long j2 = j / ((long) 60000);
            long j3 = (j / ((long) 1000)) % ((long) 60);
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3)}, 2));
            kb.e(str, "format(format, *args)");
            appCompatTextView.setText(zp3.j(str));
            oh2 oh2Var = this.b;
            c31 c31Var2 = oh2Var.B;
            kb.c(c31Var2);
            int paddingLeft = ((AppCompatSeekBar) c31Var2.a.findViewById(R.id.sbPlayerControllerSeekBar)).getPaddingLeft();
            c31 c31Var3 = oh2Var.B;
            kb.c(c31Var3);
            int paddingRight = ((AppCompatSeekBar) c31Var3.a.findViewById(R.id.sbPlayerControllerSeekBar)).getPaddingRight() + paddingLeft;
            c31 c31Var4 = oh2Var.B;
            kb.c(c31Var4);
            int measuredWidth = c31Var4.a.findViewById(R.id.layoutSeekBarContainer).getMeasuredWidth() - paddingRight;
            c31 c31Var5 = oh2Var.B;
            kb.c(c31Var5);
            int measuredWidth2 = ((AppCompatImageView) c31Var5.a.findViewById(R.id.imgSeekbarDetails)).getMeasuredWidth();
            String str2 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3)}, 2));
            kb.e(str2, "format(format, *args)");
            String strJ = zp3.j(str2);
            AudioPlayerActivity audioPlayerActivity = oh2Var.i;
            kb.c(audioPlayerActivity);
            kb.c(audioPlayerActivity.M);
            float duration = ((i / r1.e().getDuration()) * measuredWidth) - (measuredWidth2 / 2.0f);
            c31 c31Var6 = oh2Var.B;
            kb.c(c31Var6);
            ((AppCompatTextView) c31Var6.a.findViewById(R.id.txtSeekbarDetailsText)).setText(strJ);
            c31 c31Var7 = oh2Var.B;
            kb.c(c31Var7);
            c31Var7.a.findViewById(R.id.clSeekBarDetailsBadgeContainer).setTranslationX(duration);
        }
        this.a.a = z;
        this.c.a = i;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.b.D.b();
        oh2.Z2(this.b, true);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        if (this.a.a) {
            oh2 oh2Var = this.b;
            aj2.a(oh2Var.D, new a(oh2Var), 0L, 14);
            AudioPlayerActivity audioPlayerActivity = this.b.i;
            kb.c(audioPlayerActivity);
            AudioPlayerService audioPlayerService = audioPlayerActivity.M;
            kb.c(audioPlayerService);
            audioPlayerService.m().o(this.c.a);
            this.b.y3();
            this.b.x3();
            oh2.Z2(this.b, false);
            if (this.b.i3()) {
                this.b.s3();
            }
        }
    }
}
