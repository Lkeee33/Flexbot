package com.amazon.rabbit.speedtracker;

import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: UserActionTimeProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\bJ\b\u0010\n\u001a\u00020\u0005H\u0002J\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/speedtracker/UserActionTimeProvider;", "", "<init>", "()V", "userActionTime", "", "getUserActionTime", "setUserActionTime", "", "recordUserActionTime", "getTimestamp", "resetTime", "RabbitSpeedTracker-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserActionTimeProvider {
    private long userActionTime;

    @Inject
    public UserActionTimeProvider() {
    }

    private final long getTimestamp() {
        return System.currentTimeMillis();
    }

    public final long getUserActionTime() {
        return this.userActionTime;
    }

    public final void recordUserActionTime() {
        this.userActionTime = getTimestamp();
    }

    public final void resetTime() {
        this.userActionTime = 0L;
    }

    public final void setUserActionTime(long userActionTime) {
        this.userActionTime = userActionTime;
    }
}
