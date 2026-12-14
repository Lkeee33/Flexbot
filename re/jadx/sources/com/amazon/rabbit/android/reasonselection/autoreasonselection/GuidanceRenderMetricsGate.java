package com.amazon.rabbit.android.reasonselection.autoreasonselection;

import kotlin.Metadata;

/* JADX INFO: compiled from: GuidanceRenderMetricsGate.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/GuidanceRenderMetricsGate;", "", "isGuidanceRenderMetricsEnabled", "", "Companion", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GuidanceRenderMetricsGate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: GuidanceRenderMetricsGate.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/GuidanceRenderMetricsGate$Companion;", "", "<init>", "()V", "DISABLED", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/GuidanceRenderMetricsGate;", "getDISABLED", "()Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/GuidanceRenderMetricsGate;", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final GuidanceRenderMetricsGate DISABLED = new GuidanceRenderMetricsGate() { // from class: com.amazon.rabbit.android.reasonselection.autoreasonselection.GuidanceRenderMetricsGate$Companion$DISABLED$1
            @Override // com.amazon.rabbit.android.reasonselection.autoreasonselection.GuidanceRenderMetricsGate
            public boolean isGuidanceRenderMetricsEnabled() {
                return false;
            }
        };

        private Companion() {
        }

        public final GuidanceRenderMetricsGate getDISABLED() {
            return DISABLED;
        }
    }

    boolean isGuidanceRenderMetricsEnabled();
}
