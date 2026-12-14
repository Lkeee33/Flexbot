package com.amazon.rabbit.audio;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
public final class RouteAssignmentAudioUtilsImpl$$InjectAdapter extends Binding<RouteAssignmentAudioUtilsImpl> implements Provider<RouteAssignmentAudioUtilsImpl> {
    public RouteAssignmentAudioUtilsImpl$$InjectAdapter() {
        super("com.amazon.rabbit.audio.RouteAssignmentAudioUtilsImpl", "members/com.amazon.rabbit.audio.RouteAssignmentAudioUtilsImpl", true, RouteAssignmentAudioUtilsImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public RouteAssignmentAudioUtilsImpl get() {
        return new RouteAssignmentAudioUtilsImpl();
    }
}
