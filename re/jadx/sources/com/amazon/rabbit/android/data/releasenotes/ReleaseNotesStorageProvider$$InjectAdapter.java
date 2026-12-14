package com.amazon.rabbit.android.data.releasenotes;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ReleaseNotesStorageProvider$$InjectAdapter extends Binding<ReleaseNotesStorageProvider> implements Provider<ReleaseNotesStorageProvider> {
    public ReleaseNotesStorageProvider$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.releasenotes.ReleaseNotesStorageProvider", "members/com.amazon.rabbit.android.data.releasenotes.ReleaseNotesStorageProvider", true, ReleaseNotesStorageProvider.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ReleaseNotesStorageProvider get() {
        return new ReleaseNotesStorageProvider();
    }
}
