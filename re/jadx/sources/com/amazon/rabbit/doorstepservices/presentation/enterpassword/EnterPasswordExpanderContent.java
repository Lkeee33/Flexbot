package com.amazon.rabbit.doorstepservices.presentation.enterpassword;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterPasswordContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordExpanderContent;", "", "image", "Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordExpanderContent$Image;", "text", "", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordExpanderContent$Image;Ljava/lang/String;)V", "getImage", "()Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordExpanderContent$Image;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Image", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnterPasswordExpanderContent {
    private final Image image;
    private final String text;

    /* JADX INFO: compiled from: EnterPasswordContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/enterpassword/EnterPasswordExpanderContent$Image;", "", "<init>", "(Ljava/lang/String;I)V", "TRACK_PACKAGE", "SENT_TO_CUSTOMER", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Image {
        TRACK_PACKAGE,
        SENT_TO_CUSTOMER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Image> getEntries() {
            return $ENTRIES;
        }
    }

    public EnterPasswordExpanderContent(Image image, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.image = image;
        this.text = text;
    }

    public /* synthetic */ EnterPasswordExpanderContent(Image image, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : image, str);
    }

    public static /* synthetic */ EnterPasswordExpanderContent copy$default(EnterPasswordExpanderContent enterPasswordExpanderContent, Image image, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            image = enterPasswordExpanderContent.image;
        }
        if ((i2 & 2) != 0) {
            str = enterPasswordExpanderContent.text;
        }
        return enterPasswordExpanderContent.copy(image, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final EnterPasswordExpanderContent copy(Image image, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new EnterPasswordExpanderContent(image, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnterPasswordExpanderContent)) {
            return false;
        }
        EnterPasswordExpanderContent enterPasswordExpanderContent = (EnterPasswordExpanderContent) other;
        return this.image == enterPasswordExpanderContent.image && Intrinsics.areEqual(this.text, enterPasswordExpanderContent.text);
    }

    public final Image getImage() {
        return this.image;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        Image image = this.image;
        return this.text.hashCode() + ((image == null ? 0 : image.hashCode()) * 31);
    }

    public String toString() {
        return "EnterPasswordExpanderContent(image=" + this.image + ", text=" + this.text + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
