package com.withpersona.sdk2.camera.analyzers;

import kotlin.Metadata;

/* JADX INFO: compiled from: ComposableImageAnalyzer.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/camera/analyzers/AnalysisError;", "Ljava/lang/RuntimeException;", "<init>", "()V", "NoAnalyzerError", "DetectorError", "GooglePlayError", "Lcom/withpersona/sdk2/camera/analyzers/AnalysisError$DetectorError;", "Lcom/withpersona/sdk2/camera/analyzers/AnalysisError$GooglePlayError;", "Lcom/withpersona/sdk2/camera/analyzers/AnalysisError$NoAnalyzerError;", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AnalysisError extends RuntimeException {

    /* JADX INFO: compiled from: ComposableImageAnalyzer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/camera/analyzers/AnalysisError$DetectorError;", "Lcom/withpersona/sdk2/camera/analyzers/AnalysisError;", "<init>", "()V", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DetectorError extends AnalysisError {
        public DetectorError() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: ComposableImageAnalyzer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/camera/analyzers/AnalysisError$GooglePlayError;", "Lcom/withpersona/sdk2/camera/analyzers/AnalysisError;", "<init>", "()V", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GooglePlayError extends AnalysisError {
        public GooglePlayError() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: ComposableImageAnalyzer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/camera/analyzers/AnalysisError$NoAnalyzerError;", "Lcom/withpersona/sdk2/camera/analyzers/AnalysisError;", "<init>", "()V", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NoAnalyzerError extends AnalysisError {
        public NoAnalyzerError() {
            super(0);
        }
    }

    private AnalysisError() {
    }

    public /* synthetic */ AnalysisError(int i2) {
        this();
    }
}
