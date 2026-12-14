package com.amazon.rabbit.android.startup;

import com.amazon.rabbit.android.presentation.setup.RabbitDeviceAdministrator;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class SetSecurityCheckTask$$InjectAdapter extends Binding<SetSecurityCheckTask> implements Provider<SetSecurityCheckTask>, MembersInjector<SetSecurityCheckTask> {
    private Binding<RabbitDeviceAdministrator> deviceAdministrator;

    public SetSecurityCheckTask$$InjectAdapter() {
        super("com.amazon.rabbit.android.startup.SetSecurityCheckTask", "members/com.amazon.rabbit.android.startup.SetSecurityCheckTask", false, SetSecurityCheckTask.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.deviceAdministrator = linker.requestBinding("com.amazon.rabbit.android.presentation.setup.RabbitDeviceAdministrator", SetSecurityCheckTask.class, SetSecurityCheckTask$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public SetSecurityCheckTask get() {
        SetSecurityCheckTask setSecurityCheckTask = new SetSecurityCheckTask();
        injectMembers(setSecurityCheckTask);
        return setSecurityCheckTask;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.deviceAdministrator);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(SetSecurityCheckTask setSecurityCheckTask) {
        setSecurityCheckTask.deviceAdministrator = this.deviceAdministrator.get();
    }
}
