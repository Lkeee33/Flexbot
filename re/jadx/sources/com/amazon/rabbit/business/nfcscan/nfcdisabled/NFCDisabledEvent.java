package com.amazon.rabbit.business.nfcscan.nfcdisabled;

import android.content.Context;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NFCDisabledInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent;", "", "<init>", "()V", "Initiate", "UpdateToolbarTitle", "GoToSettings", "NFCEnabled", "Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent$GoToSettings;", "Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent$Initiate;", "Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent$NFCEnabled;", "Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent$UpdateToolbarTitle;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NFCDisabledEvent {

    /* JADX INFO: compiled from: NFCDisabledInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent$GoToSettings;", "Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GoToSettings extends NFCDisabledEvent {
        private final Context context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToSettings(Context context) {
            super(null);
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        public static /* synthetic */ GoToSettings copy$default(GoToSettings goToSettings, Context context, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                context = goToSettings.context;
            }
            return goToSettings.copy(context);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        public final GoToSettings copy(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new GoToSettings(context);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GoToSettings) && Intrinsics.areEqual(this.context, ((GoToSettings) other).context);
        }

        public final Context getContext() {
            return this.context;
        }

        public int hashCode() {
            return this.context.hashCode();
        }

        public String toString() {
            return "GoToSettings(context=" + this.context + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: NFCDisabledInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent$Initiate;", "Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initiate extends NFCDisabledEvent {
        public static final Initiate INSTANCE = new Initiate();

        private Initiate() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCDisabledInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent$NFCEnabled;", "Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NFCEnabled extends NFCDisabledEvent {
        public static final NFCEnabled INSTANCE = new NFCEnabled();

        private NFCEnabled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NFCDisabledInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent$UpdateToolbarTitle;", "Lcom/amazon/rabbit/business/nfcscan/nfcdisabled/NFCDisabledEvent;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateToolbarTitle extends NFCDisabledEvent {
        public static final UpdateToolbarTitle INSTANCE = new UpdateToolbarTitle();

        private UpdateToolbarTitle() {
            super(null);
        }
    }

    private NFCDisabledEvent() {
    }

    public /* synthetic */ NFCDisabledEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
