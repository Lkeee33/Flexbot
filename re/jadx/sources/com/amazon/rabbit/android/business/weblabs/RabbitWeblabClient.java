package com.amazon.rabbit.android.business.weblabs;

import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitWeblabClient.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0003H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\rH\u0016J)\u0010\u0012\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00062\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0014\"\u00020\fH&¢\u0006\u0002\u0010\u0015J)\u0010\u0012\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\r2\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0014\"\u00020\fH\u0016¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\tH&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/weblabs/RabbitWeblabClient;", "", "update", "", "listWeblabs", "", "Lcom/amazon/rabbit/android/business/weblabs/WeblabId;", "overridesEnabled", "setOverride", "", "weblab", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "", "Lcom/amazon/rabbit/android/business/weblabs/Weblab;", "removeOverride", "isOverridden", "getTreatment", "getTreatmentAndRecordTrigger", "isTreatment", "treatments", "", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabId;[Ljava/lang/String;)Z", "(Lcom/amazon/rabbit/android/business/weblabs/Weblab;[Ljava/lang/String;)Z", "emitWeblabTreatmentMetrics", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitWeblabClient {

    /* JADX INFO: compiled from: RabbitWeblabClient.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getTreatment(RabbitWeblabClient rabbitWeblabClient, Weblab weblab) {
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            return RabbitWeblabClient.super.getTreatment(weblab);
        }

        @Deprecated
        public static String getTreatmentAndRecordTrigger(RabbitWeblabClient rabbitWeblabClient, Weblab weblab) {
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            return RabbitWeblabClient.super.getTreatmentAndRecordTrigger(weblab);
        }

        @Deprecated
        public static boolean isOverridden(RabbitWeblabClient rabbitWeblabClient, Weblab weblab) {
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            return RabbitWeblabClient.super.isOverridden(weblab);
        }

        @Deprecated
        public static boolean isTreatment(RabbitWeblabClient rabbitWeblabClient, Weblab weblab, String... treatments) {
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            Intrinsics.checkNotNullParameter(treatments, "treatments");
            return RabbitWeblabClient.super.isTreatment(weblab, treatments);
        }

        @Deprecated
        public static List<WeblabId> listWeblabs(RabbitWeblabClient rabbitWeblabClient) {
            return RabbitWeblabClient.super.listWeblabs();
        }

        @Deprecated
        public static void removeOverride(RabbitWeblabClient rabbitWeblabClient, Weblab weblab) {
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            RabbitWeblabClient.super.removeOverride(weblab);
        }

        @Deprecated
        public static void setOverride(RabbitWeblabClient rabbitWeblabClient, Weblab weblab, String treatment) {
            Intrinsics.checkNotNullParameter(weblab, "weblab");
            Intrinsics.checkNotNullParameter(treatment, "treatment");
            RabbitWeblabClient.super.setOverride(weblab, treatment);
        }
    }

    void emitWeblabTreatmentMetrics();

    default String getTreatment(Weblab weblab) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        return getTreatment((WeblabId) weblab);
    }

    String getTreatment(WeblabId weblab);

    default String getTreatmentAndRecordTrigger(Weblab weblab) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        return getTreatmentAndRecordTrigger((WeblabId) weblab);
    }

    String getTreatmentAndRecordTrigger(WeblabId weblab);

    default boolean isOverridden(Weblab weblab) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        return isOverridden((WeblabId) weblab);
    }

    boolean isOverridden(WeblabId weblab);

    default boolean isTreatment(Weblab weblab, String... treatments) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        Intrinsics.checkNotNullParameter(treatments, "treatments");
        return isTreatment((WeblabId) weblab, (String[]) Arrays.copyOf(treatments, treatments.length));
    }

    boolean isTreatment(WeblabId weblab, String... treatments);

    default List<WeblabId> listWeblabs() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    boolean overridesEnabled();

    default void removeOverride(Weblab weblab) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        removeOverride((WeblabId) weblab);
    }

    void removeOverride(WeblabId weblab);

    default void setOverride(Weblab weblab, String treatment) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        Intrinsics.checkNotNullParameter(treatment, "treatment");
        setOverride((WeblabId) weblab, treatment);
    }

    void setOverride(WeblabId weblab, String treatment);

    boolean update();
}
