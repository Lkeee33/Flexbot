package com.amazon.rabbit.android.data.stops;

import com.amazon.rabbit.offlinesupportservice.EncryptionKeyAPI;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class MagicStopsEncryptionManager$$InjectAdapter extends Binding<MagicStopsEncryptionManager> implements Provider<MagicStopsEncryptionManager> {
    private Binding<EncryptionKeyAPI> encryptionKeyAPI;

    public MagicStopsEncryptionManager$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.stops.MagicStopsEncryptionManager", "members/com.amazon.rabbit.android.data.stops.MagicStopsEncryptionManager", false, MagicStopsEncryptionManager.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.encryptionKeyAPI = linker.requestBinding("com.amazon.rabbit.offlinesupportservice.EncryptionKeyAPI", MagicStopsEncryptionManager.class, MagicStopsEncryptionManager$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MagicStopsEncryptionManager get() {
        return new MagicStopsEncryptionManager(this.encryptionKeyAPI.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.encryptionKeyAPI);
    }
}
