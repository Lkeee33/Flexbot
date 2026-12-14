package com.amazon.lastmile.incidentreport.presentation;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: PhotoPreviewPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Model;", ExifInterface.TAG_MODEL, "Event", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoPreviewPresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: PhotoPreviewPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event;", "", "<init>", "()V", "AddMorePhotos", "ContinuePressed", "DeletePhotoPressed", "PhotoTapped", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event$AddMorePhotos;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event$ContinuePressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event$DeletePhotoPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event$PhotoTapped;", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Event {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: PhotoPreviewPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event$AddMorePhotos;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class AddMorePhotos extends Event {
            public static final int $stable = 0;
            public static final AddMorePhotos INSTANCE = new AddMorePhotos();

            private AddMorePhotos() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AddMorePhotos);
            }

            public int hashCode() {
                return -957894091;
            }

            public String toString() {
                return "AddMorePhotos";
            }
        }

        /* JADX INFO: compiled from: PhotoPreviewPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event$ContinuePressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class ContinuePressed extends Event {
            public static final int $stable = 0;
            public static final ContinuePressed INSTANCE = new ContinuePressed();

            private ContinuePressed() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof ContinuePressed);
            }

            public int hashCode() {
                return 455478393;
            }

            public String toString() {
                return "ContinuePressed";
            }
        }

        /* JADX INFO: compiled from: PhotoPreviewPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event$DeletePhotoPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event;", "photoId", "", "<init>", "(Ljava/lang/String;)V", "getPhotoId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class DeletePhotoPressed extends Event {
            public static final int $stable = 0;
            private final String photoId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeletePhotoPressed(String photoId) {
                super(null);
                Intrinsics.checkNotNullParameter(photoId, "photoId");
                this.photoId = photoId;
            }

            public static /* synthetic */ DeletePhotoPressed copy$default(DeletePhotoPressed deletePhotoPressed, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = deletePhotoPressed.photoId;
                }
                return deletePhotoPressed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPhotoId() {
                return this.photoId;
            }

            public final DeletePhotoPressed copy(String photoId) {
                Intrinsics.checkNotNullParameter(photoId, "photoId");
                return new DeletePhotoPressed(photoId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeletePhotoPressed) && Intrinsics.areEqual(this.photoId, ((DeletePhotoPressed) other).photoId);
            }

            public final String getPhotoId() {
                return this.photoId;
            }

            public int hashCode() {
                return this.photoId.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("DeletePhotoPressed(photoId=", this.photoId, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: PhotoPreviewPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event$PhotoTapped;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event;", "photoId", "", "<init>", "(Ljava/lang/String;)V", "getPhotoId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PhotoTapped extends Event {
            public static final int $stable = 0;
            private final String photoId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PhotoTapped(String photoId) {
                super(null);
                Intrinsics.checkNotNullParameter(photoId, "photoId");
                this.photoId = photoId;
            }

            public static /* synthetic */ PhotoTapped copy$default(PhotoTapped photoTapped, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = photoTapped.photoId;
                }
                return photoTapped.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getPhotoId() {
                return this.photoId;
            }

            public final PhotoTapped copy(String photoId) {
                Intrinsics.checkNotNullParameter(photoId, "photoId");
                return new PhotoTapped(photoId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PhotoTapped) && Intrinsics.areEqual(this.photoId, ((PhotoTapped) other).photoId);
            }

            public final String getPhotoId() {
                return this.photoId;
            }

            public int hashCode() {
                return this.photoId.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PhotoTapped(photoId=", this.photoId, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        private Event() {
        }

        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PhotoPreviewPresenter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "photoIds", "", "", "photoCount", "", "canAddMore", "", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoPreviewPresenter$Event;", "", "<init>", "(Ljava/util/List;IZLkotlin/jvm/functions/Function1;)V", "getPhotoIds", "()Ljava/util/List;", "getPhotoCount", "()I", "getCanAddMore", "()Z", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 8;
        private final boolean canAddMore;
        private final Function1<Event, Unit> onEvent;
        private final int photoCount;
        private final List<String> photoIds;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(List<String> photoIds, int i2, boolean z2, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(photoIds, "photoIds");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.photoIds = photoIds;
            this.photoCount = i2;
            this.canAddMore = z2;
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, List list, int i2, boolean z2, Function1 function1, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = model.photoIds;
            }
            if ((i3 & 2) != 0) {
                i2 = model.photoCount;
            }
            if ((i3 & 4) != 0) {
                z2 = model.canAddMore;
            }
            if ((i3 & 8) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(list, i2, z2, function1);
        }

        public final List<String> component1() {
            return this.photoIds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPhotoCount() {
            return this.photoCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getCanAddMore() {
            return this.canAddMore;
        }

        public final Function1<Event, Unit> component4() {
            return this.onEvent;
        }

        public final Model copy(List<String> photoIds, int photoCount, boolean canAddMore, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(photoIds, "photoIds");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(photoIds, photoCount, canAddMore, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.photoIds, model.photoIds) && this.photoCount == model.photoCount && this.canAddMore == model.canAddMore && Intrinsics.areEqual(this.onEvent, model.onEvent);
        }

        public final boolean getCanAddMore() {
            return this.canAddMore;
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public final int getPhotoCount() {
            return this.photoCount;
        }

        public final List<String> getPhotoIds() {
            return this.photoIds;
        }

        public int hashCode() {
            return this.onEvent.hashCode() + J$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.photoCount, this.photoIds.hashCode() * 31, 31), 31, this.canAddMore);
        }

        public String toString() {
            return "Model(photoIds=" + this.photoIds + ", photoCount=" + this.photoCount + ", canAddMore=" + this.canAddMore + ", onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
