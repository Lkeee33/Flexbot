package com.amazon.flex.rabbit.sentinel.takeSelfie;

import android.content.Context;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class FaceDetectorFactory$$InjectAdapter extends Binding<FaceDetectorFactory> implements Provider<FaceDetectorFactory> {
    private Binding<Context> context;

    public FaceDetectorFactory$$InjectAdapter() {
        super("com.amazon.flex.rabbit.sentinel.takeSelfie.FaceDetectorFactory", "members/com.amazon.flex.rabbit.sentinel.takeSelfie.FaceDetectorFactory", false, FaceDetectorFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", FaceDetectorFactory.class, FaceDetectorFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public FaceDetectorFactory get() {
        return new FaceDetectorFactory(this.context.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
    }
}
