package com.amazon.rabbit.android.data.stops;

import android.content.Context;
import com.amazon.rabbit.android.data.dao.RabbitSQLiteOpenHelper;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class MagicStopsDatabase$$InjectAdapter extends Binding<MagicStopsDatabase> implements Provider<MagicStopsDatabase>, MembersInjector<MagicStopsDatabase> {
    private Binding<Context> context;
    private Binding<RabbitSQLiteOpenHelper> supertype;

    public MagicStopsDatabase$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.stops.MagicStopsDatabase", "members/com.amazon.rabbit.android.data.stops.MagicStopsDatabase", true, MagicStopsDatabase.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", MagicStopsDatabase.class, MagicStopsDatabase$$InjectAdapter.class.getClassLoader());
        this.supertype = linker.requestBinding("members/com.amazon.rabbit.android.data.dao.RabbitSQLiteOpenHelper", MagicStopsDatabase.class, MagicStopsDatabase$$InjectAdapter.class.getClassLoader(), false, true);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MagicStopsDatabase get() {
        MagicStopsDatabase magicStopsDatabase = new MagicStopsDatabase(this.context.get());
        injectMembers(magicStopsDatabase);
        return magicStopsDatabase;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.context);
        set2.add(this.supertype);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(MagicStopsDatabase magicStopsDatabase) {
        this.supertype.injectMembers(magicStopsDatabase);
    }
}
