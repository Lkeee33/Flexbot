package com.amazon.rabbit.android.onroad.presentation.feedback.addbusinesshours;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddBusinessHoursInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursCommand;", "", "<init>", "()V", "SaveHours", "UpdateTitle", "Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursCommand$SaveHours;", "Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursCommand$UpdateTitle;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AddBusinessHoursCommand {

    /* JADX INFO: compiled from: AddBusinessHoursInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursCommand$SaveHours;", "Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursCommand;", "result", "Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursResult;", "<init>", "(Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursResult;)V", "getResult", "()Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SaveHours extends AddBusinessHoursCommand {
        private final AddBusinessHoursResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveHours(AddBusinessHoursResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ SaveHours copy$default(SaveHours saveHours, AddBusinessHoursResult addBusinessHoursResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                addBusinessHoursResult = saveHours.result;
            }
            return saveHours.copy(addBusinessHoursResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AddBusinessHoursResult getResult() {
            return this.result;
        }

        public final SaveHours copy(AddBusinessHoursResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new SaveHours(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveHours) && Intrinsics.areEqual(this.result, ((SaveHours) other).result);
        }

        public final AddBusinessHoursResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "SaveHours(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AddBusinessHoursInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursCommand$UpdateTitle;", "Lcom/amazon/rabbit/android/onroad/presentation/feedback/addbusinesshours/AddBusinessHoursCommand;", "title", "", "<init>", "(Ljava/lang/String;)V", "getTitle$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateTitle extends AddBusinessHoursCommand {
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateTitle(String title) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        public static /* synthetic */ UpdateTitle copy$default(UpdateTitle updateTitle, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = updateTitle.title;
            }
            return updateTitle.copy(str);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final UpdateTitle copy(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            return new UpdateTitle(title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateTitle) && Intrinsics.areEqual(this.title, ((UpdateTitle) other).title);
        }

        public final String getTitle$RabbitAndroidOnRoad_release() {
            return this.title;
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UpdateTitle(title=", this.title, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private AddBusinessHoursCommand() {
    }

    public /* synthetic */ AddBusinessHoursCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
