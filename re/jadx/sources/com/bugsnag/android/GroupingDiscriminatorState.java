package com.bugsnag.android;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: GroupingDiscriminatorState.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/GroupingDiscriminatorState;", "Lcom/bugsnag/android/BaseObservable;", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GroupingDiscriminatorState extends BaseObservable {
    public final AtomicReference<String> groupingDiscriminator = new AtomicReference<>(null);
}
