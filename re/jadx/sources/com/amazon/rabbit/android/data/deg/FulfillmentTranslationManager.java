package com.amazon.rabbit.android.data.deg;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: FulfillmentTranslationManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/FulfillmentTranslationManager;", "", "saveLocalFulfillment", "", "", "stopIdsToExclude", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FulfillmentTranslationManager {
    public static final String ADDRESS_SUFFIX = "-address";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String FULFILLMENT_PREFIX = "fulfillment-";
    public static final String LOCAL_SUFFIX = "-local";

    /* JADX INFO: compiled from: FulfillmentTranslationManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/FulfillmentTranslationManager$Companion;", "", "<init>", "()V", "LOCAL_SUFFIX", "", "FULFILLMENT_PREFIX", "ADDRESS_SUFFIX", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ADDRESS_SUFFIX = "-address";
        public static final String FULFILLMENT_PREFIX = "fulfillment-";
        public static final String LOCAL_SUFFIX = "-local";

        private Companion() {
        }
    }

    List<String> saveLocalFulfillment(List<String> stopIdsToExclude);
}
