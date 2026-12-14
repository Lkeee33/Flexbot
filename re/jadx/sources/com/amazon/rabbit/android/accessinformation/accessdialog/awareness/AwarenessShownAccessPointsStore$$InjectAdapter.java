package com.amazon.rabbit.android.accessinformation.accessdialog.awareness;

import android.content.Context;
import com.amazon.rabbit.android.shared.util.UUIDGenerator;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class AwarenessShownAccessPointsStore$$InjectAdapter extends Binding<AwarenessShownAccessPointsStore> implements Provider<AwarenessShownAccessPointsStore> {
    private Binding<Context> context;
    private Binding<UUIDGenerator> uuidGenerator;

    public AwarenessShownAccessPointsStore$$InjectAdapter() {
        super("com.amazon.rabbit.android.accessinformation.accessdialog.awareness.AwarenessShownAccessPointsStore", "members/com.amazon.rabbit.android.accessinformation.accessdialog.awareness.AwarenessShownAccessPointsStore", true, AwarenessShownAccessPointsStore.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", AwarenessShownAccessPointsStore.class, AwarenessShownAccessPointsStore$$InjectAdapter.class.getClassLoader());
        this.uuidGenerator = linker.requestBinding("com.amazon.rabbit.android.shared.util.UUIDGenerator", AwarenessShownAccessPointsStore.class, AwarenessShownAccessPointsStore$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AwarenessShownAccessPointsStore get() {
        return new AwarenessShownAccessPointsStore(this.context.get(), this.uuidGenerator.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.uuidGenerator);
    }
}
