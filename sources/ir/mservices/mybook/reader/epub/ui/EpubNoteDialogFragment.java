package ir.mservices.mybook.reader.epub.ui;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.Cdo;
import defpackage.a21;
import defpackage.e91;
import defpackage.gb1;
import defpackage.i20;
import defpackage.ij3;
import defpackage.kz0;
import defpackage.lr0;
import defpackage.lz0;
import defpackage.ma0;
import defpackage.qk2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.ui.EpubNoteDialogFragment;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.EditText;
import ir.taaghche.taaghche_epub.view.Circle;
import ir.taaghche.taaghche_epub.view.Triangle;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NonConstantResourceId"})
public class EpubNoteDialogFragment extends gb1 {
    public static final /* synthetic */ int y = 0;

    @Optional
    @InjectView(R.id.epubNoteColor1)
    public Circle epubNoteColor1;

    @Optional
    @InjectView(R.id.epubNoteColor2)
    public Circle epubNoteColor2;

    @Optional
    @InjectView(R.id.epubNoteColor3)
    public Circle epubNoteColor3;

    @Optional
    @InjectView(R.id.epubNoteColor4)
    public Circle epubNoteColor4;

    @Optional
    @InjectView(R.id.epubNoteColor5)
    public Circle epubNoteColor5;
    public View g;
    public ij3 h;
    public Typeface i;
    public int j;
    public String k;
    public Circle[] l;
    public int m;
    public int n;

    @Optional
    @InjectView(R.id.epubNoteBar)
    public View noteBar;

    @Optional
    @InjectView(R.id.npNoteScroll)
    public View noteScroll;

    @Optional
    @InjectView(R.id.npBorder)
    public View npBorder;

    @Optional
    @InjectView(R.id.npInnerFrameBackground)
    public View npInnerFrameBackground;

    @Optional
    @InjectView(R.id.npInnerNoteFrame)
    public View npInnerFrameNote;

    @Optional
    @InjectView(R.id.npInnerPointer)
    public Triangle npInnerTriangle;

    @Optional
    @InjectView(R.id.npOuterPointer)
    public Triangle npOuterTriangle;

    @Optional
    @InjectView(R.id.npPointerContainer)
    public View npPointerContainer;
    public float o;
    public b p;

    @Optional
    @InjectView(R.id.txtCancelNote)
    public TextView txtCancelNote;

    @Optional
    @InjectView(R.id.txtEpubNoteContent)
    public EditText txtNote;

    @Optional
    @InjectView(R.id.txtSubmitNote)
    public TextView txtSubmitNote;
    public boolean f = true;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            b bVar;
            EpubNoteDialogFragment epubNoteDialogFragment = EpubNoteDialogFragment.this;
            if (epubNoteDialogFragment.f && (bVar = epubNoteDialogFragment.p) != null) {
                EpubReaderActivity epubReaderActivity = (EpubReaderActivity) bVar;
                epubReaderActivity.npFrame.setVisibility(0);
                epubReaderActivity.f0();
                epubReaderActivity.Z(true);
            }
            EpubNoteDialogFragment.this.dismiss();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            EpubNoteDialogFragment.this.txtNote.setEnabled(false);
        }
    }

    public interface b {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.h = EpubReaderActivity.V(arguments.getString("THEME_KEY"));
        String string = arguments.getString("FONT_KEY");
        if (string == null || string.trim().equalsIgnoreCase("")) {
            this.i = Typeface.DEFAULT;
        } else {
            this.i = a21.a(getActivity(), string);
        }
        this.j = arguments.getInt("CURRENT_COLOR_INDEX_KEY");
        this.k = arguments.getString("NOTE_KEY");
        int i = arguments.getInt("TOP_MARGIN_KEY");
        this.n = i;
        this.n = i - qk2.n(getActivity());
        this.o = arguments.getFloat("TEXT_SIZE_KEY");
        this.m = arguments.getInt("POINTER_LEFT_KEY");
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(getActivity(), android.R.style.Theme.Translucent.NoTitleBar);
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: kr0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                EpubNoteDialogFragment epubNoteDialogFragment = this.a;
                int i2 = EpubNoteDialogFragment.y;
                epubNoteDialogFragment.getClass();
                if (i != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                epubNoteDialogFragment.w2();
                return true;
            }
        });
        dialog.getWindow().setSoftInputMode(3);
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = 0;
        View viewInflate = layoutInflater.inflate(R.layout.dialog_epub_note, viewGroup, false);
        this.g = viewInflate;
        ButterKnife.inject(this, viewInflate);
        this.l = new Circle[]{this.epubNoteColor1, this.epubNoteColor2, this.epubNoteColor3, this.epubNoteColor4, this.epubNoteColor5};
        this.txtNote.setEnabled(false);
        this.g.post(new lr0(this, i));
        this.npOuterTriangle.setColor(v2(this.h.j()[this.j]));
        this.npInnerTriangle.setColor(this.h.j()[this.j]);
        this.npInnerFrameBackground.setBackgroundColor(this.h.j()[this.j]);
        this.npBorder.setBackgroundColor(v2(this.h.j()[this.j]));
        ((FrameLayout.LayoutParams) this.npPointerContainer.getLayoutParams()).setMargins(this.m, 0, 0, 0);
        ((FrameLayout.LayoutParams) this.npInnerFrameNote.getLayoutParams()).setMargins(0, this.n, 0, 0);
        this.txtSubmitNote.setTextColor(this.h.f(getActivity()));
        this.txtCancelNote.setTextColor(this.h.f(getActivity()));
        this.txtSubmitNote.setOnClickListener(new ir.mservices.mybook.reader.epub.ui.b(this));
        int i2 = 6;
        this.g.setOnClickListener(new i20(this, i2));
        this.txtCancelNote.setOnClickListener(new kz0(this, 7));
        while (true) {
            Circle[] circleArr = this.l;
            if (i >= circleArr.length) {
                break;
            }
            circleArr[i].setColor(this.h.j()[i]);
            this.l[i].setOnClickListener(new lz0(this, i2));
            i++;
        }
        x2(this.j);
        EditText editText = this.txtNote;
        ij3 ij3Var = this.h;
        getActivity();
        editText.setTextColor(ij3Var.n());
        this.txtNote.setTextSize(this.o);
        this.txtNote.setText(this.k);
        String str = this.k;
        if (str != null) {
            this.txtNote.setSelection(str.length());
        }
        this.txtNote.setTypeface(this.i);
        return this.g;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.p = null;
        super.onDismiss(dialogInterface);
    }

    public final int v2(int i) {
        return Color.argb(Color.alpha(i), Math.min(Math.round(Color.red(i) * 0.9f), 255), Math.min(Math.round(Color.green(i) * 0.9f), 255), Math.min(Math.round(Color.blue(i) * 0.9f), 255));
    }

    public final void w2() {
        if (!this.r) {
            b bVar = this.p;
            if (bVar != null) {
                EpubReaderActivity epubReaderActivity = (EpubReaderActivity) bVar;
                epubReaderActivity.npFrame.setVisibility(0);
                epubReaderActivity.f0();
                epubReaderActivity.Z(true);
            }
            dismiss();
        }
        if (!this.s || this.q) {
            return;
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -this.noteBar.getHeight());
        translateAnimation.setDuration(200L);
        translateAnimation.setFillAfter(true);
        this.noteScroll.startAnimation(translateAnimation);
        translateAnimation.setAnimationListener(new a());
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 0.0f, -this.noteBar.getHeight());
        translateAnimation2.setDuration(200L);
        translateAnimation2.setFillAfter(true);
        this.noteBar.startAnimation(translateAnimation2);
        this.q = true;
    }

    public final void x2(int i) {
        this.j = i;
        for (Circle circle : this.l) {
            if (circle.h) {
                circle.h = false;
                circle.invalidate();
            }
        }
        this.l[this.j].a();
        this.npOuterTriangle.setColor(v2(this.h.j()[this.j]));
        this.npInnerTriangle.setColor(this.h.j()[this.j]);
        this.npInnerFrameBackground.setBackgroundColor(this.h.j()[this.j]);
        this.npBorder.setBackgroundColor(v2(this.h.j()[this.j]));
        b bVar = this.p;
        if (bVar != null) {
            int i2 = this.j;
            EpubReaderActivity epubReaderActivity = (EpubReaderActivity) bVar;
            e91 e91Var = epubReaderActivity.l0;
            if (e91Var == null) {
                return;
            }
            e91Var.a(epubReaderActivity.l.j()[i2]);
            epubReaderActivity.npOuterTriangle.setColor(epubReaderActivity.R(epubReaderActivity.l.j()[i2]));
            epubReaderActivity.npInnerTriangle.setColor(epubReaderActivity.l.j()[i2]);
            epubReaderActivity.npInnerFrameBackground.setBackgroundColor(epubReaderActivity.Q(epubReaderActivity.l.j()[i2], 245));
            epubReaderActivity.npBorder.setBackgroundColor(epubReaderActivity.R(epubReaderActivity.l.j()[i2]));
            Cdo cdo = epubReaderActivity.k0;
            if (cdo == null || ma0.m(cdo.getNote())) {
                return;
            }
            epubReaderActivity.H.d.a(epubReaderActivity.k0.getId(), epubReaderActivity.l.j()[i2], -1, epubReaderActivity.E.j, epubReaderActivity.l0);
        }
    }
}
