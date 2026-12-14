package com.amazon.rabbitjj.common;

import com.amazon.rabbitjj.featureconfigs.ArcusAttributeKeys;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: JJVersionTracker.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J&\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H&J\u0012\u0010\u0010\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\u0011\u001a\u00020\fH&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/common/JJVersionTracker;", "", "jjAppVersionFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "getJjAppVersionFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "vegaVersionFlow", "getVegaVersionFlow", "auraVersionFlow", "getAuraVersionFlow", "updateVersions", "", "jjAppVersion", ArcusAttributeKeys.VEGA_VERSION, ArcusAttributeKeys.AURA_VERSION, "updateJjAppVersion", "clear", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JJVersionTracker {
    void clear();

    StateFlow<String> getAuraVersionFlow();

    StateFlow<String> getJjAppVersionFlow();

    StateFlow<String> getVegaVersionFlow();

    void updateJjAppVersion(String jjAppVersion);

    void updateVersions(String jjAppVersion, String vegaVersion, String auraVersion);
}
