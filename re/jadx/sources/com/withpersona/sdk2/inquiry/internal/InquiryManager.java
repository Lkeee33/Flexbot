package com.withpersona.sdk2.inquiry.internal;

import com.withpersona.sdk2.inquiry.OnInquiryEventListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: InquiryManager.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/InquiryManager;", "", "<init>", "()V", "Lcom/withpersona/sdk2/inquiry/OnInquiryEventListener;", "onEventListener", "Lcom/withpersona/sdk2/inquiry/OnInquiryEventListener;", "getOnEventListener$inquiry_dynamic_feature_release", "()Lcom/withpersona/sdk2/inquiry/OnInquiryEventListener;", "setOnEventListener$inquiry_dynamic_feature_release", "(Lcom/withpersona/sdk2/inquiry/OnInquiryEventListener;)V", "getOnEventListener$inquiry_dynamic_feature_release$annotations", "Companion", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InquiryManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static volatile InquiryManager INSTANCE;
    public OnInquiryEventListener onEventListener;

    /* JADX INFO: compiled from: InquiryManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/InquiryManager$Companion;", "", "<init>", "()V", "Lcom/withpersona/sdk2/inquiry/internal/InquiryManager;", "INSTANCE", "Lcom/withpersona/sdk2/inquiry/internal/InquiryManager;", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public final InquiryManager getInstance() {
            InquiryManager inquiryManager;
            InquiryManager inquiryManager2 = InquiryManager.INSTANCE;
            if (inquiryManager2 != null) {
                return inquiryManager2;
            }
            synchronized (this) {
                inquiryManager = InquiryManager.INSTANCE;
                if (inquiryManager == null) {
                    inquiryManager = new InquiryManager();
                    InquiryManager.INSTANCE = inquiryManager;
                }
            }
            return inquiryManager;
        }
    }

    public static /* synthetic */ void getOnEventListener$inquiry_dynamic_feature_release$annotations() {
    }
}
