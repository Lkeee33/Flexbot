package com.amazon.rabbit.communication.homescreen.business;

import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: NewsfeedReactionPriorityGateImpl.kt */
/* JADX INFO: loaded from: classes26.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/communication/homescreen/business/NewsfeedReactionPriorityGateImpl;", "Lcom/amazon/rabbit/communication/homescreen/business/NewsfeedReactionPriorityGate;", "<init>", "()V", "getPriorities", "", "", "Companion", "RabbitAndroidHomescreen_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewsfeedReactionPriorityGateImpl implements NewsfeedReactionPriorityGate {
    public static final int P100_PRIORITY = 100;
    public static final int P200_PRIORITY = 200;

    @Inject
    public NewsfeedReactionPriorityGateImpl() {
    }

    @Override // com.amazon.rabbit.communication.homescreen.business.NewsfeedReactionPriorityGate
    public Set<Integer> getPriorities() {
        return SetsKt__SetsKt.setOf((Object[]) new Integer[]{200, 100});
    }
}
