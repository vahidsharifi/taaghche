package defpackage;

import ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class v20 implements ChooseProfileAvatarViewModel.a {
    public final /* synthetic */ ChooseProfileAvatarViewModel a;

    public v20(ChooseProfileAvatarViewModel chooseProfileAvatarViewModel) {
        this.a = chooseProfileAvatarViewModel;
    }

    @Override // ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel.a
    public final void d2(ArrayList<gh> arrayList) {
        pk2 pk2Var = this.a.g;
        pk2Var.a.edit().putInt("PrefsAvatarsListSizeKey", arrayList.size()).apply();
    }
}
