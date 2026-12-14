package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: SimpsonConfigRequestInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/SimpsonConfigRequestInternal;", "", "tenantId", "", "functionality", SandboxScenarioBroadcastReceiver.EXTRA_MODULE, "attribute", "effectiveTime", "Lorg/joda/time/DateTime;", "additionalLookupKeys", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/DateTime;Ljava/util/Map;)V", "getTenantId", "()Ljava/lang/String;", "getFunctionality", "getModule", "getAttribute", "getEffectiveTime", "()Lorg/joda/time/DateTime;", "getAdditionalLookupKeys", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SimpsonConfigRequestInternal {
    private final Map<String, String> additionalLookupKeys;
    private final String attribute;
    private final DateTime effectiveTime;
    private final String functionality;
    private final String module;
    private final String tenantId;

    public SimpsonConfigRequestInternal(String tenantId, String functionality, String module, String attribute, DateTime effectiveTime, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tenantId, "tenantId");
        Intrinsics.checkNotNullParameter(functionality, "functionality");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(effectiveTime, "effectiveTime");
        this.tenantId = tenantId;
        this.functionality = functionality;
        this.module = module;
        this.attribute = attribute;
        this.effectiveTime = effectiveTime;
        this.additionalLookupKeys = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SimpsonConfigRequestInternal copy$default(SimpsonConfigRequestInternal simpsonConfigRequestInternal, String str, String str2, String str3, String str4, DateTime dateTime, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = simpsonConfigRequestInternal.tenantId;
        }
        if ((i2 & 2) != 0) {
            str2 = simpsonConfigRequestInternal.functionality;
        }
        if ((i2 & 4) != 0) {
            str3 = simpsonConfigRequestInternal.module;
        }
        if ((i2 & 8) != 0) {
            str4 = simpsonConfigRequestInternal.attribute;
        }
        if ((i2 & 16) != 0) {
            dateTime = simpsonConfigRequestInternal.effectiveTime;
        }
        if ((i2 & 32) != 0) {
            map = simpsonConfigRequestInternal.additionalLookupKeys;
        }
        DateTime dateTime2 = dateTime;
        Map map2 = map;
        return simpsonConfigRequestInternal.copy(str, str2, str3, str4, dateTime2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTenantId() {
        return this.tenantId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFunctionality() {
        return this.functionality;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModule() {
        return this.module;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttribute() {
        return this.attribute;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DateTime getEffectiveTime() {
        return this.effectiveTime;
    }

    public final Map<String, String> component6() {
        return this.additionalLookupKeys;
    }

    public final SimpsonConfigRequestInternal copy(String tenantId, String functionality, String module, String attribute, DateTime effectiveTime, Map<String, String> additionalLookupKeys) {
        Intrinsics.checkNotNullParameter(tenantId, "tenantId");
        Intrinsics.checkNotNullParameter(functionality, "functionality");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(effectiveTime, "effectiveTime");
        return new SimpsonConfigRequestInternal(tenantId, functionality, module, attribute, effectiveTime, additionalLookupKeys);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpsonConfigRequestInternal)) {
            return false;
        }
        SimpsonConfigRequestInternal simpsonConfigRequestInternal = (SimpsonConfigRequestInternal) other;
        return Intrinsics.areEqual(this.tenantId, simpsonConfigRequestInternal.tenantId) && Intrinsics.areEqual(this.functionality, simpsonConfigRequestInternal.functionality) && Intrinsics.areEqual(this.module, simpsonConfigRequestInternal.module) && Intrinsics.areEqual(this.attribute, simpsonConfigRequestInternal.attribute) && Intrinsics.areEqual(this.effectiveTime, simpsonConfigRequestInternal.effectiveTime) && Intrinsics.areEqual(this.additionalLookupKeys, simpsonConfigRequestInternal.additionalLookupKeys);
    }

    public final Map<String, String> getAdditionalLookupKeys() {
        return this.additionalLookupKeys;
    }

    public final String getAttribute() {
        return this.attribute;
    }

    public final DateTime getEffectiveTime() {
        return this.effectiveTime;
    }

    public final String getFunctionality() {
        return this.functionality;
    }

    public final String getModule() {
        return this.module;
    }

    public final String getTenantId() {
        return this.tenantId;
    }

    public int hashCode() {
        int iM = DoubleList$$ExternalSyntheticOutline1.m(this.effectiveTime, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.tenantId.hashCode() * 31, 31, this.functionality), 31, this.module), 31, this.attribute), 31);
        Map<String, String> map = this.additionalLookupKeys;
        return iM + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        String str = this.tenantId;
        String str2 = this.functionality;
        String str3 = this.module;
        String str4 = this.attribute;
        DateTime dateTime = this.effectiveTime;
        Map<String, String> map = this.additionalLookupKeys;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SimpsonConfigRequestInternal(tenantId=", str, ", functionality=", str2, ", module=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", attribute=", str4, ", effectiveTime=");
        sbM.append(dateTime);
        sbM.append(", additionalLookupKeys=");
        sbM.append(map);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
