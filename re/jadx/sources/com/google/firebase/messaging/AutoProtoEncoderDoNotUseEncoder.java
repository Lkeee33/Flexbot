package com.google.firebase.messaging;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Configurator {
    public static final int CODEGEN_VERSION = 2;
    public static final Configurator CONFIG = new AutoProtoEncoderDoNotUseEncoder();

    public static final class MessagingClientEventEncoder implements ObjectEncoder<MessagingClientEvent> {
        private static final FieldDescriptor ANALYTICSLABEL_DESCRIPTOR;
        private static final FieldDescriptor BULKID_DESCRIPTOR;
        private static final FieldDescriptor CAMPAIGNID_DESCRIPTOR;
        private static final FieldDescriptor COLLAPSEKEY_DESCRIPTOR;
        private static final FieldDescriptor COMPOSERLABEL_DESCRIPTOR;
        private static final FieldDescriptor EVENT_DESCRIPTOR;
        static final MessagingClientEventEncoder INSTANCE = new MessagingClientEventEncoder();
        private static final FieldDescriptor INSTANCEID_DESCRIPTOR;
        private static final FieldDescriptor MESSAGEID_DESCRIPTOR;
        private static final FieldDescriptor MESSAGETYPE_DESCRIPTOR;
        private static final FieldDescriptor PACKAGENAME_DESCRIPTOR;
        private static final FieldDescriptor PRIORITY_DESCRIPTOR;
        private static final FieldDescriptor PROJECTNUMBER_DESCRIPTOR;
        private static final FieldDescriptor SDKPLATFORM_DESCRIPTOR;
        private static final FieldDescriptor TOPIC_DESCRIPTOR;
        private static final FieldDescriptor TTL_DESCRIPTOR;

        static {
            FieldDescriptor.Builder builder = FieldDescriptor.builder("projectNumber");
            AtProtobuf atProtobufBuilder = AtProtobuf.builder();
            atProtobufBuilder.tag = 1;
            PROJECTNUMBER_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder, builder);
            FieldDescriptor.Builder builder2 = FieldDescriptor.builder(MessageBusConstant.MESSAGE_ID);
            AtProtobuf atProtobufBuilder2 = AtProtobuf.builder();
            atProtobufBuilder2.tag = 2;
            MESSAGEID_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder2, builder2);
            FieldDescriptor.Builder builder3 = FieldDescriptor.builder("instanceId");
            AtProtobuf atProtobufBuilder3 = AtProtobuf.builder();
            atProtobufBuilder3.tag = 3;
            INSTANCEID_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder3, builder3);
            FieldDescriptor.Builder builder4 = FieldDescriptor.builder("messageType");
            AtProtobuf atProtobufBuilder4 = AtProtobuf.builder();
            atProtobufBuilder4.tag = 4;
            MESSAGETYPE_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder4, builder4);
            FieldDescriptor.Builder builder5 = FieldDescriptor.builder("sdkPlatform");
            AtProtobuf atProtobufBuilder5 = AtProtobuf.builder();
            atProtobufBuilder5.tag = 5;
            SDKPLATFORM_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder5, builder5);
            FieldDescriptor.Builder builder6 = FieldDescriptor.builder("packageName");
            AtProtobuf atProtobufBuilder6 = AtProtobuf.builder();
            atProtobufBuilder6.tag = 6;
            PACKAGENAME_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder6, builder6);
            FieldDescriptor.Builder builder7 = FieldDescriptor.builder("collapseKey");
            AtProtobuf atProtobufBuilder7 = AtProtobuf.builder();
            atProtobufBuilder7.tag = 7;
            COLLAPSEKEY_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder7, builder7);
            FieldDescriptor.Builder builder8 = FieldDescriptor.builder(ExtendedNewsfeedRow.PRIORITY);
            AtProtobuf atProtobufBuilder8 = AtProtobuf.builder();
            atProtobufBuilder8.tag = 8;
            PRIORITY_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder8, builder8);
            FieldDescriptor.Builder builder9 = FieldDescriptor.builder(com.amazon.texmexconfig.models.Constants.TEXMEX_TTL);
            AtProtobuf atProtobufBuilder9 = AtProtobuf.builder();
            atProtobufBuilder9.tag = 9;
            TTL_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder9, builder9);
            FieldDescriptor.Builder builder10 = FieldDescriptor.builder("topic");
            AtProtobuf atProtobufBuilder10 = AtProtobuf.builder();
            atProtobufBuilder10.tag = 10;
            TOPIC_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder10, builder10);
            FieldDescriptor.Builder builder11 = FieldDescriptor.builder("bulkId");
            AtProtobuf atProtobufBuilder11 = AtProtobuf.builder();
            atProtobufBuilder11.tag = 11;
            BULKID_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder11, builder11);
            FieldDescriptor.Builder builder12 = FieldDescriptor.builder("event");
            AtProtobuf atProtobufBuilder12 = AtProtobuf.builder();
            atProtobufBuilder12.tag = 12;
            EVENT_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder12, builder12);
            FieldDescriptor.Builder builder13 = FieldDescriptor.builder("analyticsLabel");
            AtProtobuf atProtobufBuilder13 = AtProtobuf.builder();
            atProtobufBuilder13.tag = 13;
            ANALYTICSLABEL_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder13, builder13);
            FieldDescriptor.Builder builder14 = FieldDescriptor.builder("campaignId");
            AtProtobuf atProtobufBuilder14 = AtProtobuf.builder();
            atProtobufBuilder14.tag = 14;
            CAMPAIGNID_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder14, builder14);
            FieldDescriptor.Builder builder15 = FieldDescriptor.builder("composerLabel");
            AtProtobuf atProtobufBuilder15 = AtProtobuf.builder();
            atProtobufBuilder15.tag = 15;
            COMPOSERLABEL_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder15, builder15);
        }

        private MessagingClientEventEncoder() {
        }

        @Override // com.google.firebase.encoders.Encoder
        public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
            MessagingClientEvent messagingClientEvent = (MessagingClientEvent) obj;
            ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
            objectEncoderContext2.add(PROJECTNUMBER_DESCRIPTOR, messagingClientEvent.project_number_);
            objectEncoderContext2.add(MESSAGEID_DESCRIPTOR, messagingClientEvent.message_id_);
            objectEncoderContext2.add(INSTANCEID_DESCRIPTOR, messagingClientEvent.instance_id_);
            objectEncoderContext2.add(MESSAGETYPE_DESCRIPTOR, messagingClientEvent.message_type_);
            objectEncoderContext2.add(SDKPLATFORM_DESCRIPTOR, messagingClientEvent.sdk_platform_);
            objectEncoderContext2.add(PACKAGENAME_DESCRIPTOR, messagingClientEvent.package_name_);
            objectEncoderContext2.add(COLLAPSEKEY_DESCRIPTOR, messagingClientEvent.collapse_key_);
            objectEncoderContext2.add(PRIORITY_DESCRIPTOR, 0);
            objectEncoderContext2.add(TTL_DESCRIPTOR, messagingClientEvent.ttl_);
            objectEncoderContext2.add(TOPIC_DESCRIPTOR, messagingClientEvent.topic_);
            objectEncoderContext2.add(BULKID_DESCRIPTOR, 0L);
            objectEncoderContext2.add(EVENT_DESCRIPTOR, messagingClientEvent.event_);
            objectEncoderContext2.add(ANALYTICSLABEL_DESCRIPTOR, messagingClientEvent.analytics_label_);
            objectEncoderContext2.add(CAMPAIGNID_DESCRIPTOR, 0L);
            objectEncoderContext2.add(COMPOSERLABEL_DESCRIPTOR, messagingClientEvent.composer_label_);
        }
    }

    public static final class MessagingClientEventExtensionEncoder implements ObjectEncoder<MessagingClientEventExtension> {
        static final MessagingClientEventExtensionEncoder INSTANCE = new MessagingClientEventExtensionEncoder();
        private static final FieldDescriptor MESSAGINGCLIENTEVENT_DESCRIPTOR;

        static {
            FieldDescriptor.Builder builder = FieldDescriptor.builder("messagingClientEvent");
            AtProtobuf atProtobufBuilder = AtProtobuf.builder();
            atProtobufBuilder.tag = 1;
            MESSAGINGCLIENTEVENT_DESCRIPTOR = j$a$$ExternalSyntheticOutline1.m(atProtobufBuilder, builder);
        }

        private MessagingClientEventExtensionEncoder() {
        }

        @Override // com.google.firebase.encoders.Encoder
        public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(MESSAGINGCLIENTEVENT_DESCRIPTOR, ((MessagingClientEventExtension) obj).messaging_client_event_);
        }
    }

    public static final class ProtoEncoderDoNotUseEncoder implements ObjectEncoder<ProtoEncoderDoNotUse> {
        static final ProtoEncoderDoNotUseEncoder INSTANCE = new ProtoEncoderDoNotUseEncoder();
        private static final FieldDescriptor MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR = FieldDescriptor.of("messagingClientEventExtension");

        private ProtoEncoderDoNotUseEncoder() {
        }

        @Override // com.google.firebase.encoders.Encoder
        public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
            objectEncoderContext.add(MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR, ((ProtoEncoderDoNotUse) obj).getMessagingClientEventExtension());
        }
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public final void configure(EncoderConfig<?> encoderConfig) {
        encoderConfig.registerEncoder(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.INSTANCE);
        encoderConfig.registerEncoder(MessagingClientEventExtension.class, MessagingClientEventExtensionEncoder.INSTANCE);
        encoderConfig.registerEncoder(MessagingClientEvent.class, MessagingClientEventEncoder.INSTANCE);
    }
}
