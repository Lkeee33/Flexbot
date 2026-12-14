package com.amazon.lastmile.mobile.time;

import com.amazon.lastmile.mobile.common.Confidence;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimeProviderSource.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0002\u0010\u0010R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/time/TimeProviderSource;", "", ExtendedNewsfeedRow.PRIORITY, "", "getPriority", "()I", "name", "", "getName", "()Ljava/lang/String;", "confidence", "Lcom/amazon/lastmile/mobile/common/Confidence;", "getConfidence", "()Lcom/amazon/lastmile/mobile/common/Confidence;", "getEpochMillisOrNull", "", "()Ljava/lang/Long;", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TimeProviderSource {
    Confidence getConfidence();

    Long getEpochMillisOrNull();

    String getName();

    int getPriority();
}
