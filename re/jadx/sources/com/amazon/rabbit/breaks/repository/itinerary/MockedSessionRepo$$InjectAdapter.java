package com.amazon.rabbit.breaks.repository.itinerary;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes26.dex */
public final class MockedSessionRepo$$InjectAdapter extends Binding<MockedSessionRepo> implements Provider<MockedSessionRepo> {
    public MockedSessionRepo$$InjectAdapter() {
        super("com.amazon.rabbit.breaks.repository.itinerary.MockedSessionRepo", "members/com.amazon.rabbit.breaks.repository.itinerary.MockedSessionRepo", false, MockedSessionRepo.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public MockedSessionRepo get() {
        return new MockedSessionRepo();
    }
}
