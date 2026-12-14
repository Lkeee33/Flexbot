package com.amazon.lastmile.incidentreport.presentation;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: PhotoUploadCapturePresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Model;", ExifInterface.TAG_MODEL, "Event", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoUploadCapturePresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: PhotoUploadCapturePresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event;", "", "<init>", "()V", "SkipPressed", "TakePhotoPressed", "UploadPhotoPressed", "GalleryPhotosSelected", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event$GalleryPhotosSelected;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event$SkipPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event$TakePhotoPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event$UploadPhotoPressed;", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Event {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: PhotoUploadCapturePresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event$GalleryPhotosSelected;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event;", "photoDataList", "", "", "<init>", "(Ljava/util/List;)V", "getPhotoDataList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class GalleryPhotosSelected extends Event {
            public static final int $stable = 8;
            private final List<byte[]> photoDataList;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GalleryPhotosSelected(List<byte[]> photoDataList) {
                super(null);
                Intrinsics.checkNotNullParameter(photoDataList, "photoDataList");
                this.photoDataList = photoDataList;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GalleryPhotosSelected copy$default(GalleryPhotosSelected galleryPhotosSelected, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    list = galleryPhotosSelected.photoDataList;
                }
                return galleryPhotosSelected.copy(list);
            }

            public final List<byte[]> component1() {
                return this.photoDataList;
            }

            public final GalleryPhotosSelected copy(List<byte[]> photoDataList) {
                Intrinsics.checkNotNullParameter(photoDataList, "photoDataList");
                return new GalleryPhotosSelected(photoDataList);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GalleryPhotosSelected) && Intrinsics.areEqual(this.photoDataList, ((GalleryPhotosSelected) other).photoDataList);
            }

            public final List<byte[]> getPhotoDataList() {
                return this.photoDataList;
            }

            public int hashCode() {
                return this.photoDataList.hashCode();
            }

            public String toString() {
                return j$a$$ExternalSyntheticOutline1.m("GalleryPhotosSelected(photoDataList=", CrashDetailKeys.CLOSED_PARENTHESIS, this.photoDataList);
            }
        }

        /* JADX INFO: compiled from: PhotoUploadCapturePresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event$SkipPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event;", "<init>", "()V", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SkipPressed extends Event {
            public static final int $stable = 0;
            public static final SkipPressed INSTANCE = new SkipPressed();

            private SkipPressed() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: PhotoUploadCapturePresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event$TakePhotoPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event;", "<init>", "()V", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class TakePhotoPressed extends Event {
            public static final int $stable = 0;
            public static final TakePhotoPressed INSTANCE = new TakePhotoPressed();

            private TakePhotoPressed() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: PhotoUploadCapturePresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event$UploadPhotoPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event;", "<init>", "()V", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class UploadPhotoPressed extends Event {
            public static final int $stable = 0;
            public static final UploadPhotoPressed INSTANCE = new UploadPhotoPressed();

            private UploadPhotoPressed() {
                super(null);
            }
        }

        private Event() {
        }

        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PhotoUploadCapturePresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "remainingPhotoSlots", "", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoUploadCapturePresenter$Event;", "", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "getRemainingPhotoSlots", "()I", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 0;
        private final Function1<Event, Unit> onEvent;
        private final int remainingPhotoSlots;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(int i2, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.remainingPhotoSlots = i2;
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, int i2, Function1 function1, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = model.remainingPhotoSlots;
            }
            if ((i3 & 2) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(i2, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRemainingPhotoSlots() {
            return this.remainingPhotoSlots;
        }

        public final Function1<Event, Unit> component2() {
            return this.onEvent;
        }

        public final Model copy(int remainingPhotoSlots, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(remainingPhotoSlots, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return this.remainingPhotoSlots == model.remainingPhotoSlots && Intrinsics.areEqual(this.onEvent, model.onEvent);
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public final int getRemainingPhotoSlots() {
            return this.remainingPhotoSlots;
        }

        public int hashCode() {
            return this.onEvent.hashCode() + (Integer.hashCode(this.remainingPhotoSlots) * 31);
        }

        public String toString() {
            return "Model(remainingPhotoSlots=" + this.remainingPhotoSlots + ", onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
