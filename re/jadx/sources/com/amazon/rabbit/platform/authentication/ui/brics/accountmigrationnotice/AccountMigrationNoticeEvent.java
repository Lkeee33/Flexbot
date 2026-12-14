package com.amazon.rabbit.platform.authentication.ui.brics.accountmigrationnotice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AccountMigrationNoticeInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/accountmigrationnotice/AccountMigrationNoticeEvent;", "", "<init>", "()V", "ContinueButtonClicked", "Lcom/amazon/rabbit/platform/authentication/ui/brics/accountmigrationnotice/AccountMigrationNoticeEvent$ContinueButtonClicked;", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AccountMigrationNoticeEvent {

    /* JADX INFO: compiled from: AccountMigrationNoticeInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/accountmigrationnotice/AccountMigrationNoticeEvent$ContinueButtonClicked;", "Lcom/amazon/rabbit/platform/authentication/ui/brics/accountmigrationnotice/AccountMigrationNoticeEvent;", "<init>", "()V", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ContinueButtonClicked extends AccountMigrationNoticeEvent {
        public static final ContinueButtonClicked INSTANCE = new ContinueButtonClicked();

        private ContinueButtonClicked() {
            super(null);
        }
    }

    private AccountMigrationNoticeEvent() {
    }

    public /* synthetic */ AccountMigrationNoticeEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
