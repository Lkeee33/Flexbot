package com.amazon.rabbitkirchhoff.consumers.rapidclassification.preprocessor;

import com.amazon.geospatial.offline.ItineraryDownloadPriorityKt;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RAPIDTransporterType.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDTransporterType;", "", "index", "", "<init>", "(Ljava/lang/String;II)V", "getIndex", "()I", TakePhotoTaskHandlerContractKt.DEFAULT, ItineraryDownloadPriorityKt.DSP_TRANSPORTER_TYPE, "CSP", "IHS_STORE", "Companion", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RAPIDTransporterType {
    DEFAULT(0),
    DSP(1),
    CSP(2),
    IHS_STORE(3);

    private final int index;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ONEHOT_SIZE = getEntries().size();

    /* JADX INFO: compiled from: RAPIDTransporterType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDTransporterType$Companion;", "", "<init>", "()V", "ONEHOT_SIZE", "", "getONEHOT_SIZE", "()I", "fromString", "Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/preprocessor/RAPIDTransporterType;", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RAPIDTransporterType fromString(String transporterType) {
            RAPIDTransporterType next;
            Intrinsics.checkNotNullParameter(transporterType, "transporterType");
            Iterator<RAPIDTransporterType> it = RAPIDTransporterType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(transporterType, Locale.ROOT, "toUpperCase(...)", next.name()));
            RAPIDTransporterType rAPIDTransporterType = next;
            return rAPIDTransporterType == null ? RAPIDTransporterType.DEFAULT : rAPIDTransporterType;
        }

        public final int getONEHOT_SIZE() {
            return RAPIDTransporterType.ONEHOT_SIZE;
        }
    }

    RAPIDTransporterType(int i2) {
        this.index = i2;
    }

    public static EnumEntries<RAPIDTransporterType> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }
}
