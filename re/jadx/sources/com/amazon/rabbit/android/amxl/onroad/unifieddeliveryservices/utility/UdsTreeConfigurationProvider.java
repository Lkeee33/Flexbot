package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;

/* JADX INFO: compiled from: UdsTreeConfigurationProvider.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsTreeConfigurationProvider;", "", "<init>", "()V", "getReviewOrderConfiguration", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsTreeConfiguration;", "getSelectServicesConfiguration", "getServicesChecklistConfiguration", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class UdsTreeConfigurationProvider {
    @Inject
    public UdsTreeConfigurationProvider() {
    }

    public UdsTreeConfiguration getReviewOrderConfiguration() {
        return new UdsTreeConfiguration(false, true, true, SetsKt__SetsKt.setOf((Object[]) new UdsRowDecorationType[]{UdsRowDecorationType.SERVICE_STATUS, UdsRowDecorationType.LOCATION_STATUS}));
    }

    public UdsTreeConfiguration getSelectServicesConfiguration() {
        return new UdsTreeConfiguration(false, false, false, SetsKt__SetsJVMKt.setOf(UdsRowDecorationType.SERVICE_SELECTION), 4, null);
    }

    public UdsTreeConfiguration getServicesChecklistConfiguration() {
        return new UdsTreeConfiguration(true, false, false, null, 12, null);
    }
}
