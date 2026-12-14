package com.amazon.rabbit.android.geofence.bric.instructions;

import android.content.Context;
import dagger.MembersInjector;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class GeofenceInstructionsBuilder$$InjectAdapter extends Binding<GeofenceInstructionsBuilder> implements Provider<GeofenceInstructionsBuilder>, MembersInjector<GeofenceInstructionsBuilder> {
    private Binding<Context> context;

    public GeofenceInstructionsBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.android.geofence.bric.instructions.GeofenceInstructionsBuilder", "members/com.amazon.rabbit.android.geofence.bric.instructions.GeofenceInstructionsBuilder", false, GeofenceInstructionsBuilder.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.context = linker.requestBinding("android.content.Context", GeofenceInstructionsBuilder.class, GeofenceInstructionsBuilder$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public GeofenceInstructionsBuilder get() {
        GeofenceInstructionsBuilder geofenceInstructionsBuilder = new GeofenceInstructionsBuilder();
        injectMembers(geofenceInstructionsBuilder);
        return geofenceInstructionsBuilder;
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set2.add(this.context);
    }

    @Override // dagger.internal.Binding, dagger.MembersInjector
    public void injectMembers(GeofenceInstructionsBuilder geofenceInstructionsBuilder) {
        geofenceInstructionsBuilder.context = this.context.get();
    }
}
