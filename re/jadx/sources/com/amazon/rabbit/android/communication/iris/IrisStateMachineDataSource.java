package com.amazon.rabbit.android.communication.iris;

import a.Q$$ExternalSyntheticOutline0;
import android.content.Context;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.communication.iris.raus.IrisRausMigrationGate;
import com.amazon.rabbit.android.communication.iris.utils.IrisMetrics;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.raus.RabbitAsset;
import com.amazon.rabbit.android.raus.RausRepository;
import com.amazon.rabbit.android.raus.RausRepositoryProvider;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IrisStateMachineDataSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0010\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0002\b\u0012J\"\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\"\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/IrisStateMachineDataSource;", "", "context", "Landroid/content/Context;", "rausRepositoryProvider", "Lcom/amazon/rabbit/android/raus/RausRepositoryProvider;", "rausMigrationGate", "Lcom/amazon/rabbit/android/communication/iris/raus/IrisRausMigrationGate;", "metrics", "Lcom/amazon/rabbit/android/communication/iris/utils/IrisMetrics;", "<init>", "(Landroid/content/Context;Lcom/amazon/rabbit/android/raus/RausRepositoryProvider;Lcom/amazon/rabbit/android/communication/iris/raus/IrisRausMigrationGate;Lcom/amazon/rabbit/android/communication/iris/utils/IrisMetrics;)V", "stateMachineAssetNames", "", "Lcom/amazon/rabbit/android/communication/iris/IrisStateMachineDataSource$StateMachineBundle;", "getSyncData", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "getSyncData$RabbitFeedback_Android_release", "getStream", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "fileName", "getStreamDefault", "getStreamRaus", "stateMachineStreamName", "Companion", "StateMachineBundle", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class IrisStateMachineDataSource {
    public static final String CAPTURE_MEDIA_ASPECTS = "CaptureMediaAspects";
    public static final String CAPTURE_MEDIA_STATE_MACHINE_NAME = "CaptureMedia";
    public static final String HEADLESS_FEEDBACK_STATE_MACHINE_NAME = "HeadlessFeedback";
    public static final String INPUT_FEEDBACK_ASPECTS = "InputFeedbackAspects";
    public static final String INPUT_FEEDBACK_STATE_MACHINE_NAME = "InputFeedback";
    public static final String INPUT_FEEDBACK_STATE_MACHINE_V2_NAME = "InputFeedbackV2";
    public static final String IRIS_ASPECTS = "IrisStateMachineAspects";
    public static final String IRIS_ASPECTS_RAUS_ID = "IrisStateMachineAspects";
    public static final String IRIS_SM_RAUS_ID = "IrisStateMachine";
    public static final String IRIS_STATE_MACHINE_NAME = "IrisStateMachine";
    public static final String PRESENT_CONFIRMATION_ASPECTS = "PresentConfirmationAspects";
    public static final String PRESENT_CONFIRMATION_STATE_MACHINE_NAME = "PresentConfirmation";
    public static final String PUBLISH_FEEDBACK_STATE_MACHINE_NAME = "PublishFeedback";
    public static final String UPLOAD_MEDIA_ASPECTS = "UploadMediaAspects";
    public static final String UPLOAD_MEDIA_STATE_MACHINE_NAME = "UploadMedia";
    private static final Map<String, StateMachineBundle> rausBundles;
    private final Context context;
    private final IrisMetrics metrics;
    private final IrisRausMigrationGate rausMigrationGate;
    private final RausRepositoryProvider rausRepositoryProvider;
    private final List<StateMachineBundle> stateMachineAssetNames;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String CAPTURE_MEDIA_SM_RAUS_ID = "CaptureMediaStateMachine";
    public static final String CAPTURE_MEDIA_ASPECTS_RAUS_ID = "CaptureMediaStateMachineAspects";
    public static final String UPLOAD_MEDIA_SM_RAUS_ID = "UploadMediaStateMachine";
    public static final String UPLOAD_MEDIA_ASPECTS_RAUS_ID = "UploadMediaStateMachineAspects";
    public static final String INPUT_FEEDBACK_SM_RAUS_ID = "InputFeedbackStateMachine";
    public static final String INPUT_FEEDBACK_ASPECTS_RAUS_ID = "InputFeedbackStateMachineAspects";
    public static final String PRESENT_CONFIRMATION_SM_RAUS_ID = "PresentConfirmationStateMachine";
    public static final String PRESENT_CONFIRMATION_ASPECTS_RAUS_ID = "PresentConfirmationStateMachineAspects";
    public static final String HEADLESS_FEEDBACK_SM_RAUS_ID = "HeadlessFeedbackStateMachine";
    public static final String PUBLISH_FEEDBACK_SM_RAUS_ID = "PublishFeedbackStateMachine";
    private static final List<String> RAUS_ASSET_ID_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{CAPTURE_MEDIA_SM_RAUS_ID, CAPTURE_MEDIA_ASPECTS_RAUS_ID, UPLOAD_MEDIA_SM_RAUS_ID, UPLOAD_MEDIA_ASPECTS_RAUS_ID, "IrisStateMachine", "IrisStateMachineAspects", INPUT_FEEDBACK_SM_RAUS_ID, INPUT_FEEDBACK_ASPECTS_RAUS_ID, PRESENT_CONFIRMATION_SM_RAUS_ID, PRESENT_CONFIRMATION_ASPECTS_RAUS_ID, HEADLESS_FEEDBACK_SM_RAUS_ID, PUBLISH_FEEDBACK_SM_RAUS_ID});

    /* JADX INFO: compiled from: IrisStateMachineDataSource.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$0#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/IrisStateMachineDataSource$Companion;", "", "<init>", "()V", "CAPTURE_MEDIA_SM_RAUS_ID", "", "CAPTURE_MEDIA_ASPECTS_RAUS_ID", "UPLOAD_MEDIA_SM_RAUS_ID", "UPLOAD_MEDIA_ASPECTS_RAUS_ID", "IRIS_SM_RAUS_ID", "IRIS_ASPECTS_RAUS_ID", "INPUT_FEEDBACK_SM_RAUS_ID", "INPUT_FEEDBACK_ASPECTS_RAUS_ID", "PRESENT_CONFIRMATION_SM_RAUS_ID", "PRESENT_CONFIRMATION_ASPECTS_RAUS_ID", "HEADLESS_FEEDBACK_SM_RAUS_ID", "PUBLISH_FEEDBACK_SM_RAUS_ID", "RAUS_ASSET_ID_LIST", "", "getRAUS_ASSET_ID_LIST", "()Ljava/util/List;", "CAPTURE_MEDIA_STATE_MACHINE_NAME", "CAPTURE_MEDIA_ASPECTS", "UPLOAD_MEDIA_STATE_MACHINE_NAME", "UPLOAD_MEDIA_ASPECTS", "IRIS_STATE_MACHINE_NAME", "IRIS_ASPECTS", "INPUT_FEEDBACK_STATE_MACHINE_NAME", "INPUT_FEEDBACK_STATE_MACHINE_V2_NAME", "INPUT_FEEDBACK_ASPECTS", "PRESENT_CONFIRMATION_STATE_MACHINE_NAME", "PRESENT_CONFIRMATION_ASPECTS", "HEADLESS_FEEDBACK_STATE_MACHINE_NAME", "PUBLISH_FEEDBACK_STATE_MACHINE_NAME", "rausBundles", "", "Lcom/amazon/rabbit/android/communication/iris/IrisStateMachineDataSource$StateMachineBundle;", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<String> getRAUS_ASSET_ID_LIST() {
            return IrisStateMachineDataSource.RAUS_ASSET_ID_LIST;
        }
    }

    /* JADX INFO: compiled from: IrisStateMachineDataSource.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/IrisStateMachineDataSource$StateMachineBundle;", "", "stateMachineId", "", "aspectDocumentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStateMachineId", "()Ljava/lang/String;", "getAspectDocumentId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StateMachineBundle {
        private final String aspectDocumentId;
        private final String stateMachineId;

        public StateMachineBundle(String stateMachineId, String str) {
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            this.stateMachineId = stateMachineId;
            this.aspectDocumentId = str;
        }

        public /* synthetic */ StateMachineBundle(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : str2);
        }

        public static /* synthetic */ StateMachineBundle copy$default(StateMachineBundle stateMachineBundle, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stateMachineBundle.stateMachineId;
            }
            if ((i2 & 2) != 0) {
                str2 = stateMachineBundle.aspectDocumentId;
            }
            return stateMachineBundle.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateMachineId() {
            return this.stateMachineId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAspectDocumentId() {
            return this.aspectDocumentId;
        }

        public final StateMachineBundle copy(String stateMachineId, String aspectDocumentId) {
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            return new StateMachineBundle(stateMachineId, aspectDocumentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StateMachineBundle)) {
                return false;
            }
            StateMachineBundle stateMachineBundle = (StateMachineBundle) other;
            return Intrinsics.areEqual(this.stateMachineId, stateMachineBundle.stateMachineId) && Intrinsics.areEqual(this.aspectDocumentId, stateMachineBundle.aspectDocumentId);
        }

        public final String getAspectDocumentId() {
            return this.aspectDocumentId;
        }

        public final String getStateMachineId() {
            return this.stateMachineId;
        }

        public int hashCode() {
            int iHashCode = this.stateMachineId.hashCode() * 31;
            String str = this.aspectDocumentId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("StateMachineBundle(stateMachineId=", this.stateMachineId, ", aspectDocumentId=", this.aspectDocumentId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i2 = 2;
        rausBundles = MapsKt__MapsKt.mapOf(TuplesKt.to("CaptureMedia", new StateMachineBundle(CAPTURE_MEDIA_SM_RAUS_ID, CAPTURE_MEDIA_ASPECTS_RAUS_ID)), TuplesKt.to("UploadMedia", new StateMachineBundle(UPLOAD_MEDIA_SM_RAUS_ID, UPLOAD_MEDIA_ASPECTS_RAUS_ID)), TuplesKt.to("IrisStateMachine", new StateMachineBundle("IrisStateMachine", "IrisStateMachineAspects")), TuplesKt.to(INPUT_FEEDBACK_STATE_MACHINE_NAME, new StateMachineBundle(INPUT_FEEDBACK_SM_RAUS_ID, INPUT_FEEDBACK_ASPECTS_RAUS_ID)), TuplesKt.to(PRESENT_CONFIRMATION_STATE_MACHINE_NAME, new StateMachineBundle(PRESENT_CONFIRMATION_SM_RAUS_ID, PRESENT_CONFIRMATION_ASPECTS_RAUS_ID)), TuplesKt.to(HEADLESS_FEEDBACK_STATE_MACHINE_NAME, new StateMachineBundle(HEADLESS_FEEDBACK_SM_RAUS_ID, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0)), TuplesKt.to(PUBLISH_FEEDBACK_STATE_MACHINE_NAME, new StateMachineBundle(PUBLISH_FEEDBACK_SM_RAUS_ID, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IrisStateMachineDataSource(Context context, RausRepositoryProvider rausRepositoryProvider, IrisRausMigrationGate rausMigrationGate, IrisMetrics metrics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rausRepositoryProvider, "rausRepositoryProvider");
        Intrinsics.checkNotNullParameter(rausMigrationGate, "rausMigrationGate");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.context = context;
        this.rausRepositoryProvider = rausRepositoryProvider;
        this.rausMigrationGate = rausMigrationGate;
        this.metrics = metrics;
        int i2 = 2;
        this.stateMachineAssetNames = CollectionsKt__CollectionsKt.listOf((Object[]) new StateMachineBundle[]{new StateMachineBundle("CaptureMedia", CAPTURE_MEDIA_ASPECTS), new StateMachineBundle("UploadMedia", UPLOAD_MEDIA_ASPECTS), new StateMachineBundle("IrisStateMachine", "IrisStateMachineAspects"), new StateMachineBundle(INPUT_FEEDBACK_STATE_MACHINE_NAME, INPUT_FEEDBACK_ASPECTS), new StateMachineBundle(PRESENT_CONFIRMATION_STATE_MACHINE_NAME, PRESENT_CONFIRMATION_ASPECTS), new StateMachineBundle(HEADLESS_FEEDBACK_STATE_MACHINE_NAME, null, i2, 0 == true ? 1 : 0), new StateMachineBundle(PUBLISH_FEEDBACK_STATE_MACHINE_NAME, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] getStream(Context context, String stateMachineName, String fileName) {
        return this.rausMigrationGate.isEnabled() ? getStreamRaus(context, stateMachineName, fileName) : getStreamDefault(context, stateMachineName, fileName);
    }

    private final byte[] getStreamDefault(Context context, String stateMachineName, String fileName) {
        if (Intrinsics.areEqual(stateMachineName, INPUT_FEEDBACK_STATE_MACHINE_NAME)) {
            stateMachineName = INPUT_FEEDBACK_STATE_MACHINE_V2_NAME;
        }
        try {
            InputStream inputStreamOpen = context.getAssets().open("statemachines/" + stateMachineName + "/" + fileName + ".json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            return ByteStreamsKt.readBytes(inputStreamOpen);
        } catch (Throwable th) {
            RLog.e("IrisStateMachineDataSource", Camera2CameraImpl$$ExternalSyntheticOutline1.m("Failed to fetch statemachines/", stateMachineName, "/", fileName), th);
            return null;
        }
    }

    private final byte[] getStreamRaus(Context context, String stateMachineName, String stateMachineStreamName) {
        String aspectDocumentId;
        byte[] bytes = null;
        try {
            StateMachineBundle stateMachineBundle = rausBundles.get(stateMachineName);
            if (stateMachineBundle != null) {
                RausRepository rausRepository = this.rausRepositoryProvider.getRausRepository(Constants.RAUS_REPOSITORY_NAME);
                if (Intrinsics.areEqual(stateMachineStreamName, "statemachine")) {
                    aspectDocumentId = stateMachineBundle.getStateMachineId();
                } else if (!Intrinsics.areEqual(stateMachineStreamName, "aspects") || (aspectDocumentId = stateMachineBundle.getAspectDocumentId()) == null) {
                    aspectDocumentId = "";
                }
                RabbitAsset rabbitAsset = rausRepository.get(aspectDocumentId, 2);
                if (rabbitAsset != null) {
                    File file = new File(rabbitAsset.getAsset());
                    if (file.isFile() && file.canRead() && (bytes = FilesKt__FileReadWriteKt.readBytes(file)) != null) {
                        this.metrics.recordIrisLoadedFromRausEvent(true);
                    }
                }
            }
        } catch (Throwable th) {
            RLog.e("IrisStateMachineDataSource", Q$$ExternalSyntheticOutline0.m("Failed to fetch statemachines/", stateMachineName, "/", stateMachineStreamName, " from RAUS"), th);
        }
        if (bytes != null) {
            return bytes;
        }
        this.metrics.recordIrisLoadedFromRausEvent(false);
        return getStreamDefault(context, stateMachineName, stateMachineStreamName);
    }

    public final Iterator<StateMachineDataSource> getSyncData$RabbitFeedback_Android_release() {
        return new IrisStateMachineDataSource$getSyncData$1(this);
    }
}
