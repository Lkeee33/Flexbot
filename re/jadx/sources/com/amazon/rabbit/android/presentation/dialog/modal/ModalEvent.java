package com.amazon.rabbit.android.presentation.dialog.modal;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModalInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent;", "", "<init>", "()V", "ButtonClicked", "TextClicked", "RadioToggled", "Cancelled", "CloseButtonClicked", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$ButtonClicked;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$Cancelled;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$RadioToggled;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$TextClicked;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ModalEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$ButtonClicked;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent;", "buttonTag", "", "<init>", "(Ljava/lang/String;)V", "getButtonTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ButtonClicked extends ModalEvent {
        public static final int $stable = 0;
        private final String buttonTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonClicked(String buttonTag) {
            super(null);
            Intrinsics.checkNotNullParameter(buttonTag, "buttonTag");
            this.buttonTag = buttonTag;
        }

        public static /* synthetic */ ButtonClicked copy$default(ButtonClicked buttonClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = buttonClicked.buttonTag;
            }
            return buttonClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getButtonTag() {
            return this.buttonTag;
        }

        public final ButtonClicked copy(String buttonTag) {
            Intrinsics.checkNotNullParameter(buttonTag, "buttonTag");
            return new ButtonClicked(buttonTag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ButtonClicked) && Intrinsics.areEqual(this.buttonTag, ((ButtonClicked) other).buttonTag);
        }

        public final String getButtonTag() {
            return this.buttonTag;
        }

        public int hashCode() {
            return this.buttonTag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ButtonClicked(buttonTag=", this.buttonTag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$Cancelled;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Cancelled extends ModalEvent {
        public static final int $stable = 0;
        public static final Cancelled INSTANCE = new Cancelled();

        private Cancelled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$CloseButtonClicked;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent;", "<init>", "()V", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseButtonClicked extends ModalEvent {
        public static final int $stable = 0;
        public static final CloseButtonClicked INSTANCE = new CloseButtonClicked();

        private CloseButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ModalInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$RadioToggled;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent;", "buttonId", "", "enableTags", "", "", "<init>", "(ILjava/util/List;)V", "getButtonId", "()I", "getEnableTags", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RadioToggled extends ModalEvent {
        public static final int $stable = 8;
        private final int buttonId;
        private final List<String> enableTags;

        public RadioToggled(int i2, List<String> list) {
            super(null);
            this.buttonId = i2;
            this.enableTags = list;
        }

        public /* synthetic */ RadioToggled(int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, (i3 & 2) != 0 ? null : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RadioToggled copy$default(RadioToggled radioToggled, int i2, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = radioToggled.buttonId;
            }
            if ((i3 & 2) != 0) {
                list = radioToggled.enableTags;
            }
            return radioToggled.copy(i2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getButtonId() {
            return this.buttonId;
        }

        public final List<String> component2() {
            return this.enableTags;
        }

        public final RadioToggled copy(int buttonId, List<String> enableTags) {
            return new RadioToggled(buttonId, enableTags);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RadioToggled)) {
                return false;
            }
            RadioToggled radioToggled = (RadioToggled) other;
            return this.buttonId == radioToggled.buttonId && Intrinsics.areEqual(this.enableTags, radioToggled.enableTags);
        }

        public final int getButtonId() {
            return this.buttonId;
        }

        public final List<String> getEnableTags() {
            return this.enableTags;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.buttonId) * 31;
            List<String> list = this.enableTags;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "RadioToggled(buttonId=" + this.buttonId + ", enableTags=" + this.enableTags + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ModalInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent$TextClicked;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/ModalEvent;", "textTag", "", "<init>", "(Ljava/lang/String;)V", "getTextTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TextClicked extends ModalEvent {
        public static final int $stable = 0;
        private final String textTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextClicked(String textTag) {
            super(null);
            Intrinsics.checkNotNullParameter(textTag, "textTag");
            this.textTag = textTag;
        }

        public static /* synthetic */ TextClicked copy$default(TextClicked textClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = textClicked.textTag;
            }
            return textClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTextTag() {
            return this.textTag;
        }

        public final TextClicked copy(String textTag) {
            Intrinsics.checkNotNullParameter(textTag, "textTag");
            return new TextClicked(textTag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TextClicked) && Intrinsics.areEqual(this.textTag, ((TextClicked) other).textTag);
        }

        public final String getTextTag() {
            return this.textTag;
        }

        public int hashCode() {
            return this.textTag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("TextClicked(textTag=", this.textTag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ModalEvent() {
    }

    public /* synthetic */ ModalEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
