package com.amazon.rabbitmessagebroker;

import android.os.SystemClock;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import com.amazonaws.mobileconnectors.iot.AWSIotMqttClientStatusCallback;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes17.dex */
public class MessageBrokerEventEmitter {
    static final String CONNECT_KIND_ALREADY_CONNECTED = "already_connected";
    static final String CONNECT_KIND_NEW_CONNECTION = "new_connection";
    private final String clientInstanceUuid;
    private volatile long connectedAtMillis;
    private final IRabbitEventClient eventClient;
    private List<String> eventEmissionWhitelist;
    private String status;

    public MessageBrokerEventEmitter(IRabbitEventClient iRabbitEventClient, String str) {
        this.eventClient = iRabbitEventClient;
        this.clientInstanceUuid = str;
    }

    public MessageBusEvent createAppCalledConnectEvent() {
        return createTimedEvent(EventNames.APP_CALLED_MESSAGE_BROKER_CONNECT);
    }

    public MessageBusEvent createAppCalledSubscribeEvent() {
        return createTimedEvent(EventNames.APP_CALLED_MESSAGEBROKER_SUBSCRIBE);
    }

    public MessageBusEvent createAppPublishedMessageEvent() {
        return createTimedEvent(EventNames.APP_PUBLISHED_MESSAGE);
    }

    public MessageBusEvent createAppReceivedMessageEvent() {
        return createTimedEvent(EventNames.APP_RECEIVED_MESSAGE);
    }

    public MessageBusEvent createBrokerDownloadedMessagePayload() {
        return createTimedEvent(EventNames.MESSAGEBROKER_DOWNLOADED_LARGE_MESSAGE);
    }

    public MessageBusEvent createBrokerEnqueueLargeMessage() {
        MessageBusEvent messageBusEventCreateTimedEvent = createTimedEvent(EventNames.MESSAGEBROKER_ENQUEUED_MESSAGE);
        messageBusEventCreateTimedEvent.addAttribute(EventAttributes.SERVICE_NAME, "inboundLargeMessageQueue");
        return messageBusEventCreateTimedEvent;
    }

    public MessageBusEvent createBrokerUploadedMessagePayload() {
        return createTimedEvent(EventNames.MESSAGEBROKER_UPLOADED_LARGE_MESSAGE);
    }

    public MessageBusEvent createConnectionStatusChangedEvent() {
        return new MessageBusEvent(EventNames.MESSAGE_BROKER_CONNECTION_STATUS_CHANGED);
    }

    public MessageBusEvent createTimedEvent(EventNames eventNames) {
        MessageBusEvent messageBusEvent = new MessageBusEvent(eventNames);
        messageBusEvent.startUptimeTimer(EventMetrics.DURATION);
        messageBusEvent.startRealtimeTimer(EventMetrics.WAIT_DURATION);
        return messageBusEvent;
    }

    public void emitAlreadyConnected() {
        MessageBusEvent messageBusEventCreateAppCalledConnectEvent = createAppCalledConnectEvent();
        messageBusEventCreateAppCalledConnectEvent.addAttribute(EventAttributes.METHOD_TYPE, CONNECT_KIND_ALREADY_CONNECTED);
        messageBusEventCreateAppCalledConnectEvent.addMetric(EventMetrics.SUCCESS, 1);
        emitEvent(messageBusEventCreateAppCalledConnectEvent);
    }

    public void emitDisconnectEvent(List<String> list, UUID uuid) {
        EventNames eventNames = EventNames.APP_CALLED_MESSAGE_BROKER_DISCONNECT;
        if (list.contains(eventNames.toString())) {
            this.eventClient.record(this.eventClient.create(eventNames).addAttribute(EventAttributes.SENTINEL_UUID, uuid.toString()));
        }
    }

    public void emitEvent(MessageBusEvent messageBusEvent) {
        messageBusEvent.incrementMetric(EventMetrics.EVENT_COUNT, 1);
        messageBusEvent.stopTimers();
        List<String> list = this.eventEmissionWhitelist;
        if (list == null || list.contains(messageBusEvent.eventType.toString())) {
            IRabbitEvent iRabbitEventCreate = this.eventClient.create(messageBusEvent.eventType);
            iRabbitEventCreate.addAttributes(messageBusEvent.getAttributes());
            iRabbitEventCreate.addMetrics(messageBusEvent.getMetrics());
            String str = this.status;
            if (str != null) {
                iRabbitEventCreate.addAttribute(EventAttributes.STATUS, str);
            }
            iRabbitEventCreate.addAttribute(EventAttributes.SENTINEL_UUID, this.clientInstanceUuid);
            this.eventClient.record(iRabbitEventCreate);
        }
    }

    public void emitWithFailure(MessageBusEvent messageBusEvent, String str) {
        messageBusEvent.addAttribute(EventAttributes.FAILURE_REASON, str);
        messageBusEvent.addMetric(EventMetrics.SUCCESS, 0);
        emitEvent(messageBusEvent);
    }

    public void emitWithFailure(MessageBusEvent messageBusEvent, Throwable th) {
        ExceptionEventHelper.addFailureAndExceptionAttributes(th, messageBusEvent);
        emitEvent(messageBusEvent);
    }

    public void emitWithSuccess(MessageBusEvent messageBusEvent) {
        messageBusEvent.addMetric(EventMetrics.SUCCESS, 1);
        emitEvent(messageBusEvent);
    }

    public void onConnected() {
        onConnected(false, 0);
    }

    public void onConnected(boolean z2, int i2) {
        this.status = "Connected";
        this.connectedAtMillis = SystemClock.elapsedRealtime();
        MessageBusEvent messageBusEvent = new MessageBusEvent(EventNames.MESSAGE_BROKER_CONNECTION_STATUS_CHANGED);
        messageBusEvent.addAttribute(EventAttributes.STATUS, "Connected");
        messageBusEvent.addAttribute(EventAttributes.SUBSTATUS, Boolean.toString(z2));
        messageBusEvent.addMetric(EventMetrics.RETRY_COUNT, Integer.valueOf(i2));
        emitEvent(messageBusEvent);
    }

    public void onConnectionLost(Throwable th) {
        this.status = "Disconnected";
        MessageBusEvent messageBusEvent = new MessageBusEvent(EventNames.MESSAGE_BROKER_CONNECTION_STATUS_CHANGED);
        messageBusEvent.addAttribute(EventAttributes.STATUS, "Disconnected");
        long j2 = this.connectedAtMillis;
        if (j2 > 0) {
            messageBusEvent.addMetric(EventMetrics.DURATION, Long.valueOf(SystemClock.elapsedRealtime() - j2));
            this.connectedAtMillis = 0L;
        }
        ExceptionEventHelper.addFailureAndExceptionAttributes(th, messageBusEvent);
        emitEvent(messageBusEvent);
    }

    public void setEventEmissionWhitelist(List<String> list) {
        this.eventEmissionWhitelist = list;
    }

    public void setStatus(AWSIotMqttClientStatusCallback.AWSIotMqttClientStatus aWSIotMqttClientStatus) {
        this.status = aWSIotMqttClientStatus.toString();
    }
}
