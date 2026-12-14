package com.amazon.rabbit.android.presentation.collectsingletextentry;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CollectSingleTextEntryInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent;", "", "<init>", "()V", "ButtonClicked", "TertiaryTextClicked", "InitialAlert", "Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent$ButtonClicked;", "Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent$InitialAlert;", "Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent$TertiaryTextClicked;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CollectSingleTextEntryEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: CollectSingleTextEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent$ButtonClicked;", "Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent;", "textEntered", "", "<init>", "(Ljava/lang/String;)V", "getTextEntered", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ButtonClicked extends CollectSingleTextEntryEvent {
        public static final int $stable = 0;
        private final String textEntered;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonClicked(String textEntered) {
            super(null);
            Intrinsics.checkNotNullParameter(textEntered, "textEntered");
            this.textEntered = textEntered;
        }

        public static /* synthetic */ ButtonClicked copy$default(ButtonClicked buttonClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = buttonClicked.textEntered;
            }
            return buttonClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTextEntered() {
            return this.textEntered;
        }

        public final ButtonClicked copy(String textEntered) {
            Intrinsics.checkNotNullParameter(textEntered, "textEntered");
            return new ButtonClicked(textEntered);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ButtonClicked) && Intrinsics.areEqual(this.textEntered, ((ButtonClicked) other).textEntered);
        }

        public final String getTextEntered() {
            return this.textEntered;
        }

        public int hashCode() {
            return this.textEntered.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ButtonClicked(textEntered=", this.textEntered, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CollectSingleTextEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent$InitialAlert;", "Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InitialAlert extends CollectSingleTextEntryEvent {
        public static final int $stable = 0;
        public static final InitialAlert INSTANCE = new InitialAlert();

        private InitialAlert() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CollectSingleTextEntryInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent$TertiaryTextClicked;", "Lcom/amazon/rabbit/android/presentation/collectsingletextentry/CollectSingleTextEntryEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TertiaryTextClicked extends CollectSingleTextEntryEvent {
        public static final int $stable = 0;
        public static final TertiaryTextClicked INSTANCE = new TertiaryTextClicked();

        private TertiaryTextClicked() {
            super(null);
        }
    }

    private CollectSingleTextEntryEvent() {
    }

    public /* synthetic */ CollectSingleTextEntryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
