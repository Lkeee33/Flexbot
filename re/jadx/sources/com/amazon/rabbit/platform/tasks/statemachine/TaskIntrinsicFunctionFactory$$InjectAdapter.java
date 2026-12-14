package com.amazon.rabbit.platform.tasks.statemachine;

import com.amazon.rabbit.platform.registry.ExtensionRegistry;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class TaskIntrinsicFunctionFactory$$InjectAdapter extends Binding<TaskIntrinsicFunctionFactory> implements Provider<TaskIntrinsicFunctionFactory>, MembersInjector<TaskIntrinsicFunctionFactory> {
    private Binding<ExtensionRegistry> extensionRegistry;

    public TaskIntrinsicFunctionFactory$$InjectAdapter() {
        super("com.amazon.rabbit.platform.tasks.statemachine.TaskIntrinsicFunctionFactory", "members/com.amazon.rabbit.platform.tasks.statemachine.TaskIntrinsicFunctionFactory", false, TaskIntrinsicFunctionFactory.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.extensionRegistry = linker.requestBinding("com.amazon.rabbit.platform.registry.ExtensionRegistry", TaskIntrinsicFunctionFactory.class, TaskIntrinsicFunctionFactory$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TaskIntrinsicFunctionFactory get() {
        TaskIntrinsicFunctionFactory taskIntrinsicFunctionFactory = new TaskIntrinsicFunctionFactory();
        injectMembers(taskIntrinsicFunctionFactory);
        return taskIntrinsicFunctionFactory;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.extensionRegistry);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(TaskIntrinsicFunctionFactory taskIntrinsicFunctionFactory) {
        taskIntrinsicFunctionFactory.extensionRegistry = this.extensionRegistry.get();
    }
}
