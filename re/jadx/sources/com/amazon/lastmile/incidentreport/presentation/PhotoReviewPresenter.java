package com.amazon.lastmile.incidentreport.presentation;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: PhotoReviewPresenter.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0007\bJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Model;", "setPhotoId", "photoId", "", ExifInterface.TAG_MODEL, "Event", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoReviewPresenter extends MoleculePresenter<Unit, Model> {

    /* JADX INFO: compiled from: PhotoReviewPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Event;", "", "<init>", "()V", "BackPressed", "RetakeConfirmed", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Event$BackPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Event$RetakeConfirmed;", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Event {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: PhotoReviewPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Event$BackPressed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class BackPressed extends Event {
            public static final int $stable = 0;
            public static final BackPressed INSTANCE = new BackPressed();

            private BackPressed() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof BackPressed);
            }

            public int hashCode() {
                return 742760745;
            }

            public String toString() {
                return "BackPressed";
            }
        }

        /* JADX INFO: compiled from: PhotoReviewPresenter.kt */
        @StabilityInferred(parameters = 1)
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Event$RetakeConfirmed;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class RetakeConfirmed extends Event {
            public static final int $stable = 0;
            public static final RetakeConfirmed INSTANCE = new RetakeConfirmed();

            private RetakeConfirmed() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof RetakeConfirmed);
            }

            public int hashCode() {
                return 87683123;
            }

            public String toString() {
                return "RetakeConfirmed";
            }
        }

        private Event() {
        }

        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PhotoReviewPresenter.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "photoId", "", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoReviewPresenter$Event;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getPhotoId", "()Ljava/lang/String;", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Model implements BaseModel {
        public static final int $stable = 0;
        private final Function1<Event, Unit> onEvent;
        private final String photoId;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(String photoId, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            this.photoId = photoId;
            this.onEvent = onEvent;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, String str, Function1 function1, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = model.photoId;
            }
            if ((i2 & 2) != 0) {
                function1 = model.onEvent;
            }
            return model.copy(str, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPhotoId() {
            return this.photoId;
        }

        public final Function1<Event, Unit> component2() {
            return this.onEvent;
        }

        public final Model copy(String photoId, Function1<? super Event, Unit> onEvent) {
            Intrinsics.checkNotNullParameter(photoId, "photoId");
            Intrinsics.checkNotNullParameter(onEvent, "onEvent");
            return new Model(photoId, onEvent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.photoId, model.photoId) && Intrinsics.areEqual(this.onEvent, model.onEvent);
        }

        public final Function1<Event, Unit> getOnEvent() {
            return this.onEvent;
        }

        public final String getPhotoId() {
            return this.photoId;
        }

        public int hashCode() {
            return this.onEvent.hashCode() + (this.photoId.hashCode() * 31);
        }

        public String toString() {
            return "Model(photoId=" + this.photoId + ", onEvent=" + this.onEvent + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(Unit unit, Composer composer, int i2);

    void setPhotoId(String photoId);
}
