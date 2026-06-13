package defpackage;

import ir.taaghche.player.ui.fragments.audioplayer.AudioPlayerFragmentViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class dn0 {
    public final AudioPlayerFragmentViewModel a;

    public interface a {
        void N();

        void X();

        void j();

        void p1();
    }

    public dn0(jp jpVar, AudioPlayerFragmentViewModel audioPlayerFragmentViewModel) {
        kb.f(jpVar, "activeBook");
        kb.f(audioPlayerFragmentViewModel, "viewModel");
        this.a = audioPlayerFragmentViewModel;
    }
}
