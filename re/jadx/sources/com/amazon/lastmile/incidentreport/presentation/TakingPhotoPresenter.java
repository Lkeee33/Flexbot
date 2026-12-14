package com.amazon.lastmile.incidentreport.presentation;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: TakingPhotoPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Model;", ExifInterface.TAG_MODEL, "Event", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TakingPhotoPresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: TakingPhotoPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event;", "", "<init>", "()V", "TakePhotoPressed", "FlashLightPressed", "PhotoCaptured", "Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event$FlashLightPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event$PhotoCaptured;", "Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event$TakePhotoPressed;", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Event {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: TakingPhotoPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event$FlashLightPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FlashLightPressed extends Event {
            public static final int $stable = 0;
            public static final FlashLightPressed INSTANCE = new FlashLightPressed();

            private FlashLightPressed() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof FlashLightPressed);
            }

            public int hashCode() {
                return -1173574842;
            }

            public String toString() {
                return "FlashLightPressed";
            }
        }

        /* JADX INFO: compiled from: TakingPhotoPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event$PhotoCaptured;", "Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event;", "photoData", "", "<init>", "([B)V", "getPhotoData", "()[B", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PhotoCaptured extends Event {
            public static final int $stable = 8;
            private final byte[] photoData;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PhotoCaptured(byte[] photoData) {
                super(null);
                Intrinsics.checkNotNullParameter(photoData, "photoData");
                this.photoData = photoData;
            }

            public static /* synthetic */ PhotoCaptured copy$default(PhotoCaptured photoCaptured, byte[] bArr, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    bArr = photoCaptured.photoData;
                }
                return photoCaptured.copy(bArr);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final byte[] getPhotoData() {
                return this.photoData;
            }

            public final PhotoCaptured copy(byte[] photoData) {
                Intrinsics.checkNotNullParameter(photoData, "photoData");
                return new PhotoCaptured(photoData);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PhotoCaptured) && Intrinsics.areEqual(this.photoData, ((PhotoCaptured) other).photoData);
            }

            public final byte[] getPhotoData() {
                return this.photoData;
            }

            public int hashCode() {
                return Arrays.hashCode(this.photoData);
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PhotoCaptured(photoData=", Arrays.toString(this.photoData), CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: TakingPhotoPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event$TakePhotoPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class TakePhotoPressed extends Event {
            public static final int $stable = 0;
            public static final TakePhotoPressed INSTANCE = new TakePhotoPressed();

            private TakePhotoPressed() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TakePhotoPressed);
            }

            public int hashCode() {
                return 1020768621;
            }

            public String toString() {
                return "TakePhotoPressed";
            }
        }

        private Event() {
        }

        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: TakingPhotoPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/TakingPhotoPresenter$Event;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 0;
        private final Function1<Event, Unit> onEvent;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(function1);
        }

        public final Function1<Event, Unit> component1() {
            return this.onEvent;
        }

        public final Model copy(Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Model) && Intrinsics.areEqual(this.onEvent, ((Model) other).onEvent);
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public int hashCode() {
            return this.onEvent.hashCode();
        }

        public String toString() {
            return "Model(onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);
}
