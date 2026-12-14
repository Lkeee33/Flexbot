package com.amazon.rabbit.android.pod.util;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PODExpansionGate.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODExpansionGate;", "", "weblab", "Lcom/amazon/rabbit/android/business/weblabs/Weblab;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/Weblab;Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "", "getTreatment", "()Ljava/lang/String;", "isPODEnabled", "", "isAttendedPODEnabled", "isInstacheckEnabled", "isInstacheckSoftblockEnabled", "Companion", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PODExpansionGate {
    private final Weblab weblab;
    private final WeblabManager weblabManager;
    private static final Companion Companion = new Companion(null);
    private static final Set<String> INSTACHECK_TREATMENTS = SetsKt__SetsKt.setOf((Object[]) new String[]{"T2", "T3", "T4"});
    private static final Set<String> INSTACHECK_SOFTBLOCK_TREATMENTS = SetsKt__SetsKt.setOf((Object[]) new String[]{"T3", "T4"});

    /* JADX INFO: compiled from: PODExpansionGate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/pod/util/PODExpansionGate$Companion;", "", "<init>", "()V", "INSTACHECK_TREATMENTS", "", "", "INSTACHECK_SOFTBLOCK_TREATMENTS", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PODExpansionGate(Weblab weblab, WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblab, "weblab");
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblab = weblab;
        this.weblabManager = weblabManager;
    }

    private final String getTreatment() {
        return this.weblabManager.getTreatment(this.weblab);
    }

    public final boolean isAttendedPODEnabled() {
        return (Intrinsics.areEqual(getTreatment(), "C") || Intrinsics.areEqual(getTreatment(), "T4")) ? false : true;
    }

    public final boolean isInstacheckEnabled() {
        return INSTACHECK_TREATMENTS.contains(getTreatment());
    }

    public final boolean isInstacheckSoftblockEnabled() {
        return INSTACHECK_SOFTBLOCK_TREATMENTS.contains(getTreatment());
    }

    public final boolean isPODEnabled() {
        return !Intrinsics.areEqual(getTreatment(), "C");
    }
}
