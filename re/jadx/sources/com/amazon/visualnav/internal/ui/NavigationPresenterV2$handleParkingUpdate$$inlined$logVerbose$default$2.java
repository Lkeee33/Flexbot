package com.amazon.visualnav.internal.ui;

import com.amazon.majixplatform.log.MLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogExtensions.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class NavigationPresenterV2$handleParkingUpdate$$inlined$logVerbose$default$2 implements Function4<String, String, Throwable, String, Unit> {
    public static final NavigationPresenterV2$handleParkingUpdate$$inlined$logVerbose$default$2 INSTANCE = new NavigationPresenterV2$handleParkingUpdate$$inlined$logVerbose$default$2();

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Throwable th, String str3) {
        invoke2(str, str2, th, str3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String tagParam, String messageToShow, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(tagParam, "tagParam");
        Intrinsics.checkNotNullParameter(messageToShow, "messageToShow");
        MLog.INSTANCE.getClass();
    }
}
