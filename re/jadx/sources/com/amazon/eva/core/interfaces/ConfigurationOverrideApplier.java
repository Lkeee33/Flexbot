package com.amazon.eva.core.interfaces;

import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ConfigurationOverrides.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\tJ\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier;", "", "applyOverrides", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent;", "overrides", "", "", "Lcom/amazon/eva/core/interfaces/EVAFeatureConfigurationOverrides;", "ApplyEvent", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConfigurationOverrideApplier {

    /* JADX INFO: compiled from: ConfigurationOverrides.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u0082\u0001\u0003\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent;", "", "Terminal", "Applied", "AppliedInMemory", "AppliedOnDisk", "AppliedOnServer", "Error", "NetworkError", "CommonError", "TerminalError", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Applied;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Error;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Terminal;", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ApplyEvent {

        /* JADX INFO: compiled from: ConfigurationOverrides.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Applied;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$AppliedInMemory;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$AppliedOnDisk;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$AppliedOnServer;", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public interface Applied extends ApplyEvent {
        }

        /* JADX INFO: compiled from: ConfigurationOverrides.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$AppliedInMemory;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Applied;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class AppliedInMemory implements Applied {
            public static final AppliedInMemory INSTANCE = new AppliedInMemory();

            private AppliedInMemory() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AppliedInMemory);
            }

            public int hashCode() {
                return -1298854586;
            }

            public String toString() {
                return "AppliedInMemory";
            }
        }

        /* JADX INFO: compiled from: ConfigurationOverrides.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$AppliedOnDisk;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Applied;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class AppliedOnDisk implements Applied {
            public static final AppliedOnDisk INSTANCE = new AppliedOnDisk();

            private AppliedOnDisk() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AppliedOnDisk);
            }

            public int hashCode() {
                return 1068482268;
            }

            public String toString() {
                return "AppliedOnDisk";
            }
        }

        /* JADX INFO: compiled from: ConfigurationOverrides.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010\t\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004¨\u0006\r"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$AppliedOnServer;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Applied;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Terminal;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class AppliedOnServer implements Applied, Terminal {
            public static final AppliedOnServer INSTANCE = new AppliedOnServer();

            private AppliedOnServer() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AppliedOnServer);
            }

            public int hashCode() {
                return 740003010;
            }

            public String toString() {
                return "AppliedOnServer";
            }
        }

        /* JADX INFO: compiled from: ConfigurationOverrides.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$CommonError;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Error;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class CommonError implements Error {
            public static final CommonError INSTANCE = new CommonError();

            private CommonError() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof CommonError);
            }

            public int hashCode() {
                return 1306131328;
            }

            public String toString() {
                return "CommonError";
            }
        }

        /* JADX INFO: compiled from: ConfigurationOverrides.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Error;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$CommonError;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$NetworkError;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$TerminalError;", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public interface Error extends ApplyEvent {
        }

        /* JADX INFO: compiled from: ConfigurationOverrides.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$NetworkError;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Error;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class NetworkError implements Error {
            public static final NetworkError INSTANCE = new NetworkError();

            private NetworkError() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NetworkError);
            }

            public int hashCode() {
                return 2076049463;
            }

            public String toString() {
                return "NetworkError";
            }
        }

        /* JADX INFO: compiled from: ConfigurationOverrides.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Terminal;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$AppliedOnServer;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$TerminalError;", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public interface Terminal extends ApplyEvent {
        }

        /* JADX INFO: compiled from: ConfigurationOverrides.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bHÖ\u0083\u0004J\n\u0010\t\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004¨\u0006\r"}, d2 = {"Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$TerminalError;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Error;", "Lcom/amazon/eva/core/interfaces/ConfigurationOverrideApplier$ApplyEvent$Terminal;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class TerminalError implements Error, Terminal {
            public static final TerminalError INSTANCE = new TerminalError();

            private TerminalError() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof TerminalError);
            }

            public int hashCode() {
                return -194926385;
            }

            public String toString() {
                return "TerminalError";
            }
        }
    }

    Flow<ApplyEvent> applyOverrides(Map<String, EVAFeatureConfigurationOverrides> overrides);
}
