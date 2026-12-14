package com.bugsnag.android;

import com.amazon.rabbit.android.presentation.CheckInStateMachineStates;
import java.util.Map;

/* JADX INFO: compiled from: StateEvent.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0015\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0015\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-¨\u0006."}, d2 = {"Lcom/bugsnag/android/StateEvent;", "", "<init>", "()V", "AddBreadcrumb", "AddFeatureFlag", "AddMetadata", "ClearFeatureFlag", "ClearFeatureFlags", "ClearMetadataSection", "ClearMetadataValue", "DeliverPending", "Install", "NotifyHandled", "NotifyUnhandled", "PauseSession", CheckInStateMachineStates.START_SESSION, "SynchronizeState", "UpdateContext", "UpdateGroupingDiscriminator", "UpdateInForeground", "UpdateIsLaunching", "UpdateMemoryTrimEvent", "UpdateOrientation", "UpdateUser", "Lcom/bugsnag/android/StateEvent$AddBreadcrumb;", "Lcom/bugsnag/android/StateEvent$AddFeatureFlag;", "Lcom/bugsnag/android/StateEvent$AddMetadata;", "Lcom/bugsnag/android/StateEvent$ClearFeatureFlag;", "Lcom/bugsnag/android/StateEvent$ClearFeatureFlags;", "Lcom/bugsnag/android/StateEvent$ClearMetadataSection;", "Lcom/bugsnag/android/StateEvent$ClearMetadataValue;", "Lcom/bugsnag/android/StateEvent$DeliverPending;", "Lcom/bugsnag/android/StateEvent$Install;", "Lcom/bugsnag/android/StateEvent$NotifyHandled;", "Lcom/bugsnag/android/StateEvent$NotifyUnhandled;", "Lcom/bugsnag/android/StateEvent$PauseSession;", "Lcom/bugsnag/android/StateEvent$StartSession;", "Lcom/bugsnag/android/StateEvent$SynchronizeState;", "Lcom/bugsnag/android/StateEvent$UpdateContext;", "Lcom/bugsnag/android/StateEvent$UpdateGroupingDiscriminator;", "Lcom/bugsnag/android/StateEvent$UpdateInForeground;", "Lcom/bugsnag/android/StateEvent$UpdateIsLaunching;", "Lcom/bugsnag/android/StateEvent$UpdateMemoryTrimEvent;", "Lcom/bugsnag/android/StateEvent$UpdateOrientation;", "Lcom/bugsnag/android/StateEvent$UpdateUser;", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class StateEvent {

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class AddBreadcrumb extends StateEvent {
        public final String message;
        public final Map<String, Object> metadata;
        public final String timestamp;
        public final BreadcrumbType type;

        public AddBreadcrumb(String str, BreadcrumbType breadcrumbType, String str2, Map<String, Object> map) {
            super(0);
            this.message = str;
            this.type = breadcrumbType;
            this.timestamp = str2;
            this.metadata = map;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class AddFeatureFlag extends StateEvent {
        public final String name;
        public final String variant;

        public AddFeatureFlag(String str, String str2) {
            super(0);
            this.name = str;
            this.variant = str2;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class AddMetadata extends StateEvent {
        public final String key;
        public final String section;
        public final Object value;

        public AddMetadata(Object obj, String str, String str2) {
            super(0);
            this.section = str;
            this.key = str2;
            this.value = obj;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class ClearFeatureFlag extends StateEvent {
        public final String name;

        public ClearFeatureFlag(String str) {
            super(0);
            this.name = str;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/StateEvent$ClearFeatureFlags;", "Lcom/bugsnag/android/StateEvent;", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ClearFeatureFlags extends StateEvent {
        public static final ClearFeatureFlags INSTANCE = new ClearFeatureFlags();

        private ClearFeatureFlags() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class ClearMetadataSection extends StateEvent {
        public final String section;

        public ClearMetadataSection(String str) {
            super(0);
            this.section = str;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class ClearMetadataValue extends StateEvent {
        public final String key;
        public final String section;

        public ClearMetadataValue(String str, String str2) {
            super(0);
            this.section = str;
            this.key = str2;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/StateEvent$DeliverPending;", "Lcom/bugsnag/android/StateEvent;", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class DeliverPending extends StateEvent {
        public static final DeliverPending INSTANCE = new DeliverPending();

        private DeliverPending() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class Install extends StateEvent {
        public final String apiKey;
        public final boolean autoDetectNdkCrashes;
        public final int consecutiveLaunchCrashes;
        public final String lastRunInfoPath;
        public final int maxBreadcrumbs;
        public final ThreadSendPolicy sendThreads;

        public Install(String str, boolean z2, String str2, int i2, ThreadSendPolicy threadSendPolicy, int i3) {
            super(0);
            this.apiKey = str;
            this.autoDetectNdkCrashes = z2;
            this.lastRunInfoPath = str2;
            this.consecutiveLaunchCrashes = i2;
            this.sendThreads = threadSendPolicy;
            this.maxBreadcrumbs = i3;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/StateEvent$NotifyHandled;", "Lcom/bugsnag/android/StateEvent;", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class NotifyHandled extends StateEvent {
        public static final NotifyHandled INSTANCE = new NotifyHandled();

        private NotifyHandled() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/StateEvent$NotifyUnhandled;", "Lcom/bugsnag/android/StateEvent;", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class NotifyUnhandled extends StateEvent {
        public static final NotifyUnhandled INSTANCE = new NotifyUnhandled();

        private NotifyUnhandled() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/StateEvent$PauseSession;", "Lcom/bugsnag/android/StateEvent;", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PauseSession extends StateEvent {
        public static final PauseSession INSTANCE = new PauseSession();

        private PauseSession() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class StartSession extends StateEvent {
        public final int handledCount;
        public final String id;
        public final String startedAt;
        public final int unhandledCount;

        public StartSession(String str, String str2, int i2, int i3) {
            super(0);
            this.id = str;
            this.startedAt = str2;
            this.handledCount = i2;
            this.unhandledCount = i3;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bugsnag/android/StateEvent$SynchronizeState;", "Lcom/bugsnag/android/StateEvent;", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class SynchronizeState extends StateEvent {
        public static final SynchronizeState INSTANCE = new SynchronizeState();

        private SynchronizeState() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class UpdateContext extends StateEvent {
        public final String context;

        public UpdateContext(String str) {
            super(0);
            this.context = str;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class UpdateGroupingDiscriminator extends StateEvent {
        public final String groupingDiscriminator;

        public UpdateGroupingDiscriminator(String str) {
            super(0);
            this.groupingDiscriminator = str;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class UpdateInForeground extends StateEvent {
        public final String contextActivity;
        public final boolean inForeground;

        public UpdateInForeground(boolean z2, String str) {
            super(0);
            this.inForeground = z2;
            this.contextActivity = str;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class UpdateIsLaunching extends StateEvent {
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class UpdateMemoryTrimEvent extends StateEvent {
        public final boolean isLowMemory;
        public final String memoryTrimLevelDescription;

        public UpdateMemoryTrimEvent(boolean z2, String str) {
            super(0);
            this.isLowMemory = z2;
            this.memoryTrimLevelDescription = str;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class UpdateOrientation extends StateEvent {
        public final String orientation;

        public UpdateOrientation(String str) {
            super(0);
            this.orientation = str;
        }
    }

    /* JADX INFO: compiled from: StateEvent.kt */
    public static final class UpdateUser extends StateEvent {
        public final User user;

        public UpdateUser(User user) {
            super(0);
            this.user = user;
        }
    }

    private StateEvent() {
    }

    public /* synthetic */ StateEvent(int i2) {
        this();
    }
}
