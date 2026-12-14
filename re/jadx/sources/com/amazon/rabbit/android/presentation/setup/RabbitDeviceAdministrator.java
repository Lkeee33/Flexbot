package com.amazon.rabbit.android.presentation.setup;

import kotlin.Metadata;

/* JADX INFO: compiled from: RabbitDeviceAdministrator.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0003H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/setup/RabbitDeviceAdministrator;", "", "isActivePasswordSufficient", "", "isPasswordSufficiencyCacheEnabled", "refreshActivePasswordSufficiency", "", "listener", "Lcom/amazon/rabbit/android/presentation/setup/PasswordSufficiencyRefreshListener;", "isDeviceSecured", "isCloudMessagingInstalled", "getCloudMessagingToken", "", "shouldDoSecurityCheck", "setShouldDoSecurityCheck", "isEnable", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitDeviceAdministrator {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int PASSWORD_LENGTH = 4;

    /* JADX INFO: compiled from: RabbitDeviceAdministrator.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/setup/RabbitDeviceAdministrator$Companion;", "", "<init>", "()V", "PASSWORD_LENGTH", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int PASSWORD_LENGTH = 4;

        private Companion() {
        }
    }

    String getCloudMessagingToken();

    boolean isActivePasswordSufficient();

    boolean isCloudMessagingInstalled();

    boolean isDeviceSecured();

    boolean isPasswordSufficiencyCacheEnabled();

    void refreshActivePasswordSufficiency(PasswordSufficiencyRefreshListener listener);

    void setShouldDoSecurityCheck(boolean isEnable);

    boolean shouldDoSecurityCheck();
}
