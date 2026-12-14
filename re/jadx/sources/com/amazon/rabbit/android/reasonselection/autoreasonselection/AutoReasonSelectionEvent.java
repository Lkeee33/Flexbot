package com.amazon.rabbit.android.reasonselection.autoreasonselection;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent;", "", "<init>", "()V", "LoadThumbnailImage", "GuidanceThumbnailRendered", "GuidanceThumbnailRenderFailed", "NotesButtonClicked", "EditReasonCodeButtonClicked", "ThumbNailImageClicked", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$EditReasonCodeButtonClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$GuidanceThumbnailRenderFailed;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$GuidanceThumbnailRendered;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$LoadThumbnailImage;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$NotesButtonClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$ThumbNailImageClicked;", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AutoReasonSelectionEvent {

    /* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$EditReasonCodeButtonClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EditReasonCodeButtonClicked extends AutoReasonSelectionEvent {
        public static final EditReasonCodeButtonClicked INSTANCE = new EditReasonCodeButtonClicked();

        private EditReasonCodeButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof EditReasonCodeButtonClicked);
        }

        public int hashCode() {
            return 317691934;
        }

        public String toString() {
            return "EditReasonCodeButtonClicked";
        }
    }

    /* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$GuidanceThumbnailRenderFailed;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GuidanceThumbnailRenderFailed extends AutoReasonSelectionEvent {
        public static final GuidanceThumbnailRenderFailed INSTANCE = new GuidanceThumbnailRenderFailed();

        private GuidanceThumbnailRenderFailed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GuidanceThumbnailRenderFailed);
        }

        public int hashCode() {
            return 966202059;
        }

        public String toString() {
            return "GuidanceThumbnailRenderFailed";
        }
    }

    /* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$GuidanceThumbnailRendered;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GuidanceThumbnailRendered extends AutoReasonSelectionEvent {
        public static final GuidanceThumbnailRendered INSTANCE = new GuidanceThumbnailRendered();

        private GuidanceThumbnailRendered() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GuidanceThumbnailRendered);
        }

        public int hashCode() {
            return -2110650867;
        }

        public String toString() {
            return "GuidanceThumbnailRendered";
        }
    }

    /* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$LoadThumbnailImage;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent;", "thumbnailPhotoId", "", "<init>", "(Ljava/lang/String;)V", "getThumbnailPhotoId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadThumbnailImage extends AutoReasonSelectionEvent {
        private final String thumbnailPhotoId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadThumbnailImage(String thumbnailPhotoId) {
            super(null);
            Intrinsics.checkNotNullParameter(thumbnailPhotoId, "thumbnailPhotoId");
            this.thumbnailPhotoId = thumbnailPhotoId;
        }

        public static /* synthetic */ LoadThumbnailImage copy$default(LoadThumbnailImage loadThumbnailImage, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = loadThumbnailImage.thumbnailPhotoId;
            }
            return loadThumbnailImage.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getThumbnailPhotoId() {
            return this.thumbnailPhotoId;
        }

        public final LoadThumbnailImage copy(String thumbnailPhotoId) {
            Intrinsics.checkNotNullParameter(thumbnailPhotoId, "thumbnailPhotoId");
            return new LoadThumbnailImage(thumbnailPhotoId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadThumbnailImage) && Intrinsics.areEqual(this.thumbnailPhotoId, ((LoadThumbnailImage) other).thumbnailPhotoId);
        }

        public final String getThumbnailPhotoId() {
            return this.thumbnailPhotoId;
        }

        public int hashCode() {
            return this.thumbnailPhotoId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("LoadThumbnailImage(thumbnailPhotoId=", this.thumbnailPhotoId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$NotesButtonClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotesButtonClicked extends AutoReasonSelectionEvent {
        public static final NotesButtonClicked INSTANCE = new NotesButtonClicked();

        private NotesButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NotesButtonClicked);
        }

        public int hashCode() {
            return -52474096;
        }

        public String toString() {
            return "NotesButtonClicked";
        }
    }

    /* JADX INFO: compiled from: AutoReasonSelectionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent$ThumbNailImageClicked;", "Lcom/amazon/rabbit/android/reasonselection/autoreasonselection/AutoReasonSelectionEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReasonSelection-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ThumbNailImageClicked extends AutoReasonSelectionEvent {
        public static final ThumbNailImageClicked INSTANCE = new ThumbNailImageClicked();

        private ThumbNailImageClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ThumbNailImageClicked);
        }

        public int hashCode() {
            return -1065187268;
        }

        public String toString() {
            return "ThumbNailImageClicked";
        }
    }

    private AutoReasonSelectionEvent() {
    }

    public /* synthetic */ AutoReasonSelectionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
