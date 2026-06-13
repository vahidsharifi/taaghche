package ir.mservices.mybook.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.webkit.internal.AssetHelper;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.OnClick;
import butterknife.Optional;
import defpackage.ew2;
import defpackage.jp;
import defpackage.kd1;
import defpackage.ma0;
import defpackage.my0;
import defpackage.p73;
import defpackage.qk2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.SquareImageView;
import ir.taaghche.core.utils.StorageNotFoundException;
import ir.taaghche.generics.base.MservicesActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class SendGiftFragment extends kd1 {

    @Optional
    @InjectView(R.id.giftDialogLeftArrow)
    public View backBtn;

    @Optional
    @InjectView(R.id.divider)
    public View divider;
    public View g;

    @Optional
    @InjectView(R.id.giftConfirmationText)
    public TextView giftConfirmationText;

    @Optional
    @InjectView(R.id.giftDialogContainer)
    public View giftContainer;

    @Optional
    @InjectView(R.id.giftContentContainer)
    public View giftContentContainer;

    @Optional
    @InjectView(R.id.giftDialogCover)
    public SquareImageView giftImageView;
    public String h;
    public String i;
    public String j;
    public jp k;
    public p73 l = null;
    public Bitmap m = null;
    public boolean n;
    public boolean o;
    public int p;
    public boolean q;

    @Optional
    @InjectView(R.id.scrollView)
    public View scrollView;

    @Optional
    @InjectView(R.id.giftSendBtn)
    public View sendButton;

    @Optional
    @InjectView(R.id.giftSendProgress)
    public View sendProgress;

    @Optional
    @InjectView(R.id.giftSendBtnText)
    public TextView sendText;

    @Optional
    @InjectView(R.id.giftDialogActionBarTitle)
    public TextView titleText;

    public class a implements DialogInterface.OnKeyListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            SendGiftFragment sendGiftFragment = SendGiftFragment.this;
            if (sendGiftFragment.q) {
                return false;
            }
            sendGiftFragment.z2();
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SendGiftFragment sendGiftFragment = SendGiftFragment.this;
            sendGiftFragment.giftImageView.setImageBitmap(sendGiftFragment.m);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SendGiftFragment.this.dismiss();
        }
    }

    public static SendGiftFragment x2(Bundle bundle) {
        SendGiftFragment sendGiftFragment = new SendGiftFragment();
        if (bundle != null) {
            sendGiftFragment.setArguments(bundle);
        }
        return sendGiftFragment;
    }

    @OnClick({R.id.giftDialogLeftArrow})
    @Optional
    public void onCancelClicked() {
        if (this.q) {
            dismiss();
        } else {
            z2();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.h = arguments.getString("GIFT_URL");
            this.i = arguments.getString("GIFT_IMAGE");
            this.j = arguments.getString("GIFT_TITLE");
            this.k = jp.deserialize(arguments);
        }
        this.p = (int) this.a.getResources().getDimension(R.dimen.xlarge_padding);
        this.q = false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(getActivity(), android.R.style.Theme.Translucent.NoTitleBar);
        try {
            dialog.setOnKeyListener(new a());
            dialog.setCancelable(false);
            dialog.getWindow().setSoftInputMode(3);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_send_gift, (ViewGroup) null);
        this.g = viewInflate;
        ButterKnife.inject(this, viewInflate);
        this.titleText.setText(!ma0.m(this.j) ? this.j : "");
        this.giftConfirmationText.setText(this.h);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Math.min(qk2.j(this.a), qk2.h(this.a)) - (this.p * 2), -2);
        layoutParams.gravity = 1;
        this.giftContentContainer.setLayoutParams(layoutParams);
        return this.g;
    }

    @Override // defpackage.s42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.sendButton.setEnabled(true);
        this.sendProgress.setVisibility(8);
        this.sendText.setVisibility(0);
        if (this.m != null && !this.o) {
            y2();
            return;
        }
        if (this.n || this.o) {
            return;
        }
        this.n = true;
        this.o = false;
        this.g.setVisibility(8);
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity instanceof MservicesActivity) {
            ((MservicesActivity) fragmentActivity).W();
        }
        this.l = new p73(this);
        ew2<Bitmap> ew2VarB = qk2.f(this.a).b();
        ew2VarB.K = ma0.f(this.i, 800, 800);
        ew2VarB.M = true;
        ew2VarB.z(this.l);
    }

    @OnClick({R.id.giftSendBtn})
    @Optional
    public void onSendClicked() {
        this.q = true;
        this.sendButton.setEnabled(false);
        this.sendText.setVisibility(8);
        this.sendProgress.setVisibility(0);
        Intent intent = new Intent("android.intent.action.SEND");
        if (this.m != null) {
            try {
                File fileL = my0.l(this.a, this.k);
                try {
                    fileL.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(fileL);
                    this.m.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.close();
                    try {
                        intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(this.a, getString(R.string.file_provider_authority), fileL));
                        intent.setType("image/*");
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                } catch (IOException | SecurityException e2) {
                    e2.printStackTrace();
                    return;
                }
            } catch (StorageNotFoundException e3) {
                e3.printStackTrace();
                return;
            }
        } else {
            intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        }
        intent.putExtra("android.intent.extra.TEXT", this.h);
        startActivity(Intent.createChooser(intent, getResources().getString(R.string.send_gift)));
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return getResources().getString(R.string.send_gift_page);
    }

    public final void y2() {
        u2();
        this.g.setVisibility(0);
        this.giftImageView.setVisibility(0);
        this.giftImageView.post(new b());
    }

    public final void z2() {
        String string = getResources().getString(R.string.gift_confirm_text);
        String string2 = getString(R.string.yes);
        String string3 = getString(R.string.no);
        c cVar = new c();
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity instanceof MservicesActivity) {
            ((MservicesActivity) fragmentActivity).Q(string, string2, string3, cVar);
        }
    }
}
