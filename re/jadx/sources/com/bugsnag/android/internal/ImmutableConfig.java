package com.bugsnag.android.internal;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.bugsnag.android.BreadcrumbType;
import com.bugsnag.android.Delivery;
import com.bugsnag.android.EndpointConfiguration;
import com.bugsnag.android.ErrorTypes;
import com.bugsnag.android.Logger;
import com.bugsnag.android.Telemetry;
import com.bugsnag.android.ThreadSendPolicy;
import com.bugsnag.android.internal.dag.Provider;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImmutableConfig.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ImmutableConfig {
    public final String apiKey;
    public final ApplicationInfo appInfo;
    public final String appType;
    public final String appVersion;
    public final boolean attemptDeliveryOnCrash;
    public final boolean autoDetectErrors;
    public final boolean autoTrackSessions;
    public final Provider<String> buildUuid;
    public final Delivery delivery;
    public final Collection<Pattern> discardClasses;
    public final Set<BreadcrumbType> enabledBreadcrumbTypes;
    public final ErrorTypes enabledErrorTypes;
    public final Collection<String> enabledReleaseStages;
    public final EndpointConfiguration endpoints;
    public final boolean generateAnonymousId;
    public final long launchDurationMillis;
    public final Logger logger;
    public final int maxBreadcrumbs;
    public final int maxPersistedEvents;
    public final int maxPersistedSessions;
    public final int maxReportedThreads;
    public final int maxStringValueLength;
    public final PackageInfo packageInfo;
    public final boolean persistUser;
    public final Lazy<File> persistenceDirectory;
    public final Collection<String> projectPackages;
    public final Collection<Pattern> redactedKeys;
    public final String releaseStage;
    public final boolean sendLaunchCrashesSynchronously;
    public final ThreadSendPolicy sendThreads;
    public final Set<Telemetry> telemetry;
    public final long threadCollectionTimeLimitMillis;
    public final Integer versionCode;

    /* JADX WARN: Multi-variable type inference failed */
    public ImmutableConfig(String str, boolean z2, ErrorTypes errorTypes, boolean z3, ThreadSendPolicy threadSendPolicy, Collection<Pattern> collection, Collection<String> collection2, Collection<String> collection3, Set<? extends BreadcrumbType> set, Set<? extends Telemetry> set2, String str2, Provider<String> provider, String str3, Integer num, String str4, Delivery delivery, EndpointConfiguration endpointConfiguration, boolean z4, long j2, Logger logger, int i2, int i3, int i4, int i5, int i6, long j3, Lazy<? extends File> lazy, boolean z5, boolean z6, boolean z7, PackageInfo packageInfo, ApplicationInfo applicationInfo, Collection<Pattern> collection4) {
        this.apiKey = str;
        this.autoDetectErrors = z2;
        this.enabledErrorTypes = errorTypes;
        this.autoTrackSessions = z3;
        this.sendThreads = threadSendPolicy;
        this.discardClasses = collection;
        this.enabledReleaseStages = collection2;
        this.projectPackages = collection3;
        this.enabledBreadcrumbTypes = set;
        this.telemetry = set2;
        this.releaseStage = str2;
        this.buildUuid = provider;
        this.appVersion = str3;
        this.versionCode = num;
        this.appType = str4;
        this.delivery = delivery;
        this.endpoints = endpointConfiguration;
        this.persistUser = z4;
        this.launchDurationMillis = j2;
        this.logger = logger;
        this.maxBreadcrumbs = i2;
        this.maxPersistedEvents = i3;
        this.maxPersistedSessions = i4;
        this.maxReportedThreads = i5;
        this.maxStringValueLength = i6;
        this.threadCollectionTimeLimitMillis = j3;
        this.persistenceDirectory = lazy;
        this.sendLaunchCrashesSynchronously = z5;
        this.attemptDeliveryOnCrash = z6;
        this.generateAnonymousId = z7;
        this.packageInfo = packageInfo;
        this.appInfo = applicationInfo;
        this.redactedKeys = collection4;
    }

    public static ImmutableConfig copy$default(ImmutableConfig immutableConfig, String str, boolean z2, ErrorTypes errorTypes, boolean z3, ThreadSendPolicy threadSendPolicy, Collection collection, Collection collection2, Collection collection3, Set set, Set set2, String str2, Provider provider, String str3, Integer num, String str4, Delivery delivery, EndpointConfiguration endpointConfiguration, boolean z4, long j2, Logger logger, int i2, int i3, int i4, int i5, int i6, long j3, Lazy lazy, boolean z5, boolean z6, boolean z7, PackageInfo packageInfo, ApplicationInfo applicationInfo, Collection collection4, int i7, int i8, Object obj) {
        String str5 = (i7 & 1) != 0 ? immutableConfig.apiKey : str;
        boolean z8 = (i7 & 2) != 0 ? immutableConfig.autoDetectErrors : z2;
        ErrorTypes errorTypes2 = (i7 & 4) != 0 ? immutableConfig.enabledErrorTypes : errorTypes;
        boolean z9 = (i7 & 8) != 0 ? immutableConfig.autoTrackSessions : z3;
        ThreadSendPolicy threadSendPolicy2 = (i7 & 16) != 0 ? immutableConfig.sendThreads : threadSendPolicy;
        Collection collection5 = (i7 & 32) != 0 ? immutableConfig.discardClasses : collection;
        Collection collection6 = (i7 & 64) != 0 ? immutableConfig.enabledReleaseStages : collection2;
        Collection collection7 = (i7 & 128) != 0 ? immutableConfig.projectPackages : collection3;
        Set set3 = (i7 & 256) != 0 ? immutableConfig.enabledBreadcrumbTypes : set;
        Set set4 = (i7 & 512) != 0 ? immutableConfig.telemetry : set2;
        String str6 = (i7 & 1024) != 0 ? immutableConfig.releaseStage : str2;
        Provider provider2 = (i7 & 2048) != 0 ? immutableConfig.buildUuid : provider;
        String str7 = (i7 & 4096) != 0 ? immutableConfig.appVersion : str3;
        Integer num2 = (i7 & 8192) != 0 ? immutableConfig.versionCode : num;
        String str8 = str5;
        String str9 = (i7 & 16384) != 0 ? immutableConfig.appType : str4;
        Delivery delivery2 = (i7 & 32768) != 0 ? immutableConfig.delivery : delivery;
        EndpointConfiguration endpointConfiguration2 = (i7 & 65536) != 0 ? immutableConfig.endpoints : endpointConfiguration;
        boolean z10 = (i7 & 131072) != 0 ? immutableConfig.persistUser : z4;
        String str10 = str9;
        long j4 = (i7 & 262144) != 0 ? immutableConfig.launchDurationMillis : j2;
        Logger logger2 = (i7 & 524288) != 0 ? immutableConfig.logger : logger;
        int i9 = (i7 & 1048576) != 0 ? immutableConfig.maxBreadcrumbs : i2;
        Logger logger3 = logger2;
        int i10 = (i7 & 2097152) != 0 ? immutableConfig.maxPersistedEvents : i3;
        int i11 = (i7 & 4194304) != 0 ? immutableConfig.maxPersistedSessions : i4;
        int i12 = (i7 & 8388608) != 0 ? immutableConfig.maxReportedThreads : i5;
        int i13 = (i7 & 16777216) != 0 ? immutableConfig.maxStringValueLength : i6;
        int i14 = i9;
        long j5 = (i7 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? immutableConfig.threadCollectionTimeLimitMillis : j3;
        Lazy lazy2 = (i7 & 67108864) != 0 ? immutableConfig.persistenceDirectory : lazy;
        boolean z11 = (i7 & 134217728) != 0 ? immutableConfig.sendLaunchCrashesSynchronously : z5;
        Lazy lazy3 = lazy2;
        boolean z12 = (i7 & 268435456) != 0 ? immutableConfig.attemptDeliveryOnCrash : z6;
        boolean z13 = (i7 & 536870912) != 0 ? immutableConfig.generateAnonymousId : z7;
        PackageInfo packageInfo2 = (i7 & 1073741824) != 0 ? immutableConfig.packageInfo : packageInfo;
        ApplicationInfo applicationInfo2 = (i7 & Integer.MIN_VALUE) != 0 ? immutableConfig.appInfo : applicationInfo;
        Collection collection8 = (i8 & 1) != 0 ? immutableConfig.redactedKeys : collection4;
        immutableConfig.getClass();
        return new ImmutableConfig(str8, z8, errorTypes2, z9, threadSendPolicy2, collection5, collection6, collection7, set3, set4, str6, provider2, str7, num2, str10, delivery2, endpointConfiguration2, z10, j4, logger3, i14, i10, i11, i12, i13, j5, lazy3, z11, z12, z13, packageInfo2, applicationInfo2, collection8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImmutableConfig)) {
            return false;
        }
        ImmutableConfig immutableConfig = (ImmutableConfig) obj;
        return Intrinsics.areEqual(this.apiKey, immutableConfig.apiKey) && this.autoDetectErrors == immutableConfig.autoDetectErrors && Intrinsics.areEqual(this.enabledErrorTypes, immutableConfig.enabledErrorTypes) && this.autoTrackSessions == immutableConfig.autoTrackSessions && this.sendThreads == immutableConfig.sendThreads && Intrinsics.areEqual(this.discardClasses, immutableConfig.discardClasses) && Intrinsics.areEqual(this.enabledReleaseStages, immutableConfig.enabledReleaseStages) && Intrinsics.areEqual(this.projectPackages, immutableConfig.projectPackages) && Intrinsics.areEqual(this.enabledBreadcrumbTypes, immutableConfig.enabledBreadcrumbTypes) && Intrinsics.areEqual(this.telemetry, immutableConfig.telemetry) && Intrinsics.areEqual(this.releaseStage, immutableConfig.releaseStage) && Intrinsics.areEqual(this.buildUuid, immutableConfig.buildUuid) && Intrinsics.areEqual(this.appVersion, immutableConfig.appVersion) && Intrinsics.areEqual(this.versionCode, immutableConfig.versionCode) && Intrinsics.areEqual(this.appType, immutableConfig.appType) && Intrinsics.areEqual(this.delivery, immutableConfig.delivery) && Intrinsics.areEqual(this.endpoints, immutableConfig.endpoints) && this.persistUser == immutableConfig.persistUser && this.launchDurationMillis == immutableConfig.launchDurationMillis && Intrinsics.areEqual(this.logger, immutableConfig.logger) && this.maxBreadcrumbs == immutableConfig.maxBreadcrumbs && this.maxPersistedEvents == immutableConfig.maxPersistedEvents && this.maxPersistedSessions == immutableConfig.maxPersistedSessions && this.maxReportedThreads == immutableConfig.maxReportedThreads && this.maxStringValueLength == immutableConfig.maxStringValueLength && this.threadCollectionTimeLimitMillis == immutableConfig.threadCollectionTimeLimitMillis && Intrinsics.areEqual(this.persistenceDirectory, immutableConfig.persistenceDirectory) && this.sendLaunchCrashesSynchronously == immutableConfig.sendLaunchCrashesSynchronously && this.attemptDeliveryOnCrash == immutableConfig.attemptDeliveryOnCrash && this.generateAnonymousId == immutableConfig.generateAnonymousId && Intrinsics.areEqual(this.packageInfo, immutableConfig.packageInfo) && Intrinsics.areEqual(this.appInfo, immutableConfig.appInfo) && Intrinsics.areEqual(this.redactedKeys, immutableConfig.redactedKeys);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v33, types: [int] */
    /* JADX WARN: Type inference failed for: r3v44, types: [int] */
    /* JADX WARN: Type inference failed for: r3v46, types: [int] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v29, types: [int] */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v61 */
    public final int hashCode() {
        int iHashCode = this.apiKey.hashCode() * 31;
        boolean z2 = this.autoDetectErrors;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int iHashCode2 = (this.enabledErrorTypes.hashCode() + ((iHashCode + r3) * 31)) * 31;
        boolean z3 = this.autoTrackSessions;
        ?? r0 = z3;
        if (z3) {
            r0 = 1;
        }
        int iHashCode3 = (this.discardClasses.hashCode() + ((this.sendThreads.hashCode() + ((iHashCode2 + r0) * 31)) * 31)) * 31;
        Collection<String> collection = this.enabledReleaseStages;
        int iHashCode4 = (this.projectPackages.hashCode() + ((iHashCode3 + (collection == null ? 0 : collection.hashCode())) * 31)) * 31;
        Set<BreadcrumbType> set = this.enabledBreadcrumbTypes;
        int iM = FtsTableInfo$$ExternalSyntheticOutline0.m(this.telemetry, (iHashCode4 + (set == null ? 0 : set.hashCode())) * 31, 31);
        String str = this.releaseStage;
        int iHashCode5 = (iM + (str == null ? 0 : str.hashCode())) * 31;
        Provider<String> provider = this.buildUuid;
        int iHashCode6 = (iHashCode5 + (provider == null ? 0 : provider.hashCode())) * 31;
        String str2 = this.appVersion;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.versionCode;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.appType;
        int iHashCode9 = (this.endpoints.hashCode() + ((this.delivery.hashCode() + ((iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31)) * 31;
        boolean z4 = this.persistUser;
        ?? r4 = z4;
        if (z4) {
            r4 = 1;
        }
        int iHashCode10 = (this.persistenceDirectory.hashCode() + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.maxStringValueLength, F$$ExternalSyntheticOutline0.m(this.maxReportedThreads, F$$ExternalSyntheticOutline0.m(this.maxPersistedSessions, F$$ExternalSyntheticOutline0.m(this.maxPersistedEvents, F$$ExternalSyntheticOutline0.m(this.maxBreadcrumbs, (this.logger.hashCode() + F$$ExternalSyntheticOutline1.m((iHashCode9 + r4) * 31, 31, this.launchDurationMillis)) * 31, 31), 31), 31), 31), 31), 31, this.threadCollectionTimeLimitMillis)) * 31;
        boolean z5 = this.sendLaunchCrashesSynchronously;
        ?? r5 = z5;
        if (z5) {
            r5 = 1;
        }
        int i2 = (iHashCode10 + r5) * 31;
        boolean z6 = this.attemptDeliveryOnCrash;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i3 = (i2 + r6) * 31;
        boolean z7 = this.generateAnonymousId;
        int i4 = (i3 + (z7 ? 1 : z7)) * 31;
        PackageInfo packageInfo = this.packageInfo;
        int iHashCode11 = (i4 + (packageInfo == null ? 0 : packageInfo.hashCode())) * 31;
        ApplicationInfo applicationInfo = this.appInfo;
        return this.redactedKeys.hashCode() + ((iHashCode11 + (applicationInfo != null ? applicationInfo.hashCode() : 0)) * 31);
    }

    public final boolean shouldDiscardBreadcrumb(BreadcrumbType breadcrumbType) {
        Set<BreadcrumbType> set = this.enabledBreadcrumbTypes;
        return (set == null || set.contains(breadcrumbType)) ? false : true;
    }

    @VisibleForTesting
    public final boolean shouldDiscardByErrorClass$bugsnag_android_core_release(String str) {
        if (str != null && str.length() != 0) {
            Collection<Pattern> collection = this.discardClasses;
            if ((collection instanceof Collection) && collection.isEmpty()) {
                return false;
            }
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (((Pattern) it.next()).matcher(str.toString()).matches()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean shouldDiscardByReleaseStage() {
        Collection<String> collection = this.enabledReleaseStages;
        return (collection == null || CollectionsKt___CollectionsKt.contains(collection, this.releaseStage)) ? false : true;
    }

    public final boolean shouldDiscardError(String str) {
        return shouldDiscardByReleaseStage() || shouldDiscardByErrorClass$bugsnag_android_core_release(str);
    }

    public final boolean shouldDiscardError(Throwable th) {
        if (shouldDiscardByReleaseStage()) {
            return true;
        }
        Throwable cause = th;
        boolean z2 = false;
        for (int i2 = 0; th != null && i2 < 100; i2++) {
            if (shouldDiscardByErrorClass$bugsnag_android_core_release(th.getClass().getName())) {
                return true;
            }
            th = th.getCause();
            if (z2) {
                cause = cause != null ? cause.getCause() : null;
                if (th == cause) {
                    break;
                }
            }
            z2 = !z2;
        }
        return false;
    }

    public final String toString() {
        return "ImmutableConfig(apiKey=" + this.apiKey + ", autoDetectErrors=" + this.autoDetectErrors + ", enabledErrorTypes=" + this.enabledErrorTypes + ", autoTrackSessions=" + this.autoTrackSessions + ", sendThreads=" + this.sendThreads + ", discardClasses=" + this.discardClasses + ", enabledReleaseStages=" + this.enabledReleaseStages + ", projectPackages=" + this.projectPackages + ", enabledBreadcrumbTypes=" + this.enabledBreadcrumbTypes + ", telemetry=" + this.telemetry + ", releaseStage=" + this.releaseStage + ", buildUuid=" + this.buildUuid + ", appVersion=" + this.appVersion + ", versionCode=" + this.versionCode + ", appType=" + this.appType + ", delivery=" + this.delivery + ", endpoints=" + this.endpoints + ", persistUser=" + this.persistUser + ", launchDurationMillis=" + this.launchDurationMillis + ", logger=" + this.logger + ", maxBreadcrumbs=" + this.maxBreadcrumbs + ", maxPersistedEvents=" + this.maxPersistedEvents + ", maxPersistedSessions=" + this.maxPersistedSessions + ", maxReportedThreads=" + this.maxReportedThreads + ", maxStringValueLength=" + this.maxStringValueLength + ", threadCollectionTimeLimitMillis=" + this.threadCollectionTimeLimitMillis + ", persistenceDirectory=" + this.persistenceDirectory + ", sendLaunchCrashesSynchronously=" + this.sendLaunchCrashesSynchronously + ", attemptDeliveryOnCrash=" + this.attemptDeliveryOnCrash + ", generateAnonymousId=" + this.generateAnonymousId + ", packageInfo=" + this.packageInfo + ", appInfo=" + this.appInfo + ", redactedKeys=" + this.redactedKeys + ')';
    }
}
