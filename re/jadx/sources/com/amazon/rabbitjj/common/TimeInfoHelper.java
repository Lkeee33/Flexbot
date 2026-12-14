package com.amazon.rabbitjj.common;

import android.icu.util.TimeZone;
import com.amazon.jackjack.datamodels.metadata.TimeInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeInfoHelper.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbitjj/common/TimeInfoHelper;", "", "<init>", "()V", "getCurrentTimeInfo", "Lcom/amazon/jackjack/datamodels/metadata/TimeInfo;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeInfoHelper {
    public static final TimeInfoHelper INSTANCE = new TimeInfoHelper();

    private TimeInfoHelper() {
    }

    public final TimeInfo getCurrentTimeInfo() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeInfo timeInfoBuild = TimeInfo.newBuilder().setTimestamp(jCurrentTimeMillis).setTimeZone(TimeZone.getDefault().getID()).build();
        Intrinsics.checkNotNullExpressionValue(timeInfoBuild, "build(...)");
        return timeInfoBuild;
    }
}
