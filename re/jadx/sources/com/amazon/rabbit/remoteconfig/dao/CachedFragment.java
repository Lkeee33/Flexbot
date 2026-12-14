package com.amazon.rabbit.remoteconfig.dao;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.data.annotations.Entity;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: CachedFragment.kt */
/* JADX INFO: loaded from: classes26.dex */
@Entity
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002:;Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fB\u007f\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0013J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0082\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\bHÖ\u0081\u0004J\n\u00101\u001a\u00020\u0003HÖ\u0081\u0004J%\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\b9R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/dao/CachedFragment;", "", "id", "", "configType", "latestVersion", "servingVersion", "deploymentPercent", "", "versionMode", "evaluatorId", "forcedReason", "forcedBy", "previousVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getConfigType", "getLatestVersion", "getServingVersion", "getDeploymentPercent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVersionMode", "getEvaluatorId", "getForcedReason", "getForcedBy", "getPreviousVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amazon/rabbit/remoteconfig/dao/CachedFragment;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$appconfig_impl_release", "$serializer", "Companion", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class CachedFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String configType;
    private final Integer deploymentPercent;
    private final String evaluatorId;
    private final String forcedBy;
    private final String forcedReason;
    private final String id;
    private final String latestVersion;
    private final String previousVersion;
    private final String servingVersion;
    private final String versionMode;

    /* JADX INFO: compiled from: CachedFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/dao/CachedFragment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/amazon/rabbit/remoteconfig/dao/CachedFragment;", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CachedFragment> serializer() {
            return CachedFragment$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CachedFragment(int i2, String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i2 & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i2, 3, CachedFragment$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.configType = str2;
        if ((i2 & 4) == 0) {
            this.latestVersion = null;
        } else {
            this.latestVersion = str3;
        }
        if ((i2 & 8) == 0) {
            this.servingVersion = null;
        } else {
            this.servingVersion = str4;
        }
        if ((i2 & 16) == 0) {
            this.deploymentPercent = null;
        } else {
            this.deploymentPercent = num;
        }
        if ((i2 & 32) == 0) {
            this.versionMode = null;
        } else {
            this.versionMode = str5;
        }
        if ((i2 & 64) == 0) {
            this.evaluatorId = null;
        } else {
            this.evaluatorId = str6;
        }
        if ((i2 & 128) == 0) {
            this.forcedReason = null;
        } else {
            this.forcedReason = str7;
        }
        if ((i2 & 256) == 0) {
            this.forcedBy = null;
        } else {
            this.forcedBy = str8;
        }
        if ((i2 & 512) == 0) {
            this.previousVersion = null;
        } else {
            this.previousVersion = str9;
        }
    }

    public CachedFragment(String id, String configType, String str, String str2, Integer num, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(configType, "configType");
        this.id = id;
        this.configType = configType;
        this.latestVersion = str;
        this.servingVersion = str2;
        this.deploymentPercent = num;
        this.versionMode = str3;
        this.evaluatorId = str4;
        this.forcedReason = str5;
        this.forcedBy = str6;
        this.previousVersion = str7;
    }

    public /* synthetic */ CachedFragment(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6, (i2 & 128) != 0 ? null : str7, (i2 & 256) != 0 ? null : str8, (i2 & 512) != 0 ? null : str9);
    }

    public static /* synthetic */ CachedFragment copy$default(CachedFragment cachedFragment, String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cachedFragment.id;
        }
        if ((i2 & 2) != 0) {
            str2 = cachedFragment.configType;
        }
        if ((i2 & 4) != 0) {
            str3 = cachedFragment.latestVersion;
        }
        if ((i2 & 8) != 0) {
            str4 = cachedFragment.servingVersion;
        }
        if ((i2 & 16) != 0) {
            num = cachedFragment.deploymentPercent;
        }
        if ((i2 & 32) != 0) {
            str5 = cachedFragment.versionMode;
        }
        if ((i2 & 64) != 0) {
            str6 = cachedFragment.evaluatorId;
        }
        if ((i2 & 128) != 0) {
            str7 = cachedFragment.forcedReason;
        }
        if ((i2 & 256) != 0) {
            str8 = cachedFragment.forcedBy;
        }
        if ((i2 & 512) != 0) {
            str9 = cachedFragment.previousVersion;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        Integer num2 = num;
        String str14 = str5;
        return cachedFragment.copy(str, str2, str3, str4, num2, str14, str12, str13, str10, str11);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$appconfig_impl_release(CachedFragment self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.configType);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.latestVersion != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.latestVersion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.servingVersion != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.servingVersion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.deploymentPercent != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.deploymentPercent);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.versionMode != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.versionMode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.evaluatorId != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.evaluatorId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.forcedReason != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.forcedReason);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.forcedBy != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.forcedBy);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 9) && self.previousVersion == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.previousVersion);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPreviousVersion() {
        return this.previousVersion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfigType() {
        return this.configType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLatestVersion() {
        return this.latestVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getServingVersion() {
        return this.servingVersion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getDeploymentPercent() {
        return this.deploymentPercent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVersionMode() {
        return this.versionMode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEvaluatorId() {
        return this.evaluatorId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getForcedReason() {
        return this.forcedReason;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getForcedBy() {
        return this.forcedBy;
    }

    public final CachedFragment copy(String id, String configType, String latestVersion, String servingVersion, Integer deploymentPercent, String versionMode, String evaluatorId, String forcedReason, String forcedBy, String previousVersion) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(configType, "configType");
        return new CachedFragment(id, configType, latestVersion, servingVersion, deploymentPercent, versionMode, evaluatorId, forcedReason, forcedBy, previousVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedFragment)) {
            return false;
        }
        CachedFragment cachedFragment = (CachedFragment) other;
        return Intrinsics.areEqual(this.id, cachedFragment.id) && Intrinsics.areEqual(this.configType, cachedFragment.configType) && Intrinsics.areEqual(this.latestVersion, cachedFragment.latestVersion) && Intrinsics.areEqual(this.servingVersion, cachedFragment.servingVersion) && Intrinsics.areEqual(this.deploymentPercent, cachedFragment.deploymentPercent) && Intrinsics.areEqual(this.versionMode, cachedFragment.versionMode) && Intrinsics.areEqual(this.evaluatorId, cachedFragment.evaluatorId) && Intrinsics.areEqual(this.forcedReason, cachedFragment.forcedReason) && Intrinsics.areEqual(this.forcedBy, cachedFragment.forcedBy) && Intrinsics.areEqual(this.previousVersion, cachedFragment.previousVersion);
    }

    public final String getConfigType() {
        return this.configType;
    }

    public final Integer getDeploymentPercent() {
        return this.deploymentPercent;
    }

    public final String getEvaluatorId() {
        return this.evaluatorId;
    }

    public final String getForcedBy() {
        return this.forcedBy;
    }

    public final String getForcedReason() {
        return this.forcedReason;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLatestVersion() {
        return this.latestVersion;
    }

    public final String getPreviousVersion() {
        return this.previousVersion;
    }

    public final String getServingVersion() {
        return this.servingVersion;
    }

    public final String getVersionMode() {
        return this.versionMode;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.configType);
        String str = this.latestVersion;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.servingVersion;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.deploymentPercent;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.versionMode;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.evaluatorId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.forcedReason;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.forcedBy;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.previousVersion;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.configType;
        String str3 = this.latestVersion;
        String str4 = this.servingVersion;
        Integer num = this.deploymentPercent;
        String str5 = this.versionMode;
        String str6 = this.evaluatorId;
        String str7 = this.forcedReason;
        String str8 = this.forcedBy;
        String str9 = this.previousVersion;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CachedFragment(id=", str, ", configType=", str2, ", latestVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", servingVersion=", str4, ", deploymentPercent=");
        TransportImpl$$ExternalSyntheticLambda0.m(num, ", versionMode=", str5, ", evaluatorId=", sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str6, ", forcedReason=", str7, ", forcedBy=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str8, ", previousVersion=", str9, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
