package com.amazon.rabbit.android.lasthundredyards.shared.notes.ui;

import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;

/* JADX INFO: loaded from: classes28.dex */
public final class SafetyAlertNoteView$$InjectAdapter extends Binding<SafetyAlertNoteView> implements MembersInjector<SafetyAlertNoteView> {
    private Binding<SafetyAlertNoteViewFactory> viewFactory;

    public SafetyAlertNoteView$$InjectAdapter() {
        super(null, "members/com.amazon.rabbit.android.lasthundredyards.shared.notes.ui.SafetyAlertNoteView", false, SafetyAlertNoteView.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.viewFactory = linker.requestBinding("com.amazon.rabbit.android.lasthundredyards.shared.notes.ui.SafetyAlertNoteViewFactory", SafetyAlertNoteView.class, SafetyAlertNoteView$$InjectAdapter.class.getClassLoader());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.viewFactory);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(SafetyAlertNoteView safetyAlertNoteView) {
        safetyAlertNoteView.viewFactory = this.viewFactory.get();
    }
}
