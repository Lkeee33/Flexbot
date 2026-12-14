package com.amazon.rabbit.communication.homescreen;

import com.amazon.rabbit.communication.homescreen.dao.NewsfeedItemsDAO;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class HomescreenMemoryPressureListener$$InjectAdapter extends Binding<HomescreenMemoryPressureListener> implements Provider<HomescreenMemoryPressureListener> {
    private Binding<NewsfeedItemsDAO> newsfeedItemsDAO;

    public HomescreenMemoryPressureListener$$InjectAdapter() {
        super("com.amazon.rabbit.communication.homescreen.HomescreenMemoryPressureListener", "members/com.amazon.rabbit.communication.homescreen.HomescreenMemoryPressureListener", true, HomescreenMemoryPressureListener.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.newsfeedItemsDAO = linker.requestBinding("com.amazon.rabbit.communication.homescreen.dao.NewsfeedItemsDAO", HomescreenMemoryPressureListener.class, HomescreenMemoryPressureListener$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public HomescreenMemoryPressureListener get() {
        return new HomescreenMemoryPressureListener(this.newsfeedItemsDAO.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.newsfeedItemsDAO);
    }
}
