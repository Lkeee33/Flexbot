package com.amazon.rabbitkirchhoff.consumers.rapidclassification;

import kotlin.Metadata;

/* JADX INFO: compiled from: RAPIDConstants.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbitkirchhoff/consumers/rapidclassification/RAPIDConstants;", "", "<init>", "()V", "TOTAL_WINDOW_LENGTH", "", "MAX_INFERENCE_DELAY_SECONDS", "TOTAL_BUFFER_LENGTH", "EVENT_HISTORY_BUFFER_SIZE", "NUM_GPS_FEATURES", "NUM_GNSS_FEATURES", "NUM_IMU_FEATURES", "NUM_BAROMETER_FEATURES", "NUM_LIGHT_FEATURES", "NUM_EVENT_FEATURES", "CONTEXT_ONEHOT_DIM", "NUM_ACTIVITY_TYPES", "NONREALTIME_EMBEDDINGS_VECTOR_SIZE", "REALTIME_DERIVED_FEATURES_SIZE", "PROBABILITY_VECTOR_SIZE", "LastMileOnboardSensorML-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RAPIDConstants {
    public static final int CONTEXT_ONEHOT_DIM = 8;
    public static final int EVENT_HISTORY_BUFFER_SIZE = 276;
    public static final RAPIDConstants INSTANCE = new RAPIDConstants();
    public static final int MAX_INFERENCE_DELAY_SECONDS = 5;
    public static final int NONREALTIME_EMBEDDINGS_VECTOR_SIZE = 128;
    public static final int NUM_ACTIVITY_TYPES = 4;
    public static final int NUM_BAROMETER_FEATURES = 13;
    public static final int NUM_EVENT_FEATURES = 14;
    public static final int NUM_GNSS_FEATURES = 56;
    public static final int NUM_GPS_FEATURES = 26;
    public static final int NUM_IMU_FEATURES = 12;
    public static final int NUM_LIGHT_FEATURES = 8;
    public static final int PROBABILITY_VECTOR_SIZE = 4;
    public static final int REALTIME_DERIVED_FEATURES_SIZE = 4;
    public static final int TOTAL_BUFFER_LENGTH = 275;
    public static final int TOTAL_WINDOW_LENGTH = 270;

    private RAPIDConstants() {
    }
}
