package com.amazon.rabbit.android.util;

import android.content.Context;
import android.media.AudioManager;
import com.amazon.rabbit.platform.properties.RabbitBuildProperties;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
public final class SoundUtils$$InjectAdapter extends Binding<SoundUtils> implements Provider<SoundUtils> {
    private Binding<AudioManager> audioManager;
    private Binding<Context> context;
    private Binding<RabbitBuildProperties> rabbitBuildProperties;

    public SoundUtils$$InjectAdapter() {
        super("com.amazon.rabbit.android.util.SoundUtils", "members/com.amazon.rabbit.android.util.SoundUtils", false, SoundUtils.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", SoundUtils.class, SoundUtils$$InjectAdapter.class.getClassLoader());
        this.audioManager = linker.requestBinding("android.media.AudioManager", SoundUtils.class, SoundUtils$$InjectAdapter.class.getClassLoader());
        this.rabbitBuildProperties = linker.requestBinding("com.amazon.rabbit.platform.properties.RabbitBuildProperties", SoundUtils.class, SoundUtils$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SoundUtils get() {
        return new SoundUtils(this.context.get(), this.audioManager.get(), this.rabbitBuildProperties.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set.add(this.audioManager);
        set.add(this.rabbitBuildProperties);
    }
}
