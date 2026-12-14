package com.amazon.rabbit.android.communication.brics.chat;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand;", "", "<init>", "()V", "CallCustomer", "JumpToStopDetail", "UpdateReadTime", "ShowHelp", "GoBack", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$CallCustomer;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$GoBack;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$JumpToStopDetail;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$ShowHelp;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$UpdateReadTime;", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ChatCommand {

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$CallCustomer;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand;", "substopKey", "", "<init>", "(Ljava/lang/String;)V", "getSubstopKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CallCustomer extends ChatCommand {
        private final String substopKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CallCustomer(String substopKey) {
            super(null);
            Intrinsics.checkNotNullParameter(substopKey, "substopKey");
            this.substopKey = substopKey;
        }

        public static /* synthetic */ CallCustomer copy$default(CallCustomer callCustomer, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = callCustomer.substopKey;
            }
            return callCustomer.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubstopKey() {
            return this.substopKey;
        }

        public final CallCustomer copy(String substopKey) {
            Intrinsics.checkNotNullParameter(substopKey, "substopKey");
            return new CallCustomer(substopKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CallCustomer) && Intrinsics.areEqual(this.substopKey, ((CallCustomer) other).substopKey);
        }

        public final String getSubstopKey() {
            return this.substopKey;
        }

        public int hashCode() {
            return this.substopKey.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("CallCustomer(substopKey=", this.substopKey, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$GoBack;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GoBack extends ChatCommand {
        public static final GoBack INSTANCE = new GoBack();

        private GoBack() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$JumpToStopDetail;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand;", "substopKey", "", "<init>", "(Ljava/lang/String;)V", "getSubstopKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class JumpToStopDetail extends ChatCommand {
        private final String substopKey;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JumpToStopDetail(String substopKey) {
            super(null);
            Intrinsics.checkNotNullParameter(substopKey, "substopKey");
            this.substopKey = substopKey;
        }

        public static /* synthetic */ JumpToStopDetail copy$default(JumpToStopDetail jumpToStopDetail, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = jumpToStopDetail.substopKey;
            }
            return jumpToStopDetail.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubstopKey() {
            return this.substopKey;
        }

        public final JumpToStopDetail copy(String substopKey) {
            Intrinsics.checkNotNullParameter(substopKey, "substopKey");
            return new JumpToStopDetail(substopKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JumpToStopDetail) && Intrinsics.areEqual(this.substopKey, ((JumpToStopDetail) other).substopKey);
        }

        public final String getSubstopKey() {
            return this.substopKey;
        }

        public int hashCode() {
            return this.substopKey.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("JumpToStopDetail(substopKey=", this.substopKey, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$ShowHelp;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand;", "<init>", "()V", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ShowHelp extends ChatCommand {
        public static final ShowHelp INSTANCE = new ShowHelp();

        private ShowHelp() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChatInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand$UpdateReadTime;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatCommand;", "chatId", "", "<init>", "(Ljava/lang/String;)V", "getChatId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateReadTime extends ChatCommand {
        private final String chatId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateReadTime(String chatId) {
            super(null);
            Intrinsics.checkNotNullParameter(chatId, "chatId");
            this.chatId = chatId;
        }

        public static /* synthetic */ UpdateReadTime copy$default(UpdateReadTime updateReadTime, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = updateReadTime.chatId;
            }
            return updateReadTime.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getChatId() {
            return this.chatId;
        }

        public final UpdateReadTime copy(String chatId) {
            Intrinsics.checkNotNullParameter(chatId, "chatId");
            return new UpdateReadTime(chatId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateReadTime) && Intrinsics.areEqual(this.chatId, ((UpdateReadTime) other).chatId);
        }

        public final String getChatId() {
            return this.chatId;
        }

        public int hashCode() {
            return this.chatId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UpdateReadTime(chatId=", this.chatId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ChatCommand() {
    }

    public /* synthetic */ ChatCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
