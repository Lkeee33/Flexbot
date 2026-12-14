package com.amazon.rabbit.platform.weblab;

import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: MessageBusWeblab.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/weblab/MessageBusWeblab;", "", "isTreatment", "", "weblabName", "", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "Companion", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageBusWeblab {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String MESSAGEBUS_FIXES_WEBLAB = "MB_MESSAGEBUS_FIXES";

    /* JADX INFO: compiled from: MessageBusWeblab.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/platform/weblab/MessageBusWeblab$Companion;", "", "<init>", "()V", "MESSAGEBUS_FIXES_WEBLAB", "", "MessageBus-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String MESSAGEBUS_FIXES_WEBLAB = "MB_MESSAGEBUS_FIXES";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MessageBusWeblab.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean isTreatment$default(MessageBusWeblab messageBusWeblab, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isTreatment");
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return messageBusWeblab.isTreatment(str, str2);
    }

    boolean isTreatment(String weblabName, String treatment);
}
