package com.amazon.rabbit.android.onroad.core.notes;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class LocationNoteDetailsHelper$$InjectAdapter extends Binding<LocationNoteDetailsHelper> implements Provider<LocationNoteDetailsHelper> {
    public LocationNoteDetailsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.notes.LocationNoteDetailsHelper", "members/com.amazon.rabbit.android.onroad.core.notes.LocationNoteDetailsHelper", false, LocationNoteDetailsHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public LocationNoteDetailsHelper get() {
        return new LocationNoteDetailsHelper();
    }
}
