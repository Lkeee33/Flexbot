package com.amazon.rabbit.flexOnboardingRabbitAndroid.deeplink;

import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes15.dex */
public final class FlexOnboardingCallbackInputBuilder$$InjectAdapter extends Binding<FlexOnboardingCallbackInputBuilder> implements Provider<FlexOnboardingCallbackInputBuilder> {
    private Binding<String> cspAccountActivityClass;
    private Binding<String> instructionActivityClass;
    private Binding<String> onboardingActivityClass;

    public FlexOnboardingCallbackInputBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.flexOnboardingRabbitAndroid.deeplink.FlexOnboardingCallbackInputBuilder", "members/com.amazon.rabbit.flexOnboardingRabbitAndroid.deeplink.FlexOnboardingCallbackInputBuilder", false, FlexOnboardingCallbackInputBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.onboardingActivityClass = linker.requestBinding("@javax.inject.Named(value=FlexOnboarding.onboardingActivityClass)/java.lang.String", FlexOnboardingCallbackInputBuilder.class, FlexOnboardingCallbackInputBuilder$$InjectAdapter.class.getClassLoader());
        this.cspAccountActivityClass = linker.requestBinding("@javax.inject.Named(value=FlexOnboarding.cspAccountActivityClass)/java.lang.String", FlexOnboardingCallbackInputBuilder.class, FlexOnboardingCallbackInputBuilder$$InjectAdapter.class.getClassLoader());
        this.instructionActivityClass = linker.requestBinding("@javax.inject.Named(value=FlexOnboarding.instructionActivityClass)/java.lang.String", FlexOnboardingCallbackInputBuilder.class, FlexOnboardingCallbackInputBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public FlexOnboardingCallbackInputBuilder get() {
        return new FlexOnboardingCallbackInputBuilder(this.onboardingActivityClass.get(), this.cspAccountActivityClass.get(), this.instructionActivityClass.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.onboardingActivityClass);
        set.add(this.cspAccountActivityClass);
        set.add(this.instructionActivityClass);
    }
}
