package com.amazon.rabbit.android.startup;

import com.amazon.coral.profiler.ProfilerCategory;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LoginFragmentTaskHandler.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/startup/LoginFragmentLegacyStateMachineStepResult;", "", "<init>", "(Ljava/lang/String;I)V", "LoginSuccess", ProfilerCategory.OTHER, "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum LoginFragmentLegacyStateMachineStepResult {
    LoginSuccess,
    Other;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: LoginFragmentTaskHandler.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/startup/LoginFragmentLegacyStateMachineStepResult$Companion;", "", "<init>", "()V", "toValue", "Lcom/amazon/rabbit/android/startup/LoginFragmentLegacyStateMachineStepResult;", "ordinality", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LoginFragmentLegacyStateMachineStepResult toValue(int ordinality) {
            LoginFragmentLegacyStateMachineStepResult[] loginFragmentLegacyStateMachineStepResultArrValues = LoginFragmentLegacyStateMachineStepResult.values();
            if (ordinality >= loginFragmentLegacyStateMachineStepResultArrValues.length || ordinality < 0) {
                return null;
            }
            return loginFragmentLegacyStateMachineStepResultArrValues[ordinality];
        }
    }

    public static EnumEntries<LoginFragmentLegacyStateMachineStepResult> getEntries() {
        return $ENTRIES;
    }
}
