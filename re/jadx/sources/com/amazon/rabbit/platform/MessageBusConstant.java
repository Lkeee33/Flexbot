package com.amazon.rabbit.platform;

import kotlin.Metadata;

/* JADX INFO: compiled from: MessageBusConstant.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005\n\u000b\f\r\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/platform/MessageBusConstant;", "", "<init>", "()V", "MESSAGE_ID", "", "ENCODING", "ATTRIBUTES", "MESSAGE", "PUBLISH_TIMESTAMP", "Attributes", "Payload", "Status", "Retries", "Exceptions", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MessageBusConstant {
    public static final String ATTRIBUTES = "attributes";
    public static final String ENCODING = "encoding";
    public static final MessageBusConstant INSTANCE = new MessageBusConstant();
    public static final String MESSAGE = "message";
    public static final String MESSAGE_ID = "messageId";
    public static final String PUBLISH_TIMESTAMP = "publishTimestamp";

    /* JADX INFO: compiled from: MessageBusConstant.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/platform/MessageBusConstant$Attributes;", "", "<init>", "()V", "CORRELATION_ID", "", "TIMEOUT_LEFT", "STATUS", "SUBMITTED_TIMESTAMP", "DEFAULT_TIMEOUT", "", "MIN_TIMEOUT", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Attributes {
        public static final String CORRELATION_ID = "correlationId";
        public static final long DEFAULT_TIMEOUT = 10000;
        public static final Attributes INSTANCE = new Attributes();
        public static final long MIN_TIMEOUT = 5000;
        public static final String STATUS = "status";
        public static final String SUBMITTED_TIMESTAMP = "submittedTimestamp";
        public static final String TIMEOUT_LEFT = "timeoutLeft";

        private Attributes() {
        }
    }

    /* JADX INFO: compiled from: MessageBusConstant.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/platform/MessageBusConstant$Exceptions;", "", "<init>", "()V", "TIMEOUT_EXCEPTION", "", "NOT_CONNECTED_EXCEPTION", "MAX_RETRIES_EXCEEDED", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Exceptions {
        public static final Exceptions INSTANCE = new Exceptions();
        public static final String MAX_RETRIES_EXCEEDED = "rabbit:MessageBusRequestResponse:MaxRetriesExceededException";
        public static final String NOT_CONNECTED_EXCEPTION = "rabbit:MessageBusRequestResponse:NotConnectedException";
        public static final String TIMEOUT_EXCEPTION = "rabbit:MessageBusRequestResponse:TimeoutException";

        private Exceptions() {
        }
    }

    /* JADX INFO: compiled from: MessageBusConstant.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rabbit/platform/MessageBusConstant$Payload;", "", "<init>", "()V", "Encoding", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Payload {
        public static final Payload INSTANCE = new Payload();

        /* JADX INFO: compiled from: MessageBusConstant.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/platform/MessageBusConstant$Payload$Encoding;", "", "<init>", "()V", "JSON", "", Encoding.BASE64, Encoding.GZIPBASE64, "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Encoding {
            public static final String BASE64 = "BASE64";
            public static final String GZIPBASE64 = "GZIPBASE64";
            public static final Encoding INSTANCE = new Encoding();
            public static final String JSON = "JSON";

            private Encoding() {
            }
        }

        private Payload() {
        }
    }

    /* JADX INFO: compiled from: MessageBusConstant.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/platform/MessageBusConstant$Retries;", "", "<init>", "()V", "MIN_RETRY", "", "MAX_RETRY", "DEFAULT_RETRY", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Retries {
        public static final int DEFAULT_RETRY = 2;
        public static final Retries INSTANCE = new Retries();
        public static final int MAX_RETRY = 4;
        public static final int MIN_RETRY = 0;

        private Retries() {
        }
    }

    /* JADX INFO: compiled from: MessageBusConstant.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/platform/MessageBusConstant$Status;", "", "<init>", "()V", "SUCCESS", "", Status.RETRYABLE_ERROR, "UNRETRYABLE_ERROR", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Status {
        public static final Status INSTANCE = new Status();
        public static final String RETRYABLE_ERROR = "RETRYABLE_ERROR";
        public static final String SUCCESS = "SUCCESS";
        public static final String UNRETRYABLE_ERROR = "UNRETRYABLE_ERROR";

        private Status() {
        }
    }

    private MessageBusConstant() {
    }
}
