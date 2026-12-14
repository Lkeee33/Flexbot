package com.amazon.geostudio.sdk.bridge;

import com.amazon.rabbit.platform.metrics.StateEventScope;
import kotlin.Metadata;

/* JADX INFO: compiled from: Actions.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n"}, d2 = {"Lcom/amazon/geostudio/sdk/bridge/Actions;", "", "<init>", "()V", "Bridge", "Network", StateEventScope.eventScopeName, "Lifecycle", "Media", "Metrics", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Actions {
    public static final Actions INSTANCE = new Actions();

    /* JADX INFO: compiled from: Actions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/geostudio/sdk/bridge/Actions$Bridge;", "", "<init>", "()V", "MOUNT", "", "UNMOUNT", "PING", "LOG", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Bridge {
        public static final Bridge INSTANCE = new Bridge();
        public static final String LOG = "BRIDGE.LOG";
        public static final String MOUNT = "BRIDGE.MOUNT";
        public static final String PING = "BRIDGE.PING";
        public static final String UNMOUNT = "BRIDGE.UNMOUNT";

        private Bridge() {
        }
    }

    /* JADX INFO: compiled from: Actions.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/geostudio/sdk/bridge/Actions$Lifecycle;", "", "<init>", "()V", "TERMINATE", "", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Lifecycle {
        public static final Lifecycle INSTANCE = new Lifecycle();
        public static final String TERMINATE = "LIFECYCLE.TERMINATE";

        private Lifecycle() {
        }
    }

    /* JADX INFO: compiled from: Actions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/geostudio/sdk/bridge/Actions$Media;", "", "<init>", "()V", "PERSIST", "", "UPLOAD", "STATUS", "LIST", "DISCARD", "CHANGED", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Media {
        public static final String CHANGED = "MEDIA.CHANGED";
        public static final String DISCARD = "MEDIA.DISCARD";
        public static final Media INSTANCE = new Media();
        public static final String LIST = "MEDIA.LIST";
        public static final String PERSIST = "MEDIA.PERSIST";
        public static final String STATUS = "MEDIA.STATUS";
        public static final String UPLOAD = "MEDIA.UPLOAD";

        private Media() {
        }
    }

    /* JADX INFO: compiled from: Actions.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/geostudio/sdk/bridge/Actions$Metrics;", "", "<init>", "()V", "PUBLISH", "", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Metrics {
        public static final Metrics INSTANCE = new Metrics();
        public static final String PUBLISH = "METRICS.PUBLISH";

        private Metrics() {
        }
    }

    /* JADX INFO: compiled from: Actions.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/geostudio/sdk/bridge/Actions$Network;", "", "<init>", "()V", "FETCH", "", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Network {
        public static final String FETCH = "NETWORK.FETCH";
        public static final Network INSTANCE = new Network();

        private Network() {
        }
    }

    /* JADX INFO: compiled from: Actions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/geostudio/sdk/bridge/Actions$State;", "", "<init>", "()V", "HYDRATE", "", "COMMIT", "PATCH", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class State {
        public static final String COMMIT = "STATE.COMMIT";
        public static final String HYDRATE = "STATE.HYDRATE";
        public static final State INSTANCE = new State();
        public static final String PATCH = "STATE.PATCH";

        private State() {
        }
    }

    private Actions() {
    }
}
