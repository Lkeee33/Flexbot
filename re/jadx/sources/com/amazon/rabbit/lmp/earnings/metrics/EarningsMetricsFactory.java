package com.amazon.rabbit.lmp.earnings.metrics;

import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import kotlin.Metadata;

/* JADX INFO: compiled from: EarningsMetricsFactory.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u0004:\u0001\u0012J\u0015\u0010\u0005\u001a\u00028\u00022\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\u00028\u00022\u0006\u0010\u0006\u001a\u00028\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\u000bJ3\u0010\f\u001a\u00028\u00022\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\u0011¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/metrics/EarningsMetricsFactory;", "Element", JsonDocumentFields.ACTION, "Metric", "", "makePageOpenedMetric", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "makeAppRenderedUIElementMetric", "status", "", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "makeUserPerformedActionMetric", "action", "success", "", "itemType", "(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/String;)Ljava/lang/Object;", "Companion", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EarningsMetricsFactory<Element, Action, Metric> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String SDK = "LMPEarningsView";

    /* JADX INFO: compiled from: EarningsMetricsFactory.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/metrics/EarningsMetricsFactory$Companion;", "", "<init>", "()V", "SDK", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String SDK = "LMPEarningsView";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: EarningsMetricsFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object makeAppRenderedUIElementMetric$default(EarningsMetricsFactory earningsMetricsFactory, Object obj, String str, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeAppRenderedUIElementMetric");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return earningsMetricsFactory.makeAppRenderedUIElementMetric(obj, str);
    }

    static /* synthetic */ Object makeUserPerformedActionMetric$default(EarningsMetricsFactory earningsMetricsFactory, Object obj, Object obj2, boolean z2, String str, int i2, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeUserPerformedActionMetric");
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            str = null;
        }
        return earningsMetricsFactory.makeUserPerformedActionMetric(obj, obj2, z2, str);
    }

    Metric makeAppRenderedUIElementMetric(Element element, String status);

    Metric makePageOpenedMetric(Element element);

    Metric makeUserPerformedActionMetric(Element element, Action action, boolean success, String itemType);
}
