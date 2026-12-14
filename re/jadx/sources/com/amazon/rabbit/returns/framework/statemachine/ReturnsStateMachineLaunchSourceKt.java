package com.amazon.rabbit.returns.framework.statemachine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsStateMachineLaunchSource.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isRemindersSourced", "", "Lcom/amazon/rabbit/returns/framework/statemachine/ReturnsStateMachineLaunchSource;", "RabbitReturnsFramework-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ReturnsStateMachineLaunchSourceKt {
    public static final boolean isRemindersSourced(ReturnsStateMachineLaunchSource returnsStateMachineLaunchSource) {
        Intrinsics.checkNotNullParameter(returnsStateMachineLaunchSource, "<this>");
        return returnsStateMachineLaunchSource == ReturnsStateMachineLaunchSource.HOME_SCREEN || returnsStateMachineLaunchSource == ReturnsStateMachineLaunchSource.NEWS_FEED;
    }
}
