package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants;

import com.amazon.meridian.tag.MeridianTag;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormProgressStatus.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus;", "", "headerTagType", "Lcom/amazon/meridian/tag/MeridianTag$Type;", "<init>", "(Lcom/amazon/meridian/tag/MeridianTag$Type;)V", "getHeaderTagType", "()Lcom/amazon/meridian/tag/MeridianTag$Type;", "Complete", "InProgress", "Error", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus$Complete;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus$Error;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus$InProgress;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WasteFormProgressStatus {
    private final MeridianTag.Type headerTagType;

    /* JADX INFO: compiled from: WasteFormProgressStatus.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus$Complete;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Complete extends WasteFormProgressStatus {
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(MeridianTag.Type.SUCCESS, null);
        }
    }

    /* JADX INFO: compiled from: WasteFormProgressStatus.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus$Error;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends WasteFormProgressStatus {
        private final String message;

        public Error(String str) {
            super(MeridianTag.Type.ERROR, null);
            this.message = str;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = error.message;
            }
            return error.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Error copy(String message) {
            return new Error(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.message;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Error(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: WasteFormProgressStatus.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus$InProgress;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormProgressStatus;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InProgress extends WasteFormProgressStatus {
        public static final InProgress INSTANCE = new InProgress();

        private InProgress() {
            super(MeridianTag.Type.THEME, null);
        }
    }

    private WasteFormProgressStatus(MeridianTag.Type type) {
        this.headerTagType = type;
    }

    public /* synthetic */ WasteFormProgressStatus(MeridianTag.Type type, DefaultConstructorMarker defaultConstructorMarker) {
        this(type);
    }

    public final MeridianTag.Type getHeaderTagType() {
        return this.headerTagType;
    }
}
