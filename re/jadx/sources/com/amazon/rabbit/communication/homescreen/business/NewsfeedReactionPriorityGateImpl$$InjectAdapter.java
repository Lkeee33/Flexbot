package com.amazon.rabbit.communication.homescreen.business;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class NewsfeedReactionPriorityGateImpl$$InjectAdapter extends Binding<NewsfeedReactionPriorityGateImpl> implements Provider<NewsfeedReactionPriorityGateImpl> {
    public NewsfeedReactionPriorityGateImpl$$InjectAdapter() {
        super("com.amazon.rabbit.communication.homescreen.business.NewsfeedReactionPriorityGateImpl", "members/com.amazon.rabbit.communication.homescreen.business.NewsfeedReactionPriorityGateImpl", true, NewsfeedReactionPriorityGateImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public NewsfeedReactionPriorityGateImpl get() {
        return new NewsfeedReactionPriorityGateImpl();
    }
}
