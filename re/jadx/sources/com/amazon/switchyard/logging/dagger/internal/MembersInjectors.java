package com.amazon.switchyard.logging.dagger.internal;

import com.amazon.switchyard.logging.dagger.MembersInjector;

/* JADX INFO: loaded from: classes18.dex */
public final class MembersInjectors {

    public enum NoOpMembersInjector implements MembersInjector<Object> {
        INSTANCE;

        @Override // com.amazon.switchyard.logging.dagger.MembersInjector
        public void injectMembers(Object obj) {
            Preconditions.checkNotNull(obj);
        }
    }

    private MembersInjectors() {
    }

    public static <T> MembersInjector<T> delegatingTo(MembersInjector<? super T> membersInjector) {
        return (MembersInjector) Preconditions.checkNotNull(membersInjector);
    }

    public static <T> T injectMembers(MembersInjector<T> membersInjector, T t2) {
        membersInjector.injectMembers(t2);
        return t2;
    }

    public static <T> MembersInjector<T> noOp() {
        return NoOpMembersInjector.INSTANCE;
    }
}
