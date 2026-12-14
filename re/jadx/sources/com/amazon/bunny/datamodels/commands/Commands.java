package com.amazon.bunny.datamodels.commands;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.bunny.datamodels.itinerary.ItineraryOuterClass;
import com.amazon.bunny.datamodels.poi.BreakOuterClass;
import com.amazon.bunny.datamodels.safety.PpsAlert;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.Timestamp;
import com.google.protobuf.TimestampOrBuilder;
import com.google.protobuf.TimestampProto;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public final class Commands {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000ecommands.proto\u0012$com.amazon.bunny.datamodels.commands\u001a\u001fgoogle/protobuf/timestamp.proto\u001a\u0019itinerary/itinerary.proto\u001a\u000fpoi/break.proto\u001a\u0016safety/pps_alert.proto\"\u0087\u0015\n\u0007Command\u0012^\n\u0013bunny_authorize_cbl\u0018\u0001 \u0001(\u000b2?.com.amazon.bunny.datamodels.commands.Command.BunnyAuthorizeCBLH\u0000\u0012f\n\u0017bunny_request_itinerary\u0018\u0002 \u0001(\u000b2C.com.amazon.bunny.datamodels.commands.Command.BunnyRequestItineraryH\u0000\u0012^\n\u0013bunny_break_started\u0018\u0003 \u0001(\u000b2?.com.amazon.bunny.datamodels.commands.Command.BunnyBreakStartedH\u0000\u0012i\n\u0019bunny_request_break_types\u0018\u0004 \u0001(\u000b2D.com.amazon.bunny.datamodels.commands.Command.BunnyRequestBreakTypesH\u0000\u0012Z\n\u0011bunny_break_ended\u0018\u0005 \u0001(\u000b2=.com.amazon.bunny.datamodels.commands.Command.BunnyBreakEndedH\u0000\u0012^\n\u0013bunny_parking_alert\u0018\u0006 \u0001(\u000b2?.com.amazon.bunny.datamodels.commands.Command.BunnyParkingAlertH\u0000\u0012\\\n\u000fbunny_pps_issue\u0018\u0007 \u0001(\u000b2A.com.amazon.bunny.datamodels.commands.Command.BunnyReportPPSIssueH\u0000\u0012i\n\u0019bunny_parking_brake_issue\u0018\b \u0001(\u000b2D.com.amazon.bunny.datamodels.commands.Command.BunnyParkingBrakeIssueH\u0000\u0012s\n\u0019bunny_request_scan_parcel\u0018\t \u0001(\u000b2N.com.amazon.bunny.datamodels.commands.Command.BunnyRequestScanParcelForSubstopH\u0000\u0012g\n\u0017rabbit_update_itinerary\u0018é\u0007 \u0001(\u000b2C.com.amazon.bunny.datamodels.commands.Command.RabbitUpdateItineraryH\u0000\u0012o\n\u001brabbit_request_disassociate\u0018ê\u0007 \u0001(\u000b2G.com.amazon.bunny.datamodels.commands.Command.RabbitRequestDisassociateH\u0000\u0012l\n\u001arabbit_update_itinerary_v2\u0018ë\u0007 \u0001(\u000b2E.com.amazon.bunny.datamodels.commands.Command.RabbitUpdateItineraryV2H\u0000\u0012a\n\u0014rabbit_break_started\u0018ì\u0007 \u0001(\u000b2@.com.amazon.bunny.datamodels.commands.Command.RabbitBreakStartedH\u0000\u0012]\n\u0012rabbit_break_ended\u0018í\u0007 \u0001(\u000b2>.com.amazon.bunny.datamodels.commands.Command.RabbitBreakEndedH\u0000\u0012p\n\u001crabbit_available_break_types\u0018î\u0007 \u0001(\u000b2G.com.amazon.bunny.datamodels.commands.Command.RabbitAvailableBreakTypesH\u0000\u0012_\n\u0010rabbit_pps_issue\u0018ï\u0007 \u0001(\u000b2B.com.amazon.bunny.datamodels.commands.Command.RabbitReportPPSIssueH\u0000\u001a!\n\u0011BunnyAuthorizeCBL\u0012\f\n\u0004code\u0018\u0001 \u0001(\t\u001aV\n BunnyRequestScanParcelForSubstop\u0012\u000e\n\u0006stopId\u0018\u0001 \u0001(\t\u0012\u0011\n\tsubstopId\u0018\u0002 \u0001(\t\u0012\u000f\n\u0007barcode\u0018\u0003 \u0001(\t\u001a0\n\u0015BunnyRequestItinerary\u0012\u0017\n\u000fbunny_base_uuid\u0018\u0001 \u0001(\t\u001aJ\n\u0011BunnyBreakStarted\u00125\n\u0005break\u0018\u0001 \u0001(\u000b2&.com.amazon.bunny.datamodels.poi.Break\u001aH\n\u000fBunnyBreakEnded\u00125\n\u0005break\u0018\u0001 \u0001(\u000b2&.com.amazon.bunny.datamodels.poi.Break\u001aS\n\u0011BunnyParkingAlert\u0012>\n\bppsAlert\u0018\u0001 \u0001(\u000b2,.com.amazon.bunny.datamodels.safety.PPSAlert\u001a\u0018\n\u0016BunnyRequestBreakTypes\u001aK\n\u0013BunnyReportPPSIssue\u00124\n\u0010last_action_time\u0018\u0001 \u0001(\u000b2\u001a.google.protobuf.Timestamp\u001a\u0018\n\u0016BunnyParkingBrakeIssue\u001a\\\n\u0015RabbitUpdateItinerary\u0012C\n\titinerary\u0018\u0001 \u0001(\u000b20.com.amazon.bunny.datamodels.itinerary.Itinerary\u001a^\n\u0017RabbitUpdateItineraryV2\u0012C\n\titinerary\u0018\u0001 \u0001(\u000b20.com.amazon.bunny.datamodels.itinerary.Itinerary\u001a\u001b\n\u0019RabbitRequestDisassociate\u001aK\n\u0012RabbitBreakStarted\u00125\n\u0005break\u0018\u0001 \u0001(\u000b2&.com.amazon.bunny.datamodels.poi.Break\u001a\u0012\n\u0010RabbitBreakEnded\u001ad\n\u0019RabbitAvailableBreakTypes\u0012G\n\u0013availableBreakTypes\u0018\u0001 \u0003(\u000e2*.com.amazon.bunny.datamodels.poi.BreakType\u001aL\n\u0014RabbitReportPPSIssue\u00124\n\u0010last_action_time\u0018\u0001 \u0001(\u000b2\u001a.google.protobuf.TimestampB\t\n\u0007command\"ì\u0006\n\u0006Result\u0012P\n\fempty_result\u0018\u0001 \u0001(\u000b28.com.amazon.bunny.datamodels.commands.Result.EmptyResultH\u0000\u0012c\n\u0016delta_itinerary_result\u0018\u0002 \u0001(\u000b2A.com.amazon.bunny.datamodels.commands.Result.DeltaItineraryResultH\u0000\u0012Y\n\u0011break_type_result\u0018\u0003 \u0001(\u000b2<.com.amazon.bunny.datamodels.commands.Result.BreakTypeResultH\u0000\u0012[\n\u0012scan_parcel_result\u0018\u0004 \u0001(\u000b2=.com.amazon.bunny.datamodels.commands.Result.ScanParcelResultH\u0000\u001a\r\n\u000bEmptyResult\u001a[\n\u0014DeltaItineraryResult\u0012C\n\titinerary\u0018\u0001 \u0001(\u000b20.com.amazon.bunny.datamodels.itinerary.Itinerary\u001aZ\n\u000fBreakTypeResult\u0012G\n\u0013availableBreakTypes\u0018\u0001 \u0003(\u000e2*.com.amazon.bunny.datamodels.poi.BreakType\u001ag\n\u0010ScanParcelResult\u0012S\n\u0006status\u0018\u0001 \u0001(\u000e2C.com.amazon.bunny.datamodels.commands.Result.ScanParcelResultStatus\"·\u0001\n\u0016ScanParcelResultStatus\u0012\u0016\n\u0012UNKNOWN_SCAN_ERROR\u0010\u0000\u0012\u000b\n\u0007SUCCESS\u0010\u0001\u0012\u001a\n\u0016NOT_CURRENT_STOP_ERROR\u0010\u0002\u0012(\n$NO_PARCELS_FOR_SUBSTOP_PRESENT_ERROR\u0010\u0003\u0012\u001c\n\u0018NO_MATCHING_PARCEL_ERROR\u0010\u0004\u0012\u0014\n\u0010UNEXPECTED_ERROR\u0010\u0005B\b\n\u0006result\"e\n\u0017ExecutionCommandWrapper\u0012\n\n\u0002id\u0018\u0001 \u0001(\t\u0012>\n\u0007command\u0018\u0002 \u0001(\u000b2-.com.amazon.bunny.datamodels.commands.Command\"\u0085\u0001\n\u0016ExecutionResultWrapper\u0012\n\n\u0002id\u0018\u0001 \u0001(\t\u0012\u000f\n\u0007success\u0018\u0002 \u0001(\b\u0012\u0010\n\berrorMsg\u0018\u0003 \u0001(\t\u0012<\n\u0006result\u0018\u0004 \u0001(\u000b2,.com.amazon.bunny.datamodels.commands.Resultb\u0006proto3"}, new Descriptors.FileDescriptor[]{TimestampProto.getDescriptor(), ItineraryOuterClass.getDescriptor(), BreakOuterClass.getDescriptor(), PpsAlert.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyAuthorizeCBL_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyAuthorizeCBL_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakEnded_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakEnded_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakStarted_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakStarted_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingAlert_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingAlert_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingBrakeIssue_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingBrakeIssue_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyReportPPSIssue_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyReportPPSIssue_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestBreakTypes_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestBreakTypes_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestItinerary_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestItinerary_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestScanParcelForSubstop_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestScanParcelForSubstop_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitAvailableBreakTypes_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitAvailableBreakTypes_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakEnded_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakEnded_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakStarted_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakStarted_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitReportPPSIssue_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitReportPPSIssue_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitRequestDisassociate_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitRequestDisassociate_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItineraryV2_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItineraryV2_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItinerary_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItinerary_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Command_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Command_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_ExecutionCommandWrapper_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_ExecutionCommandWrapper_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_ExecutionResultWrapper_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_ExecutionResultWrapper_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Result_BreakTypeResult_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Result_BreakTypeResult_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Result_DeltaItineraryResult_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Result_DeltaItineraryResult_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Result_EmptyResult_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Result_EmptyResult_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Result_ScanParcelResult_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Result_ScanParcelResult_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_commands_Result_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_commands_Result_fieldAccessorTable;

    /* JADX INFO: renamed from: com.amazon.bunny.datamodels.commands.Commands$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase;
        static final /* synthetic */ int[] $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Result$ResultCase;

        static {
            int[] iArr = new int[Result.ResultCase.values().length];
            $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Result$ResultCase = iArr;
            try {
                iArr[Result.ResultCase.EMPTY_RESULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Result$ResultCase[Result.ResultCase.DELTA_ITINERARY_RESULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Result$ResultCase[Result.ResultCase.BREAK_TYPE_RESULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Result$ResultCase[Result.ResultCase.SCAN_PARCEL_RESULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Result$ResultCase[Result.ResultCase.RESULT_NOT_SET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[Command.CommandCase.values().length];
            $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase = iArr2;
            try {
                iArr2[Command.CommandCase.BUNNY_AUTHORIZE_CBL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.BUNNY_REQUEST_ITINERARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.BUNNY_BREAK_STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.BUNNY_REQUEST_BREAK_TYPES.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.BUNNY_BREAK_ENDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.BUNNY_PARKING_ALERT.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.BUNNY_PPS_ISSUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.BUNNY_PARKING_BRAKE_ISSUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.BUNNY_REQUEST_SCAN_PARCEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.RABBIT_UPDATE_ITINERARY.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.RABBIT_REQUEST_DISASSOCIATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.RABBIT_UPDATE_ITINERARY_V2.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.RABBIT_BREAK_STARTED.ordinal()] = 13;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.RABBIT_BREAK_ENDED.ordinal()] = 14;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.RABBIT_AVAILABLE_BREAK_TYPES.ordinal()] = 15;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.RABBIT_PPS_ISSUE.ordinal()] = 16;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[Command.CommandCase.COMMAND_NOT_SET.ordinal()] = 17;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    public static final class Command extends GeneratedMessageV3 implements CommandOrBuilder {
        public static final int BUNNY_AUTHORIZE_CBL_FIELD_NUMBER = 1;
        public static final int BUNNY_BREAK_ENDED_FIELD_NUMBER = 5;
        public static final int BUNNY_BREAK_STARTED_FIELD_NUMBER = 3;
        public static final int BUNNY_PARKING_ALERT_FIELD_NUMBER = 6;
        public static final int BUNNY_PARKING_BRAKE_ISSUE_FIELD_NUMBER = 8;
        public static final int BUNNY_PPS_ISSUE_FIELD_NUMBER = 7;
        public static final int BUNNY_REQUEST_BREAK_TYPES_FIELD_NUMBER = 4;
        public static final int BUNNY_REQUEST_ITINERARY_FIELD_NUMBER = 2;
        public static final int BUNNY_REQUEST_SCAN_PARCEL_FIELD_NUMBER = 9;
        private static final Command DEFAULT_INSTANCE = new Command();
        private static final Parser<Command> PARSER = new AbstractParser<Command>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.1
            @Override // com.google.protobuf.Parser
            public Command parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Command(codedInputStream, extensionRegistryLite, 0);
            }
        };
        public static final int RABBIT_AVAILABLE_BREAK_TYPES_FIELD_NUMBER = 1006;
        public static final int RABBIT_BREAK_ENDED_FIELD_NUMBER = 1005;
        public static final int RABBIT_BREAK_STARTED_FIELD_NUMBER = 1004;
        public static final int RABBIT_PPS_ISSUE_FIELD_NUMBER = 1007;
        public static final int RABBIT_REQUEST_DISASSOCIATE_FIELD_NUMBER = 1002;
        public static final int RABBIT_UPDATE_ITINERARY_FIELD_NUMBER = 1001;
        public static final int RABBIT_UPDATE_ITINERARY_V2_FIELD_NUMBER = 1003;
        private static final long serialVersionUID = 0;
        private int commandCase_;
        private Object command_;
        private byte memoizedIsInitialized;

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, CommandOrBuilder {
            private SingleFieldBuilderV3<BunnyAuthorizeCBL, BunnyAuthorizeCBL.Builder, BunnyAuthorizeCBLOrBuilder> bunnyAuthorizeCblBuilder_;
            private SingleFieldBuilderV3<BunnyBreakEnded, BunnyBreakEnded.Builder, BunnyBreakEndedOrBuilder> bunnyBreakEndedBuilder_;
            private SingleFieldBuilderV3<BunnyBreakStarted, BunnyBreakStarted.Builder, BunnyBreakStartedOrBuilder> bunnyBreakStartedBuilder_;
            private SingleFieldBuilderV3<BunnyParkingAlert, BunnyParkingAlert.Builder, BunnyParkingAlertOrBuilder> bunnyParkingAlertBuilder_;
            private SingleFieldBuilderV3<BunnyParkingBrakeIssue, BunnyParkingBrakeIssue.Builder, BunnyParkingBrakeIssueOrBuilder> bunnyParkingBrakeIssueBuilder_;
            private SingleFieldBuilderV3<BunnyReportPPSIssue, BunnyReportPPSIssue.Builder, BunnyReportPPSIssueOrBuilder> bunnyPpsIssueBuilder_;
            private SingleFieldBuilderV3<BunnyRequestBreakTypes, BunnyRequestBreakTypes.Builder, BunnyRequestBreakTypesOrBuilder> bunnyRequestBreakTypesBuilder_;
            private SingleFieldBuilderV3<BunnyRequestItinerary, BunnyRequestItinerary.Builder, BunnyRequestItineraryOrBuilder> bunnyRequestItineraryBuilder_;
            private SingleFieldBuilderV3<BunnyRequestScanParcelForSubstop, BunnyRequestScanParcelForSubstop.Builder, BunnyRequestScanParcelForSubstopOrBuilder> bunnyRequestScanParcelBuilder_;
            private int commandCase_;
            private Object command_;
            private SingleFieldBuilderV3<RabbitAvailableBreakTypes, RabbitAvailableBreakTypes.Builder, RabbitAvailableBreakTypesOrBuilder> rabbitAvailableBreakTypesBuilder_;
            private SingleFieldBuilderV3<RabbitBreakEnded, RabbitBreakEnded.Builder, RabbitBreakEndedOrBuilder> rabbitBreakEndedBuilder_;
            private SingleFieldBuilderV3<RabbitBreakStarted, RabbitBreakStarted.Builder, RabbitBreakStartedOrBuilder> rabbitBreakStartedBuilder_;
            private SingleFieldBuilderV3<RabbitReportPPSIssue, RabbitReportPPSIssue.Builder, RabbitReportPPSIssueOrBuilder> rabbitPpsIssueBuilder_;
            private SingleFieldBuilderV3<RabbitRequestDisassociate, RabbitRequestDisassociate.Builder, RabbitRequestDisassociateOrBuilder> rabbitRequestDisassociateBuilder_;
            private SingleFieldBuilderV3<RabbitUpdateItinerary, RabbitUpdateItinerary.Builder, RabbitUpdateItineraryOrBuilder> rabbitUpdateItineraryBuilder_;
            private SingleFieldBuilderV3<RabbitUpdateItineraryV2, RabbitUpdateItineraryV2.Builder, RabbitUpdateItineraryV2OrBuilder> rabbitUpdateItineraryV2Builder_;

            private Builder() {
                this.commandCase_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.commandCase_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            private SingleFieldBuilderV3<BunnyAuthorizeCBL, BunnyAuthorizeCBL.Builder, BunnyAuthorizeCBLOrBuilder> getBunnyAuthorizeCblFieldBuilder() {
                if (this.bunnyAuthorizeCblBuilder_ == null) {
                    if (this.commandCase_ != 1) {
                        this.command_ = BunnyAuthorizeCBL.getDefaultInstance();
                    }
                    this.bunnyAuthorizeCblBuilder_ = new SingleFieldBuilderV3<>((BunnyAuthorizeCBL) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 1;
                onChanged();
                return this.bunnyAuthorizeCblBuilder_;
            }

            private SingleFieldBuilderV3<BunnyBreakEnded, BunnyBreakEnded.Builder, BunnyBreakEndedOrBuilder> getBunnyBreakEndedFieldBuilder() {
                if (this.bunnyBreakEndedBuilder_ == null) {
                    if (this.commandCase_ != 5) {
                        this.command_ = BunnyBreakEnded.getDefaultInstance();
                    }
                    this.bunnyBreakEndedBuilder_ = new SingleFieldBuilderV3<>((BunnyBreakEnded) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 5;
                onChanged();
                return this.bunnyBreakEndedBuilder_;
            }

            private SingleFieldBuilderV3<BunnyBreakStarted, BunnyBreakStarted.Builder, BunnyBreakStartedOrBuilder> getBunnyBreakStartedFieldBuilder() {
                if (this.bunnyBreakStartedBuilder_ == null) {
                    if (this.commandCase_ != 3) {
                        this.command_ = BunnyBreakStarted.getDefaultInstance();
                    }
                    this.bunnyBreakStartedBuilder_ = new SingleFieldBuilderV3<>((BunnyBreakStarted) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 3;
                onChanged();
                return this.bunnyBreakStartedBuilder_;
            }

            private SingleFieldBuilderV3<BunnyParkingAlert, BunnyParkingAlert.Builder, BunnyParkingAlertOrBuilder> getBunnyParkingAlertFieldBuilder() {
                if (this.bunnyParkingAlertBuilder_ == null) {
                    if (this.commandCase_ != 6) {
                        this.command_ = BunnyParkingAlert.getDefaultInstance();
                    }
                    this.bunnyParkingAlertBuilder_ = new SingleFieldBuilderV3<>((BunnyParkingAlert) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 6;
                onChanged();
                return this.bunnyParkingAlertBuilder_;
            }

            private SingleFieldBuilderV3<BunnyParkingBrakeIssue, BunnyParkingBrakeIssue.Builder, BunnyParkingBrakeIssueOrBuilder> getBunnyParkingBrakeIssueFieldBuilder() {
                if (this.bunnyParkingBrakeIssueBuilder_ == null) {
                    if (this.commandCase_ != 8) {
                        this.command_ = BunnyParkingBrakeIssue.getDefaultInstance();
                    }
                    this.bunnyParkingBrakeIssueBuilder_ = new SingleFieldBuilderV3<>((BunnyParkingBrakeIssue) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 8;
                onChanged();
                return this.bunnyParkingBrakeIssueBuilder_;
            }

            private SingleFieldBuilderV3<BunnyReportPPSIssue, BunnyReportPPSIssue.Builder, BunnyReportPPSIssueOrBuilder> getBunnyPpsIssueFieldBuilder() {
                if (this.bunnyPpsIssueBuilder_ == null) {
                    if (this.commandCase_ != 7) {
                        this.command_ = BunnyReportPPSIssue.getDefaultInstance();
                    }
                    this.bunnyPpsIssueBuilder_ = new SingleFieldBuilderV3<>((BunnyReportPPSIssue) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 7;
                onChanged();
                return this.bunnyPpsIssueBuilder_;
            }

            private SingleFieldBuilderV3<BunnyRequestBreakTypes, BunnyRequestBreakTypes.Builder, BunnyRequestBreakTypesOrBuilder> getBunnyRequestBreakTypesFieldBuilder() {
                if (this.bunnyRequestBreakTypesBuilder_ == null) {
                    if (this.commandCase_ != 4) {
                        this.command_ = BunnyRequestBreakTypes.getDefaultInstance();
                    }
                    this.bunnyRequestBreakTypesBuilder_ = new SingleFieldBuilderV3<>((BunnyRequestBreakTypes) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 4;
                onChanged();
                return this.bunnyRequestBreakTypesBuilder_;
            }

            private SingleFieldBuilderV3<BunnyRequestItinerary, BunnyRequestItinerary.Builder, BunnyRequestItineraryOrBuilder> getBunnyRequestItineraryFieldBuilder() {
                if (this.bunnyRequestItineraryBuilder_ == null) {
                    if (this.commandCase_ != 2) {
                        this.command_ = BunnyRequestItinerary.getDefaultInstance();
                    }
                    this.bunnyRequestItineraryBuilder_ = new SingleFieldBuilderV3<>((BunnyRequestItinerary) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 2;
                onChanged();
                return this.bunnyRequestItineraryBuilder_;
            }

            private SingleFieldBuilderV3<BunnyRequestScanParcelForSubstop, BunnyRequestScanParcelForSubstop.Builder, BunnyRequestScanParcelForSubstopOrBuilder> getBunnyRequestScanParcelFieldBuilder() {
                if (this.bunnyRequestScanParcelBuilder_ == null) {
                    if (this.commandCase_ != 9) {
                        this.command_ = BunnyRequestScanParcelForSubstop.getDefaultInstance();
                    }
                    this.bunnyRequestScanParcelBuilder_ = new SingleFieldBuilderV3<>((BunnyRequestScanParcelForSubstop) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 9;
                onChanged();
                return this.bunnyRequestScanParcelBuilder_;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_descriptor;
            }

            private SingleFieldBuilderV3<RabbitAvailableBreakTypes, RabbitAvailableBreakTypes.Builder, RabbitAvailableBreakTypesOrBuilder> getRabbitAvailableBreakTypesFieldBuilder() {
                if (this.rabbitAvailableBreakTypesBuilder_ == null) {
                    if (this.commandCase_ != 1006) {
                        this.command_ = RabbitAvailableBreakTypes.getDefaultInstance();
                    }
                    this.rabbitAvailableBreakTypesBuilder_ = new SingleFieldBuilderV3<>((RabbitAvailableBreakTypes) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 1006;
                onChanged();
                return this.rabbitAvailableBreakTypesBuilder_;
            }

            private SingleFieldBuilderV3<RabbitBreakEnded, RabbitBreakEnded.Builder, RabbitBreakEndedOrBuilder> getRabbitBreakEndedFieldBuilder() {
                if (this.rabbitBreakEndedBuilder_ == null) {
                    if (this.commandCase_ != 1005) {
                        this.command_ = RabbitBreakEnded.getDefaultInstance();
                    }
                    this.rabbitBreakEndedBuilder_ = new SingleFieldBuilderV3<>((RabbitBreakEnded) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 1005;
                onChanged();
                return this.rabbitBreakEndedBuilder_;
            }

            private SingleFieldBuilderV3<RabbitBreakStarted, RabbitBreakStarted.Builder, RabbitBreakStartedOrBuilder> getRabbitBreakStartedFieldBuilder() {
                if (this.rabbitBreakStartedBuilder_ == null) {
                    if (this.commandCase_ != 1004) {
                        this.command_ = RabbitBreakStarted.getDefaultInstance();
                    }
                    this.rabbitBreakStartedBuilder_ = new SingleFieldBuilderV3<>((RabbitBreakStarted) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 1004;
                onChanged();
                return this.rabbitBreakStartedBuilder_;
            }

            private SingleFieldBuilderV3<RabbitReportPPSIssue, RabbitReportPPSIssue.Builder, RabbitReportPPSIssueOrBuilder> getRabbitPpsIssueFieldBuilder() {
                if (this.rabbitPpsIssueBuilder_ == null) {
                    if (this.commandCase_ != 1007) {
                        this.command_ = RabbitReportPPSIssue.getDefaultInstance();
                    }
                    this.rabbitPpsIssueBuilder_ = new SingleFieldBuilderV3<>((RabbitReportPPSIssue) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 1007;
                onChanged();
                return this.rabbitPpsIssueBuilder_;
            }

            private SingleFieldBuilderV3<RabbitRequestDisassociate, RabbitRequestDisassociate.Builder, RabbitRequestDisassociateOrBuilder> getRabbitRequestDisassociateFieldBuilder() {
                if (this.rabbitRequestDisassociateBuilder_ == null) {
                    if (this.commandCase_ != 1002) {
                        this.command_ = RabbitRequestDisassociate.getDefaultInstance();
                    }
                    this.rabbitRequestDisassociateBuilder_ = new SingleFieldBuilderV3<>((RabbitRequestDisassociate) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 1002;
                onChanged();
                return this.rabbitRequestDisassociateBuilder_;
            }

            private SingleFieldBuilderV3<RabbitUpdateItinerary, RabbitUpdateItinerary.Builder, RabbitUpdateItineraryOrBuilder> getRabbitUpdateItineraryFieldBuilder() {
                if (this.rabbitUpdateItineraryBuilder_ == null) {
                    if (this.commandCase_ != 1001) {
                        this.command_ = RabbitUpdateItinerary.getDefaultInstance();
                    }
                    this.rabbitUpdateItineraryBuilder_ = new SingleFieldBuilderV3<>((RabbitUpdateItinerary) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 1001;
                onChanged();
                return this.rabbitUpdateItineraryBuilder_;
            }

            private SingleFieldBuilderV3<RabbitUpdateItineraryV2, RabbitUpdateItineraryV2.Builder, RabbitUpdateItineraryV2OrBuilder> getRabbitUpdateItineraryV2FieldBuilder() {
                if (this.rabbitUpdateItineraryV2Builder_ == null) {
                    if (this.commandCase_ != 1003) {
                        this.command_ = RabbitUpdateItineraryV2.getDefaultInstance();
                    }
                    this.rabbitUpdateItineraryV2Builder_ = new SingleFieldBuilderV3<>((RabbitUpdateItineraryV2) this.command_, getParentForChildren(), isClean());
                    this.command_ = null;
                }
                this.commandCase_ = 1003;
                onChanged();
                return this.rabbitUpdateItineraryV2Builder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Command build() {
                Command commandBuildPartial = buildPartial();
                if (commandBuildPartial.isInitialized()) {
                    return commandBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) commandBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Command buildPartial() {
                Command command = new Command(this);
                if (this.commandCase_ == 1) {
                    SingleFieldBuilderV3<BunnyAuthorizeCBL, BunnyAuthorizeCBL.Builder, BunnyAuthorizeCBLOrBuilder> singleFieldBuilderV3 = this.bunnyAuthorizeCblBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV3.build();
                    }
                }
                if (this.commandCase_ == 2) {
                    SingleFieldBuilderV3<BunnyRequestItinerary, BunnyRequestItinerary.Builder, BunnyRequestItineraryOrBuilder> singleFieldBuilderV4 = this.bunnyRequestItineraryBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV4.build();
                    }
                }
                if (this.commandCase_ == 3) {
                    SingleFieldBuilderV3<BunnyBreakStarted, BunnyBreakStarted.Builder, BunnyBreakStartedOrBuilder> singleFieldBuilderV5 = this.bunnyBreakStartedBuilder_;
                    if (singleFieldBuilderV5 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV5.build();
                    }
                }
                if (this.commandCase_ == 4) {
                    SingleFieldBuilderV3<BunnyRequestBreakTypes, BunnyRequestBreakTypes.Builder, BunnyRequestBreakTypesOrBuilder> singleFieldBuilderV6 = this.bunnyRequestBreakTypesBuilder_;
                    if (singleFieldBuilderV6 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV6.build();
                    }
                }
                if (this.commandCase_ == 5) {
                    SingleFieldBuilderV3<BunnyBreakEnded, BunnyBreakEnded.Builder, BunnyBreakEndedOrBuilder> singleFieldBuilderV7 = this.bunnyBreakEndedBuilder_;
                    if (singleFieldBuilderV7 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV7.build();
                    }
                }
                if (this.commandCase_ == 6) {
                    SingleFieldBuilderV3<BunnyParkingAlert, BunnyParkingAlert.Builder, BunnyParkingAlertOrBuilder> singleFieldBuilderV8 = this.bunnyParkingAlertBuilder_;
                    if (singleFieldBuilderV8 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV8.build();
                    }
                }
                if (this.commandCase_ == 7) {
                    SingleFieldBuilderV3<BunnyReportPPSIssue, BunnyReportPPSIssue.Builder, BunnyReportPPSIssueOrBuilder> singleFieldBuilderV9 = this.bunnyPpsIssueBuilder_;
                    if (singleFieldBuilderV9 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV9.build();
                    }
                }
                if (this.commandCase_ == 8) {
                    SingleFieldBuilderV3<BunnyParkingBrakeIssue, BunnyParkingBrakeIssue.Builder, BunnyParkingBrakeIssueOrBuilder> singleFieldBuilderV10 = this.bunnyParkingBrakeIssueBuilder_;
                    if (singleFieldBuilderV10 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV10.build();
                    }
                }
                if (this.commandCase_ == 9) {
                    SingleFieldBuilderV3<BunnyRequestScanParcelForSubstop, BunnyRequestScanParcelForSubstop.Builder, BunnyRequestScanParcelForSubstopOrBuilder> singleFieldBuilderV11 = this.bunnyRequestScanParcelBuilder_;
                    if (singleFieldBuilderV11 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV11.build();
                    }
                }
                if (this.commandCase_ == 1001) {
                    SingleFieldBuilderV3<RabbitUpdateItinerary, RabbitUpdateItinerary.Builder, RabbitUpdateItineraryOrBuilder> singleFieldBuilderV12 = this.rabbitUpdateItineraryBuilder_;
                    if (singleFieldBuilderV12 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV12.build();
                    }
                }
                if (this.commandCase_ == 1002) {
                    SingleFieldBuilderV3<RabbitRequestDisassociate, RabbitRequestDisassociate.Builder, RabbitRequestDisassociateOrBuilder> singleFieldBuilderV13 = this.rabbitRequestDisassociateBuilder_;
                    if (singleFieldBuilderV13 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV13.build();
                    }
                }
                if (this.commandCase_ == 1003) {
                    SingleFieldBuilderV3<RabbitUpdateItineraryV2, RabbitUpdateItineraryV2.Builder, RabbitUpdateItineraryV2OrBuilder> singleFieldBuilderV14 = this.rabbitUpdateItineraryV2Builder_;
                    if (singleFieldBuilderV14 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV14.build();
                    }
                }
                if (this.commandCase_ == 1004) {
                    SingleFieldBuilderV3<RabbitBreakStarted, RabbitBreakStarted.Builder, RabbitBreakStartedOrBuilder> singleFieldBuilderV15 = this.rabbitBreakStartedBuilder_;
                    if (singleFieldBuilderV15 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV15.build();
                    }
                }
                if (this.commandCase_ == 1005) {
                    SingleFieldBuilderV3<RabbitBreakEnded, RabbitBreakEnded.Builder, RabbitBreakEndedOrBuilder> singleFieldBuilderV16 = this.rabbitBreakEndedBuilder_;
                    if (singleFieldBuilderV16 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV16.build();
                    }
                }
                if (this.commandCase_ == 1006) {
                    SingleFieldBuilderV3<RabbitAvailableBreakTypes, RabbitAvailableBreakTypes.Builder, RabbitAvailableBreakTypesOrBuilder> singleFieldBuilderV17 = this.rabbitAvailableBreakTypesBuilder_;
                    if (singleFieldBuilderV17 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV17.build();
                    }
                }
                if (this.commandCase_ == 1007) {
                    SingleFieldBuilderV3<RabbitReportPPSIssue, RabbitReportPPSIssue.Builder, RabbitReportPPSIssueOrBuilder> singleFieldBuilderV18 = this.rabbitPpsIssueBuilder_;
                    if (singleFieldBuilderV18 == null) {
                        command.command_ = this.command_;
                    } else {
                        command.command_ = singleFieldBuilderV18.build();
                    }
                }
                command.commandCase_ = this.commandCase_;
                onBuilt();
                return command;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                this.commandCase_ = 0;
                this.command_ = null;
                return this;
            }

            public Builder clearBunnyAuthorizeCbl() {
                SingleFieldBuilderV3<BunnyAuthorizeCBL, BunnyAuthorizeCBL.Builder, BunnyAuthorizeCBLOrBuilder> singleFieldBuilderV3 = this.bunnyAuthorizeCblBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 1) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 1) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearBunnyBreakEnded() {
                SingleFieldBuilderV3<BunnyBreakEnded, BunnyBreakEnded.Builder, BunnyBreakEndedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 5) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 5) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearBunnyBreakStarted() {
                SingleFieldBuilderV3<BunnyBreakStarted, BunnyBreakStarted.Builder, BunnyBreakStartedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 3) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 3) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearBunnyParkingAlert() {
                SingleFieldBuilderV3<BunnyParkingAlert, BunnyParkingAlert.Builder, BunnyParkingAlertOrBuilder> singleFieldBuilderV3 = this.bunnyParkingAlertBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 6) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 6) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearBunnyParkingBrakeIssue() {
                SingleFieldBuilderV3<BunnyParkingBrakeIssue, BunnyParkingBrakeIssue.Builder, BunnyParkingBrakeIssueOrBuilder> singleFieldBuilderV3 = this.bunnyParkingBrakeIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 8) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 8) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearBunnyPpsIssue() {
                SingleFieldBuilderV3<BunnyReportPPSIssue, BunnyReportPPSIssue.Builder, BunnyReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.bunnyPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 7) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 7) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearBunnyRequestBreakTypes() {
                SingleFieldBuilderV3<BunnyRequestBreakTypes, BunnyRequestBreakTypes.Builder, BunnyRequestBreakTypesOrBuilder> singleFieldBuilderV3 = this.bunnyRequestBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 4) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 4) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearBunnyRequestItinerary() {
                SingleFieldBuilderV3<BunnyRequestItinerary, BunnyRequestItinerary.Builder, BunnyRequestItineraryOrBuilder> singleFieldBuilderV3 = this.bunnyRequestItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 2) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 2) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearBunnyRequestScanParcel() {
                SingleFieldBuilderV3<BunnyRequestScanParcelForSubstop, BunnyRequestScanParcelForSubstop.Builder, BunnyRequestScanParcelForSubstopOrBuilder> singleFieldBuilderV3 = this.bunnyRequestScanParcelBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 9) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 9) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearCommand() {
                this.commandCase_ = 0;
                this.command_ = null;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo10829clearOneof(oneofDescriptor);
            }

            public Builder clearRabbitAvailableBreakTypes() {
                SingleFieldBuilderV3<RabbitAvailableBreakTypes, RabbitAvailableBreakTypes.Builder, RabbitAvailableBreakTypesOrBuilder> singleFieldBuilderV3 = this.rabbitAvailableBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 1006) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 1006) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearRabbitBreakEnded() {
                SingleFieldBuilderV3<RabbitBreakEnded, RabbitBreakEnded.Builder, RabbitBreakEndedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 1005) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 1005) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearRabbitBreakStarted() {
                SingleFieldBuilderV3<RabbitBreakStarted, RabbitBreakStarted.Builder, RabbitBreakStartedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 1004) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 1004) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearRabbitPpsIssue() {
                SingleFieldBuilderV3<RabbitReportPPSIssue, RabbitReportPPSIssue.Builder, RabbitReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.rabbitPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 1007) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 1007) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearRabbitRequestDisassociate() {
                SingleFieldBuilderV3<RabbitRequestDisassociate, RabbitRequestDisassociate.Builder, RabbitRequestDisassociateOrBuilder> singleFieldBuilderV3 = this.rabbitRequestDisassociateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 1002) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 1002) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearRabbitUpdateItinerary() {
                SingleFieldBuilderV3<RabbitUpdateItinerary, RabbitUpdateItinerary.Builder, RabbitUpdateItineraryOrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 1001) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 1001) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearRabbitUpdateItineraryV2() {
                SingleFieldBuilderV3<RabbitUpdateItineraryV2, RabbitUpdateItineraryV2.Builder, RabbitUpdateItineraryV2OrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryV2Builder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ == 1003) {
                        this.commandCase_ = 0;
                        this.command_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.commandCase_ == 1003) {
                    this.commandCase_ = 0;
                    this.command_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyAuthorizeCBL getBunnyAuthorizeCbl() {
                SingleFieldBuilderV3<BunnyAuthorizeCBL, BunnyAuthorizeCBL.Builder, BunnyAuthorizeCBLOrBuilder> singleFieldBuilderV3 = this.bunnyAuthorizeCblBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 1 ? (BunnyAuthorizeCBL) this.command_ : BunnyAuthorizeCBL.getDefaultInstance();
                }
                return this.commandCase_ == 1 ? (BunnyAuthorizeCBL) singleFieldBuilderV3.getMessage$1() : BunnyAuthorizeCBL.getDefaultInstance();
            }

            public BunnyAuthorizeCBL.Builder getBunnyAuthorizeCblBuilder() {
                return (BunnyAuthorizeCBL.Builder) getBunnyAuthorizeCblFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyAuthorizeCBLOrBuilder getBunnyAuthorizeCblOrBuilder() {
                SingleFieldBuilderV3<BunnyAuthorizeCBL, BunnyAuthorizeCBL.Builder, BunnyAuthorizeCBLOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 1 || (singleFieldBuilderV3 = this.bunnyAuthorizeCblBuilder_) == null) {
                    return i2 == 1 ? (BunnyAuthorizeCBL) this.command_ : BunnyAuthorizeCBL.getDefaultInstance();
                }
                return (BunnyAuthorizeCBLOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyBreakEnded getBunnyBreakEnded() {
                SingleFieldBuilderV3<BunnyBreakEnded, BunnyBreakEnded.Builder, BunnyBreakEndedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 5 ? (BunnyBreakEnded) this.command_ : BunnyBreakEnded.getDefaultInstance();
                }
                return this.commandCase_ == 5 ? (BunnyBreakEnded) singleFieldBuilderV3.getMessage$1() : BunnyBreakEnded.getDefaultInstance();
            }

            public BunnyBreakEnded.Builder getBunnyBreakEndedBuilder() {
                return (BunnyBreakEnded.Builder) getBunnyBreakEndedFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyBreakEndedOrBuilder getBunnyBreakEndedOrBuilder() {
                SingleFieldBuilderV3<BunnyBreakEnded, BunnyBreakEnded.Builder, BunnyBreakEndedOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 5 || (singleFieldBuilderV3 = this.bunnyBreakEndedBuilder_) == null) {
                    return i2 == 5 ? (BunnyBreakEnded) this.command_ : BunnyBreakEnded.getDefaultInstance();
                }
                return (BunnyBreakEndedOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyBreakStarted getBunnyBreakStarted() {
                SingleFieldBuilderV3<BunnyBreakStarted, BunnyBreakStarted.Builder, BunnyBreakStartedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 3 ? (BunnyBreakStarted) this.command_ : BunnyBreakStarted.getDefaultInstance();
                }
                return this.commandCase_ == 3 ? (BunnyBreakStarted) singleFieldBuilderV3.getMessage$1() : BunnyBreakStarted.getDefaultInstance();
            }

            public BunnyBreakStarted.Builder getBunnyBreakStartedBuilder() {
                return (BunnyBreakStarted.Builder) getBunnyBreakStartedFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyBreakStartedOrBuilder getBunnyBreakStartedOrBuilder() {
                SingleFieldBuilderV3<BunnyBreakStarted, BunnyBreakStarted.Builder, BunnyBreakStartedOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 3 || (singleFieldBuilderV3 = this.bunnyBreakStartedBuilder_) == null) {
                    return i2 == 3 ? (BunnyBreakStarted) this.command_ : BunnyBreakStarted.getDefaultInstance();
                }
                return (BunnyBreakStartedOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyParkingAlert getBunnyParkingAlert() {
                SingleFieldBuilderV3<BunnyParkingAlert, BunnyParkingAlert.Builder, BunnyParkingAlertOrBuilder> singleFieldBuilderV3 = this.bunnyParkingAlertBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 6 ? (BunnyParkingAlert) this.command_ : BunnyParkingAlert.getDefaultInstance();
                }
                return this.commandCase_ == 6 ? (BunnyParkingAlert) singleFieldBuilderV3.getMessage$1() : BunnyParkingAlert.getDefaultInstance();
            }

            public BunnyParkingAlert.Builder getBunnyParkingAlertBuilder() {
                return (BunnyParkingAlert.Builder) getBunnyParkingAlertFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyParkingAlertOrBuilder getBunnyParkingAlertOrBuilder() {
                SingleFieldBuilderV3<BunnyParkingAlert, BunnyParkingAlert.Builder, BunnyParkingAlertOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 6 || (singleFieldBuilderV3 = this.bunnyParkingAlertBuilder_) == null) {
                    return i2 == 6 ? (BunnyParkingAlert) this.command_ : BunnyParkingAlert.getDefaultInstance();
                }
                return (BunnyParkingAlertOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyParkingBrakeIssue getBunnyParkingBrakeIssue() {
                SingleFieldBuilderV3<BunnyParkingBrakeIssue, BunnyParkingBrakeIssue.Builder, BunnyParkingBrakeIssueOrBuilder> singleFieldBuilderV3 = this.bunnyParkingBrakeIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 8 ? (BunnyParkingBrakeIssue) this.command_ : BunnyParkingBrakeIssue.getDefaultInstance();
                }
                return this.commandCase_ == 8 ? (BunnyParkingBrakeIssue) singleFieldBuilderV3.getMessage$1() : BunnyParkingBrakeIssue.getDefaultInstance();
            }

            public BunnyParkingBrakeIssue.Builder getBunnyParkingBrakeIssueBuilder() {
                return (BunnyParkingBrakeIssue.Builder) getBunnyParkingBrakeIssueFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyParkingBrakeIssueOrBuilder getBunnyParkingBrakeIssueOrBuilder() {
                SingleFieldBuilderV3<BunnyParkingBrakeIssue, BunnyParkingBrakeIssue.Builder, BunnyParkingBrakeIssueOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 8 || (singleFieldBuilderV3 = this.bunnyParkingBrakeIssueBuilder_) == null) {
                    return i2 == 8 ? (BunnyParkingBrakeIssue) this.command_ : BunnyParkingBrakeIssue.getDefaultInstance();
                }
                return (BunnyParkingBrakeIssueOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyReportPPSIssue getBunnyPpsIssue() {
                SingleFieldBuilderV3<BunnyReportPPSIssue, BunnyReportPPSIssue.Builder, BunnyReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.bunnyPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 7 ? (BunnyReportPPSIssue) this.command_ : BunnyReportPPSIssue.getDefaultInstance();
                }
                return this.commandCase_ == 7 ? (BunnyReportPPSIssue) singleFieldBuilderV3.getMessage$1() : BunnyReportPPSIssue.getDefaultInstance();
            }

            public BunnyReportPPSIssue.Builder getBunnyPpsIssueBuilder() {
                return (BunnyReportPPSIssue.Builder) getBunnyPpsIssueFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyReportPPSIssueOrBuilder getBunnyPpsIssueOrBuilder() {
                SingleFieldBuilderV3<BunnyReportPPSIssue, BunnyReportPPSIssue.Builder, BunnyReportPPSIssueOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 7 || (singleFieldBuilderV3 = this.bunnyPpsIssueBuilder_) == null) {
                    return i2 == 7 ? (BunnyReportPPSIssue) this.command_ : BunnyReportPPSIssue.getDefaultInstance();
                }
                return (BunnyReportPPSIssueOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyRequestBreakTypes getBunnyRequestBreakTypes() {
                SingleFieldBuilderV3<BunnyRequestBreakTypes, BunnyRequestBreakTypes.Builder, BunnyRequestBreakTypesOrBuilder> singleFieldBuilderV3 = this.bunnyRequestBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 4 ? (BunnyRequestBreakTypes) this.command_ : BunnyRequestBreakTypes.getDefaultInstance();
                }
                return this.commandCase_ == 4 ? (BunnyRequestBreakTypes) singleFieldBuilderV3.getMessage$1() : BunnyRequestBreakTypes.getDefaultInstance();
            }

            public BunnyRequestBreakTypes.Builder getBunnyRequestBreakTypesBuilder() {
                return (BunnyRequestBreakTypes.Builder) getBunnyRequestBreakTypesFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyRequestBreakTypesOrBuilder getBunnyRequestBreakTypesOrBuilder() {
                SingleFieldBuilderV3<BunnyRequestBreakTypes, BunnyRequestBreakTypes.Builder, BunnyRequestBreakTypesOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 4 || (singleFieldBuilderV3 = this.bunnyRequestBreakTypesBuilder_) == null) {
                    return i2 == 4 ? (BunnyRequestBreakTypes) this.command_ : BunnyRequestBreakTypes.getDefaultInstance();
                }
                return (BunnyRequestBreakTypesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyRequestItinerary getBunnyRequestItinerary() {
                SingleFieldBuilderV3<BunnyRequestItinerary, BunnyRequestItinerary.Builder, BunnyRequestItineraryOrBuilder> singleFieldBuilderV3 = this.bunnyRequestItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 2 ? (BunnyRequestItinerary) this.command_ : BunnyRequestItinerary.getDefaultInstance();
                }
                return this.commandCase_ == 2 ? (BunnyRequestItinerary) singleFieldBuilderV3.getMessage$1() : BunnyRequestItinerary.getDefaultInstance();
            }

            public BunnyRequestItinerary.Builder getBunnyRequestItineraryBuilder() {
                return (BunnyRequestItinerary.Builder) getBunnyRequestItineraryFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyRequestItineraryOrBuilder getBunnyRequestItineraryOrBuilder() {
                SingleFieldBuilderV3<BunnyRequestItinerary, BunnyRequestItinerary.Builder, BunnyRequestItineraryOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 2 || (singleFieldBuilderV3 = this.bunnyRequestItineraryBuilder_) == null) {
                    return i2 == 2 ? (BunnyRequestItinerary) this.command_ : BunnyRequestItinerary.getDefaultInstance();
                }
                return (BunnyRequestItineraryOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyRequestScanParcelForSubstop getBunnyRequestScanParcel() {
                SingleFieldBuilderV3<BunnyRequestScanParcelForSubstop, BunnyRequestScanParcelForSubstop.Builder, BunnyRequestScanParcelForSubstopOrBuilder> singleFieldBuilderV3 = this.bunnyRequestScanParcelBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 9 ? (BunnyRequestScanParcelForSubstop) this.command_ : BunnyRequestScanParcelForSubstop.getDefaultInstance();
                }
                return this.commandCase_ == 9 ? (BunnyRequestScanParcelForSubstop) singleFieldBuilderV3.getMessage$1() : BunnyRequestScanParcelForSubstop.getDefaultInstance();
            }

            public BunnyRequestScanParcelForSubstop.Builder getBunnyRequestScanParcelBuilder() {
                return (BunnyRequestScanParcelForSubstop.Builder) getBunnyRequestScanParcelFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyRequestScanParcelForSubstopOrBuilder getBunnyRequestScanParcelOrBuilder() {
                SingleFieldBuilderV3<BunnyRequestScanParcelForSubstop, BunnyRequestScanParcelForSubstop.Builder, BunnyRequestScanParcelForSubstopOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 9 || (singleFieldBuilderV3 = this.bunnyRequestScanParcelBuilder_) == null) {
                    return i2 == 9 ? (BunnyRequestScanParcelForSubstop) this.command_ : BunnyRequestScanParcelForSubstop.getDefaultInstance();
                }
                return (BunnyRequestScanParcelForSubstopOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public CommandCase getCommandCase() {
                return CommandCase.forNumber(this.commandCase_);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Command getDefaultInstanceForType() {
                return Command.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_descriptor;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitAvailableBreakTypes getRabbitAvailableBreakTypes() {
                SingleFieldBuilderV3<RabbitAvailableBreakTypes, RabbitAvailableBreakTypes.Builder, RabbitAvailableBreakTypesOrBuilder> singleFieldBuilderV3 = this.rabbitAvailableBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 1006 ? (RabbitAvailableBreakTypes) this.command_ : RabbitAvailableBreakTypes.getDefaultInstance();
                }
                return this.commandCase_ == 1006 ? (RabbitAvailableBreakTypes) singleFieldBuilderV3.getMessage$1() : RabbitAvailableBreakTypes.getDefaultInstance();
            }

            public RabbitAvailableBreakTypes.Builder getRabbitAvailableBreakTypesBuilder() {
                return (RabbitAvailableBreakTypes.Builder) getRabbitAvailableBreakTypesFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitAvailableBreakTypesOrBuilder getRabbitAvailableBreakTypesOrBuilder() {
                SingleFieldBuilderV3<RabbitAvailableBreakTypes, RabbitAvailableBreakTypes.Builder, RabbitAvailableBreakTypesOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 1006 || (singleFieldBuilderV3 = this.rabbitAvailableBreakTypesBuilder_) == null) {
                    return i2 == 1006 ? (RabbitAvailableBreakTypes) this.command_ : RabbitAvailableBreakTypes.getDefaultInstance();
                }
                return (RabbitAvailableBreakTypesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitBreakEnded getRabbitBreakEnded() {
                SingleFieldBuilderV3<RabbitBreakEnded, RabbitBreakEnded.Builder, RabbitBreakEndedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 1005 ? (RabbitBreakEnded) this.command_ : RabbitBreakEnded.getDefaultInstance();
                }
                return this.commandCase_ == 1005 ? (RabbitBreakEnded) singleFieldBuilderV3.getMessage$1() : RabbitBreakEnded.getDefaultInstance();
            }

            public RabbitBreakEnded.Builder getRabbitBreakEndedBuilder() {
                return (RabbitBreakEnded.Builder) getRabbitBreakEndedFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitBreakEndedOrBuilder getRabbitBreakEndedOrBuilder() {
                SingleFieldBuilderV3<RabbitBreakEnded, RabbitBreakEnded.Builder, RabbitBreakEndedOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 1005 || (singleFieldBuilderV3 = this.rabbitBreakEndedBuilder_) == null) {
                    return i2 == 1005 ? (RabbitBreakEnded) this.command_ : RabbitBreakEnded.getDefaultInstance();
                }
                return (RabbitBreakEndedOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitBreakStarted getRabbitBreakStarted() {
                SingleFieldBuilderV3<RabbitBreakStarted, RabbitBreakStarted.Builder, RabbitBreakStartedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 1004 ? (RabbitBreakStarted) this.command_ : RabbitBreakStarted.getDefaultInstance();
                }
                return this.commandCase_ == 1004 ? (RabbitBreakStarted) singleFieldBuilderV3.getMessage$1() : RabbitBreakStarted.getDefaultInstance();
            }

            public RabbitBreakStarted.Builder getRabbitBreakStartedBuilder() {
                return (RabbitBreakStarted.Builder) getRabbitBreakStartedFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitBreakStartedOrBuilder getRabbitBreakStartedOrBuilder() {
                SingleFieldBuilderV3<RabbitBreakStarted, RabbitBreakStarted.Builder, RabbitBreakStartedOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 1004 || (singleFieldBuilderV3 = this.rabbitBreakStartedBuilder_) == null) {
                    return i2 == 1004 ? (RabbitBreakStarted) this.command_ : RabbitBreakStarted.getDefaultInstance();
                }
                return (RabbitBreakStartedOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitReportPPSIssue getRabbitPpsIssue() {
                SingleFieldBuilderV3<RabbitReportPPSIssue, RabbitReportPPSIssue.Builder, RabbitReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.rabbitPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 1007 ? (RabbitReportPPSIssue) this.command_ : RabbitReportPPSIssue.getDefaultInstance();
                }
                return this.commandCase_ == 1007 ? (RabbitReportPPSIssue) singleFieldBuilderV3.getMessage$1() : RabbitReportPPSIssue.getDefaultInstance();
            }

            public RabbitReportPPSIssue.Builder getRabbitPpsIssueBuilder() {
                return (RabbitReportPPSIssue.Builder) getRabbitPpsIssueFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitReportPPSIssueOrBuilder getRabbitPpsIssueOrBuilder() {
                SingleFieldBuilderV3<RabbitReportPPSIssue, RabbitReportPPSIssue.Builder, RabbitReportPPSIssueOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 1007 || (singleFieldBuilderV3 = this.rabbitPpsIssueBuilder_) == null) {
                    return i2 == 1007 ? (RabbitReportPPSIssue) this.command_ : RabbitReportPPSIssue.getDefaultInstance();
                }
                return (RabbitReportPPSIssueOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitRequestDisassociate getRabbitRequestDisassociate() {
                SingleFieldBuilderV3<RabbitRequestDisassociate, RabbitRequestDisassociate.Builder, RabbitRequestDisassociateOrBuilder> singleFieldBuilderV3 = this.rabbitRequestDisassociateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 1002 ? (RabbitRequestDisassociate) this.command_ : RabbitRequestDisassociate.getDefaultInstance();
                }
                return this.commandCase_ == 1002 ? (RabbitRequestDisassociate) singleFieldBuilderV3.getMessage$1() : RabbitRequestDisassociate.getDefaultInstance();
            }

            public RabbitRequestDisassociate.Builder getRabbitRequestDisassociateBuilder() {
                return (RabbitRequestDisassociate.Builder) getRabbitRequestDisassociateFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitRequestDisassociateOrBuilder getRabbitRequestDisassociateOrBuilder() {
                SingleFieldBuilderV3<RabbitRequestDisassociate, RabbitRequestDisassociate.Builder, RabbitRequestDisassociateOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 1002 || (singleFieldBuilderV3 = this.rabbitRequestDisassociateBuilder_) == null) {
                    return i2 == 1002 ? (RabbitRequestDisassociate) this.command_ : RabbitRequestDisassociate.getDefaultInstance();
                }
                return (RabbitRequestDisassociateOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitUpdateItinerary getRabbitUpdateItinerary() {
                SingleFieldBuilderV3<RabbitUpdateItinerary, RabbitUpdateItinerary.Builder, RabbitUpdateItineraryOrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 1001 ? (RabbitUpdateItinerary) this.command_ : RabbitUpdateItinerary.getDefaultInstance();
                }
                return this.commandCase_ == 1001 ? (RabbitUpdateItinerary) singleFieldBuilderV3.getMessage$1() : RabbitUpdateItinerary.getDefaultInstance();
            }

            public RabbitUpdateItinerary.Builder getRabbitUpdateItineraryBuilder() {
                return (RabbitUpdateItinerary.Builder) getRabbitUpdateItineraryFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitUpdateItineraryOrBuilder getRabbitUpdateItineraryOrBuilder() {
                SingleFieldBuilderV3<RabbitUpdateItinerary, RabbitUpdateItinerary.Builder, RabbitUpdateItineraryOrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 1001 || (singleFieldBuilderV3 = this.rabbitUpdateItineraryBuilder_) == null) {
                    return i2 == 1001 ? (RabbitUpdateItinerary) this.command_ : RabbitUpdateItinerary.getDefaultInstance();
                }
                return (RabbitUpdateItineraryOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitUpdateItineraryV2 getRabbitUpdateItineraryV2() {
                SingleFieldBuilderV3<RabbitUpdateItineraryV2, RabbitUpdateItineraryV2.Builder, RabbitUpdateItineraryV2OrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryV2Builder_;
                if (singleFieldBuilderV3 == null) {
                    return this.commandCase_ == 1003 ? (RabbitUpdateItineraryV2) this.command_ : RabbitUpdateItineraryV2.getDefaultInstance();
                }
                return this.commandCase_ == 1003 ? (RabbitUpdateItineraryV2) singleFieldBuilderV3.getMessage$1() : RabbitUpdateItineraryV2.getDefaultInstance();
            }

            public RabbitUpdateItineraryV2.Builder getRabbitUpdateItineraryV2Builder() {
                return (RabbitUpdateItineraryV2.Builder) getRabbitUpdateItineraryV2FieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitUpdateItineraryV2OrBuilder getRabbitUpdateItineraryV2OrBuilder() {
                SingleFieldBuilderV3<RabbitUpdateItineraryV2, RabbitUpdateItineraryV2.Builder, RabbitUpdateItineraryV2OrBuilder> singleFieldBuilderV3;
                int i2 = this.commandCase_;
                if (i2 != 1003 || (singleFieldBuilderV3 = this.rabbitUpdateItineraryV2Builder_) == null) {
                    return i2 == 1003 ? (RabbitUpdateItineraryV2) this.command_ : RabbitUpdateItineraryV2.getDefaultInstance();
                }
                return (RabbitUpdateItineraryV2OrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasBunnyAuthorizeCbl() {
                return this.commandCase_ == 1;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasBunnyBreakEnded() {
                return this.commandCase_ == 5;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasBunnyBreakStarted() {
                return this.commandCase_ == 3;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasBunnyParkingAlert() {
                return this.commandCase_ == 6;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasBunnyParkingBrakeIssue() {
                return this.commandCase_ == 8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasBunnyPpsIssue() {
                return this.commandCase_ == 7;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasBunnyRequestBreakTypes() {
                return this.commandCase_ == 4;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasBunnyRequestItinerary() {
                return this.commandCase_ == 2;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasBunnyRequestScanParcel() {
                return this.commandCase_ == 9;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasRabbitAvailableBreakTypes() {
                return this.commandCase_ == 1006;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasRabbitBreakEnded() {
                return this.commandCase_ == 1005;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasRabbitBreakStarted() {
                return this.commandCase_ == 1004;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasRabbitPpsIssue() {
                return this.commandCase_ == 1007;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasRabbitRequestDisassociate() {
                return this.commandCase_ == 1002;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasRabbitUpdateItinerary() {
                return this.commandCase_ == 1001;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public boolean hasRabbitUpdateItineraryV2() {
                return this.commandCase_ == 1003;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(Command.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeBunnyAuthorizeCbl(BunnyAuthorizeCBL bunnyAuthorizeCBL) {
                SingleFieldBuilderV3<BunnyAuthorizeCBL, BunnyAuthorizeCBL.Builder, BunnyAuthorizeCBLOrBuilder> singleFieldBuilderV3 = this.bunnyAuthorizeCblBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 1 || this.command_ == BunnyAuthorizeCBL.getDefaultInstance()) {
                        this.command_ = bunnyAuthorizeCBL;
                    } else {
                        this.command_ = BunnyAuthorizeCBL.newBuilder((BunnyAuthorizeCBL) this.command_).mergeFrom(bunnyAuthorizeCBL).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 1) {
                        singleFieldBuilderV3.mergeFrom(bunnyAuthorizeCBL);
                    }
                    this.bunnyAuthorizeCblBuilder_.setMessage(bunnyAuthorizeCBL);
                }
                this.commandCase_ = 1;
                return this;
            }

            public Builder mergeBunnyBreakEnded(BunnyBreakEnded bunnyBreakEnded) {
                SingleFieldBuilderV3<BunnyBreakEnded, BunnyBreakEnded.Builder, BunnyBreakEndedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 5 || this.command_ == BunnyBreakEnded.getDefaultInstance()) {
                        this.command_ = bunnyBreakEnded;
                    } else {
                        this.command_ = BunnyBreakEnded.newBuilder((BunnyBreakEnded) this.command_).mergeFrom(bunnyBreakEnded).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 5) {
                        singleFieldBuilderV3.mergeFrom(bunnyBreakEnded);
                    }
                    this.bunnyBreakEndedBuilder_.setMessage(bunnyBreakEnded);
                }
                this.commandCase_ = 5;
                return this;
            }

            public Builder mergeBunnyBreakStarted(BunnyBreakStarted bunnyBreakStarted) {
                SingleFieldBuilderV3<BunnyBreakStarted, BunnyBreakStarted.Builder, BunnyBreakStartedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 3 || this.command_ == BunnyBreakStarted.getDefaultInstance()) {
                        this.command_ = bunnyBreakStarted;
                    } else {
                        this.command_ = BunnyBreakStarted.newBuilder((BunnyBreakStarted) this.command_).mergeFrom(bunnyBreakStarted).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 3) {
                        singleFieldBuilderV3.mergeFrom(bunnyBreakStarted);
                    }
                    this.bunnyBreakStartedBuilder_.setMessage(bunnyBreakStarted);
                }
                this.commandCase_ = 3;
                return this;
            }

            public Builder mergeBunnyParkingAlert(BunnyParkingAlert bunnyParkingAlert) {
                SingleFieldBuilderV3<BunnyParkingAlert, BunnyParkingAlert.Builder, BunnyParkingAlertOrBuilder> singleFieldBuilderV3 = this.bunnyParkingAlertBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 6 || this.command_ == BunnyParkingAlert.getDefaultInstance()) {
                        this.command_ = bunnyParkingAlert;
                    } else {
                        this.command_ = BunnyParkingAlert.newBuilder((BunnyParkingAlert) this.command_).mergeFrom(bunnyParkingAlert).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 6) {
                        singleFieldBuilderV3.mergeFrom(bunnyParkingAlert);
                    }
                    this.bunnyParkingAlertBuilder_.setMessage(bunnyParkingAlert);
                }
                this.commandCase_ = 6;
                return this;
            }

            public Builder mergeBunnyParkingBrakeIssue(BunnyParkingBrakeIssue bunnyParkingBrakeIssue) {
                SingleFieldBuilderV3<BunnyParkingBrakeIssue, BunnyParkingBrakeIssue.Builder, BunnyParkingBrakeIssueOrBuilder> singleFieldBuilderV3 = this.bunnyParkingBrakeIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 8 || this.command_ == BunnyParkingBrakeIssue.getDefaultInstance()) {
                        this.command_ = bunnyParkingBrakeIssue;
                    } else {
                        this.command_ = BunnyParkingBrakeIssue.newBuilder((BunnyParkingBrakeIssue) this.command_).mergeFrom(bunnyParkingBrakeIssue).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 8) {
                        singleFieldBuilderV3.mergeFrom(bunnyParkingBrakeIssue);
                    }
                    this.bunnyParkingBrakeIssueBuilder_.setMessage(bunnyParkingBrakeIssue);
                }
                this.commandCase_ = 8;
                return this;
            }

            public Builder mergeBunnyPpsIssue(BunnyReportPPSIssue bunnyReportPPSIssue) {
                SingleFieldBuilderV3<BunnyReportPPSIssue, BunnyReportPPSIssue.Builder, BunnyReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.bunnyPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 7 || this.command_ == BunnyReportPPSIssue.getDefaultInstance()) {
                        this.command_ = bunnyReportPPSIssue;
                    } else {
                        this.command_ = BunnyReportPPSIssue.newBuilder((BunnyReportPPSIssue) this.command_).mergeFrom(bunnyReportPPSIssue).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 7) {
                        singleFieldBuilderV3.mergeFrom(bunnyReportPPSIssue);
                    }
                    this.bunnyPpsIssueBuilder_.setMessage(bunnyReportPPSIssue);
                }
                this.commandCase_ = 7;
                return this;
            }

            public Builder mergeBunnyRequestBreakTypes(BunnyRequestBreakTypes bunnyRequestBreakTypes) {
                SingleFieldBuilderV3<BunnyRequestBreakTypes, BunnyRequestBreakTypes.Builder, BunnyRequestBreakTypesOrBuilder> singleFieldBuilderV3 = this.bunnyRequestBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 4 || this.command_ == BunnyRequestBreakTypes.getDefaultInstance()) {
                        this.command_ = bunnyRequestBreakTypes;
                    } else {
                        this.command_ = BunnyRequestBreakTypes.newBuilder((BunnyRequestBreakTypes) this.command_).mergeFrom(bunnyRequestBreakTypes).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 4) {
                        singleFieldBuilderV3.mergeFrom(bunnyRequestBreakTypes);
                    }
                    this.bunnyRequestBreakTypesBuilder_.setMessage(bunnyRequestBreakTypes);
                }
                this.commandCase_ = 4;
                return this;
            }

            public Builder mergeBunnyRequestItinerary(BunnyRequestItinerary bunnyRequestItinerary) {
                SingleFieldBuilderV3<BunnyRequestItinerary, BunnyRequestItinerary.Builder, BunnyRequestItineraryOrBuilder> singleFieldBuilderV3 = this.bunnyRequestItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 2 || this.command_ == BunnyRequestItinerary.getDefaultInstance()) {
                        this.command_ = bunnyRequestItinerary;
                    } else {
                        this.command_ = BunnyRequestItinerary.newBuilder((BunnyRequestItinerary) this.command_).mergeFrom(bunnyRequestItinerary).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 2) {
                        singleFieldBuilderV3.mergeFrom(bunnyRequestItinerary);
                    }
                    this.bunnyRequestItineraryBuilder_.setMessage(bunnyRequestItinerary);
                }
                this.commandCase_ = 2;
                return this;
            }

            public Builder mergeBunnyRequestScanParcel(BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstop) {
                SingleFieldBuilderV3<BunnyRequestScanParcelForSubstop, BunnyRequestScanParcelForSubstop.Builder, BunnyRequestScanParcelForSubstopOrBuilder> singleFieldBuilderV3 = this.bunnyRequestScanParcelBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 9 || this.command_ == BunnyRequestScanParcelForSubstop.getDefaultInstance()) {
                        this.command_ = bunnyRequestScanParcelForSubstop;
                    } else {
                        this.command_ = BunnyRequestScanParcelForSubstop.newBuilder((BunnyRequestScanParcelForSubstop) this.command_).mergeFrom(bunnyRequestScanParcelForSubstop).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 9) {
                        singleFieldBuilderV3.mergeFrom(bunnyRequestScanParcelForSubstop);
                    }
                    this.bunnyRequestScanParcelBuilder_.setMessage(bunnyRequestScanParcelForSubstop);
                }
                this.commandCase_ = 9;
                return this;
            }

            public Builder mergeFrom(Command command) {
                if (command == Command.getDefaultInstance()) {
                    return this;
                }
                switch (AnonymousClass1.$SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Command$CommandCase[command.getCommandCase().ordinal()]) {
                    case 1:
                        mergeBunnyAuthorizeCbl(command.getBunnyAuthorizeCbl());
                        break;
                    case 2:
                        mergeBunnyRequestItinerary(command.getBunnyRequestItinerary());
                        break;
                    case 3:
                        mergeBunnyBreakStarted(command.getBunnyBreakStarted());
                        break;
                    case 4:
                        mergeBunnyRequestBreakTypes(command.getBunnyRequestBreakTypes());
                        break;
                    case 5:
                        mergeBunnyBreakEnded(command.getBunnyBreakEnded());
                        break;
                    case 6:
                        mergeBunnyParkingAlert(command.getBunnyParkingAlert());
                        break;
                    case 7:
                        mergeBunnyPpsIssue(command.getBunnyPpsIssue());
                        break;
                    case 8:
                        mergeBunnyParkingBrakeIssue(command.getBunnyParkingBrakeIssue());
                        break;
                    case 9:
                        mergeBunnyRequestScanParcel(command.getBunnyRequestScanParcel());
                        break;
                    case 10:
                        mergeRabbitUpdateItinerary(command.getRabbitUpdateItinerary());
                        break;
                    case 11:
                        mergeRabbitRequestDisassociate(command.getRabbitRequestDisassociate());
                        break;
                    case 12:
                        mergeRabbitUpdateItineraryV2(command.getRabbitUpdateItineraryV2());
                        break;
                    case 13:
                        mergeRabbitBreakStarted(command.getRabbitBreakStarted());
                        break;
                    case 14:
                        mergeRabbitBreakEnded(command.getRabbitBreakEnded());
                        break;
                    case 15:
                        mergeRabbitAvailableBreakTypes(command.getRabbitAvailableBreakTypes());
                        break;
                    case 16:
                        mergeRabbitPpsIssue(command.getRabbitPpsIssue());
                        break;
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) command).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Command command = null;
                try {
                    try {
                        Command command2 = (Command) Command.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (command2 != null) {
                            mergeFrom(command2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        Command command3 = (Command) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            command = command3;
                            if (command != null) {
                                mergeFrom(command);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (command != null) {
                        mergeFrom(command);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Command) {
                    return mergeFrom((Command) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeRabbitAvailableBreakTypes(RabbitAvailableBreakTypes rabbitAvailableBreakTypes) {
                SingleFieldBuilderV3<RabbitAvailableBreakTypes, RabbitAvailableBreakTypes.Builder, RabbitAvailableBreakTypesOrBuilder> singleFieldBuilderV3 = this.rabbitAvailableBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 1006 || this.command_ == RabbitAvailableBreakTypes.getDefaultInstance()) {
                        this.command_ = rabbitAvailableBreakTypes;
                    } else {
                        this.command_ = RabbitAvailableBreakTypes.newBuilder((RabbitAvailableBreakTypes) this.command_).mergeFrom(rabbitAvailableBreakTypes).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 1006) {
                        singleFieldBuilderV3.mergeFrom(rabbitAvailableBreakTypes);
                    }
                    this.rabbitAvailableBreakTypesBuilder_.setMessage(rabbitAvailableBreakTypes);
                }
                this.commandCase_ = 1006;
                return this;
            }

            public Builder mergeRabbitBreakEnded(RabbitBreakEnded rabbitBreakEnded) {
                SingleFieldBuilderV3<RabbitBreakEnded, RabbitBreakEnded.Builder, RabbitBreakEndedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 1005 || this.command_ == RabbitBreakEnded.getDefaultInstance()) {
                        this.command_ = rabbitBreakEnded;
                    } else {
                        this.command_ = RabbitBreakEnded.newBuilder((RabbitBreakEnded) this.command_).mergeFrom(rabbitBreakEnded).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 1005) {
                        singleFieldBuilderV3.mergeFrom(rabbitBreakEnded);
                    }
                    this.rabbitBreakEndedBuilder_.setMessage(rabbitBreakEnded);
                }
                this.commandCase_ = 1005;
                return this;
            }

            public Builder mergeRabbitBreakStarted(RabbitBreakStarted rabbitBreakStarted) {
                SingleFieldBuilderV3<RabbitBreakStarted, RabbitBreakStarted.Builder, RabbitBreakStartedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 1004 || this.command_ == RabbitBreakStarted.getDefaultInstance()) {
                        this.command_ = rabbitBreakStarted;
                    } else {
                        this.command_ = RabbitBreakStarted.newBuilder((RabbitBreakStarted) this.command_).mergeFrom(rabbitBreakStarted).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 1004) {
                        singleFieldBuilderV3.mergeFrom(rabbitBreakStarted);
                    }
                    this.rabbitBreakStartedBuilder_.setMessage(rabbitBreakStarted);
                }
                this.commandCase_ = 1004;
                return this;
            }

            public Builder mergeRabbitPpsIssue(RabbitReportPPSIssue rabbitReportPPSIssue) {
                SingleFieldBuilderV3<RabbitReportPPSIssue, RabbitReportPPSIssue.Builder, RabbitReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.rabbitPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 1007 || this.command_ == RabbitReportPPSIssue.getDefaultInstance()) {
                        this.command_ = rabbitReportPPSIssue;
                    } else {
                        this.command_ = RabbitReportPPSIssue.newBuilder((RabbitReportPPSIssue) this.command_).mergeFrom(rabbitReportPPSIssue).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 1007) {
                        singleFieldBuilderV3.mergeFrom(rabbitReportPPSIssue);
                    }
                    this.rabbitPpsIssueBuilder_.setMessage(rabbitReportPPSIssue);
                }
                this.commandCase_ = 1007;
                return this;
            }

            public Builder mergeRabbitRequestDisassociate(RabbitRequestDisassociate rabbitRequestDisassociate) {
                SingleFieldBuilderV3<RabbitRequestDisassociate, RabbitRequestDisassociate.Builder, RabbitRequestDisassociateOrBuilder> singleFieldBuilderV3 = this.rabbitRequestDisassociateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 1002 || this.command_ == RabbitRequestDisassociate.getDefaultInstance()) {
                        this.command_ = rabbitRequestDisassociate;
                    } else {
                        this.command_ = RabbitRequestDisassociate.newBuilder((RabbitRequestDisassociate) this.command_).mergeFrom(rabbitRequestDisassociate).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 1002) {
                        singleFieldBuilderV3.mergeFrom(rabbitRequestDisassociate);
                    }
                    this.rabbitRequestDisassociateBuilder_.setMessage(rabbitRequestDisassociate);
                }
                this.commandCase_ = 1002;
                return this;
            }

            public Builder mergeRabbitUpdateItinerary(RabbitUpdateItinerary rabbitUpdateItinerary) {
                SingleFieldBuilderV3<RabbitUpdateItinerary, RabbitUpdateItinerary.Builder, RabbitUpdateItineraryOrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 1001 || this.command_ == RabbitUpdateItinerary.getDefaultInstance()) {
                        this.command_ = rabbitUpdateItinerary;
                    } else {
                        this.command_ = RabbitUpdateItinerary.newBuilder((RabbitUpdateItinerary) this.command_).mergeFrom(rabbitUpdateItinerary).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 1001) {
                        singleFieldBuilderV3.mergeFrom(rabbitUpdateItinerary);
                    }
                    this.rabbitUpdateItineraryBuilder_.setMessage(rabbitUpdateItinerary);
                }
                this.commandCase_ = 1001;
                return this;
            }

            public Builder mergeRabbitUpdateItineraryV2(RabbitUpdateItineraryV2 rabbitUpdateItineraryV2) {
                SingleFieldBuilderV3<RabbitUpdateItineraryV2, RabbitUpdateItineraryV2.Builder, RabbitUpdateItineraryV2OrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryV2Builder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.commandCase_ != 1003 || this.command_ == RabbitUpdateItineraryV2.getDefaultInstance()) {
                        this.command_ = rabbitUpdateItineraryV2;
                    } else {
                        this.command_ = RabbitUpdateItineraryV2.newBuilder((RabbitUpdateItineraryV2) this.command_).mergeFrom(rabbitUpdateItineraryV2).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.commandCase_ == 1003) {
                        singleFieldBuilderV3.mergeFrom(rabbitUpdateItineraryV2);
                    }
                    this.rabbitUpdateItineraryV2Builder_.setMessage(rabbitUpdateItineraryV2);
                }
                this.commandCase_ = 1003;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
            }

            public Builder setBunnyAuthorizeCbl(BunnyAuthorizeCBL.Builder builder) {
                SingleFieldBuilderV3<BunnyAuthorizeCBL, BunnyAuthorizeCBL.Builder, BunnyAuthorizeCBLOrBuilder> singleFieldBuilderV3 = this.bunnyAuthorizeCblBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 1;
                return this;
            }

            public Builder setBunnyAuthorizeCbl(BunnyAuthorizeCBL bunnyAuthorizeCBL) {
                SingleFieldBuilderV3<BunnyAuthorizeCBL, BunnyAuthorizeCBL.Builder, BunnyAuthorizeCBLOrBuilder> singleFieldBuilderV3 = this.bunnyAuthorizeCblBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bunnyAuthorizeCBL.getClass();
                    this.command_ = bunnyAuthorizeCBL;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bunnyAuthorizeCBL);
                }
                this.commandCase_ = 1;
                return this;
            }

            public Builder setBunnyBreakEnded(BunnyBreakEnded.Builder builder) {
                SingleFieldBuilderV3<BunnyBreakEnded, BunnyBreakEnded.Builder, BunnyBreakEndedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 5;
                return this;
            }

            public Builder setBunnyBreakEnded(BunnyBreakEnded bunnyBreakEnded) {
                SingleFieldBuilderV3<BunnyBreakEnded, BunnyBreakEnded.Builder, BunnyBreakEndedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bunnyBreakEnded.getClass();
                    this.command_ = bunnyBreakEnded;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bunnyBreakEnded);
                }
                this.commandCase_ = 5;
                return this;
            }

            public Builder setBunnyBreakStarted(BunnyBreakStarted.Builder builder) {
                SingleFieldBuilderV3<BunnyBreakStarted, BunnyBreakStarted.Builder, BunnyBreakStartedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 3;
                return this;
            }

            public Builder setBunnyBreakStarted(BunnyBreakStarted bunnyBreakStarted) {
                SingleFieldBuilderV3<BunnyBreakStarted, BunnyBreakStarted.Builder, BunnyBreakStartedOrBuilder> singleFieldBuilderV3 = this.bunnyBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bunnyBreakStarted.getClass();
                    this.command_ = bunnyBreakStarted;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bunnyBreakStarted);
                }
                this.commandCase_ = 3;
                return this;
            }

            public Builder setBunnyParkingAlert(BunnyParkingAlert.Builder builder) {
                SingleFieldBuilderV3<BunnyParkingAlert, BunnyParkingAlert.Builder, BunnyParkingAlertOrBuilder> singleFieldBuilderV3 = this.bunnyParkingAlertBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 6;
                return this;
            }

            public Builder setBunnyParkingAlert(BunnyParkingAlert bunnyParkingAlert) {
                SingleFieldBuilderV3<BunnyParkingAlert, BunnyParkingAlert.Builder, BunnyParkingAlertOrBuilder> singleFieldBuilderV3 = this.bunnyParkingAlertBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bunnyParkingAlert.getClass();
                    this.command_ = bunnyParkingAlert;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bunnyParkingAlert);
                }
                this.commandCase_ = 6;
                return this;
            }

            public Builder setBunnyParkingBrakeIssue(BunnyParkingBrakeIssue.Builder builder) {
                SingleFieldBuilderV3<BunnyParkingBrakeIssue, BunnyParkingBrakeIssue.Builder, BunnyParkingBrakeIssueOrBuilder> singleFieldBuilderV3 = this.bunnyParkingBrakeIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 8;
                return this;
            }

            public Builder setBunnyParkingBrakeIssue(BunnyParkingBrakeIssue bunnyParkingBrakeIssue) {
                SingleFieldBuilderV3<BunnyParkingBrakeIssue, BunnyParkingBrakeIssue.Builder, BunnyParkingBrakeIssueOrBuilder> singleFieldBuilderV3 = this.bunnyParkingBrakeIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bunnyParkingBrakeIssue.getClass();
                    this.command_ = bunnyParkingBrakeIssue;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bunnyParkingBrakeIssue);
                }
                this.commandCase_ = 8;
                return this;
            }

            public Builder setBunnyPpsIssue(BunnyReportPPSIssue.Builder builder) {
                SingleFieldBuilderV3<BunnyReportPPSIssue, BunnyReportPPSIssue.Builder, BunnyReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.bunnyPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 7;
                return this;
            }

            public Builder setBunnyPpsIssue(BunnyReportPPSIssue bunnyReportPPSIssue) {
                SingleFieldBuilderV3<BunnyReportPPSIssue, BunnyReportPPSIssue.Builder, BunnyReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.bunnyPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bunnyReportPPSIssue.getClass();
                    this.command_ = bunnyReportPPSIssue;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bunnyReportPPSIssue);
                }
                this.commandCase_ = 7;
                return this;
            }

            public Builder setBunnyRequestBreakTypes(BunnyRequestBreakTypes.Builder builder) {
                SingleFieldBuilderV3<BunnyRequestBreakTypes, BunnyRequestBreakTypes.Builder, BunnyRequestBreakTypesOrBuilder> singleFieldBuilderV3 = this.bunnyRequestBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 4;
                return this;
            }

            public Builder setBunnyRequestBreakTypes(BunnyRequestBreakTypes bunnyRequestBreakTypes) {
                SingleFieldBuilderV3<BunnyRequestBreakTypes, BunnyRequestBreakTypes.Builder, BunnyRequestBreakTypesOrBuilder> singleFieldBuilderV3 = this.bunnyRequestBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bunnyRequestBreakTypes.getClass();
                    this.command_ = bunnyRequestBreakTypes;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bunnyRequestBreakTypes);
                }
                this.commandCase_ = 4;
                return this;
            }

            public Builder setBunnyRequestItinerary(BunnyRequestItinerary.Builder builder) {
                SingleFieldBuilderV3<BunnyRequestItinerary, BunnyRequestItinerary.Builder, BunnyRequestItineraryOrBuilder> singleFieldBuilderV3 = this.bunnyRequestItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 2;
                return this;
            }

            public Builder setBunnyRequestItinerary(BunnyRequestItinerary bunnyRequestItinerary) {
                SingleFieldBuilderV3<BunnyRequestItinerary, BunnyRequestItinerary.Builder, BunnyRequestItineraryOrBuilder> singleFieldBuilderV3 = this.bunnyRequestItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bunnyRequestItinerary.getClass();
                    this.command_ = bunnyRequestItinerary;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bunnyRequestItinerary);
                }
                this.commandCase_ = 2;
                return this;
            }

            public Builder setBunnyRequestScanParcel(BunnyRequestScanParcelForSubstop.Builder builder) {
                SingleFieldBuilderV3<BunnyRequestScanParcelForSubstop, BunnyRequestScanParcelForSubstop.Builder, BunnyRequestScanParcelForSubstopOrBuilder> singleFieldBuilderV3 = this.bunnyRequestScanParcelBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 9;
                return this;
            }

            public Builder setBunnyRequestScanParcel(BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstop) {
                SingleFieldBuilderV3<BunnyRequestScanParcelForSubstop, BunnyRequestScanParcelForSubstop.Builder, BunnyRequestScanParcelForSubstopOrBuilder> singleFieldBuilderV3 = this.bunnyRequestScanParcelBuilder_;
                if (singleFieldBuilderV3 == null) {
                    bunnyRequestScanParcelForSubstop.getClass();
                    this.command_ = bunnyRequestScanParcelForSubstop;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(bunnyRequestScanParcelForSubstop);
                }
                this.commandCase_ = 9;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            public Builder setRabbitAvailableBreakTypes(RabbitAvailableBreakTypes.Builder builder) {
                SingleFieldBuilderV3<RabbitAvailableBreakTypes, RabbitAvailableBreakTypes.Builder, RabbitAvailableBreakTypesOrBuilder> singleFieldBuilderV3 = this.rabbitAvailableBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 1006;
                return this;
            }

            public Builder setRabbitAvailableBreakTypes(RabbitAvailableBreakTypes rabbitAvailableBreakTypes) {
                SingleFieldBuilderV3<RabbitAvailableBreakTypes, RabbitAvailableBreakTypes.Builder, RabbitAvailableBreakTypesOrBuilder> singleFieldBuilderV3 = this.rabbitAvailableBreakTypesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    rabbitAvailableBreakTypes.getClass();
                    this.command_ = rabbitAvailableBreakTypes;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(rabbitAvailableBreakTypes);
                }
                this.commandCase_ = 1006;
                return this;
            }

            public Builder setRabbitBreakEnded(RabbitBreakEnded.Builder builder) {
                SingleFieldBuilderV3<RabbitBreakEnded, RabbitBreakEnded.Builder, RabbitBreakEndedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 1005;
                return this;
            }

            public Builder setRabbitBreakEnded(RabbitBreakEnded rabbitBreakEnded) {
                SingleFieldBuilderV3<RabbitBreakEnded, RabbitBreakEnded.Builder, RabbitBreakEndedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakEndedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    rabbitBreakEnded.getClass();
                    this.command_ = rabbitBreakEnded;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(rabbitBreakEnded);
                }
                this.commandCase_ = 1005;
                return this;
            }

            public Builder setRabbitBreakStarted(RabbitBreakStarted.Builder builder) {
                SingleFieldBuilderV3<RabbitBreakStarted, RabbitBreakStarted.Builder, RabbitBreakStartedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 1004;
                return this;
            }

            public Builder setRabbitBreakStarted(RabbitBreakStarted rabbitBreakStarted) {
                SingleFieldBuilderV3<RabbitBreakStarted, RabbitBreakStarted.Builder, RabbitBreakStartedOrBuilder> singleFieldBuilderV3 = this.rabbitBreakStartedBuilder_;
                if (singleFieldBuilderV3 == null) {
                    rabbitBreakStarted.getClass();
                    this.command_ = rabbitBreakStarted;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(rabbitBreakStarted);
                }
                this.commandCase_ = 1004;
                return this;
            }

            public Builder setRabbitPpsIssue(RabbitReportPPSIssue.Builder builder) {
                SingleFieldBuilderV3<RabbitReportPPSIssue, RabbitReportPPSIssue.Builder, RabbitReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.rabbitPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 1007;
                return this;
            }

            public Builder setRabbitPpsIssue(RabbitReportPPSIssue rabbitReportPPSIssue) {
                SingleFieldBuilderV3<RabbitReportPPSIssue, RabbitReportPPSIssue.Builder, RabbitReportPPSIssueOrBuilder> singleFieldBuilderV3 = this.rabbitPpsIssueBuilder_;
                if (singleFieldBuilderV3 == null) {
                    rabbitReportPPSIssue.getClass();
                    this.command_ = rabbitReportPPSIssue;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(rabbitReportPPSIssue);
                }
                this.commandCase_ = 1007;
                return this;
            }

            public Builder setRabbitRequestDisassociate(RabbitRequestDisassociate.Builder builder) {
                SingleFieldBuilderV3<RabbitRequestDisassociate, RabbitRequestDisassociate.Builder, RabbitRequestDisassociateOrBuilder> singleFieldBuilderV3 = this.rabbitRequestDisassociateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 1002;
                return this;
            }

            public Builder setRabbitRequestDisassociate(RabbitRequestDisassociate rabbitRequestDisassociate) {
                SingleFieldBuilderV3<RabbitRequestDisassociate, RabbitRequestDisassociate.Builder, RabbitRequestDisassociateOrBuilder> singleFieldBuilderV3 = this.rabbitRequestDisassociateBuilder_;
                if (singleFieldBuilderV3 == null) {
                    rabbitRequestDisassociate.getClass();
                    this.command_ = rabbitRequestDisassociate;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(rabbitRequestDisassociate);
                }
                this.commandCase_ = 1002;
                return this;
            }

            public Builder setRabbitUpdateItinerary(RabbitUpdateItinerary.Builder builder) {
                SingleFieldBuilderV3<RabbitUpdateItinerary, RabbitUpdateItinerary.Builder, RabbitUpdateItineraryOrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 1001;
                return this;
            }

            public Builder setRabbitUpdateItinerary(RabbitUpdateItinerary rabbitUpdateItinerary) {
                SingleFieldBuilderV3<RabbitUpdateItinerary, RabbitUpdateItinerary.Builder, RabbitUpdateItineraryOrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryBuilder_;
                if (singleFieldBuilderV3 == null) {
                    rabbitUpdateItinerary.getClass();
                    this.command_ = rabbitUpdateItinerary;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(rabbitUpdateItinerary);
                }
                this.commandCase_ = 1001;
                return this;
            }

            public Builder setRabbitUpdateItineraryV2(RabbitUpdateItineraryV2.Builder builder) {
                SingleFieldBuilderV3<RabbitUpdateItineraryV2, RabbitUpdateItineraryV2.Builder, RabbitUpdateItineraryV2OrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryV2Builder_;
                if (singleFieldBuilderV3 == null) {
                    this.command_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.commandCase_ = 1003;
                return this;
            }

            public Builder setRabbitUpdateItineraryV2(RabbitUpdateItineraryV2 rabbitUpdateItineraryV2) {
                SingleFieldBuilderV3<RabbitUpdateItineraryV2, RabbitUpdateItineraryV2.Builder, RabbitUpdateItineraryV2OrBuilder> singleFieldBuilderV3 = this.rabbitUpdateItineraryV2Builder_;
                if (singleFieldBuilderV3 == null) {
                    rabbitUpdateItineraryV2.getClass();
                    this.command_ = rabbitUpdateItineraryV2;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(rabbitUpdateItineraryV2);
                }
                this.commandCase_ = 1003;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }
        }

        public static final class BunnyAuthorizeCBL extends GeneratedMessageV3 implements BunnyAuthorizeCBLOrBuilder {
            public static final int CODE_FIELD_NUMBER = 1;
            private static final BunnyAuthorizeCBL DEFAULT_INSTANCE = new BunnyAuthorizeCBL();
            private static final Parser<BunnyAuthorizeCBL> PARSER = new AbstractParser<BunnyAuthorizeCBL>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.BunnyAuthorizeCBL.1
                @Override // com.google.protobuf.Parser
                public BunnyAuthorizeCBL parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BunnyAuthorizeCBL(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private volatile Object code_;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BunnyAuthorizeCBLOrBuilder {
                private Object code_;

                private Builder() {
                    this.code_ = "";
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.code_ = "";
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyAuthorizeCBL_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyAuthorizeCBL build() {
                    BunnyAuthorizeCBL bunnyAuthorizeCBLBuildPartial = buildPartial();
                    if (bunnyAuthorizeCBLBuildPartial.isInitialized()) {
                        return bunnyAuthorizeCBLBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyAuthorizeCBLBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyAuthorizeCBL buildPartial() {
                    BunnyAuthorizeCBL bunnyAuthorizeCBL = new BunnyAuthorizeCBL(this);
                    bunnyAuthorizeCBL.code_ = this.code_;
                    onBuilt();
                    return bunnyAuthorizeCBL;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    this.code_ = "";
                    return this;
                }

                public Builder clearCode() {
                    this.code_ = BunnyAuthorizeCBL.getDefaultInstance().getCode();
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyAuthorizeCBLOrBuilder
                public String getCode() {
                    Object obj = this.code_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.code_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyAuthorizeCBLOrBuilder
                public ByteString getCodeBytes() {
                    Object obj = this.code_;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.code_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BunnyAuthorizeCBL getDefaultInstanceForType() {
                    return BunnyAuthorizeCBL.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyAuthorizeCBL_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyAuthorizeCBL_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyAuthorizeCBL.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(BunnyAuthorizeCBL bunnyAuthorizeCBL) {
                    if (bunnyAuthorizeCBL == BunnyAuthorizeCBL.getDefaultInstance()) {
                        return this;
                    }
                    if (!bunnyAuthorizeCBL.getCode().isEmpty()) {
                        this.code_ = bunnyAuthorizeCBL.code_;
                        onChanged();
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyAuthorizeCBL).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BunnyAuthorizeCBL bunnyAuthorizeCBL = null;
                    try {
                        try {
                            BunnyAuthorizeCBL bunnyAuthorizeCBL2 = (BunnyAuthorizeCBL) BunnyAuthorizeCBL.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (bunnyAuthorizeCBL2 != null) {
                                mergeFrom(bunnyAuthorizeCBL2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BunnyAuthorizeCBL bunnyAuthorizeCBL3 = (BunnyAuthorizeCBL) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                bunnyAuthorizeCBL = bunnyAuthorizeCBL3;
                                if (bunnyAuthorizeCBL != null) {
                                    mergeFrom(bunnyAuthorizeCBL);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bunnyAuthorizeCBL != null) {
                            mergeFrom(bunnyAuthorizeCBL);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BunnyAuthorizeCBL) {
                        return mergeFrom((BunnyAuthorizeCBL) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                public Builder setCode(String str) {
                    str.getClass();
                    this.code_ = str;
                    onChanged();
                    return this;
                }

                public Builder setCodeBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.code_ = byteString;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BunnyAuthorizeCBL() {
                this.memoizedIsInitialized = (byte) -1;
                this.code_ = "";
            }

            public /* synthetic */ BunnyAuthorizeCBL(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BunnyAuthorizeCBL(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        this.code_ = codedInputStream.readStringRequireUtf8();
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BunnyAuthorizeCBL(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BunnyAuthorizeCBL(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BunnyAuthorizeCBL getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyAuthorizeCBL_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BunnyAuthorizeCBL bunnyAuthorizeCBL) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyAuthorizeCBL);
            }

            public static BunnyAuthorizeCBL parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BunnyAuthorizeCBL) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BunnyAuthorizeCBL parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyAuthorizeCBL) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyAuthorizeCBL parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BunnyAuthorizeCBL parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BunnyAuthorizeCBL parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BunnyAuthorizeCBL) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BunnyAuthorizeCBL parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyAuthorizeCBL) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BunnyAuthorizeCBL parseFrom(InputStream inputStream) throws IOException {
                return (BunnyAuthorizeCBL) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BunnyAuthorizeCBL parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyAuthorizeCBL) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyAuthorizeCBL parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BunnyAuthorizeCBL parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BunnyAuthorizeCBL parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BunnyAuthorizeCBL parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BunnyAuthorizeCBL> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BunnyAuthorizeCBL)) {
                    return super.equals(obj);
                }
                BunnyAuthorizeCBL bunnyAuthorizeCBL = (BunnyAuthorizeCBL) obj;
                return getCode().equals(bunnyAuthorizeCBL.getCode()) && this.unknownFields.equals(bunnyAuthorizeCBL.unknownFields);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyAuthorizeCBLOrBuilder
            public String getCode() {
                Object obj = this.code_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.code_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyAuthorizeCBLOrBuilder
            public ByteString getCodeBytes() {
                Object obj = this.code_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.code_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyAuthorizeCBL getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BunnyAuthorizeCBL> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (!getCodeBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.code_) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unknownFields.fields.hashCode() + ((getCode().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyAuthorizeCBL_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyAuthorizeCBL.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BunnyAuthorizeCBL();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (!getCodeBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.code_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BunnyAuthorizeCBLOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            String getCode();

            ByteString getCodeBytes();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class BunnyBreakEnded extends GeneratedMessageV3 implements BunnyBreakEndedOrBuilder {
            public static final int BREAK_FIELD_NUMBER = 1;
            private static final BunnyBreakEnded DEFAULT_INSTANCE = new BunnyBreakEnded();
            private static final Parser<BunnyBreakEnded> PARSER = new AbstractParser<BunnyBreakEnded>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakEnded.1
                @Override // com.google.protobuf.Parser
                public BunnyBreakEnded parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BunnyBreakEnded(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private BreakOuterClass.Break break_;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BunnyBreakEndedOrBuilder {
                private SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> breakBuilder_;
                private BreakOuterClass.Break break_;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                private SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> getBreakFieldBuilder() {
                    if (this.breakBuilder_ == null) {
                        this.breakBuilder_ = new SingleFieldBuilderV3<>(getBreak(), getParentForChildren(), isClean());
                        this.break_ = null;
                    }
                    return this.breakBuilder_;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakEnded_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyBreakEnded build() {
                    BunnyBreakEnded bunnyBreakEndedBuildPartial = buildPartial();
                    if (bunnyBreakEndedBuildPartial.isInitialized()) {
                        return bunnyBreakEndedBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyBreakEndedBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyBreakEnded buildPartial() {
                    BunnyBreakEnded bunnyBreakEnded = new BunnyBreakEnded(this);
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        bunnyBreakEnded.break_ = this.break_;
                    } else {
                        bunnyBreakEnded.break_ = (BreakOuterClass.Break) singleFieldBuilderV3.build();
                    }
                    onBuilt();
                    return bunnyBreakEnded;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    if (this.breakBuilder_ == null) {
                        this.break_ = null;
                        return this;
                    }
                    this.break_ = null;
                    this.breakBuilder_ = null;
                    return this;
                }

                public Builder clearBreak() {
                    if (this.breakBuilder_ == null) {
                        this.break_ = null;
                        onChanged();
                        return this;
                    }
                    this.break_ = null;
                    this.breakBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakEndedOrBuilder
                public BreakOuterClass.Break getBreak() {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (BreakOuterClass.Break) singleFieldBuilderV3.getMessage$1();
                    }
                    BreakOuterClass.Break r1 = this.break_;
                    return r1 == null ? BreakOuterClass.Break.getDefaultInstance() : r1;
                }

                public BreakOuterClass.Break.Builder getBreakBuilder() {
                    onChanged();
                    return (BreakOuterClass.Break.Builder) getBreakFieldBuilder().getBuilder();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakEndedOrBuilder
                public BreakOuterClass.BreakOrBuilder getBreakOrBuilder() {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (BreakOuterClass.BreakOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    BreakOuterClass.Break r1 = this.break_;
                    return r1 == null ? BreakOuterClass.Break.getDefaultInstance() : r1;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BunnyBreakEnded getDefaultInstanceForType() {
                    return BunnyBreakEnded.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakEnded_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakEndedOrBuilder
                public boolean hasBreak() {
                    return (this.breakBuilder_ == null && this.break_ == null) ? false : true;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakEnded_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyBreakEnded.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeBreak(BreakOuterClass.Break r2) {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.mergeFrom(r2);
                        return this;
                    }
                    BreakOuterClass.Break r0 = this.break_;
                    if (r0 != null) {
                        this.break_ = BreakOuterClass.Break.newBuilder(r0).mergeFrom(r2).buildPartial();
                    } else {
                        this.break_ = r2;
                    }
                    onChanged();
                    return this;
                }

                public Builder mergeFrom(BunnyBreakEnded bunnyBreakEnded) {
                    if (bunnyBreakEnded == BunnyBreakEnded.getDefaultInstance()) {
                        return this;
                    }
                    if (bunnyBreakEnded.hasBreak()) {
                        mergeBreak(bunnyBreakEnded.getBreak());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyBreakEnded).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BunnyBreakEnded bunnyBreakEnded = null;
                    try {
                        try {
                            BunnyBreakEnded bunnyBreakEnded2 = (BunnyBreakEnded) BunnyBreakEnded.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (bunnyBreakEnded2 != null) {
                                mergeFrom(bunnyBreakEnded2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BunnyBreakEnded bunnyBreakEnded3 = (BunnyBreakEnded) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                bunnyBreakEnded = bunnyBreakEnded3;
                                if (bunnyBreakEnded != null) {
                                    mergeFrom(bunnyBreakEnded);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bunnyBreakEnded != null) {
                            mergeFrom(bunnyBreakEnded);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BunnyBreakEnded) {
                        return mergeFrom((BunnyBreakEnded) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                public Builder setBreak(BreakOuterClass.Break.Builder builder) {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(builder.build());
                        return this;
                    }
                    this.break_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setBreak(BreakOuterClass.Break r2) {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(r2);
                        return this;
                    }
                    r2.getClass();
                    this.break_ = r2;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BunnyBreakEnded() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ BunnyBreakEnded(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BunnyBreakEnded(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        BreakOuterClass.Break r2 = this.break_;
                                        BreakOuterClass.Break.Builder builder = r2 != null ? r2.toBuilder() : null;
                                        BreakOuterClass.Break r3 = (BreakOuterClass.Break) codedInputStream.readMessage(BreakOuterClass.Break.parser(), extensionRegistryLite);
                                        this.break_ = r3;
                                        if (builder != null) {
                                            builder.mergeFrom(r3);
                                            this.break_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BunnyBreakEnded(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BunnyBreakEnded(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BunnyBreakEnded getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakEnded_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BunnyBreakEnded bunnyBreakEnded) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyBreakEnded);
            }

            public static BunnyBreakEnded parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BunnyBreakEnded) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BunnyBreakEnded parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyBreakEnded) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyBreakEnded parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BunnyBreakEnded parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BunnyBreakEnded parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BunnyBreakEnded) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BunnyBreakEnded parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyBreakEnded) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BunnyBreakEnded parseFrom(InputStream inputStream) throws IOException {
                return (BunnyBreakEnded) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BunnyBreakEnded parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyBreakEnded) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyBreakEnded parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BunnyBreakEnded parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BunnyBreakEnded parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BunnyBreakEnded parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BunnyBreakEnded> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BunnyBreakEnded)) {
                    return super.equals(obj);
                }
                BunnyBreakEnded bunnyBreakEnded = (BunnyBreakEnded) obj;
                if (hasBreak() != bunnyBreakEnded.hasBreak()) {
                    return false;
                }
                return (!hasBreak() || getBreak().equals(bunnyBreakEnded.getBreak())) && this.unknownFields.equals(bunnyBreakEnded.unknownFields);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakEndedOrBuilder
            public BreakOuterClass.Break getBreak() {
                BreakOuterClass.Break r0 = this.break_;
                return r0 == null ? BreakOuterClass.Break.getDefaultInstance() : r0;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakEndedOrBuilder
            public BreakOuterClass.BreakOrBuilder getBreakOrBuilder() {
                return getBreak();
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyBreakEnded getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BunnyBreakEnded> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.break_ != null ? CodedOutputStream.computeMessageSize(1, getBreak()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakEndedOrBuilder
            public boolean hasBreak() {
                return this.break_ != null;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasBreak()) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getBreak().hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakEnded_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyBreakEnded.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BunnyBreakEnded();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.break_ != null) {
                    codedOutputStream.writeMessage(1, getBreak());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BunnyBreakEndedOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            BreakOuterClass.Break getBreak();

            BreakOuterClass.BreakOrBuilder getBreakOrBuilder();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            boolean hasBreak();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class BunnyBreakStarted extends GeneratedMessageV3 implements BunnyBreakStartedOrBuilder {
            public static final int BREAK_FIELD_NUMBER = 1;
            private static final BunnyBreakStarted DEFAULT_INSTANCE = new BunnyBreakStarted();
            private static final Parser<BunnyBreakStarted> PARSER = new AbstractParser<BunnyBreakStarted>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakStarted.1
                @Override // com.google.protobuf.Parser
                public BunnyBreakStarted parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BunnyBreakStarted(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private BreakOuterClass.Break break_;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BunnyBreakStartedOrBuilder {
                private SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> breakBuilder_;
                private BreakOuterClass.Break break_;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                private SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> getBreakFieldBuilder() {
                    if (this.breakBuilder_ == null) {
                        this.breakBuilder_ = new SingleFieldBuilderV3<>(getBreak(), getParentForChildren(), isClean());
                        this.break_ = null;
                    }
                    return this.breakBuilder_;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakStarted_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyBreakStarted build() {
                    BunnyBreakStarted bunnyBreakStartedBuildPartial = buildPartial();
                    if (bunnyBreakStartedBuildPartial.isInitialized()) {
                        return bunnyBreakStartedBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyBreakStartedBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyBreakStarted buildPartial() {
                    BunnyBreakStarted bunnyBreakStarted = new BunnyBreakStarted(this);
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        bunnyBreakStarted.break_ = this.break_;
                    } else {
                        bunnyBreakStarted.break_ = (BreakOuterClass.Break) singleFieldBuilderV3.build();
                    }
                    onBuilt();
                    return bunnyBreakStarted;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    if (this.breakBuilder_ == null) {
                        this.break_ = null;
                        return this;
                    }
                    this.break_ = null;
                    this.breakBuilder_ = null;
                    return this;
                }

                public Builder clearBreak() {
                    if (this.breakBuilder_ == null) {
                        this.break_ = null;
                        onChanged();
                        return this;
                    }
                    this.break_ = null;
                    this.breakBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakStartedOrBuilder
                public BreakOuterClass.Break getBreak() {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (BreakOuterClass.Break) singleFieldBuilderV3.getMessage$1();
                    }
                    BreakOuterClass.Break r1 = this.break_;
                    return r1 == null ? BreakOuterClass.Break.getDefaultInstance() : r1;
                }

                public BreakOuterClass.Break.Builder getBreakBuilder() {
                    onChanged();
                    return (BreakOuterClass.Break.Builder) getBreakFieldBuilder().getBuilder();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakStartedOrBuilder
                public BreakOuterClass.BreakOrBuilder getBreakOrBuilder() {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (BreakOuterClass.BreakOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    BreakOuterClass.Break r1 = this.break_;
                    return r1 == null ? BreakOuterClass.Break.getDefaultInstance() : r1;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BunnyBreakStarted getDefaultInstanceForType() {
                    return BunnyBreakStarted.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakStarted_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakStartedOrBuilder
                public boolean hasBreak() {
                    return (this.breakBuilder_ == null && this.break_ == null) ? false : true;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakStarted_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyBreakStarted.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeBreak(BreakOuterClass.Break r2) {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.mergeFrom(r2);
                        return this;
                    }
                    BreakOuterClass.Break r0 = this.break_;
                    if (r0 != null) {
                        this.break_ = BreakOuterClass.Break.newBuilder(r0).mergeFrom(r2).buildPartial();
                    } else {
                        this.break_ = r2;
                    }
                    onChanged();
                    return this;
                }

                public Builder mergeFrom(BunnyBreakStarted bunnyBreakStarted) {
                    if (bunnyBreakStarted == BunnyBreakStarted.getDefaultInstance()) {
                        return this;
                    }
                    if (bunnyBreakStarted.hasBreak()) {
                        mergeBreak(bunnyBreakStarted.getBreak());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyBreakStarted).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BunnyBreakStarted bunnyBreakStarted = null;
                    try {
                        try {
                            BunnyBreakStarted bunnyBreakStarted2 = (BunnyBreakStarted) BunnyBreakStarted.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (bunnyBreakStarted2 != null) {
                                mergeFrom(bunnyBreakStarted2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BunnyBreakStarted bunnyBreakStarted3 = (BunnyBreakStarted) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                bunnyBreakStarted = bunnyBreakStarted3;
                                if (bunnyBreakStarted != null) {
                                    mergeFrom(bunnyBreakStarted);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bunnyBreakStarted != null) {
                            mergeFrom(bunnyBreakStarted);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BunnyBreakStarted) {
                        return mergeFrom((BunnyBreakStarted) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                public Builder setBreak(BreakOuterClass.Break.Builder builder) {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(builder.build());
                        return this;
                    }
                    this.break_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setBreak(BreakOuterClass.Break r2) {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(r2);
                        return this;
                    }
                    r2.getClass();
                    this.break_ = r2;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BunnyBreakStarted() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ BunnyBreakStarted(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BunnyBreakStarted(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        BreakOuterClass.Break r2 = this.break_;
                                        BreakOuterClass.Break.Builder builder = r2 != null ? r2.toBuilder() : null;
                                        BreakOuterClass.Break r3 = (BreakOuterClass.Break) codedInputStream.readMessage(BreakOuterClass.Break.parser(), extensionRegistryLite);
                                        this.break_ = r3;
                                        if (builder != null) {
                                            builder.mergeFrom(r3);
                                            this.break_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BunnyBreakStarted(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BunnyBreakStarted(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BunnyBreakStarted getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakStarted_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BunnyBreakStarted bunnyBreakStarted) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyBreakStarted);
            }

            public static BunnyBreakStarted parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BunnyBreakStarted) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BunnyBreakStarted parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyBreakStarted) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyBreakStarted parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BunnyBreakStarted parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BunnyBreakStarted parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BunnyBreakStarted) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BunnyBreakStarted parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyBreakStarted) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BunnyBreakStarted parseFrom(InputStream inputStream) throws IOException {
                return (BunnyBreakStarted) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BunnyBreakStarted parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyBreakStarted) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyBreakStarted parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BunnyBreakStarted parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BunnyBreakStarted parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BunnyBreakStarted parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BunnyBreakStarted> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BunnyBreakStarted)) {
                    return super.equals(obj);
                }
                BunnyBreakStarted bunnyBreakStarted = (BunnyBreakStarted) obj;
                if (hasBreak() != bunnyBreakStarted.hasBreak()) {
                    return false;
                }
                return (!hasBreak() || getBreak().equals(bunnyBreakStarted.getBreak())) && this.unknownFields.equals(bunnyBreakStarted.unknownFields);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakStartedOrBuilder
            public BreakOuterClass.Break getBreak() {
                BreakOuterClass.Break r0 = this.break_;
                return r0 == null ? BreakOuterClass.Break.getDefaultInstance() : r0;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakStartedOrBuilder
            public BreakOuterClass.BreakOrBuilder getBreakOrBuilder() {
                return getBreak();
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyBreakStarted getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BunnyBreakStarted> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.break_ != null ? CodedOutputStream.computeMessageSize(1, getBreak()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyBreakStartedOrBuilder
            public boolean hasBreak() {
                return this.break_ != null;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasBreak()) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getBreak().hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakStarted_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyBreakStarted.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BunnyBreakStarted();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.break_ != null) {
                    codedOutputStream.writeMessage(1, getBreak());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BunnyBreakStartedOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            BreakOuterClass.Break getBreak();

            BreakOuterClass.BreakOrBuilder getBreakOrBuilder();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            boolean hasBreak();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class BunnyParkingAlert extends GeneratedMessageV3 implements BunnyParkingAlertOrBuilder {
            private static final BunnyParkingAlert DEFAULT_INSTANCE = new BunnyParkingAlert();
            private static final Parser<BunnyParkingAlert> PARSER = new AbstractParser<BunnyParkingAlert>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.BunnyParkingAlert.1
                @Override // com.google.protobuf.Parser
                public BunnyParkingAlert parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BunnyParkingAlert(codedInputStream, extensionRegistryLite, 0);
                }
            };
            public static final int PPSALERT_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private PpsAlert.PPSAlert ppsAlert_;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BunnyParkingAlertOrBuilder {
                private SingleFieldBuilderV3<PpsAlert.PPSAlert, PpsAlert.PPSAlert.Builder, PpsAlert.PPSAlertOrBuilder> ppsAlertBuilder_;
                private PpsAlert.PPSAlert ppsAlert_;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingAlert_descriptor;
                }

                private SingleFieldBuilderV3<PpsAlert.PPSAlert, PpsAlert.PPSAlert.Builder, PpsAlert.PPSAlertOrBuilder> getPpsAlertFieldBuilder() {
                    if (this.ppsAlertBuilder_ == null) {
                        this.ppsAlertBuilder_ = new SingleFieldBuilderV3<>(getPpsAlert(), getParentForChildren(), isClean());
                        this.ppsAlert_ = null;
                    }
                    return this.ppsAlertBuilder_;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyParkingAlert build() {
                    BunnyParkingAlert bunnyParkingAlertBuildPartial = buildPartial();
                    if (bunnyParkingAlertBuildPartial.isInitialized()) {
                        return bunnyParkingAlertBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyParkingAlertBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyParkingAlert buildPartial() {
                    BunnyParkingAlert bunnyParkingAlert = new BunnyParkingAlert(this);
                    SingleFieldBuilderV3<PpsAlert.PPSAlert, PpsAlert.PPSAlert.Builder, PpsAlert.PPSAlertOrBuilder> singleFieldBuilderV3 = this.ppsAlertBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        bunnyParkingAlert.ppsAlert_ = this.ppsAlert_;
                    } else {
                        bunnyParkingAlert.ppsAlert_ = (PpsAlert.PPSAlert) singleFieldBuilderV3.build();
                    }
                    onBuilt();
                    return bunnyParkingAlert;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    if (this.ppsAlertBuilder_ == null) {
                        this.ppsAlert_ = null;
                        return this;
                    }
                    this.ppsAlert_ = null;
                    this.ppsAlertBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                public Builder clearPpsAlert() {
                    if (this.ppsAlertBuilder_ == null) {
                        this.ppsAlert_ = null;
                        onChanged();
                        return this;
                    }
                    this.ppsAlert_ = null;
                    this.ppsAlertBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BunnyParkingAlert getDefaultInstanceForType() {
                    return BunnyParkingAlert.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingAlert_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyParkingAlertOrBuilder
                public PpsAlert.PPSAlert getPpsAlert() {
                    SingleFieldBuilderV3<PpsAlert.PPSAlert, PpsAlert.PPSAlert.Builder, PpsAlert.PPSAlertOrBuilder> singleFieldBuilderV3 = this.ppsAlertBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (PpsAlert.PPSAlert) singleFieldBuilderV3.getMessage$1();
                    }
                    PpsAlert.PPSAlert pPSAlert = this.ppsAlert_;
                    return pPSAlert == null ? PpsAlert.PPSAlert.getDefaultInstance() : pPSAlert;
                }

                public PpsAlert.PPSAlert.Builder getPpsAlertBuilder() {
                    onChanged();
                    return (PpsAlert.PPSAlert.Builder) getPpsAlertFieldBuilder().getBuilder();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyParkingAlertOrBuilder
                public PpsAlert.PPSAlertOrBuilder getPpsAlertOrBuilder() {
                    SingleFieldBuilderV3<PpsAlert.PPSAlert, PpsAlert.PPSAlert.Builder, PpsAlert.PPSAlertOrBuilder> singleFieldBuilderV3 = this.ppsAlertBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (PpsAlert.PPSAlertOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    PpsAlert.PPSAlert pPSAlert = this.ppsAlert_;
                    return pPSAlert == null ? PpsAlert.PPSAlert.getDefaultInstance() : pPSAlert;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyParkingAlertOrBuilder
                public boolean hasPpsAlert() {
                    return (this.ppsAlertBuilder_ == null && this.ppsAlert_ == null) ? false : true;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingAlert_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyParkingAlert.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(BunnyParkingAlert bunnyParkingAlert) {
                    if (bunnyParkingAlert == BunnyParkingAlert.getDefaultInstance()) {
                        return this;
                    }
                    if (bunnyParkingAlert.hasPpsAlert()) {
                        mergePpsAlert(bunnyParkingAlert.getPpsAlert());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyParkingAlert).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BunnyParkingAlert bunnyParkingAlert = null;
                    try {
                        try {
                            BunnyParkingAlert bunnyParkingAlert2 = (BunnyParkingAlert) BunnyParkingAlert.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (bunnyParkingAlert2 != null) {
                                mergeFrom(bunnyParkingAlert2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BunnyParkingAlert bunnyParkingAlert3 = (BunnyParkingAlert) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                bunnyParkingAlert = bunnyParkingAlert3;
                                if (bunnyParkingAlert != null) {
                                    mergeFrom(bunnyParkingAlert);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bunnyParkingAlert != null) {
                            mergeFrom(bunnyParkingAlert);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BunnyParkingAlert) {
                        return mergeFrom((BunnyParkingAlert) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergePpsAlert(PpsAlert.PPSAlert pPSAlert) {
                    SingleFieldBuilderV3<PpsAlert.PPSAlert, PpsAlert.PPSAlert.Builder, PpsAlert.PPSAlertOrBuilder> singleFieldBuilderV3 = this.ppsAlertBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.mergeFrom(pPSAlert);
                        return this;
                    }
                    PpsAlert.PPSAlert pPSAlert2 = this.ppsAlert_;
                    if (pPSAlert2 != null) {
                        this.ppsAlert_ = PpsAlert.PPSAlert.newBuilder(pPSAlert2).mergeFrom(pPSAlert).buildPartial();
                    } else {
                        this.ppsAlert_ = pPSAlert;
                    }
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                public Builder setPpsAlert(PpsAlert.PPSAlert.Builder builder) {
                    SingleFieldBuilderV3<PpsAlert.PPSAlert, PpsAlert.PPSAlert.Builder, PpsAlert.PPSAlertOrBuilder> singleFieldBuilderV3 = this.ppsAlertBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(builder.build());
                        return this;
                    }
                    this.ppsAlert_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setPpsAlert(PpsAlert.PPSAlert pPSAlert) {
                    SingleFieldBuilderV3<PpsAlert.PPSAlert, PpsAlert.PPSAlert.Builder, PpsAlert.PPSAlertOrBuilder> singleFieldBuilderV3 = this.ppsAlertBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(pPSAlert);
                        return this;
                    }
                    pPSAlert.getClass();
                    this.ppsAlert_ = pPSAlert;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BunnyParkingAlert() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ BunnyParkingAlert(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BunnyParkingAlert(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        PpsAlert.PPSAlert pPSAlert = this.ppsAlert_;
                                        PpsAlert.PPSAlert.Builder builder = pPSAlert != null ? pPSAlert.toBuilder() : null;
                                        PpsAlert.PPSAlert pPSAlert2 = (PpsAlert.PPSAlert) codedInputStream.readMessage(PpsAlert.PPSAlert.parser(), extensionRegistryLite);
                                        this.ppsAlert_ = pPSAlert2;
                                        if (builder != null) {
                                            builder.mergeFrom(pPSAlert2);
                                            this.ppsAlert_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BunnyParkingAlert(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BunnyParkingAlert(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BunnyParkingAlert getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingAlert_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BunnyParkingAlert bunnyParkingAlert) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyParkingAlert);
            }

            public static BunnyParkingAlert parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BunnyParkingAlert) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BunnyParkingAlert parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyParkingAlert) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyParkingAlert parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BunnyParkingAlert parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BunnyParkingAlert parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BunnyParkingAlert) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BunnyParkingAlert parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyParkingAlert) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BunnyParkingAlert parseFrom(InputStream inputStream) throws IOException {
                return (BunnyParkingAlert) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BunnyParkingAlert parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyParkingAlert) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyParkingAlert parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BunnyParkingAlert parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BunnyParkingAlert parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BunnyParkingAlert parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BunnyParkingAlert> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BunnyParkingAlert)) {
                    return super.equals(obj);
                }
                BunnyParkingAlert bunnyParkingAlert = (BunnyParkingAlert) obj;
                if (hasPpsAlert() != bunnyParkingAlert.hasPpsAlert()) {
                    return false;
                }
                return (!hasPpsAlert() || getPpsAlert().equals(bunnyParkingAlert.getPpsAlert())) && this.unknownFields.equals(bunnyParkingAlert.unknownFields);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyParkingAlert getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BunnyParkingAlert> getParserForType() {
                return PARSER;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyParkingAlertOrBuilder
            public PpsAlert.PPSAlert getPpsAlert() {
                PpsAlert.PPSAlert pPSAlert = this.ppsAlert_;
                return pPSAlert == null ? PpsAlert.PPSAlert.getDefaultInstance() : pPSAlert;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyParkingAlertOrBuilder
            public PpsAlert.PPSAlertOrBuilder getPpsAlertOrBuilder() {
                return getPpsAlert();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.ppsAlert_ != null ? CodedOutputStream.computeMessageSize(1, getPpsAlert()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyParkingAlertOrBuilder
            public boolean hasPpsAlert() {
                return this.ppsAlert_ != null;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasPpsAlert()) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getPpsAlert().hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingAlert_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyParkingAlert.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BunnyParkingAlert();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.ppsAlert_ != null) {
                    codedOutputStream.writeMessage(1, getPpsAlert());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BunnyParkingAlertOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            PpsAlert.PPSAlert getPpsAlert();

            PpsAlert.PPSAlertOrBuilder getPpsAlertOrBuilder();

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            boolean hasPpsAlert();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class BunnyParkingBrakeIssue extends GeneratedMessageV3 implements BunnyParkingBrakeIssueOrBuilder {
            private static final BunnyParkingBrakeIssue DEFAULT_INSTANCE = new BunnyParkingBrakeIssue();
            private static final Parser<BunnyParkingBrakeIssue> PARSER = new AbstractParser<BunnyParkingBrakeIssue>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.BunnyParkingBrakeIssue.1
                @Override // com.google.protobuf.Parser
                public BunnyParkingBrakeIssue parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BunnyParkingBrakeIssue(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BunnyParkingBrakeIssueOrBuilder {
                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingBrakeIssue_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyParkingBrakeIssue build() {
                    BunnyParkingBrakeIssue bunnyParkingBrakeIssueBuildPartial = buildPartial();
                    if (bunnyParkingBrakeIssueBuildPartial.isInitialized()) {
                        return bunnyParkingBrakeIssueBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyParkingBrakeIssueBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyParkingBrakeIssue buildPartial() {
                    BunnyParkingBrakeIssue bunnyParkingBrakeIssue = new BunnyParkingBrakeIssue(this);
                    onBuilt();
                    return bunnyParkingBrakeIssue;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BunnyParkingBrakeIssue getDefaultInstanceForType() {
                    return BunnyParkingBrakeIssue.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingBrakeIssue_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingBrakeIssue_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyParkingBrakeIssue.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(BunnyParkingBrakeIssue bunnyParkingBrakeIssue) {
                    if (bunnyParkingBrakeIssue == BunnyParkingBrakeIssue.getDefaultInstance()) {
                        return this;
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyParkingBrakeIssue).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BunnyParkingBrakeIssue bunnyParkingBrakeIssue = null;
                    try {
                        try {
                            BunnyParkingBrakeIssue bunnyParkingBrakeIssue2 = (BunnyParkingBrakeIssue) BunnyParkingBrakeIssue.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (bunnyParkingBrakeIssue2 != null) {
                                mergeFrom(bunnyParkingBrakeIssue2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BunnyParkingBrakeIssue bunnyParkingBrakeIssue3 = (BunnyParkingBrakeIssue) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                bunnyParkingBrakeIssue = bunnyParkingBrakeIssue3;
                                if (bunnyParkingBrakeIssue != null) {
                                    mergeFrom(bunnyParkingBrakeIssue);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bunnyParkingBrakeIssue != null) {
                            mergeFrom(bunnyParkingBrakeIssue);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BunnyParkingBrakeIssue) {
                        return mergeFrom((BunnyParkingBrakeIssue) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BunnyParkingBrakeIssue() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ BunnyParkingBrakeIssue(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BunnyParkingBrakeIssue(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0 || !parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                z2 = true;
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            e2.unfinishedMessage = this;
                            throw e2;
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BunnyParkingBrakeIssue(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BunnyParkingBrakeIssue(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BunnyParkingBrakeIssue getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingBrakeIssue_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BunnyParkingBrakeIssue bunnyParkingBrakeIssue) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyParkingBrakeIssue);
            }

            public static BunnyParkingBrakeIssue parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BunnyParkingBrakeIssue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BunnyParkingBrakeIssue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyParkingBrakeIssue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyParkingBrakeIssue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BunnyParkingBrakeIssue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BunnyParkingBrakeIssue parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BunnyParkingBrakeIssue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BunnyParkingBrakeIssue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyParkingBrakeIssue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BunnyParkingBrakeIssue parseFrom(InputStream inputStream) throws IOException {
                return (BunnyParkingBrakeIssue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BunnyParkingBrakeIssue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyParkingBrakeIssue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyParkingBrakeIssue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BunnyParkingBrakeIssue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BunnyParkingBrakeIssue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BunnyParkingBrakeIssue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BunnyParkingBrakeIssue> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof BunnyParkingBrakeIssue) {
                    return this.unknownFields.equals(((BunnyParkingBrakeIssue) obj).unknownFields);
                }
                return super.equals(obj);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyParkingBrakeIssue getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BunnyParkingBrakeIssue> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unknownFields.fields.hashCode() + ((getDescriptor().hashCode() + 779) * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingBrakeIssue_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyParkingBrakeIssue.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BunnyParkingBrakeIssue();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BunnyParkingBrakeIssueOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class BunnyReportPPSIssue extends GeneratedMessageV3 implements BunnyReportPPSIssueOrBuilder {
            public static final int LAST_ACTION_TIME_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private Timestamp lastActionTime_;
            private byte memoizedIsInitialized;
            private static final BunnyReportPPSIssue DEFAULT_INSTANCE = new BunnyReportPPSIssue();
            private static final Parser<BunnyReportPPSIssue> PARSER = new AbstractParser<BunnyReportPPSIssue>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.BunnyReportPPSIssue.1
                @Override // com.google.protobuf.Parser
                public BunnyReportPPSIssue parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BunnyReportPPSIssue(codedInputStream, extensionRegistryLite, 0);
                }
            };

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BunnyReportPPSIssueOrBuilder {
                private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> lastActionTimeBuilder_;
                private Timestamp lastActionTime_;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyReportPPSIssue_descriptor;
                }

                private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getLastActionTimeFieldBuilder() {
                    if (this.lastActionTimeBuilder_ == null) {
                        this.lastActionTimeBuilder_ = new SingleFieldBuilderV3<>(getLastActionTime(), getParentForChildren(), isClean());
                        this.lastActionTime_ = null;
                    }
                    return this.lastActionTimeBuilder_;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyReportPPSIssue build() {
                    BunnyReportPPSIssue bunnyReportPPSIssueBuildPartial = buildPartial();
                    if (bunnyReportPPSIssueBuildPartial.isInitialized()) {
                        return bunnyReportPPSIssueBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyReportPPSIssueBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyReportPPSIssue buildPartial() {
                    BunnyReportPPSIssue bunnyReportPPSIssue = new BunnyReportPPSIssue(this);
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        bunnyReportPPSIssue.lastActionTime_ = this.lastActionTime_;
                    } else {
                        bunnyReportPPSIssue.lastActionTime_ = (Timestamp) singleFieldBuilderV3.build();
                    }
                    onBuilt();
                    return bunnyReportPPSIssue;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    if (this.lastActionTimeBuilder_ == null) {
                        this.lastActionTime_ = null;
                        return this;
                    }
                    this.lastActionTime_ = null;
                    this.lastActionTimeBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                public Builder clearLastActionTime() {
                    if (this.lastActionTimeBuilder_ == null) {
                        this.lastActionTime_ = null;
                        onChanged();
                        return this;
                    }
                    this.lastActionTime_ = null;
                    this.lastActionTimeBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BunnyReportPPSIssue getDefaultInstanceForType() {
                    return BunnyReportPPSIssue.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyReportPPSIssue_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyReportPPSIssueOrBuilder
                public Timestamp getLastActionTime() {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (Timestamp) singleFieldBuilderV3.getMessage$1();
                    }
                    Timestamp timestamp = this.lastActionTime_;
                    return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
                }

                public Timestamp.Builder getLastActionTimeBuilder() {
                    onChanged();
                    return (Timestamp.Builder) getLastActionTimeFieldBuilder().getBuilder();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyReportPPSIssueOrBuilder
                public TimestampOrBuilder getLastActionTimeOrBuilder() {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (TimestampOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    Timestamp timestamp = this.lastActionTime_;
                    return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyReportPPSIssueOrBuilder
                public boolean hasLastActionTime() {
                    return (this.lastActionTimeBuilder_ == null && this.lastActionTime_ == null) ? false : true;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyReportPPSIssue_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyReportPPSIssue.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(BunnyReportPPSIssue bunnyReportPPSIssue) {
                    if (bunnyReportPPSIssue == BunnyReportPPSIssue.getDefaultInstance()) {
                        return this;
                    }
                    if (bunnyReportPPSIssue.hasLastActionTime()) {
                        mergeLastActionTime(bunnyReportPPSIssue.getLastActionTime());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyReportPPSIssue).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BunnyReportPPSIssue bunnyReportPPSIssue = null;
                    try {
                        try {
                            BunnyReportPPSIssue bunnyReportPPSIssue2 = (BunnyReportPPSIssue) BunnyReportPPSIssue.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (bunnyReportPPSIssue2 != null) {
                                mergeFrom(bunnyReportPPSIssue2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BunnyReportPPSIssue bunnyReportPPSIssue3 = (BunnyReportPPSIssue) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                bunnyReportPPSIssue = bunnyReportPPSIssue3;
                                if (bunnyReportPPSIssue != null) {
                                    mergeFrom(bunnyReportPPSIssue);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bunnyReportPPSIssue != null) {
                            mergeFrom(bunnyReportPPSIssue);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BunnyReportPPSIssue) {
                        return mergeFrom((BunnyReportPPSIssue) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeLastActionTime(Timestamp timestamp) {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.mergeFrom(timestamp);
                        return this;
                    }
                    Timestamp timestamp2 = this.lastActionTime_;
                    if (timestamp2 != null) {
                        Timestamp.Builder builderNewBuilder = Timestamp.newBuilder(timestamp2);
                        builderNewBuilder.mergeFrom(timestamp);
                        this.lastActionTime_ = builderNewBuilder.buildPartial();
                    } else {
                        this.lastActionTime_ = timestamp;
                    }
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                public Builder setLastActionTime(Timestamp.Builder builder) {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(builder.build());
                        return this;
                    }
                    this.lastActionTime_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setLastActionTime(Timestamp timestamp) {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(timestamp);
                        return this;
                    }
                    timestamp.getClass();
                    this.lastActionTime_ = timestamp;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BunnyReportPPSIssue() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ BunnyReportPPSIssue(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BunnyReportPPSIssue(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        Timestamp timestamp = this.lastActionTime_;
                                        Timestamp.Builder builder = timestamp != null ? timestamp.toBuilder() : null;
                                        Timestamp timestamp2 = (Timestamp) codedInputStream.readMessage(Timestamp.parser(), extensionRegistryLite);
                                        this.lastActionTime_ = timestamp2;
                                        if (builder != null) {
                                            builder.mergeFrom(timestamp2);
                                            this.lastActionTime_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BunnyReportPPSIssue(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BunnyReportPPSIssue(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BunnyReportPPSIssue getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyReportPPSIssue_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BunnyReportPPSIssue bunnyReportPPSIssue) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyReportPPSIssue);
            }

            public static BunnyReportPPSIssue parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BunnyReportPPSIssue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BunnyReportPPSIssue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyReportPPSIssue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyReportPPSIssue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BunnyReportPPSIssue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BunnyReportPPSIssue parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BunnyReportPPSIssue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BunnyReportPPSIssue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyReportPPSIssue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BunnyReportPPSIssue parseFrom(InputStream inputStream) throws IOException {
                return (BunnyReportPPSIssue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BunnyReportPPSIssue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyReportPPSIssue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyReportPPSIssue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BunnyReportPPSIssue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BunnyReportPPSIssue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BunnyReportPPSIssue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BunnyReportPPSIssue> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BunnyReportPPSIssue)) {
                    return super.equals(obj);
                }
                BunnyReportPPSIssue bunnyReportPPSIssue = (BunnyReportPPSIssue) obj;
                if (hasLastActionTime() != bunnyReportPPSIssue.hasLastActionTime()) {
                    return false;
                }
                return (!hasLastActionTime() || getLastActionTime().equals(bunnyReportPPSIssue.getLastActionTime())) && this.unknownFields.equals(bunnyReportPPSIssue.unknownFields);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyReportPPSIssue getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyReportPPSIssueOrBuilder
            public Timestamp getLastActionTime() {
                Timestamp timestamp = this.lastActionTime_;
                return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyReportPPSIssueOrBuilder
            public TimestampOrBuilder getLastActionTimeOrBuilder() {
                return getLastActionTime();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BunnyReportPPSIssue> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.lastActionTime_ != null ? CodedOutputStream.computeMessageSize(1, getLastActionTime()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyReportPPSIssueOrBuilder
            public boolean hasLastActionTime() {
                return this.lastActionTime_ != null;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasLastActionTime()) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getLastActionTime().hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyReportPPSIssue_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyReportPPSIssue.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BunnyReportPPSIssue();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.lastActionTime_ != null) {
                    codedOutputStream.writeMessage(1, getLastActionTime());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BunnyReportPPSIssueOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            Timestamp getLastActionTime();

            TimestampOrBuilder getLastActionTimeOrBuilder();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            boolean hasLastActionTime();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class BunnyRequestBreakTypes extends GeneratedMessageV3 implements BunnyRequestBreakTypesOrBuilder {
            private static final BunnyRequestBreakTypes DEFAULT_INSTANCE = new BunnyRequestBreakTypes();
            private static final Parser<BunnyRequestBreakTypes> PARSER = new AbstractParser<BunnyRequestBreakTypes>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestBreakTypes.1
                @Override // com.google.protobuf.Parser
                public BunnyRequestBreakTypes parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BunnyRequestBreakTypes(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BunnyRequestBreakTypesOrBuilder {
                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestBreakTypes_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyRequestBreakTypes build() {
                    BunnyRequestBreakTypes bunnyRequestBreakTypesBuildPartial = buildPartial();
                    if (bunnyRequestBreakTypesBuildPartial.isInitialized()) {
                        return bunnyRequestBreakTypesBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyRequestBreakTypesBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyRequestBreakTypes buildPartial() {
                    BunnyRequestBreakTypes bunnyRequestBreakTypes = new BunnyRequestBreakTypes(this);
                    onBuilt();
                    return bunnyRequestBreakTypes;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BunnyRequestBreakTypes getDefaultInstanceForType() {
                    return BunnyRequestBreakTypes.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestBreakTypes_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestBreakTypes_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyRequestBreakTypes.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(BunnyRequestBreakTypes bunnyRequestBreakTypes) {
                    if (bunnyRequestBreakTypes == BunnyRequestBreakTypes.getDefaultInstance()) {
                        return this;
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyRequestBreakTypes).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BunnyRequestBreakTypes bunnyRequestBreakTypes = null;
                    try {
                        try {
                            BunnyRequestBreakTypes bunnyRequestBreakTypes2 = (BunnyRequestBreakTypes) BunnyRequestBreakTypes.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (bunnyRequestBreakTypes2 != null) {
                                mergeFrom(bunnyRequestBreakTypes2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BunnyRequestBreakTypes bunnyRequestBreakTypes3 = (BunnyRequestBreakTypes) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                bunnyRequestBreakTypes = bunnyRequestBreakTypes3;
                                if (bunnyRequestBreakTypes != null) {
                                    mergeFrom(bunnyRequestBreakTypes);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bunnyRequestBreakTypes != null) {
                            mergeFrom(bunnyRequestBreakTypes);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BunnyRequestBreakTypes) {
                        return mergeFrom((BunnyRequestBreakTypes) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BunnyRequestBreakTypes() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ BunnyRequestBreakTypes(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BunnyRequestBreakTypes(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0 || !parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                z2 = true;
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            e2.unfinishedMessage = this;
                            throw e2;
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BunnyRequestBreakTypes(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BunnyRequestBreakTypes(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BunnyRequestBreakTypes getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestBreakTypes_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BunnyRequestBreakTypes bunnyRequestBreakTypes) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyRequestBreakTypes);
            }

            public static BunnyRequestBreakTypes parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BunnyRequestBreakTypes) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BunnyRequestBreakTypes parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyRequestBreakTypes) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyRequestBreakTypes parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BunnyRequestBreakTypes parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BunnyRequestBreakTypes parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BunnyRequestBreakTypes) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BunnyRequestBreakTypes parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyRequestBreakTypes) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BunnyRequestBreakTypes parseFrom(InputStream inputStream) throws IOException {
                return (BunnyRequestBreakTypes) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BunnyRequestBreakTypes parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyRequestBreakTypes) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyRequestBreakTypes parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BunnyRequestBreakTypes parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BunnyRequestBreakTypes parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BunnyRequestBreakTypes parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BunnyRequestBreakTypes> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof BunnyRequestBreakTypes) {
                    return this.unknownFields.equals(((BunnyRequestBreakTypes) obj).unknownFields);
                }
                return super.equals(obj);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyRequestBreakTypes getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BunnyRequestBreakTypes> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unknownFields.fields.hashCode() + ((getDescriptor().hashCode() + 779) * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestBreakTypes_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyRequestBreakTypes.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BunnyRequestBreakTypes();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BunnyRequestBreakTypesOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class BunnyRequestItinerary extends GeneratedMessageV3 implements BunnyRequestItineraryOrBuilder {
            public static final int BUNNY_BASE_UUID_FIELD_NUMBER = 1;
            private static final BunnyRequestItinerary DEFAULT_INSTANCE = new BunnyRequestItinerary();
            private static final Parser<BunnyRequestItinerary> PARSER = new AbstractParser<BunnyRequestItinerary>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestItinerary.1
                @Override // com.google.protobuf.Parser
                public BunnyRequestItinerary parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BunnyRequestItinerary(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private volatile Object bunnyBaseUuid_;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BunnyRequestItineraryOrBuilder {
                private Object bunnyBaseUuid_;

                private Builder() {
                    this.bunnyBaseUuid_ = "";
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.bunnyBaseUuid_ = "";
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestItinerary_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyRequestItinerary build() {
                    BunnyRequestItinerary bunnyRequestItineraryBuildPartial = buildPartial();
                    if (bunnyRequestItineraryBuildPartial.isInitialized()) {
                        return bunnyRequestItineraryBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyRequestItineraryBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyRequestItinerary buildPartial() {
                    BunnyRequestItinerary bunnyRequestItinerary = new BunnyRequestItinerary(this);
                    bunnyRequestItinerary.bunnyBaseUuid_ = this.bunnyBaseUuid_;
                    onBuilt();
                    return bunnyRequestItinerary;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    this.bunnyBaseUuid_ = "";
                    return this;
                }

                public Builder clearBunnyBaseUuid() {
                    this.bunnyBaseUuid_ = BunnyRequestItinerary.getDefaultInstance().getBunnyBaseUuid();
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestItineraryOrBuilder
                public String getBunnyBaseUuid() {
                    Object obj = this.bunnyBaseUuid_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.bunnyBaseUuid_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestItineraryOrBuilder
                public ByteString getBunnyBaseUuidBytes() {
                    Object obj = this.bunnyBaseUuid_;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.bunnyBaseUuid_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BunnyRequestItinerary getDefaultInstanceForType() {
                    return BunnyRequestItinerary.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestItinerary_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestItinerary_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyRequestItinerary.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(BunnyRequestItinerary bunnyRequestItinerary) {
                    if (bunnyRequestItinerary == BunnyRequestItinerary.getDefaultInstance()) {
                        return this;
                    }
                    if (!bunnyRequestItinerary.getBunnyBaseUuid().isEmpty()) {
                        this.bunnyBaseUuid_ = bunnyRequestItinerary.bunnyBaseUuid_;
                        onChanged();
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyRequestItinerary).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BunnyRequestItinerary bunnyRequestItinerary = null;
                    try {
                        try {
                            BunnyRequestItinerary bunnyRequestItinerary2 = (BunnyRequestItinerary) BunnyRequestItinerary.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (bunnyRequestItinerary2 != null) {
                                mergeFrom(bunnyRequestItinerary2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BunnyRequestItinerary bunnyRequestItinerary3 = (BunnyRequestItinerary) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                bunnyRequestItinerary = bunnyRequestItinerary3;
                                if (bunnyRequestItinerary != null) {
                                    mergeFrom(bunnyRequestItinerary);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bunnyRequestItinerary != null) {
                            mergeFrom(bunnyRequestItinerary);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BunnyRequestItinerary) {
                        return mergeFrom((BunnyRequestItinerary) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                public Builder setBunnyBaseUuid(String str) {
                    str.getClass();
                    this.bunnyBaseUuid_ = str;
                    onChanged();
                    return this;
                }

                public Builder setBunnyBaseUuidBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.bunnyBaseUuid_ = byteString;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BunnyRequestItinerary() {
                this.memoizedIsInitialized = (byte) -1;
                this.bunnyBaseUuid_ = "";
            }

            public /* synthetic */ BunnyRequestItinerary(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BunnyRequestItinerary(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        this.bunnyBaseUuid_ = codedInputStream.readStringRequireUtf8();
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BunnyRequestItinerary(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BunnyRequestItinerary(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BunnyRequestItinerary getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestItinerary_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BunnyRequestItinerary bunnyRequestItinerary) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyRequestItinerary);
            }

            public static BunnyRequestItinerary parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BunnyRequestItinerary) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BunnyRequestItinerary parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyRequestItinerary) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyRequestItinerary parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BunnyRequestItinerary parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BunnyRequestItinerary parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BunnyRequestItinerary) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BunnyRequestItinerary parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyRequestItinerary) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BunnyRequestItinerary parseFrom(InputStream inputStream) throws IOException {
                return (BunnyRequestItinerary) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BunnyRequestItinerary parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyRequestItinerary) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyRequestItinerary parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BunnyRequestItinerary parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BunnyRequestItinerary parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BunnyRequestItinerary parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BunnyRequestItinerary> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BunnyRequestItinerary)) {
                    return super.equals(obj);
                }
                BunnyRequestItinerary bunnyRequestItinerary = (BunnyRequestItinerary) obj;
                return getBunnyBaseUuid().equals(bunnyRequestItinerary.getBunnyBaseUuid()) && this.unknownFields.equals(bunnyRequestItinerary.unknownFields);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestItineraryOrBuilder
            public String getBunnyBaseUuid() {
                Object obj = this.bunnyBaseUuid_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.bunnyBaseUuid_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestItineraryOrBuilder
            public ByteString getBunnyBaseUuidBytes() {
                Object obj = this.bunnyBaseUuid_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.bunnyBaseUuid_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyRequestItinerary getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BunnyRequestItinerary> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (!getBunnyBaseUuidBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.bunnyBaseUuid_) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unknownFields.fields.hashCode() + ((getBunnyBaseUuid().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestItinerary_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyRequestItinerary.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BunnyRequestItinerary();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (!getBunnyBaseUuidBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.bunnyBaseUuid_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BunnyRequestItineraryOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            String getBunnyBaseUuid();

            ByteString getBunnyBaseUuidBytes();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class BunnyRequestScanParcelForSubstop extends GeneratedMessageV3 implements BunnyRequestScanParcelForSubstopOrBuilder {
            public static final int BARCODE_FIELD_NUMBER = 3;
            private static final BunnyRequestScanParcelForSubstop DEFAULT_INSTANCE = new BunnyRequestScanParcelForSubstop();
            private static final Parser<BunnyRequestScanParcelForSubstop> PARSER = new AbstractParser<BunnyRequestScanParcelForSubstop>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstop.1
                @Override // com.google.protobuf.Parser
                public BunnyRequestScanParcelForSubstop parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BunnyRequestScanParcelForSubstop(codedInputStream, extensionRegistryLite, 0);
                }
            };
            public static final int STOPID_FIELD_NUMBER = 1;
            public static final int SUBSTOPID_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private volatile Object barcode_;
            private byte memoizedIsInitialized;
            private volatile Object stopId_;
            private volatile Object substopId_;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BunnyRequestScanParcelForSubstopOrBuilder {
                private Object barcode_;
                private Object stopId_;
                private Object substopId_;

                private Builder() {
                    this.stopId_ = "";
                    this.substopId_ = "";
                    this.barcode_ = "";
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.stopId_ = "";
                    this.substopId_ = "";
                    this.barcode_ = "";
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestScanParcelForSubstop_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyRequestScanParcelForSubstop build() {
                    BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstopBuildPartial = buildPartial();
                    if (bunnyRequestScanParcelForSubstopBuildPartial.isInitialized()) {
                        return bunnyRequestScanParcelForSubstopBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyRequestScanParcelForSubstopBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BunnyRequestScanParcelForSubstop buildPartial() {
                    BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstop = new BunnyRequestScanParcelForSubstop(this);
                    bunnyRequestScanParcelForSubstop.stopId_ = this.stopId_;
                    bunnyRequestScanParcelForSubstop.substopId_ = this.substopId_;
                    bunnyRequestScanParcelForSubstop.barcode_ = this.barcode_;
                    onBuilt();
                    return bunnyRequestScanParcelForSubstop;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    this.stopId_ = "";
                    this.substopId_ = "";
                    this.barcode_ = "";
                    return this;
                }

                public Builder clearBarcode() {
                    this.barcode_ = BunnyRequestScanParcelForSubstop.getDefaultInstance().getBarcode();
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                public Builder clearStopId() {
                    this.stopId_ = BunnyRequestScanParcelForSubstop.getDefaultInstance().getStopId();
                    onChanged();
                    return this;
                }

                public Builder clearSubstopId() {
                    this.substopId_ = BunnyRequestScanParcelForSubstop.getDefaultInstance().getSubstopId();
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
                public String getBarcode() {
                    Object obj = this.barcode_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.barcode_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
                public ByteString getBarcodeBytes() {
                    Object obj = this.barcode_;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.barcode_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BunnyRequestScanParcelForSubstop getDefaultInstanceForType() {
                    return BunnyRequestScanParcelForSubstop.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestScanParcelForSubstop_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
                public String getStopId() {
                    Object obj = this.stopId_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.stopId_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
                public ByteString getStopIdBytes() {
                    Object obj = this.stopId_;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.stopId_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
                public String getSubstopId() {
                    Object obj = this.substopId_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.substopId_ = stringUtf8;
                    return stringUtf8;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
                public ByteString getSubstopIdBytes() {
                    Object obj = this.substopId_;
                    if (!(obj instanceof String)) {
                        return (ByteString) obj;
                    }
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.substopId_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestScanParcelForSubstop_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyRequestScanParcelForSubstop.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstop) {
                    if (bunnyRequestScanParcelForSubstop == BunnyRequestScanParcelForSubstop.getDefaultInstance()) {
                        return this;
                    }
                    if (!bunnyRequestScanParcelForSubstop.getStopId().isEmpty()) {
                        this.stopId_ = bunnyRequestScanParcelForSubstop.stopId_;
                        onChanged();
                    }
                    if (!bunnyRequestScanParcelForSubstop.getSubstopId().isEmpty()) {
                        this.substopId_ = bunnyRequestScanParcelForSubstop.substopId_;
                        onChanged();
                    }
                    if (!bunnyRequestScanParcelForSubstop.getBarcode().isEmpty()) {
                        this.barcode_ = bunnyRequestScanParcelForSubstop.barcode_;
                        onChanged();
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyRequestScanParcelForSubstop).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstop = null;
                    try {
                        try {
                            BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstop2 = (BunnyRequestScanParcelForSubstop) BunnyRequestScanParcelForSubstop.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (bunnyRequestScanParcelForSubstop2 != null) {
                                mergeFrom(bunnyRequestScanParcelForSubstop2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstop3 = (BunnyRequestScanParcelForSubstop) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                bunnyRequestScanParcelForSubstop = bunnyRequestScanParcelForSubstop3;
                                if (bunnyRequestScanParcelForSubstop != null) {
                                    mergeFrom(bunnyRequestScanParcelForSubstop);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bunnyRequestScanParcelForSubstop != null) {
                            mergeFrom(bunnyRequestScanParcelForSubstop);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BunnyRequestScanParcelForSubstop) {
                        return mergeFrom((BunnyRequestScanParcelForSubstop) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                public Builder setBarcode(String str) {
                    str.getClass();
                    this.barcode_ = str;
                    onChanged();
                    return this;
                }

                public Builder setBarcodeBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.barcode_ = byteString;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                public Builder setStopId(String str) {
                    str.getClass();
                    this.stopId_ = str;
                    onChanged();
                    return this;
                }

                public Builder setStopIdBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.stopId_ = byteString;
                    onChanged();
                    return this;
                }

                public Builder setSubstopId(String str) {
                    str.getClass();
                    this.substopId_ = str;
                    onChanged();
                    return this;
                }

                public Builder setSubstopIdBytes(ByteString byteString) {
                    byteString.getClass();
                    AbstractMessageLite.checkByteStringIsUtf8(byteString);
                    this.substopId_ = byteString;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BunnyRequestScanParcelForSubstop() {
                this.memoizedIsInitialized = (byte) -1;
                this.stopId_ = "";
                this.substopId_ = "";
                this.barcode_ = "";
            }

            public /* synthetic */ BunnyRequestScanParcelForSubstop(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BunnyRequestScanParcelForSubstop(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.stopId_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 18) {
                                    this.substopId_ = codedInputStream.readStringRequireUtf8();
                                } else if (tag == 26) {
                                    this.barcode_ = codedInputStream.readStringRequireUtf8();
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e2) {
                            e2.unfinishedMessage = this;
                            throw e2;
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BunnyRequestScanParcelForSubstop(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BunnyRequestScanParcelForSubstop(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BunnyRequestScanParcelForSubstop getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestScanParcelForSubstop_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstop) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyRequestScanParcelForSubstop);
            }

            public static BunnyRequestScanParcelForSubstop parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BunnyRequestScanParcelForSubstop) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BunnyRequestScanParcelForSubstop parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyRequestScanParcelForSubstop) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BunnyRequestScanParcelForSubstop) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyRequestScanParcelForSubstop) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(InputStream inputStream) throws IOException {
                return (BunnyRequestScanParcelForSubstop) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BunnyRequestScanParcelForSubstop) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BunnyRequestScanParcelForSubstop parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BunnyRequestScanParcelForSubstop> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BunnyRequestScanParcelForSubstop)) {
                    return super.equals(obj);
                }
                BunnyRequestScanParcelForSubstop bunnyRequestScanParcelForSubstop = (BunnyRequestScanParcelForSubstop) obj;
                return getStopId().equals(bunnyRequestScanParcelForSubstop.getStopId()) && getSubstopId().equals(bunnyRequestScanParcelForSubstop.getSubstopId()) && getBarcode().equals(bunnyRequestScanParcelForSubstop.getBarcode()) && this.unknownFields.equals(bunnyRequestScanParcelForSubstop.unknownFields);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
            public String getBarcode() {
                Object obj = this.barcode_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.barcode_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
            public ByteString getBarcodeBytes() {
                Object obj = this.barcode_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.barcode_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BunnyRequestScanParcelForSubstop getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BunnyRequestScanParcelForSubstop> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int iComputeStringSize = !getStopIdBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.stopId_) : 0;
                if (!getSubstopIdBytes().isEmpty()) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.substopId_);
                }
                if (!getBarcodeBytes().isEmpty()) {
                    iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.barcode_);
                }
                int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
            public String getStopId() {
                Object obj = this.stopId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.stopId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
            public ByteString getStopIdBytes() {
                Object obj = this.stopId_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.stopId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
            public String getSubstopId() {
                Object obj = this.substopId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.substopId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.BunnyRequestScanParcelForSubstopOrBuilder
            public ByteString getSubstopIdBytes() {
                Object obj = this.substopId_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.substopId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unknownFields.fields.hashCode() + ((getBarcode().hashCode() + ((((getSubstopId().hashCode() + ((((getStopId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestScanParcelForSubstop_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyRequestScanParcelForSubstop.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BunnyRequestScanParcelForSubstop();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (!getStopIdBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 1, this.stopId_);
                }
                if (!getSubstopIdBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 2, this.substopId_);
                }
                if (!getBarcodeBytes().isEmpty()) {
                    GeneratedMessageV3.writeString(codedOutputStream, 3, this.barcode_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BunnyRequestScanParcelForSubstopOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            String getBarcode();

            ByteString getBarcodeBytes();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            String getStopId();

            ByteString getStopIdBytes();

            String getSubstopId();

            ByteString getSubstopIdBytes();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public enum CommandCase implements Internal.EnumLite {
            BUNNY_AUTHORIZE_CBL(1),
            BUNNY_REQUEST_ITINERARY(2),
            BUNNY_BREAK_STARTED(3),
            BUNNY_REQUEST_BREAK_TYPES(4),
            BUNNY_BREAK_ENDED(5),
            BUNNY_PARKING_ALERT(6),
            BUNNY_PPS_ISSUE(7),
            BUNNY_PARKING_BRAKE_ISSUE(8),
            BUNNY_REQUEST_SCAN_PARCEL(9),
            RABBIT_UPDATE_ITINERARY(1001),
            RABBIT_REQUEST_DISASSOCIATE(1002),
            RABBIT_UPDATE_ITINERARY_V2(1003),
            RABBIT_BREAK_STARTED(1004),
            RABBIT_BREAK_ENDED(1005),
            RABBIT_AVAILABLE_BREAK_TYPES(1006),
            RABBIT_PPS_ISSUE(1007),
            COMMAND_NOT_SET(0);

            private final int value;

            CommandCase(int i2) {
                this.value = i2;
            }

            public static CommandCase forNumber(int i2) {
                switch (i2) {
                    case 0:
                        return COMMAND_NOT_SET;
                    case 1:
                        return BUNNY_AUTHORIZE_CBL;
                    case 2:
                        return BUNNY_REQUEST_ITINERARY;
                    case 3:
                        return BUNNY_BREAK_STARTED;
                    case 4:
                        return BUNNY_REQUEST_BREAK_TYPES;
                    case 5:
                        return BUNNY_BREAK_ENDED;
                    case 6:
                        return BUNNY_PARKING_ALERT;
                    case 7:
                        return BUNNY_PPS_ISSUE;
                    case 8:
                        return BUNNY_PARKING_BRAKE_ISSUE;
                    case 9:
                        return BUNNY_REQUEST_SCAN_PARCEL;
                    default:
                        switch (i2) {
                            case 1001:
                                return RABBIT_UPDATE_ITINERARY;
                            case 1002:
                                return RABBIT_REQUEST_DISASSOCIATE;
                            case 1003:
                                return RABBIT_UPDATE_ITINERARY_V2;
                            case 1004:
                                return RABBIT_BREAK_STARTED;
                            case 1005:
                                return RABBIT_BREAK_ENDED;
                            case 1006:
                                return RABBIT_AVAILABLE_BREAK_TYPES;
                            case 1007:
                                return RABBIT_PPS_ISSUE;
                            default:
                                return null;
                        }
                }
            }

            @Deprecated
            public static CommandCase valueOf(int i2) {
                return forNumber(i2);
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public int getNumber() {
                return this.value;
            }
        }

        public static final class RabbitAvailableBreakTypes extends GeneratedMessageV3 implements RabbitAvailableBreakTypesOrBuilder {
            public static final int AVAILABLEBREAKTYPES_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int availableBreakTypesMemoizedSerializedSize;
            private List<Integer> availableBreakTypes_;
            private byte memoizedIsInitialized;
            private static final Internal.ListAdapter.Converter<Integer, BreakOuterClass.BreakType> availableBreakTypes_converter_ = new Internal.ListAdapter.Converter<Integer, BreakOuterClass.BreakType>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypes.1
                @Override // com.google.protobuf.Internal.ListAdapter.Converter
                public BreakOuterClass.BreakType convert(Integer num) {
                    BreakOuterClass.BreakType breakTypeValueOf = BreakOuterClass.BreakType.valueOf(num.intValue());
                    return breakTypeValueOf == null ? BreakOuterClass.BreakType.UNRECOGNIZED : breakTypeValueOf;
                }
            };
            private static final RabbitAvailableBreakTypes DEFAULT_INSTANCE = new RabbitAvailableBreakTypes();
            private static final Parser<RabbitAvailableBreakTypes> PARSER = new AbstractParser<RabbitAvailableBreakTypes>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypes.2
                @Override // com.google.protobuf.Parser
                public RabbitAvailableBreakTypes parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new RabbitAvailableBreakTypes(codedInputStream, extensionRegistryLite, 0);
                }
            };

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, RabbitAvailableBreakTypesOrBuilder {
                private List<Integer> availableBreakTypes_;
                private int bitField0_;

                private Builder() {
                    this.availableBreakTypes_ = Collections.EMPTY_LIST;
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.availableBreakTypes_ = Collections.EMPTY_LIST;
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                private void ensureAvailableBreakTypesIsMutable() {
                    if ((this.bitField0_ & 1) == 0) {
                        this.availableBreakTypes_ = new ArrayList(this.availableBreakTypes_);
                        this.bitField0_ |= 1;
                    }
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitAvailableBreakTypes_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                public Builder addAllAvailableBreakTypes(Iterable<? extends BreakOuterClass.BreakType> iterable) {
                    ensureAvailableBreakTypesIsMutable();
                    Iterator<? extends BreakOuterClass.BreakType> it = iterable.iterator();
                    while (it.hasNext()) {
                        this.availableBreakTypes_.add(Integer.valueOf(it.next().getNumber()));
                    }
                    onChanged();
                    return this;
                }

                public Builder addAllAvailableBreakTypesValue(Iterable<Integer> iterable) {
                    ensureAvailableBreakTypesIsMutable();
                    for (Integer num : iterable) {
                        num.intValue();
                        this.availableBreakTypes_.add(num);
                    }
                    onChanged();
                    return this;
                }

                public Builder addAvailableBreakTypes(BreakOuterClass.BreakType breakType) {
                    breakType.getClass();
                    ensureAvailableBreakTypesIsMutable();
                    this.availableBreakTypes_.add(Integer.valueOf(breakType.getNumber()));
                    onChanged();
                    return this;
                }

                public Builder addAvailableBreakTypesValue(int i2) {
                    ensureAvailableBreakTypesIsMutable();
                    this.availableBreakTypes_.add(Integer.valueOf(i2));
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitAvailableBreakTypes build() {
                    RabbitAvailableBreakTypes rabbitAvailableBreakTypesBuildPartial = buildPartial();
                    if (rabbitAvailableBreakTypesBuildPartial.isInitialized()) {
                        return rabbitAvailableBreakTypesBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) rabbitAvailableBreakTypesBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitAvailableBreakTypes buildPartial() {
                    RabbitAvailableBreakTypes rabbitAvailableBreakTypes = new RabbitAvailableBreakTypes(this);
                    if ((this.bitField0_ & 1) != 0) {
                        this.availableBreakTypes_ = Collections.unmodifiableList(this.availableBreakTypes_);
                        this.bitField0_ &= -2;
                    }
                    rabbitAvailableBreakTypes.availableBreakTypes_ = this.availableBreakTypes_;
                    onBuilt();
                    return rabbitAvailableBreakTypes;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    this.availableBreakTypes_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    return this;
                }

                public Builder clearAvailableBreakTypes() {
                    this.availableBreakTypes_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
                public BreakOuterClass.BreakType getAvailableBreakTypes(int i2) {
                    return (BreakOuterClass.BreakType) RabbitAvailableBreakTypes.availableBreakTypes_converter_.convert(this.availableBreakTypes_.get(i2));
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
                public int getAvailableBreakTypesCount() {
                    return this.availableBreakTypes_.size();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
                public List<BreakOuterClass.BreakType> getAvailableBreakTypesList() {
                    return new Internal.ListAdapter(this.availableBreakTypes_, RabbitAvailableBreakTypes.availableBreakTypes_converter_);
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
                public int getAvailableBreakTypesValue(int i2) {
                    return this.availableBreakTypes_.get(i2).intValue();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
                public List<Integer> getAvailableBreakTypesValueList() {
                    return Collections.unmodifiableList(this.availableBreakTypes_);
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public RabbitAvailableBreakTypes getDefaultInstanceForType() {
                    return RabbitAvailableBreakTypes.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitAvailableBreakTypes_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitAvailableBreakTypes_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitAvailableBreakTypes.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(RabbitAvailableBreakTypes rabbitAvailableBreakTypes) {
                    if (rabbitAvailableBreakTypes == RabbitAvailableBreakTypes.getDefaultInstance()) {
                        return this;
                    }
                    if (!rabbitAvailableBreakTypes.availableBreakTypes_.isEmpty()) {
                        if (this.availableBreakTypes_.isEmpty()) {
                            this.availableBreakTypes_ = rabbitAvailableBreakTypes.availableBreakTypes_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureAvailableBreakTypesIsMutable();
                            this.availableBreakTypes_.addAll(rabbitAvailableBreakTypes.availableBreakTypes_);
                        }
                        onChanged();
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) rabbitAvailableBreakTypes).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    RabbitAvailableBreakTypes rabbitAvailableBreakTypes = null;
                    try {
                        try {
                            RabbitAvailableBreakTypes rabbitAvailableBreakTypes2 = (RabbitAvailableBreakTypes) RabbitAvailableBreakTypes.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (rabbitAvailableBreakTypes2 != null) {
                                mergeFrom(rabbitAvailableBreakTypes2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            RabbitAvailableBreakTypes rabbitAvailableBreakTypes3 = (RabbitAvailableBreakTypes) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                rabbitAvailableBreakTypes = rabbitAvailableBreakTypes3;
                                if (rabbitAvailableBreakTypes != null) {
                                    mergeFrom(rabbitAvailableBreakTypes);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (rabbitAvailableBreakTypes != null) {
                            mergeFrom(rabbitAvailableBreakTypes);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof RabbitAvailableBreakTypes) {
                        return mergeFrom((RabbitAvailableBreakTypes) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                public Builder setAvailableBreakTypes(int i2, BreakOuterClass.BreakType breakType) {
                    breakType.getClass();
                    ensureAvailableBreakTypesIsMutable();
                    this.availableBreakTypes_.set(i2, Integer.valueOf(breakType.getNumber()));
                    onChanged();
                    return this;
                }

                public Builder setAvailableBreakTypesValue(int i2, int i3) {
                    ensureAvailableBreakTypesIsMutable();
                    this.availableBreakTypes_.set(i2, Integer.valueOf(i3));
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private RabbitAvailableBreakTypes() {
                this.memoizedIsInitialized = (byte) -1;
                this.availableBreakTypes_ = Collections.EMPTY_LIST;
            }

            public /* synthetic */ RabbitAvailableBreakTypes(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private RabbitAvailableBreakTypes(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                boolean z3 = false;
                while (!z2) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    int i2 = codedInputStream.readEnum();
                                    if (!z3) {
                                        this.availableBreakTypes_ = new ArrayList();
                                        z3 = true;
                                    }
                                    this.availableBreakTypes_.add(Integer.valueOf(i2));
                                } else if (tag == 10) {
                                    int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        int i3 = codedInputStream.readEnum();
                                        if (!z3) {
                                            this.availableBreakTypes_ = new ArrayList();
                                            z3 = true;
                                        }
                                        this.availableBreakTypes_.add(Integer.valueOf(i3));
                                    }
                                    codedInputStream.popLimit(iPushLimit);
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e2) {
                            e2.unfinishedMessage = this;
                            throw e2;
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        if (z3) {
                            this.availableBreakTypes_ = Collections.unmodifiableList(this.availableBreakTypes_);
                        }
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                if (z3) {
                    this.availableBreakTypes_ = Collections.unmodifiableList(this.availableBreakTypes_);
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ RabbitAvailableBreakTypes(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private RabbitAvailableBreakTypes(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static RabbitAvailableBreakTypes getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitAvailableBreakTypes_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(RabbitAvailableBreakTypes rabbitAvailableBreakTypes) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(rabbitAvailableBreakTypes);
            }

            public static RabbitAvailableBreakTypes parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (RabbitAvailableBreakTypes) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static RabbitAvailableBreakTypes parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitAvailableBreakTypes) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitAvailableBreakTypes parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static RabbitAvailableBreakTypes parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static RabbitAvailableBreakTypes parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (RabbitAvailableBreakTypes) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static RabbitAvailableBreakTypes parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitAvailableBreakTypes) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static RabbitAvailableBreakTypes parseFrom(InputStream inputStream) throws IOException {
                return (RabbitAvailableBreakTypes) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static RabbitAvailableBreakTypes parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitAvailableBreakTypes) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitAvailableBreakTypes parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static RabbitAvailableBreakTypes parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static RabbitAvailableBreakTypes parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static RabbitAvailableBreakTypes parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<RabbitAvailableBreakTypes> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RabbitAvailableBreakTypes)) {
                    return super.equals(obj);
                }
                RabbitAvailableBreakTypes rabbitAvailableBreakTypes = (RabbitAvailableBreakTypes) obj;
                return this.availableBreakTypes_.equals(rabbitAvailableBreakTypes.availableBreakTypes_) && this.unknownFields.equals(rabbitAvailableBreakTypes.unknownFields);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
            public BreakOuterClass.BreakType getAvailableBreakTypes(int i2) {
                return availableBreakTypes_converter_.convert(this.availableBreakTypes_.get(i2));
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
            public int getAvailableBreakTypesCount() {
                return this.availableBreakTypes_.size();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
            public List<BreakOuterClass.BreakType> getAvailableBreakTypesList() {
                return new Internal.ListAdapter(this.availableBreakTypes_, availableBreakTypes_converter_);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
            public int getAvailableBreakTypesValue(int i2) {
                return this.availableBreakTypes_.get(i2).intValue();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitAvailableBreakTypesOrBuilder
            public List<Integer> getAvailableBreakTypesValueList() {
                return this.availableBreakTypes_;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitAvailableBreakTypes getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<RabbitAvailableBreakTypes> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int iComputeEnumSizeNoTag = 0;
                for (int i3 = 0; i3 < this.availableBreakTypes_.size(); i3++) {
                    iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(this.availableBreakTypes_.get(i3).intValue());
                }
                int iComputeUInt32SizeNoTag = getAvailableBreakTypesList().isEmpty() ? iComputeEnumSizeNoTag : CodedOutputStream.computeUInt32SizeNoTag(iComputeEnumSizeNoTag) + iComputeEnumSizeNoTag + 1;
                this.availableBreakTypesMemoizedSerializedSize = iComputeEnumSizeNoTag;
                int serializedSize = this.unknownFields.getSerializedSize() + iComputeUInt32SizeNoTag;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (getAvailableBreakTypesCount() > 0) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + this.availableBreakTypes_.hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitAvailableBreakTypes_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitAvailableBreakTypes.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new RabbitAvailableBreakTypes();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if (getAvailableBreakTypesList().size() > 0) {
                    codedOutputStream.writeUInt32NoTag(10);
                    codedOutputStream.writeUInt32NoTag(this.availableBreakTypesMemoizedSerializedSize);
                }
                for (int i2 = 0; i2 < this.availableBreakTypes_.size(); i2++) {
                    codedOutputStream.writeInt32NoTag(this.availableBreakTypes_.get(i2).intValue());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface RabbitAvailableBreakTypesOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            BreakOuterClass.BreakType getAvailableBreakTypes(int i2);

            int getAvailableBreakTypesCount();

            List<BreakOuterClass.BreakType> getAvailableBreakTypesList();

            int getAvailableBreakTypesValue(int i2);

            List<Integer> getAvailableBreakTypesValueList();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class RabbitBreakEnded extends GeneratedMessageV3 implements RabbitBreakEndedOrBuilder {
            private static final RabbitBreakEnded DEFAULT_INSTANCE = new RabbitBreakEnded();
            private static final Parser<RabbitBreakEnded> PARSER = new AbstractParser<RabbitBreakEnded>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.RabbitBreakEnded.1
                @Override // com.google.protobuf.Parser
                public RabbitBreakEnded parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new RabbitBreakEnded(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, RabbitBreakEndedOrBuilder {
                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakEnded_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitBreakEnded build() {
                    RabbitBreakEnded rabbitBreakEndedBuildPartial = buildPartial();
                    if (rabbitBreakEndedBuildPartial.isInitialized()) {
                        return rabbitBreakEndedBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) rabbitBreakEndedBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitBreakEnded buildPartial() {
                    RabbitBreakEnded rabbitBreakEnded = new RabbitBreakEnded(this);
                    onBuilt();
                    return rabbitBreakEnded;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public RabbitBreakEnded getDefaultInstanceForType() {
                    return RabbitBreakEnded.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakEnded_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakEnded_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitBreakEnded.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(RabbitBreakEnded rabbitBreakEnded) {
                    if (rabbitBreakEnded == RabbitBreakEnded.getDefaultInstance()) {
                        return this;
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) rabbitBreakEnded).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    RabbitBreakEnded rabbitBreakEnded = null;
                    try {
                        try {
                            RabbitBreakEnded rabbitBreakEnded2 = (RabbitBreakEnded) RabbitBreakEnded.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (rabbitBreakEnded2 != null) {
                                mergeFrom(rabbitBreakEnded2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            RabbitBreakEnded rabbitBreakEnded3 = (RabbitBreakEnded) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                rabbitBreakEnded = rabbitBreakEnded3;
                                if (rabbitBreakEnded != null) {
                                    mergeFrom(rabbitBreakEnded);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (rabbitBreakEnded != null) {
                            mergeFrom(rabbitBreakEnded);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof RabbitBreakEnded) {
                        return mergeFrom((RabbitBreakEnded) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private RabbitBreakEnded() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ RabbitBreakEnded(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private RabbitBreakEnded(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0 || !parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                z2 = true;
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            e2.unfinishedMessage = this;
                            throw e2;
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ RabbitBreakEnded(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private RabbitBreakEnded(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static RabbitBreakEnded getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakEnded_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(RabbitBreakEnded rabbitBreakEnded) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(rabbitBreakEnded);
            }

            public static RabbitBreakEnded parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (RabbitBreakEnded) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static RabbitBreakEnded parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitBreakEnded) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitBreakEnded parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static RabbitBreakEnded parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static RabbitBreakEnded parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (RabbitBreakEnded) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static RabbitBreakEnded parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitBreakEnded) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static RabbitBreakEnded parseFrom(InputStream inputStream) throws IOException {
                return (RabbitBreakEnded) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static RabbitBreakEnded parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitBreakEnded) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitBreakEnded parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static RabbitBreakEnded parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static RabbitBreakEnded parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static RabbitBreakEnded parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<RabbitBreakEnded> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof RabbitBreakEnded) {
                    return this.unknownFields.equals(((RabbitBreakEnded) obj).unknownFields);
                }
                return super.equals(obj);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitBreakEnded getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<RabbitBreakEnded> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unknownFields.fields.hashCode() + ((getDescriptor().hashCode() + 779) * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakEnded_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitBreakEnded.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new RabbitBreakEnded();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface RabbitBreakEndedOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class RabbitBreakStarted extends GeneratedMessageV3 implements RabbitBreakStartedOrBuilder {
            public static final int BREAK_FIELD_NUMBER = 1;
            private static final RabbitBreakStarted DEFAULT_INSTANCE = new RabbitBreakStarted();
            private static final Parser<RabbitBreakStarted> PARSER = new AbstractParser<RabbitBreakStarted>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.RabbitBreakStarted.1
                @Override // com.google.protobuf.Parser
                public RabbitBreakStarted parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new RabbitBreakStarted(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private BreakOuterClass.Break break_;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, RabbitBreakStartedOrBuilder {
                private SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> breakBuilder_;
                private BreakOuterClass.Break break_;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                private SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> getBreakFieldBuilder() {
                    if (this.breakBuilder_ == null) {
                        this.breakBuilder_ = new SingleFieldBuilderV3<>(getBreak(), getParentForChildren(), isClean());
                        this.break_ = null;
                    }
                    return this.breakBuilder_;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakStarted_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitBreakStarted build() {
                    RabbitBreakStarted rabbitBreakStartedBuildPartial = buildPartial();
                    if (rabbitBreakStartedBuildPartial.isInitialized()) {
                        return rabbitBreakStartedBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) rabbitBreakStartedBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitBreakStarted buildPartial() {
                    RabbitBreakStarted rabbitBreakStarted = new RabbitBreakStarted(this);
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        rabbitBreakStarted.break_ = this.break_;
                    } else {
                        rabbitBreakStarted.break_ = (BreakOuterClass.Break) singleFieldBuilderV3.build();
                    }
                    onBuilt();
                    return rabbitBreakStarted;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    if (this.breakBuilder_ == null) {
                        this.break_ = null;
                        return this;
                    }
                    this.break_ = null;
                    this.breakBuilder_ = null;
                    return this;
                }

                public Builder clearBreak() {
                    if (this.breakBuilder_ == null) {
                        this.break_ = null;
                        onChanged();
                        return this;
                    }
                    this.break_ = null;
                    this.breakBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitBreakStartedOrBuilder
                public BreakOuterClass.Break getBreak() {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (BreakOuterClass.Break) singleFieldBuilderV3.getMessage$1();
                    }
                    BreakOuterClass.Break r1 = this.break_;
                    return r1 == null ? BreakOuterClass.Break.getDefaultInstance() : r1;
                }

                public BreakOuterClass.Break.Builder getBreakBuilder() {
                    onChanged();
                    return (BreakOuterClass.Break.Builder) getBreakFieldBuilder().getBuilder();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitBreakStartedOrBuilder
                public BreakOuterClass.BreakOrBuilder getBreakOrBuilder() {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (BreakOuterClass.BreakOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    BreakOuterClass.Break r1 = this.break_;
                    return r1 == null ? BreakOuterClass.Break.getDefaultInstance() : r1;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public RabbitBreakStarted getDefaultInstanceForType() {
                    return RabbitBreakStarted.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakStarted_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitBreakStartedOrBuilder
                public boolean hasBreak() {
                    return (this.breakBuilder_ == null && this.break_ == null) ? false : true;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakStarted_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitBreakStarted.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeBreak(BreakOuterClass.Break r2) {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.mergeFrom(r2);
                        return this;
                    }
                    BreakOuterClass.Break r0 = this.break_;
                    if (r0 != null) {
                        this.break_ = BreakOuterClass.Break.newBuilder(r0).mergeFrom(r2).buildPartial();
                    } else {
                        this.break_ = r2;
                    }
                    onChanged();
                    return this;
                }

                public Builder mergeFrom(RabbitBreakStarted rabbitBreakStarted) {
                    if (rabbitBreakStarted == RabbitBreakStarted.getDefaultInstance()) {
                        return this;
                    }
                    if (rabbitBreakStarted.hasBreak()) {
                        mergeBreak(rabbitBreakStarted.getBreak());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) rabbitBreakStarted).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    RabbitBreakStarted rabbitBreakStarted = null;
                    try {
                        try {
                            RabbitBreakStarted rabbitBreakStarted2 = (RabbitBreakStarted) RabbitBreakStarted.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (rabbitBreakStarted2 != null) {
                                mergeFrom(rabbitBreakStarted2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            RabbitBreakStarted rabbitBreakStarted3 = (RabbitBreakStarted) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                rabbitBreakStarted = rabbitBreakStarted3;
                                if (rabbitBreakStarted != null) {
                                    mergeFrom(rabbitBreakStarted);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (rabbitBreakStarted != null) {
                            mergeFrom(rabbitBreakStarted);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof RabbitBreakStarted) {
                        return mergeFrom((RabbitBreakStarted) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                public Builder setBreak(BreakOuterClass.Break.Builder builder) {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(builder.build());
                        return this;
                    }
                    this.break_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setBreak(BreakOuterClass.Break r2) {
                    SingleFieldBuilderV3<BreakOuterClass.Break, BreakOuterClass.Break.Builder, BreakOuterClass.BreakOrBuilder> singleFieldBuilderV3 = this.breakBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(r2);
                        return this;
                    }
                    r2.getClass();
                    this.break_ = r2;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private RabbitBreakStarted() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ RabbitBreakStarted(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private RabbitBreakStarted(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        BreakOuterClass.Break r2 = this.break_;
                                        BreakOuterClass.Break.Builder builder = r2 != null ? r2.toBuilder() : null;
                                        BreakOuterClass.Break r3 = (BreakOuterClass.Break) codedInputStream.readMessage(BreakOuterClass.Break.parser(), extensionRegistryLite);
                                        this.break_ = r3;
                                        if (builder != null) {
                                            builder.mergeFrom(r3);
                                            this.break_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ RabbitBreakStarted(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private RabbitBreakStarted(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static RabbitBreakStarted getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakStarted_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(RabbitBreakStarted rabbitBreakStarted) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(rabbitBreakStarted);
            }

            public static RabbitBreakStarted parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (RabbitBreakStarted) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static RabbitBreakStarted parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitBreakStarted) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitBreakStarted parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static RabbitBreakStarted parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static RabbitBreakStarted parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (RabbitBreakStarted) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static RabbitBreakStarted parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitBreakStarted) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static RabbitBreakStarted parseFrom(InputStream inputStream) throws IOException {
                return (RabbitBreakStarted) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static RabbitBreakStarted parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitBreakStarted) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitBreakStarted parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static RabbitBreakStarted parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static RabbitBreakStarted parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static RabbitBreakStarted parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<RabbitBreakStarted> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RabbitBreakStarted)) {
                    return super.equals(obj);
                }
                RabbitBreakStarted rabbitBreakStarted = (RabbitBreakStarted) obj;
                if (hasBreak() != rabbitBreakStarted.hasBreak()) {
                    return false;
                }
                return (!hasBreak() || getBreak().equals(rabbitBreakStarted.getBreak())) && this.unknownFields.equals(rabbitBreakStarted.unknownFields);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitBreakStartedOrBuilder
            public BreakOuterClass.Break getBreak() {
                BreakOuterClass.Break r0 = this.break_;
                return r0 == null ? BreakOuterClass.Break.getDefaultInstance() : r0;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitBreakStartedOrBuilder
            public BreakOuterClass.BreakOrBuilder getBreakOrBuilder() {
                return getBreak();
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitBreakStarted getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<RabbitBreakStarted> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.break_ != null ? CodedOutputStream.computeMessageSize(1, getBreak()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitBreakStartedOrBuilder
            public boolean hasBreak() {
                return this.break_ != null;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasBreak()) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getBreak().hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakStarted_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitBreakStarted.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new RabbitBreakStarted();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.break_ != null) {
                    codedOutputStream.writeMessage(1, getBreak());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface RabbitBreakStartedOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            BreakOuterClass.Break getBreak();

            BreakOuterClass.BreakOrBuilder getBreakOrBuilder();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            boolean hasBreak();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class RabbitReportPPSIssue extends GeneratedMessageV3 implements RabbitReportPPSIssueOrBuilder {
            public static final int LAST_ACTION_TIME_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private Timestamp lastActionTime_;
            private byte memoizedIsInitialized;
            private static final RabbitReportPPSIssue DEFAULT_INSTANCE = new RabbitReportPPSIssue();
            private static final Parser<RabbitReportPPSIssue> PARSER = new AbstractParser<RabbitReportPPSIssue>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.RabbitReportPPSIssue.1
                @Override // com.google.protobuf.Parser
                public RabbitReportPPSIssue parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new RabbitReportPPSIssue(codedInputStream, extensionRegistryLite, 0);
                }
            };

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, RabbitReportPPSIssueOrBuilder {
                private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> lastActionTimeBuilder_;
                private Timestamp lastActionTime_;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitReportPPSIssue_descriptor;
                }

                private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getLastActionTimeFieldBuilder() {
                    if (this.lastActionTimeBuilder_ == null) {
                        this.lastActionTimeBuilder_ = new SingleFieldBuilderV3<>(getLastActionTime(), getParentForChildren(), isClean());
                        this.lastActionTime_ = null;
                    }
                    return this.lastActionTimeBuilder_;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitReportPPSIssue build() {
                    RabbitReportPPSIssue rabbitReportPPSIssueBuildPartial = buildPartial();
                    if (rabbitReportPPSIssueBuildPartial.isInitialized()) {
                        return rabbitReportPPSIssueBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) rabbitReportPPSIssueBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitReportPPSIssue buildPartial() {
                    RabbitReportPPSIssue rabbitReportPPSIssue = new RabbitReportPPSIssue(this);
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        rabbitReportPPSIssue.lastActionTime_ = this.lastActionTime_;
                    } else {
                        rabbitReportPPSIssue.lastActionTime_ = (Timestamp) singleFieldBuilderV3.build();
                    }
                    onBuilt();
                    return rabbitReportPPSIssue;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    if (this.lastActionTimeBuilder_ == null) {
                        this.lastActionTime_ = null;
                        return this;
                    }
                    this.lastActionTime_ = null;
                    this.lastActionTimeBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                public Builder clearLastActionTime() {
                    if (this.lastActionTimeBuilder_ == null) {
                        this.lastActionTime_ = null;
                        onChanged();
                        return this;
                    }
                    this.lastActionTime_ = null;
                    this.lastActionTimeBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public RabbitReportPPSIssue getDefaultInstanceForType() {
                    return RabbitReportPPSIssue.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitReportPPSIssue_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitReportPPSIssueOrBuilder
                public Timestamp getLastActionTime() {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (Timestamp) singleFieldBuilderV3.getMessage$1();
                    }
                    Timestamp timestamp = this.lastActionTime_;
                    return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
                }

                public Timestamp.Builder getLastActionTimeBuilder() {
                    onChanged();
                    return (Timestamp.Builder) getLastActionTimeFieldBuilder().getBuilder();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitReportPPSIssueOrBuilder
                public TimestampOrBuilder getLastActionTimeOrBuilder() {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (TimestampOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    Timestamp timestamp = this.lastActionTime_;
                    return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitReportPPSIssueOrBuilder
                public boolean hasLastActionTime() {
                    return (this.lastActionTimeBuilder_ == null && this.lastActionTime_ == null) ? false : true;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitReportPPSIssue_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitReportPPSIssue.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(RabbitReportPPSIssue rabbitReportPPSIssue) {
                    if (rabbitReportPPSIssue == RabbitReportPPSIssue.getDefaultInstance()) {
                        return this;
                    }
                    if (rabbitReportPPSIssue.hasLastActionTime()) {
                        mergeLastActionTime(rabbitReportPPSIssue.getLastActionTime());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) rabbitReportPPSIssue).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    RabbitReportPPSIssue rabbitReportPPSIssue = null;
                    try {
                        try {
                            RabbitReportPPSIssue rabbitReportPPSIssue2 = (RabbitReportPPSIssue) RabbitReportPPSIssue.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (rabbitReportPPSIssue2 != null) {
                                mergeFrom(rabbitReportPPSIssue2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            RabbitReportPPSIssue rabbitReportPPSIssue3 = (RabbitReportPPSIssue) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                rabbitReportPPSIssue = rabbitReportPPSIssue3;
                                if (rabbitReportPPSIssue != null) {
                                    mergeFrom(rabbitReportPPSIssue);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (rabbitReportPPSIssue != null) {
                            mergeFrom(rabbitReportPPSIssue);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof RabbitReportPPSIssue) {
                        return mergeFrom((RabbitReportPPSIssue) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeLastActionTime(Timestamp timestamp) {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.mergeFrom(timestamp);
                        return this;
                    }
                    Timestamp timestamp2 = this.lastActionTime_;
                    if (timestamp2 != null) {
                        Timestamp.Builder builderNewBuilder = Timestamp.newBuilder(timestamp2);
                        builderNewBuilder.mergeFrom(timestamp);
                        this.lastActionTime_ = builderNewBuilder.buildPartial();
                    } else {
                        this.lastActionTime_ = timestamp;
                    }
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                public Builder setLastActionTime(Timestamp.Builder builder) {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(builder.build());
                        return this;
                    }
                    this.lastActionTime_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setLastActionTime(Timestamp timestamp) {
                    SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.lastActionTimeBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(timestamp);
                        return this;
                    }
                    timestamp.getClass();
                    this.lastActionTime_ = timestamp;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private RabbitReportPPSIssue() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ RabbitReportPPSIssue(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private RabbitReportPPSIssue(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        Timestamp timestamp = this.lastActionTime_;
                                        Timestamp.Builder builder = timestamp != null ? timestamp.toBuilder() : null;
                                        Timestamp timestamp2 = (Timestamp) codedInputStream.readMessage(Timestamp.parser(), extensionRegistryLite);
                                        this.lastActionTime_ = timestamp2;
                                        if (builder != null) {
                                            builder.mergeFrom(timestamp2);
                                            this.lastActionTime_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ RabbitReportPPSIssue(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private RabbitReportPPSIssue(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static RabbitReportPPSIssue getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitReportPPSIssue_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(RabbitReportPPSIssue rabbitReportPPSIssue) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(rabbitReportPPSIssue);
            }

            public static RabbitReportPPSIssue parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (RabbitReportPPSIssue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static RabbitReportPPSIssue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitReportPPSIssue) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitReportPPSIssue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static RabbitReportPPSIssue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static RabbitReportPPSIssue parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (RabbitReportPPSIssue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static RabbitReportPPSIssue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitReportPPSIssue) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static RabbitReportPPSIssue parseFrom(InputStream inputStream) throws IOException {
                return (RabbitReportPPSIssue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static RabbitReportPPSIssue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitReportPPSIssue) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitReportPPSIssue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static RabbitReportPPSIssue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static RabbitReportPPSIssue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static RabbitReportPPSIssue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<RabbitReportPPSIssue> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RabbitReportPPSIssue)) {
                    return super.equals(obj);
                }
                RabbitReportPPSIssue rabbitReportPPSIssue = (RabbitReportPPSIssue) obj;
                if (hasLastActionTime() != rabbitReportPPSIssue.hasLastActionTime()) {
                    return false;
                }
                return (!hasLastActionTime() || getLastActionTime().equals(rabbitReportPPSIssue.getLastActionTime())) && this.unknownFields.equals(rabbitReportPPSIssue.unknownFields);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitReportPPSIssue getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitReportPPSIssueOrBuilder
            public Timestamp getLastActionTime() {
                Timestamp timestamp = this.lastActionTime_;
                return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitReportPPSIssueOrBuilder
            public TimestampOrBuilder getLastActionTimeOrBuilder() {
                return getLastActionTime();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<RabbitReportPPSIssue> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.lastActionTime_ != null ? CodedOutputStream.computeMessageSize(1, getLastActionTime()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitReportPPSIssueOrBuilder
            public boolean hasLastActionTime() {
                return this.lastActionTime_ != null;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasLastActionTime()) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getLastActionTime().hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitReportPPSIssue_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitReportPPSIssue.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new RabbitReportPPSIssue();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.lastActionTime_ != null) {
                    codedOutputStream.writeMessage(1, getLastActionTime());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface RabbitReportPPSIssueOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            Timestamp getLastActionTime();

            TimestampOrBuilder getLastActionTimeOrBuilder();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            boolean hasLastActionTime();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class RabbitRequestDisassociate extends GeneratedMessageV3 implements RabbitRequestDisassociateOrBuilder {
            private static final RabbitRequestDisassociate DEFAULT_INSTANCE = new RabbitRequestDisassociate();
            private static final Parser<RabbitRequestDisassociate> PARSER = new AbstractParser<RabbitRequestDisassociate>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.RabbitRequestDisassociate.1
                @Override // com.google.protobuf.Parser
                public RabbitRequestDisassociate parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new RabbitRequestDisassociate(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, RabbitRequestDisassociateOrBuilder {
                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitRequestDisassociate_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitRequestDisassociate build() {
                    RabbitRequestDisassociate rabbitRequestDisassociateBuildPartial = buildPartial();
                    if (rabbitRequestDisassociateBuildPartial.isInitialized()) {
                        return rabbitRequestDisassociateBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) rabbitRequestDisassociateBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitRequestDisassociate buildPartial() {
                    RabbitRequestDisassociate rabbitRequestDisassociate = new RabbitRequestDisassociate(this);
                    onBuilt();
                    return rabbitRequestDisassociate;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public RabbitRequestDisassociate getDefaultInstanceForType() {
                    return RabbitRequestDisassociate.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitRequestDisassociate_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitRequestDisassociate_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitRequestDisassociate.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(RabbitRequestDisassociate rabbitRequestDisassociate) {
                    if (rabbitRequestDisassociate == RabbitRequestDisassociate.getDefaultInstance()) {
                        return this;
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) rabbitRequestDisassociate).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    RabbitRequestDisassociate rabbitRequestDisassociate = null;
                    try {
                        try {
                            RabbitRequestDisassociate rabbitRequestDisassociate2 = (RabbitRequestDisassociate) RabbitRequestDisassociate.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (rabbitRequestDisassociate2 != null) {
                                mergeFrom(rabbitRequestDisassociate2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            RabbitRequestDisassociate rabbitRequestDisassociate3 = (RabbitRequestDisassociate) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                rabbitRequestDisassociate = rabbitRequestDisassociate3;
                                if (rabbitRequestDisassociate != null) {
                                    mergeFrom(rabbitRequestDisassociate);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (rabbitRequestDisassociate != null) {
                            mergeFrom(rabbitRequestDisassociate);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof RabbitRequestDisassociate) {
                        return mergeFrom((RabbitRequestDisassociate) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private RabbitRequestDisassociate() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ RabbitRequestDisassociate(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private RabbitRequestDisassociate(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0 || !parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                z2 = true;
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            e2.unfinishedMessage = this;
                            throw e2;
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ RabbitRequestDisassociate(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private RabbitRequestDisassociate(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static RabbitRequestDisassociate getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitRequestDisassociate_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(RabbitRequestDisassociate rabbitRequestDisassociate) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(rabbitRequestDisassociate);
            }

            public static RabbitRequestDisassociate parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (RabbitRequestDisassociate) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static RabbitRequestDisassociate parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitRequestDisassociate) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitRequestDisassociate parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static RabbitRequestDisassociate parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static RabbitRequestDisassociate parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (RabbitRequestDisassociate) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static RabbitRequestDisassociate parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitRequestDisassociate) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static RabbitRequestDisassociate parseFrom(InputStream inputStream) throws IOException {
                return (RabbitRequestDisassociate) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static RabbitRequestDisassociate parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitRequestDisassociate) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitRequestDisassociate parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static RabbitRequestDisassociate parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static RabbitRequestDisassociate parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static RabbitRequestDisassociate parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<RabbitRequestDisassociate> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof RabbitRequestDisassociate) {
                    return this.unknownFields.equals(((RabbitRequestDisassociate) obj).unknownFields);
                }
                return super.equals(obj);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitRequestDisassociate getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<RabbitRequestDisassociate> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unknownFields.fields.hashCode() + ((getDescriptor().hashCode() + 779) * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitRequestDisassociate_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitRequestDisassociate.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new RabbitRequestDisassociate();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface RabbitRequestDisassociateOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class RabbitUpdateItinerary extends GeneratedMessageV3 implements RabbitUpdateItineraryOrBuilder {
            public static final int ITINERARY_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private ItineraryOuterClass.Itinerary itinerary_;
            private byte memoizedIsInitialized;
            private static final RabbitUpdateItinerary DEFAULT_INSTANCE = new RabbitUpdateItinerary();
            private static final Parser<RabbitUpdateItinerary> PARSER = new AbstractParser<RabbitUpdateItinerary>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItinerary.1
                @Override // com.google.protobuf.Parser
                public RabbitUpdateItinerary parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new RabbitUpdateItinerary(codedInputStream, extensionRegistryLite, 0);
                }
            };

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, RabbitUpdateItineraryOrBuilder {
                private SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> itineraryBuilder_;
                private ItineraryOuterClass.Itinerary itinerary_;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItinerary_descriptor;
                }

                private SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> getItineraryFieldBuilder() {
                    if (this.itineraryBuilder_ == null) {
                        this.itineraryBuilder_ = new SingleFieldBuilderV3<>(getItinerary(), getParentForChildren(), isClean());
                        this.itinerary_ = null;
                    }
                    return this.itineraryBuilder_;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitUpdateItinerary build() {
                    RabbitUpdateItinerary rabbitUpdateItineraryBuildPartial = buildPartial();
                    if (rabbitUpdateItineraryBuildPartial.isInitialized()) {
                        return rabbitUpdateItineraryBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) rabbitUpdateItineraryBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitUpdateItinerary buildPartial() {
                    RabbitUpdateItinerary rabbitUpdateItinerary = new RabbitUpdateItinerary(this);
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        rabbitUpdateItinerary.itinerary_ = this.itinerary_;
                    } else {
                        rabbitUpdateItinerary.itinerary_ = (ItineraryOuterClass.Itinerary) singleFieldBuilderV3.build();
                    }
                    onBuilt();
                    return rabbitUpdateItinerary;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    if (this.itineraryBuilder_ == null) {
                        this.itinerary_ = null;
                        return this;
                    }
                    this.itinerary_ = null;
                    this.itineraryBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                public Builder clearItinerary() {
                    if (this.itineraryBuilder_ == null) {
                        this.itinerary_ = null;
                        onChanged();
                        return this;
                    }
                    this.itinerary_ = null;
                    this.itineraryBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public RabbitUpdateItinerary getDefaultInstanceForType() {
                    return RabbitUpdateItinerary.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItinerary_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryOrBuilder
                public ItineraryOuterClass.Itinerary getItinerary() {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (ItineraryOuterClass.Itinerary) singleFieldBuilderV3.getMessage$1();
                    }
                    ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                    return itinerary == null ? ItineraryOuterClass.Itinerary.getDefaultInstance() : itinerary;
                }

                public ItineraryOuterClass.Itinerary.Builder getItineraryBuilder() {
                    onChanged();
                    return (ItineraryOuterClass.Itinerary.Builder) getItineraryFieldBuilder().getBuilder();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryOrBuilder
                public ItineraryOuterClass.ItineraryOrBuilder getItineraryOrBuilder() {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (ItineraryOuterClass.ItineraryOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                    return itinerary == null ? ItineraryOuterClass.Itinerary.getDefaultInstance() : itinerary;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryOrBuilder
                public boolean hasItinerary() {
                    return (this.itineraryBuilder_ == null && this.itinerary_ == null) ? false : true;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItinerary_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitUpdateItinerary.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(RabbitUpdateItinerary rabbitUpdateItinerary) {
                    if (rabbitUpdateItinerary == RabbitUpdateItinerary.getDefaultInstance()) {
                        return this;
                    }
                    if (rabbitUpdateItinerary.hasItinerary()) {
                        mergeItinerary(rabbitUpdateItinerary.getItinerary());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) rabbitUpdateItinerary).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    RabbitUpdateItinerary rabbitUpdateItinerary = null;
                    try {
                        try {
                            RabbitUpdateItinerary rabbitUpdateItinerary2 = (RabbitUpdateItinerary) RabbitUpdateItinerary.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (rabbitUpdateItinerary2 != null) {
                                mergeFrom(rabbitUpdateItinerary2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            RabbitUpdateItinerary rabbitUpdateItinerary3 = (RabbitUpdateItinerary) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                rabbitUpdateItinerary = rabbitUpdateItinerary3;
                                if (rabbitUpdateItinerary != null) {
                                    mergeFrom(rabbitUpdateItinerary);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (rabbitUpdateItinerary != null) {
                            mergeFrom(rabbitUpdateItinerary);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof RabbitUpdateItinerary) {
                        return mergeFrom((RabbitUpdateItinerary) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeItinerary(ItineraryOuterClass.Itinerary itinerary) {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.mergeFrom(itinerary);
                        return this;
                    }
                    ItineraryOuterClass.Itinerary itinerary2 = this.itinerary_;
                    if (itinerary2 != null) {
                        this.itinerary_ = ItineraryOuterClass.Itinerary.newBuilder(itinerary2).mergeFrom(itinerary).buildPartial();
                    } else {
                        this.itinerary_ = itinerary;
                    }
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                public Builder setItinerary(ItineraryOuterClass.Itinerary.Builder builder) {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(builder.build());
                        return this;
                    }
                    this.itinerary_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setItinerary(ItineraryOuterClass.Itinerary itinerary) {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(itinerary);
                        return this;
                    }
                    itinerary.getClass();
                    this.itinerary_ = itinerary;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private RabbitUpdateItinerary() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ RabbitUpdateItinerary(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private RabbitUpdateItinerary(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                                        ItineraryOuterClass.Itinerary.Builder builder = itinerary != null ? itinerary.toBuilder() : null;
                                        ItineraryOuterClass.Itinerary itinerary2 = (ItineraryOuterClass.Itinerary) codedInputStream.readMessage(ItineraryOuterClass.Itinerary.parser(), extensionRegistryLite);
                                        this.itinerary_ = itinerary2;
                                        if (builder != null) {
                                            builder.mergeFrom(itinerary2);
                                            this.itinerary_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ RabbitUpdateItinerary(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private RabbitUpdateItinerary(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static RabbitUpdateItinerary getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItinerary_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(RabbitUpdateItinerary rabbitUpdateItinerary) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(rabbitUpdateItinerary);
            }

            public static RabbitUpdateItinerary parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (RabbitUpdateItinerary) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static RabbitUpdateItinerary parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitUpdateItinerary) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitUpdateItinerary parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static RabbitUpdateItinerary parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static RabbitUpdateItinerary parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (RabbitUpdateItinerary) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static RabbitUpdateItinerary parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitUpdateItinerary) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static RabbitUpdateItinerary parseFrom(InputStream inputStream) throws IOException {
                return (RabbitUpdateItinerary) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static RabbitUpdateItinerary parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitUpdateItinerary) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitUpdateItinerary parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static RabbitUpdateItinerary parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static RabbitUpdateItinerary parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static RabbitUpdateItinerary parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<RabbitUpdateItinerary> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RabbitUpdateItinerary)) {
                    return super.equals(obj);
                }
                RabbitUpdateItinerary rabbitUpdateItinerary = (RabbitUpdateItinerary) obj;
                if (hasItinerary() != rabbitUpdateItinerary.hasItinerary()) {
                    return false;
                }
                return (!hasItinerary() || getItinerary().equals(rabbitUpdateItinerary.getItinerary())) && this.unknownFields.equals(rabbitUpdateItinerary.unknownFields);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitUpdateItinerary getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryOrBuilder
            public ItineraryOuterClass.Itinerary getItinerary() {
                ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                return itinerary == null ? ItineraryOuterClass.Itinerary.getDefaultInstance() : itinerary;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryOrBuilder
            public ItineraryOuterClass.ItineraryOrBuilder getItineraryOrBuilder() {
                return getItinerary();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<RabbitUpdateItinerary> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.itinerary_ != null ? CodedOutputStream.computeMessageSize(1, getItinerary()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryOrBuilder
            public boolean hasItinerary() {
                return this.itinerary_ != null;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasItinerary()) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getItinerary().hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItinerary_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitUpdateItinerary.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new RabbitUpdateItinerary();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.itinerary_ != null) {
                    codedOutputStream.writeMessage(1, getItinerary());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface RabbitUpdateItineraryOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            ItineraryOuterClass.Itinerary getItinerary();

            ItineraryOuterClass.ItineraryOrBuilder getItineraryOrBuilder();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            boolean hasItinerary();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class RabbitUpdateItineraryV2 extends GeneratedMessageV3 implements RabbitUpdateItineraryV2OrBuilder {
            public static final int ITINERARY_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private ItineraryOuterClass.Itinerary itinerary_;
            private byte memoizedIsInitialized;
            private static final RabbitUpdateItineraryV2 DEFAULT_INSTANCE = new RabbitUpdateItineraryV2();
            private static final Parser<RabbitUpdateItineraryV2> PARSER = new AbstractParser<RabbitUpdateItineraryV2>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryV2.1
                @Override // com.google.protobuf.Parser
                public RabbitUpdateItineraryV2 parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new RabbitUpdateItineraryV2(codedInputStream, extensionRegistryLite, 0);
                }
            };

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, RabbitUpdateItineraryV2OrBuilder {
                private SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> itineraryBuilder_;
                private ItineraryOuterClass.Itinerary itinerary_;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItineraryV2_descriptor;
                }

                private SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> getItineraryFieldBuilder() {
                    if (this.itineraryBuilder_ == null) {
                        this.itineraryBuilder_ = new SingleFieldBuilderV3<>(getItinerary(), getParentForChildren(), isClean());
                        this.itinerary_ = null;
                    }
                    return this.itineraryBuilder_;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitUpdateItineraryV2 build() {
                    RabbitUpdateItineraryV2 rabbitUpdateItineraryV2BuildPartial = buildPartial();
                    if (rabbitUpdateItineraryV2BuildPartial.isInitialized()) {
                        return rabbitUpdateItineraryV2BuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) rabbitUpdateItineraryV2BuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public RabbitUpdateItineraryV2 buildPartial() {
                    RabbitUpdateItineraryV2 rabbitUpdateItineraryV2 = new RabbitUpdateItineraryV2(this);
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        rabbitUpdateItineraryV2.itinerary_ = this.itinerary_;
                    } else {
                        rabbitUpdateItineraryV2.itinerary_ = (ItineraryOuterClass.Itinerary) singleFieldBuilderV3.build();
                    }
                    onBuilt();
                    return rabbitUpdateItineraryV2;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    if (this.itineraryBuilder_ == null) {
                        this.itinerary_ = null;
                        return this;
                    }
                    this.itinerary_ = null;
                    this.itineraryBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                public Builder clearItinerary() {
                    if (this.itineraryBuilder_ == null) {
                        this.itinerary_ = null;
                        onChanged();
                        return this;
                    }
                    this.itinerary_ = null;
                    this.itineraryBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public RabbitUpdateItineraryV2 getDefaultInstanceForType() {
                    return RabbitUpdateItineraryV2.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItineraryV2_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryV2OrBuilder
                public ItineraryOuterClass.Itinerary getItinerary() {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (ItineraryOuterClass.Itinerary) singleFieldBuilderV3.getMessage$1();
                    }
                    ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                    return itinerary == null ? ItineraryOuterClass.Itinerary.getDefaultInstance() : itinerary;
                }

                public ItineraryOuterClass.Itinerary.Builder getItineraryBuilder() {
                    onChanged();
                    return (ItineraryOuterClass.Itinerary.Builder) getItineraryFieldBuilder().getBuilder();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryV2OrBuilder
                public ItineraryOuterClass.ItineraryOrBuilder getItineraryOrBuilder() {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (ItineraryOuterClass.ItineraryOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                    return itinerary == null ? ItineraryOuterClass.Itinerary.getDefaultInstance() : itinerary;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryV2OrBuilder
                public boolean hasItinerary() {
                    return (this.itineraryBuilder_ == null && this.itinerary_ == null) ? false : true;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItineraryV2_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitUpdateItineraryV2.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(RabbitUpdateItineraryV2 rabbitUpdateItineraryV2) {
                    if (rabbitUpdateItineraryV2 == RabbitUpdateItineraryV2.getDefaultInstance()) {
                        return this;
                    }
                    if (rabbitUpdateItineraryV2.hasItinerary()) {
                        mergeItinerary(rabbitUpdateItineraryV2.getItinerary());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) rabbitUpdateItineraryV2).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    RabbitUpdateItineraryV2 rabbitUpdateItineraryV2 = null;
                    try {
                        try {
                            RabbitUpdateItineraryV2 rabbitUpdateItineraryV3 = (RabbitUpdateItineraryV2) RabbitUpdateItineraryV2.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (rabbitUpdateItineraryV3 != null) {
                                mergeFrom(rabbitUpdateItineraryV3);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            RabbitUpdateItineraryV2 rabbitUpdateItineraryV4 = (RabbitUpdateItineraryV2) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                rabbitUpdateItineraryV2 = rabbitUpdateItineraryV4;
                                if (rabbitUpdateItineraryV2 != null) {
                                    mergeFrom(rabbitUpdateItineraryV2);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (rabbitUpdateItineraryV2 != null) {
                            mergeFrom(rabbitUpdateItineraryV2);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof RabbitUpdateItineraryV2) {
                        return mergeFrom((RabbitUpdateItineraryV2) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeItinerary(ItineraryOuterClass.Itinerary itinerary) {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.mergeFrom(itinerary);
                        return this;
                    }
                    ItineraryOuterClass.Itinerary itinerary2 = this.itinerary_;
                    if (itinerary2 != null) {
                        this.itinerary_ = ItineraryOuterClass.Itinerary.newBuilder(itinerary2).mergeFrom(itinerary).buildPartial();
                    } else {
                        this.itinerary_ = itinerary;
                    }
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                public Builder setItinerary(ItineraryOuterClass.Itinerary.Builder builder) {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(builder.build());
                        return this;
                    }
                    this.itinerary_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setItinerary(ItineraryOuterClass.Itinerary itinerary) {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(itinerary);
                        return this;
                    }
                    itinerary.getClass();
                    this.itinerary_ = itinerary;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private RabbitUpdateItineraryV2() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ RabbitUpdateItineraryV2(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private RabbitUpdateItineraryV2(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                                        ItineraryOuterClass.Itinerary.Builder builder = itinerary != null ? itinerary.toBuilder() : null;
                                        ItineraryOuterClass.Itinerary itinerary2 = (ItineraryOuterClass.Itinerary) codedInputStream.readMessage(ItineraryOuterClass.Itinerary.parser(), extensionRegistryLite);
                                        this.itinerary_ = itinerary2;
                                        if (builder != null) {
                                            builder.mergeFrom(itinerary2);
                                            this.itinerary_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ RabbitUpdateItineraryV2(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private RabbitUpdateItineraryV2(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static RabbitUpdateItineraryV2 getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItineraryV2_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(RabbitUpdateItineraryV2 rabbitUpdateItineraryV2) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(rabbitUpdateItineraryV2);
            }

            public static RabbitUpdateItineraryV2 parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (RabbitUpdateItineraryV2) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static RabbitUpdateItineraryV2 parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitUpdateItineraryV2) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitUpdateItineraryV2 parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static RabbitUpdateItineraryV2 parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static RabbitUpdateItineraryV2 parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (RabbitUpdateItineraryV2) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static RabbitUpdateItineraryV2 parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitUpdateItineraryV2) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static RabbitUpdateItineraryV2 parseFrom(InputStream inputStream) throws IOException {
                return (RabbitUpdateItineraryV2) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static RabbitUpdateItineraryV2 parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (RabbitUpdateItineraryV2) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static RabbitUpdateItineraryV2 parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static RabbitUpdateItineraryV2 parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static RabbitUpdateItineraryV2 parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static RabbitUpdateItineraryV2 parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<RabbitUpdateItineraryV2> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RabbitUpdateItineraryV2)) {
                    return super.equals(obj);
                }
                RabbitUpdateItineraryV2 rabbitUpdateItineraryV2 = (RabbitUpdateItineraryV2) obj;
                if (hasItinerary() != rabbitUpdateItineraryV2.hasItinerary()) {
                    return false;
                }
                return (!hasItinerary() || getItinerary().equals(rabbitUpdateItineraryV2.getItinerary())) && this.unknownFields.equals(rabbitUpdateItineraryV2.unknownFields);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public RabbitUpdateItineraryV2 getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryV2OrBuilder
            public ItineraryOuterClass.Itinerary getItinerary() {
                ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                return itinerary == null ? ItineraryOuterClass.Itinerary.getDefaultInstance() : itinerary;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryV2OrBuilder
            public ItineraryOuterClass.ItineraryOrBuilder getItineraryOrBuilder() {
                return getItinerary();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<RabbitUpdateItineraryV2> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.itinerary_ != null ? CodedOutputStream.computeMessageSize(1, getItinerary()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Command.RabbitUpdateItineraryV2OrBuilder
            public boolean hasItinerary() {
                return this.itinerary_ != null;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasItinerary()) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getItinerary().hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItineraryV2_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(RabbitUpdateItineraryV2.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new RabbitUpdateItineraryV2();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.itinerary_ != null) {
                    codedOutputStream.writeMessage(1, getItinerary());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface RabbitUpdateItineraryV2OrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            ItineraryOuterClass.Itinerary getItinerary();

            ItineraryOuterClass.ItineraryOrBuilder getItineraryOrBuilder();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            boolean hasItinerary();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        private Command() {
            this.commandCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public /* synthetic */ Command(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        private Command(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        switch (tag) {
                            case 0:
                                break;
                            case 10:
                                BunnyAuthorizeCBL.Builder builder = this.commandCase_ == 1 ? ((BunnyAuthorizeCBL) this.command_).toBuilder() : null;
                                MessageLite message = codedInputStream.readMessage(BunnyAuthorizeCBL.parser(), extensionRegistryLite);
                                this.command_ = message;
                                if (builder != null) {
                                    builder.mergeFrom((BunnyAuthorizeCBL) message);
                                    this.command_ = builder.buildPartial();
                                }
                                this.commandCase_ = 1;
                                continue;
                            case 18:
                                BunnyRequestItinerary.Builder builder2 = this.commandCase_ == 2 ? ((BunnyRequestItinerary) this.command_).toBuilder() : null;
                                MessageLite message2 = codedInputStream.readMessage(BunnyRequestItinerary.parser(), extensionRegistryLite);
                                this.command_ = message2;
                                if (builder2 != null) {
                                    builder2.mergeFrom((BunnyRequestItinerary) message2);
                                    this.command_ = builder2.buildPartial();
                                }
                                this.commandCase_ = 2;
                                continue;
                            case 26:
                                BunnyBreakStarted.Builder builder3 = this.commandCase_ == 3 ? ((BunnyBreakStarted) this.command_).toBuilder() : null;
                                MessageLite message3 = codedInputStream.readMessage(BunnyBreakStarted.parser(), extensionRegistryLite);
                                this.command_ = message3;
                                if (builder3 != null) {
                                    builder3.mergeFrom((BunnyBreakStarted) message3);
                                    this.command_ = builder3.buildPartial();
                                }
                                this.commandCase_ = 3;
                                continue;
                            case 34:
                                BunnyRequestBreakTypes.Builder builder4 = this.commandCase_ == 4 ? ((BunnyRequestBreakTypes) this.command_).toBuilder() : null;
                                MessageLite message4 = codedInputStream.readMessage(BunnyRequestBreakTypes.parser(), extensionRegistryLite);
                                this.command_ = message4;
                                if (builder4 != null) {
                                    builder4.mergeFrom((BunnyRequestBreakTypes) message4);
                                    this.command_ = builder4.buildPartial();
                                }
                                this.commandCase_ = 4;
                                continue;
                            case 42:
                                BunnyBreakEnded.Builder builder5 = this.commandCase_ == 5 ? ((BunnyBreakEnded) this.command_).toBuilder() : null;
                                MessageLite message5 = codedInputStream.readMessage(BunnyBreakEnded.parser(), extensionRegistryLite);
                                this.command_ = message5;
                                if (builder5 != null) {
                                    builder5.mergeFrom((BunnyBreakEnded) message5);
                                    this.command_ = builder5.buildPartial();
                                }
                                this.commandCase_ = 5;
                                continue;
                            case 50:
                                BunnyParkingAlert.Builder builder6 = this.commandCase_ == 6 ? ((BunnyParkingAlert) this.command_).toBuilder() : null;
                                MessageLite message6 = codedInputStream.readMessage(BunnyParkingAlert.parser(), extensionRegistryLite);
                                this.command_ = message6;
                                if (builder6 != null) {
                                    builder6.mergeFrom((BunnyParkingAlert) message6);
                                    this.command_ = builder6.buildPartial();
                                }
                                this.commandCase_ = 6;
                                continue;
                            case 58:
                                BunnyReportPPSIssue.Builder builder7 = this.commandCase_ == 7 ? ((BunnyReportPPSIssue) this.command_).toBuilder() : null;
                                MessageLite message7 = codedInputStream.readMessage(BunnyReportPPSIssue.parser(), extensionRegistryLite);
                                this.command_ = message7;
                                if (builder7 != null) {
                                    builder7.mergeFrom((BunnyReportPPSIssue) message7);
                                    this.command_ = builder7.buildPartial();
                                }
                                this.commandCase_ = 7;
                                continue;
                            case 66:
                                BunnyParkingBrakeIssue.Builder builder8 = this.commandCase_ == 8 ? ((BunnyParkingBrakeIssue) this.command_).toBuilder() : null;
                                MessageLite message8 = codedInputStream.readMessage(BunnyParkingBrakeIssue.parser(), extensionRegistryLite);
                                this.command_ = message8;
                                if (builder8 != null) {
                                    builder8.mergeFrom((BunnyParkingBrakeIssue) message8);
                                    this.command_ = builder8.buildPartial();
                                }
                                this.commandCase_ = 8;
                                continue;
                            case 74:
                                BunnyRequestScanParcelForSubstop.Builder builder9 = this.commandCase_ == 9 ? ((BunnyRequestScanParcelForSubstop) this.command_).toBuilder() : null;
                                MessageLite message9 = codedInputStream.readMessage(BunnyRequestScanParcelForSubstop.parser(), extensionRegistryLite);
                                this.command_ = message9;
                                if (builder9 != null) {
                                    builder9.mergeFrom((BunnyRequestScanParcelForSubstop) message9);
                                    this.command_ = builder9.buildPartial();
                                }
                                this.commandCase_ = 9;
                                continue;
                            case 8010:
                                RabbitUpdateItinerary.Builder builder10 = this.commandCase_ == 1001 ? ((RabbitUpdateItinerary) this.command_).toBuilder() : null;
                                MessageLite message10 = codedInputStream.readMessage(RabbitUpdateItinerary.parser(), extensionRegistryLite);
                                this.command_ = message10;
                                if (builder10 != null) {
                                    builder10.mergeFrom((RabbitUpdateItinerary) message10);
                                    this.command_ = builder10.buildPartial();
                                }
                                this.commandCase_ = 1001;
                                continue;
                            case 8018:
                                RabbitRequestDisassociate.Builder builder11 = this.commandCase_ == 1002 ? ((RabbitRequestDisassociate) this.command_).toBuilder() : null;
                                MessageLite message11 = codedInputStream.readMessage(RabbitRequestDisassociate.parser(), extensionRegistryLite);
                                this.command_ = message11;
                                if (builder11 != null) {
                                    builder11.mergeFrom((RabbitRequestDisassociate) message11);
                                    this.command_ = builder11.buildPartial();
                                }
                                this.commandCase_ = 1002;
                                continue;
                            case 8026:
                                RabbitUpdateItineraryV2.Builder builder12 = this.commandCase_ == 1003 ? ((RabbitUpdateItineraryV2) this.command_).toBuilder() : null;
                                MessageLite message12 = codedInputStream.readMessage(RabbitUpdateItineraryV2.parser(), extensionRegistryLite);
                                this.command_ = message12;
                                if (builder12 != null) {
                                    builder12.mergeFrom((RabbitUpdateItineraryV2) message12);
                                    this.command_ = builder12.buildPartial();
                                }
                                this.commandCase_ = 1003;
                                continue;
                            case 8034:
                                RabbitBreakStarted.Builder builder13 = this.commandCase_ == 1004 ? ((RabbitBreakStarted) this.command_).toBuilder() : null;
                                MessageLite message13 = codedInputStream.readMessage(RabbitBreakStarted.parser(), extensionRegistryLite);
                                this.command_ = message13;
                                if (builder13 != null) {
                                    builder13.mergeFrom((RabbitBreakStarted) message13);
                                    this.command_ = builder13.buildPartial();
                                }
                                this.commandCase_ = 1004;
                                continue;
                            case 8042:
                                RabbitBreakEnded.Builder builder14 = this.commandCase_ == 1005 ? ((RabbitBreakEnded) this.command_).toBuilder() : null;
                                MessageLite message14 = codedInputStream.readMessage(RabbitBreakEnded.parser(), extensionRegistryLite);
                                this.command_ = message14;
                                if (builder14 != null) {
                                    builder14.mergeFrom((RabbitBreakEnded) message14);
                                    this.command_ = builder14.buildPartial();
                                }
                                this.commandCase_ = 1005;
                                continue;
                            case 8050:
                                RabbitAvailableBreakTypes.Builder builder15 = this.commandCase_ == 1006 ? ((RabbitAvailableBreakTypes) this.command_).toBuilder() : null;
                                MessageLite message15 = codedInputStream.readMessage(RabbitAvailableBreakTypes.parser(), extensionRegistryLite);
                                this.command_ = message15;
                                if (builder15 != null) {
                                    builder15.mergeFrom((RabbitAvailableBreakTypes) message15);
                                    this.command_ = builder15.buildPartial();
                                }
                                this.commandCase_ = 1006;
                                continue;
                            case 8058:
                                RabbitReportPPSIssue.Builder builder16 = this.commandCase_ == 1007 ? ((RabbitReportPPSIssue) this.command_).toBuilder() : null;
                                MessageLite message16 = codedInputStream.readMessage(RabbitReportPPSIssue.parser(), extensionRegistryLite);
                                this.command_ = message16;
                                if (builder16 != null) {
                                    builder16.mergeFrom((RabbitReportPPSIssue) message16);
                                    this.command_ = builder16.buildPartial();
                                }
                                this.commandCase_ = 1007;
                                continue;
                            default:
                                if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    break;
                                }
                                break;
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e2) {
                        e2.setUnfinishedMessage(this);
                        throw e2;
                    } catch (IOException e3) {
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                        invalidProtocolBufferException.setUnfinishedMessage(this);
                        throw invalidProtocolBufferException;
                    }
                } catch (Throwable th) {
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public /* synthetic */ Command(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private Command(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.commandCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Command getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Command command) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(command);
        }

        public static Command parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Command) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Command parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Command) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Command parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Command parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Command parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Command) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Command parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Command) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Command parseFrom(InputStream inputStream) throws IOException {
            return (Command) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Command parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Command) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Command parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Command parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Command parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Command parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<Command> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Command)) {
                return super.equals(obj);
            }
            Command command = (Command) obj;
            if (!getCommandCase().equals(command.getCommandCase())) {
                return false;
            }
            int i2 = this.commandCase_;
            switch (i2) {
                case 1:
                    if (!getBunnyAuthorizeCbl().equals(command.getBunnyAuthorizeCbl())) {
                        return false;
                    }
                    break;
                case 2:
                    if (!getBunnyRequestItinerary().equals(command.getBunnyRequestItinerary())) {
                        return false;
                    }
                    break;
                case 3:
                    if (!getBunnyBreakStarted().equals(command.getBunnyBreakStarted())) {
                        return false;
                    }
                    break;
                case 4:
                    if (!getBunnyRequestBreakTypes().equals(command.getBunnyRequestBreakTypes())) {
                        return false;
                    }
                    break;
                case 5:
                    if (!getBunnyBreakEnded().equals(command.getBunnyBreakEnded())) {
                        return false;
                    }
                    break;
                case 6:
                    if (!getBunnyParkingAlert().equals(command.getBunnyParkingAlert())) {
                        return false;
                    }
                    break;
                case 7:
                    if (!getBunnyPpsIssue().equals(command.getBunnyPpsIssue())) {
                        return false;
                    }
                    break;
                case 8:
                    if (!getBunnyParkingBrakeIssue().equals(command.getBunnyParkingBrakeIssue())) {
                        return false;
                    }
                    break;
                case 9:
                    if (!getBunnyRequestScanParcel().equals(command.getBunnyRequestScanParcel())) {
                        return false;
                    }
                    break;
                default:
                    switch (i2) {
                        case 1001:
                            if (!getRabbitUpdateItinerary().equals(command.getRabbitUpdateItinerary())) {
                                return false;
                            }
                            break;
                        case 1002:
                            if (!getRabbitRequestDisassociate().equals(command.getRabbitRequestDisassociate())) {
                                return false;
                            }
                            break;
                        case 1003:
                            if (!getRabbitUpdateItineraryV2().equals(command.getRabbitUpdateItineraryV2())) {
                                return false;
                            }
                            break;
                        case 1004:
                            if (!getRabbitBreakStarted().equals(command.getRabbitBreakStarted())) {
                                return false;
                            }
                            break;
                        case 1005:
                            if (!getRabbitBreakEnded().equals(command.getRabbitBreakEnded())) {
                                return false;
                            }
                            break;
                        case 1006:
                            if (!getRabbitAvailableBreakTypes().equals(command.getRabbitAvailableBreakTypes())) {
                                return false;
                            }
                            break;
                        case 1007:
                            if (!getRabbitPpsIssue().equals(command.getRabbitPpsIssue())) {
                                return false;
                            }
                            break;
                    }
                    break;
            }
            return this.unknownFields.equals(command.unknownFields);
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyAuthorizeCBL getBunnyAuthorizeCbl() {
            return this.commandCase_ == 1 ? (BunnyAuthorizeCBL) this.command_ : BunnyAuthorizeCBL.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyAuthorizeCBLOrBuilder getBunnyAuthorizeCblOrBuilder() {
            return this.commandCase_ == 1 ? (BunnyAuthorizeCBL) this.command_ : BunnyAuthorizeCBL.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyBreakEnded getBunnyBreakEnded() {
            return this.commandCase_ == 5 ? (BunnyBreakEnded) this.command_ : BunnyBreakEnded.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyBreakEndedOrBuilder getBunnyBreakEndedOrBuilder() {
            return this.commandCase_ == 5 ? (BunnyBreakEnded) this.command_ : BunnyBreakEnded.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyBreakStarted getBunnyBreakStarted() {
            return this.commandCase_ == 3 ? (BunnyBreakStarted) this.command_ : BunnyBreakStarted.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyBreakStartedOrBuilder getBunnyBreakStartedOrBuilder() {
            return this.commandCase_ == 3 ? (BunnyBreakStarted) this.command_ : BunnyBreakStarted.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyParkingAlert getBunnyParkingAlert() {
            return this.commandCase_ == 6 ? (BunnyParkingAlert) this.command_ : BunnyParkingAlert.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyParkingAlertOrBuilder getBunnyParkingAlertOrBuilder() {
            return this.commandCase_ == 6 ? (BunnyParkingAlert) this.command_ : BunnyParkingAlert.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyParkingBrakeIssue getBunnyParkingBrakeIssue() {
            return this.commandCase_ == 8 ? (BunnyParkingBrakeIssue) this.command_ : BunnyParkingBrakeIssue.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyParkingBrakeIssueOrBuilder getBunnyParkingBrakeIssueOrBuilder() {
            return this.commandCase_ == 8 ? (BunnyParkingBrakeIssue) this.command_ : BunnyParkingBrakeIssue.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyReportPPSIssue getBunnyPpsIssue() {
            return this.commandCase_ == 7 ? (BunnyReportPPSIssue) this.command_ : BunnyReportPPSIssue.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyReportPPSIssueOrBuilder getBunnyPpsIssueOrBuilder() {
            return this.commandCase_ == 7 ? (BunnyReportPPSIssue) this.command_ : BunnyReportPPSIssue.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyRequestBreakTypes getBunnyRequestBreakTypes() {
            return this.commandCase_ == 4 ? (BunnyRequestBreakTypes) this.command_ : BunnyRequestBreakTypes.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyRequestBreakTypesOrBuilder getBunnyRequestBreakTypesOrBuilder() {
            return this.commandCase_ == 4 ? (BunnyRequestBreakTypes) this.command_ : BunnyRequestBreakTypes.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyRequestItinerary getBunnyRequestItinerary() {
            return this.commandCase_ == 2 ? (BunnyRequestItinerary) this.command_ : BunnyRequestItinerary.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyRequestItineraryOrBuilder getBunnyRequestItineraryOrBuilder() {
            return this.commandCase_ == 2 ? (BunnyRequestItinerary) this.command_ : BunnyRequestItinerary.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyRequestScanParcelForSubstop getBunnyRequestScanParcel() {
            return this.commandCase_ == 9 ? (BunnyRequestScanParcelForSubstop) this.command_ : BunnyRequestScanParcelForSubstop.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyRequestScanParcelForSubstopOrBuilder getBunnyRequestScanParcelOrBuilder() {
            return this.commandCase_ == 9 ? (BunnyRequestScanParcelForSubstop) this.command_ : BunnyRequestScanParcelForSubstop.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public CommandCase getCommandCase() {
            return CommandCase.forNumber(this.commandCase_);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public Command getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Command> getParserForType() {
            return PARSER;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitAvailableBreakTypes getRabbitAvailableBreakTypes() {
            return this.commandCase_ == 1006 ? (RabbitAvailableBreakTypes) this.command_ : RabbitAvailableBreakTypes.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitAvailableBreakTypesOrBuilder getRabbitAvailableBreakTypesOrBuilder() {
            return this.commandCase_ == 1006 ? (RabbitAvailableBreakTypes) this.command_ : RabbitAvailableBreakTypes.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitBreakEnded getRabbitBreakEnded() {
            return this.commandCase_ == 1005 ? (RabbitBreakEnded) this.command_ : RabbitBreakEnded.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitBreakEndedOrBuilder getRabbitBreakEndedOrBuilder() {
            return this.commandCase_ == 1005 ? (RabbitBreakEnded) this.command_ : RabbitBreakEnded.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitBreakStarted getRabbitBreakStarted() {
            return this.commandCase_ == 1004 ? (RabbitBreakStarted) this.command_ : RabbitBreakStarted.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitBreakStartedOrBuilder getRabbitBreakStartedOrBuilder() {
            return this.commandCase_ == 1004 ? (RabbitBreakStarted) this.command_ : RabbitBreakStarted.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitReportPPSIssue getRabbitPpsIssue() {
            return this.commandCase_ == 1007 ? (RabbitReportPPSIssue) this.command_ : RabbitReportPPSIssue.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitReportPPSIssueOrBuilder getRabbitPpsIssueOrBuilder() {
            return this.commandCase_ == 1007 ? (RabbitReportPPSIssue) this.command_ : RabbitReportPPSIssue.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitRequestDisassociate getRabbitRequestDisassociate() {
            return this.commandCase_ == 1002 ? (RabbitRequestDisassociate) this.command_ : RabbitRequestDisassociate.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitRequestDisassociateOrBuilder getRabbitRequestDisassociateOrBuilder() {
            return this.commandCase_ == 1002 ? (RabbitRequestDisassociate) this.command_ : RabbitRequestDisassociate.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitUpdateItinerary getRabbitUpdateItinerary() {
            return this.commandCase_ == 1001 ? (RabbitUpdateItinerary) this.command_ : RabbitUpdateItinerary.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitUpdateItineraryOrBuilder getRabbitUpdateItineraryOrBuilder() {
            return this.commandCase_ == 1001 ? (RabbitUpdateItinerary) this.command_ : RabbitUpdateItinerary.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitUpdateItineraryV2 getRabbitUpdateItineraryV2() {
            return this.commandCase_ == 1003 ? (RabbitUpdateItineraryV2) this.command_ : RabbitUpdateItineraryV2.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public RabbitUpdateItineraryV2OrBuilder getRabbitUpdateItineraryV2OrBuilder() {
            return this.commandCase_ == 1003 ? (RabbitUpdateItineraryV2) this.command_ : RabbitUpdateItineraryV2.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeMessageSize = this.commandCase_ == 1 ? CodedOutputStream.computeMessageSize(1, (BunnyAuthorizeCBL) this.command_) : 0;
            if (this.commandCase_ == 2) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, (BunnyRequestItinerary) this.command_);
            }
            if (this.commandCase_ == 3) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(3, (BunnyBreakStarted) this.command_);
            }
            if (this.commandCase_ == 4) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(4, (BunnyRequestBreakTypes) this.command_);
            }
            if (this.commandCase_ == 5) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(5, (BunnyBreakEnded) this.command_);
            }
            if (this.commandCase_ == 6) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(6, (BunnyParkingAlert) this.command_);
            }
            if (this.commandCase_ == 7) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(7, (BunnyReportPPSIssue) this.command_);
            }
            if (this.commandCase_ == 8) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(8, (BunnyParkingBrakeIssue) this.command_);
            }
            if (this.commandCase_ == 9) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(9, (BunnyRequestScanParcelForSubstop) this.command_);
            }
            if (this.commandCase_ == 1001) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1001, (RabbitUpdateItinerary) this.command_);
            }
            if (this.commandCase_ == 1002) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1002, (RabbitRequestDisassociate) this.command_);
            }
            if (this.commandCase_ == 1003) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1003, (RabbitUpdateItineraryV2) this.command_);
            }
            if (this.commandCase_ == 1004) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1004, (RabbitBreakStarted) this.command_);
            }
            if (this.commandCase_ == 1005) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1005, (RabbitBreakEnded) this.command_);
            }
            if (this.commandCase_ == 1006) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1006, (RabbitAvailableBreakTypes) this.command_);
            }
            if (this.commandCase_ == 1007) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1007, (RabbitReportPPSIssue) this.command_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeMessageSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasBunnyAuthorizeCbl() {
            return this.commandCase_ == 1;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasBunnyBreakEnded() {
            return this.commandCase_ == 5;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasBunnyBreakStarted() {
            return this.commandCase_ == 3;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasBunnyParkingAlert() {
            return this.commandCase_ == 6;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasBunnyParkingBrakeIssue() {
            return this.commandCase_ == 8;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasBunnyPpsIssue() {
            return this.commandCase_ == 7;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasBunnyRequestBreakTypes() {
            return this.commandCase_ == 4;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasBunnyRequestItinerary() {
            return this.commandCase_ == 2;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasBunnyRequestScanParcel() {
            return this.commandCase_ == 9;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasRabbitAvailableBreakTypes() {
            return this.commandCase_ == 1006;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasRabbitBreakEnded() {
            return this.commandCase_ == 1005;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasRabbitBreakStarted() {
            return this.commandCase_ == 1004;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasRabbitPpsIssue() {
            return this.commandCase_ == 1007;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasRabbitRequestDisassociate() {
            return this.commandCase_ == 1002;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasRabbitUpdateItinerary() {
            return this.commandCase_ == 1001;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public boolean hasRabbitUpdateItineraryV2() {
            return this.commandCase_ == 1003;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int iM;
            int iHashCode;
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = getDescriptor().hashCode() + 779;
            int i3 = this.commandCase_;
            switch (i3) {
                case 1:
                    iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 1, 53);
                    iHashCode = getBunnyAuthorizeCbl().hashCode();
                    iHashCode2 = iM + iHashCode;
                    break;
                case 2:
                    iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 2, 53);
                    iHashCode = getBunnyRequestItinerary().hashCode();
                    iHashCode2 = iM + iHashCode;
                    break;
                case 3:
                    iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 3, 53);
                    iHashCode = getBunnyBreakStarted().hashCode();
                    iHashCode2 = iM + iHashCode;
                    break;
                case 4:
                    iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 4, 53);
                    iHashCode = getBunnyRequestBreakTypes().hashCode();
                    iHashCode2 = iM + iHashCode;
                    break;
                case 5:
                    iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 5, 53);
                    iHashCode = getBunnyBreakEnded().hashCode();
                    iHashCode2 = iM + iHashCode;
                    break;
                case 6:
                    iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 6, 53);
                    iHashCode = getBunnyParkingAlert().hashCode();
                    iHashCode2 = iM + iHashCode;
                    break;
                case 7:
                    iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 7, 53);
                    iHashCode = getBunnyPpsIssue().hashCode();
                    iHashCode2 = iM + iHashCode;
                    break;
                case 8:
                    iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 8, 53);
                    iHashCode = getBunnyParkingBrakeIssue().hashCode();
                    iHashCode2 = iM + iHashCode;
                    break;
                case 9:
                    iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 9, 53);
                    iHashCode = getBunnyRequestScanParcel().hashCode();
                    iHashCode2 = iM + iHashCode;
                    break;
                default:
                    switch (i3) {
                        case 1001:
                            iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 1001, 53);
                            iHashCode = getRabbitUpdateItinerary().hashCode();
                            break;
                        case 1002:
                            iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 1002, 53);
                            iHashCode = getRabbitRequestDisassociate().hashCode();
                            break;
                        case 1003:
                            iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 1003, 53);
                            iHashCode = getRabbitUpdateItineraryV2().hashCode();
                            break;
                        case 1004:
                            iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 1004, 53);
                            iHashCode = getRabbitBreakStarted().hashCode();
                            break;
                        case 1005:
                            iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 1005, 53);
                            iHashCode = getRabbitBreakEnded().hashCode();
                            break;
                        case 1006:
                            iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 1006, 53);
                            iHashCode = getRabbitAvailableBreakTypes().hashCode();
                            break;
                        case 1007:
                            iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 1007, 53);
                            iHashCode = getRabbitPpsIssue().hashCode();
                            break;
                    }
                    iHashCode2 = iM + iHashCode;
                    break;
            }
            int iHashCode3 = this.unknownFields.fields.hashCode() + (iHashCode2 * 29);
            this.memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Command_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Command.class, Builder.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.memoizedIsInitialized;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, 0);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Command();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.commandCase_ == 1) {
                codedOutputStream.writeMessage(1, (BunnyAuthorizeCBL) this.command_);
            }
            if (this.commandCase_ == 2) {
                codedOutputStream.writeMessage(2, (BunnyRequestItinerary) this.command_);
            }
            if (this.commandCase_ == 3) {
                codedOutputStream.writeMessage(3, (BunnyBreakStarted) this.command_);
            }
            if (this.commandCase_ == 4) {
                codedOutputStream.writeMessage(4, (BunnyRequestBreakTypes) this.command_);
            }
            if (this.commandCase_ == 5) {
                codedOutputStream.writeMessage(5, (BunnyBreakEnded) this.command_);
            }
            if (this.commandCase_ == 6) {
                codedOutputStream.writeMessage(6, (BunnyParkingAlert) this.command_);
            }
            if (this.commandCase_ == 7) {
                codedOutputStream.writeMessage(7, (BunnyReportPPSIssue) this.command_);
            }
            if (this.commandCase_ == 8) {
                codedOutputStream.writeMessage(8, (BunnyParkingBrakeIssue) this.command_);
            }
            if (this.commandCase_ == 9) {
                codedOutputStream.writeMessage(9, (BunnyRequestScanParcelForSubstop) this.command_);
            }
            if (this.commandCase_ == 1001) {
                codedOutputStream.writeMessage(1001, (RabbitUpdateItinerary) this.command_);
            }
            if (this.commandCase_ == 1002) {
                codedOutputStream.writeMessage(1002, (RabbitRequestDisassociate) this.command_);
            }
            if (this.commandCase_ == 1003) {
                codedOutputStream.writeMessage(1003, (RabbitUpdateItineraryV2) this.command_);
            }
            if (this.commandCase_ == 1004) {
                codedOutputStream.writeMessage(1004, (RabbitBreakStarted) this.command_);
            }
            if (this.commandCase_ == 1005) {
                codedOutputStream.writeMessage(1005, (RabbitBreakEnded) this.command_);
            }
            if (this.commandCase_ == 1006) {
                codedOutputStream.writeMessage(1006, (RabbitAvailableBreakTypes) this.command_);
            }
            if (this.commandCase_ == 1007) {
                codedOutputStream.writeMessage(1007, (RabbitReportPPSIssue) this.command_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface CommandOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        Command.BunnyAuthorizeCBL getBunnyAuthorizeCbl();

        Command.BunnyAuthorizeCBLOrBuilder getBunnyAuthorizeCblOrBuilder();

        Command.BunnyBreakEnded getBunnyBreakEnded();

        Command.BunnyBreakEndedOrBuilder getBunnyBreakEndedOrBuilder();

        Command.BunnyBreakStarted getBunnyBreakStarted();

        Command.BunnyBreakStartedOrBuilder getBunnyBreakStartedOrBuilder();

        Command.BunnyParkingAlert getBunnyParkingAlert();

        Command.BunnyParkingAlertOrBuilder getBunnyParkingAlertOrBuilder();

        Command.BunnyParkingBrakeIssue getBunnyParkingBrakeIssue();

        Command.BunnyParkingBrakeIssueOrBuilder getBunnyParkingBrakeIssueOrBuilder();

        Command.BunnyReportPPSIssue getBunnyPpsIssue();

        Command.BunnyReportPPSIssueOrBuilder getBunnyPpsIssueOrBuilder();

        Command.BunnyRequestBreakTypes getBunnyRequestBreakTypes();

        Command.BunnyRequestBreakTypesOrBuilder getBunnyRequestBreakTypesOrBuilder();

        Command.BunnyRequestItinerary getBunnyRequestItinerary();

        Command.BunnyRequestItineraryOrBuilder getBunnyRequestItineraryOrBuilder();

        Command.BunnyRequestScanParcelForSubstop getBunnyRequestScanParcel();

        Command.BunnyRequestScanParcelForSubstopOrBuilder getBunnyRequestScanParcelOrBuilder();

        Command.CommandCase getCommandCase();

        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        Command.RabbitAvailableBreakTypes getRabbitAvailableBreakTypes();

        Command.RabbitAvailableBreakTypesOrBuilder getRabbitAvailableBreakTypesOrBuilder();

        Command.RabbitBreakEnded getRabbitBreakEnded();

        Command.RabbitBreakEndedOrBuilder getRabbitBreakEndedOrBuilder();

        Command.RabbitBreakStarted getRabbitBreakStarted();

        Command.RabbitBreakStartedOrBuilder getRabbitBreakStartedOrBuilder();

        Command.RabbitReportPPSIssue getRabbitPpsIssue();

        Command.RabbitReportPPSIssueOrBuilder getRabbitPpsIssueOrBuilder();

        Command.RabbitRequestDisassociate getRabbitRequestDisassociate();

        Command.RabbitRequestDisassociateOrBuilder getRabbitRequestDisassociateOrBuilder();

        Command.RabbitUpdateItinerary getRabbitUpdateItinerary();

        Command.RabbitUpdateItineraryOrBuilder getRabbitUpdateItineraryOrBuilder();

        Command.RabbitUpdateItineraryV2 getRabbitUpdateItineraryV2();

        Command.RabbitUpdateItineraryV2OrBuilder getRabbitUpdateItineraryV2OrBuilder();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasBunnyAuthorizeCbl();

        boolean hasBunnyBreakEnded();

        boolean hasBunnyBreakStarted();

        boolean hasBunnyParkingAlert();

        boolean hasBunnyParkingBrakeIssue();

        boolean hasBunnyPpsIssue();

        boolean hasBunnyRequestBreakTypes();

        boolean hasBunnyRequestItinerary();

        boolean hasBunnyRequestScanParcel();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasRabbitAvailableBreakTypes();

        boolean hasRabbitBreakEnded();

        boolean hasRabbitBreakStarted();

        boolean hasRabbitPpsIssue();

        boolean hasRabbitRequestDisassociate();

        boolean hasRabbitUpdateItinerary();

        boolean hasRabbitUpdateItineraryV2();

        /* synthetic */ boolean isInitialized();
    }

    public static final class ExecutionCommandWrapper extends GeneratedMessageV3 implements ExecutionCommandWrapperOrBuilder {
        public static final int COMMAND_FIELD_NUMBER = 2;
        public static final int ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Command command_;
        private volatile Object id_;
        private byte memoizedIsInitialized;
        private static final ExecutionCommandWrapper DEFAULT_INSTANCE = new ExecutionCommandWrapper();
        private static final Parser<ExecutionCommandWrapper> PARSER = new AbstractParser<ExecutionCommandWrapper>() { // from class: com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapper.1
            @Override // com.google.protobuf.Parser
            public ExecutionCommandWrapper parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new ExecutionCommandWrapper(codedInputStream, extensionRegistryLite, 0);
            }
        };

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, ExecutionCommandWrapperOrBuilder {
            private SingleFieldBuilderV3<Command, Command.Builder, CommandOrBuilder> commandBuilder_;
            private Command command_;
            private Object id_;

            private Builder() {
                this.id_ = "";
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.id_ = "";
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            private SingleFieldBuilderV3<Command, Command.Builder, CommandOrBuilder> getCommandFieldBuilder() {
                if (this.commandBuilder_ == null) {
                    this.commandBuilder_ = new SingleFieldBuilderV3<>(getCommand(), getParentForChildren(), isClean());
                    this.command_ = null;
                }
                return this.commandBuilder_;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionCommandWrapper_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public ExecutionCommandWrapper build() {
                ExecutionCommandWrapper executionCommandWrapperBuildPartial = buildPartial();
                if (executionCommandWrapperBuildPartial.isInitialized()) {
                    return executionCommandWrapperBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) executionCommandWrapperBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public ExecutionCommandWrapper buildPartial() {
                ExecutionCommandWrapper executionCommandWrapper = new ExecutionCommandWrapper(this);
                executionCommandWrapper.id_ = this.id_;
                SingleFieldBuilderV3<Command, Command.Builder, CommandOrBuilder> singleFieldBuilderV3 = this.commandBuilder_;
                if (singleFieldBuilderV3 == null) {
                    executionCommandWrapper.command_ = this.command_;
                } else {
                    executionCommandWrapper.command_ = (Command) singleFieldBuilderV3.build();
                }
                onBuilt();
                return executionCommandWrapper;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                this.id_ = "";
                if (this.commandBuilder_ == null) {
                    this.command_ = null;
                    return this;
                }
                this.command_ = null;
                this.commandBuilder_ = null;
                return this;
            }

            public Builder clearCommand() {
                if (this.commandBuilder_ == null) {
                    this.command_ = null;
                    onChanged();
                    return this;
                }
                this.command_ = null;
                this.commandBuilder_ = null;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            public Builder clearId() {
                this.id_ = ExecutionCommandWrapper.getDefaultInstance().getId();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo10829clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
            public Command getCommand() {
                SingleFieldBuilderV3<Command, Command.Builder, CommandOrBuilder> singleFieldBuilderV3 = this.commandBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (Command) singleFieldBuilderV3.getMessage$1();
                }
                Command command = this.command_;
                return command == null ? Command.getDefaultInstance() : command;
            }

            public Command.Builder getCommandBuilder() {
                onChanged();
                return (Command.Builder) getCommandFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
            public CommandOrBuilder getCommandOrBuilder() {
                SingleFieldBuilderV3<Command, Command.Builder, CommandOrBuilder> singleFieldBuilderV3 = this.commandBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (CommandOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Command command = this.command_;
                return command == null ? Command.getDefaultInstance() : command;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public ExecutionCommandWrapper getDefaultInstanceForType() {
                return ExecutionCommandWrapper.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionCommandWrapper_descriptor;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
            public String getId() {
                Object obj = this.id_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.id_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
            public ByteString getIdBytes() {
                Object obj = this.id_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.id_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
            public boolean hasCommand() {
                return (this.commandBuilder_ == null && this.command_ == null) ? false : true;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionCommandWrapper_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(ExecutionCommandWrapper.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeCommand(Command command) {
                SingleFieldBuilderV3<Command, Command.Builder, CommandOrBuilder> singleFieldBuilderV3 = this.commandBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.mergeFrom(command);
                    return this;
                }
                Command command2 = this.command_;
                if (command2 != null) {
                    this.command_ = Command.newBuilder(command2).mergeFrom(command).buildPartial();
                } else {
                    this.command_ = command;
                }
                onChanged();
                return this;
            }

            public Builder mergeFrom(ExecutionCommandWrapper executionCommandWrapper) {
                if (executionCommandWrapper == ExecutionCommandWrapper.getDefaultInstance()) {
                    return this;
                }
                if (!executionCommandWrapper.getId().isEmpty()) {
                    this.id_ = executionCommandWrapper.id_;
                    onChanged();
                }
                if (executionCommandWrapper.hasCommand()) {
                    mergeCommand(executionCommandWrapper.getCommand());
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) executionCommandWrapper).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                ExecutionCommandWrapper executionCommandWrapper = null;
                try {
                    try {
                        ExecutionCommandWrapper executionCommandWrapper2 = (ExecutionCommandWrapper) ExecutionCommandWrapper.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (executionCommandWrapper2 != null) {
                            mergeFrom(executionCommandWrapper2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        ExecutionCommandWrapper executionCommandWrapper3 = (ExecutionCommandWrapper) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            executionCommandWrapper = executionCommandWrapper3;
                            if (executionCommandWrapper != null) {
                                mergeFrom(executionCommandWrapper);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (executionCommandWrapper != null) {
                        mergeFrom(executionCommandWrapper);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof ExecutionCommandWrapper) {
                    return mergeFrom((ExecutionCommandWrapper) message);
                }
                super.mergeFrom(message);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
            }

            public Builder setCommand(Command.Builder builder) {
                SingleFieldBuilderV3<Command, Command.Builder, CommandOrBuilder> singleFieldBuilderV3 = this.commandBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(builder.build());
                    return this;
                }
                this.command_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setCommand(Command command) {
                SingleFieldBuilderV3<Command, Command.Builder, CommandOrBuilder> singleFieldBuilderV3 = this.commandBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(command);
                    return this;
                }
                command.getClass();
                this.command_ = command;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            public Builder setId(String str) {
                str.getClass();
                this.id_ = str;
                onChanged();
                return this;
            }

            public Builder setIdBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.id_ = byteString;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }
        }

        private ExecutionCommandWrapper() {
            this.memoizedIsInitialized = (byte) -1;
            this.id_ = "";
        }

        public /* synthetic */ ExecutionCommandWrapper(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        private ExecutionCommandWrapper(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.id_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                Command command = this.command_;
                                Command.Builder builder = command != null ? command.toBuilder() : null;
                                Command command2 = (Command) codedInputStream.readMessage(Command.parser(), extensionRegistryLite);
                                this.command_ = command2;
                                if (builder != null) {
                                    builder.mergeFrom(command2);
                                    this.command_ = builder.buildPartial();
                                }
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e2) {
                        e2.unfinishedMessage = this;
                        throw e2;
                    } catch (IOException e3) {
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                        invalidProtocolBufferException.unfinishedMessage = this;
                        throw invalidProtocolBufferException;
                    }
                } catch (Throwable th) {
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public /* synthetic */ ExecutionCommandWrapper(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private ExecutionCommandWrapper(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ExecutionCommandWrapper getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionCommandWrapper_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(ExecutionCommandWrapper executionCommandWrapper) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(executionCommandWrapper);
        }

        public static ExecutionCommandWrapper parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExecutionCommandWrapper) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ExecutionCommandWrapper parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExecutionCommandWrapper) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ExecutionCommandWrapper parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static ExecutionCommandWrapper parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ExecutionCommandWrapper parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExecutionCommandWrapper) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ExecutionCommandWrapper parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExecutionCommandWrapper) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static ExecutionCommandWrapper parseFrom(InputStream inputStream) throws IOException {
            return (ExecutionCommandWrapper) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ExecutionCommandWrapper parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExecutionCommandWrapper) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ExecutionCommandWrapper parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static ExecutionCommandWrapper parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ExecutionCommandWrapper parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static ExecutionCommandWrapper parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<ExecutionCommandWrapper> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ExecutionCommandWrapper)) {
                return super.equals(obj);
            }
            ExecutionCommandWrapper executionCommandWrapper = (ExecutionCommandWrapper) obj;
            if (getId().equals(executionCommandWrapper.getId()) && hasCommand() == executionCommandWrapper.hasCommand()) {
                return (!hasCommand() || getCommand().equals(executionCommandWrapper.getCommand())) && this.unknownFields.equals(executionCommandWrapper.unknownFields);
            }
            return false;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
        public Command getCommand() {
            Command command = this.command_;
            return command == null ? Command.getDefaultInstance() : command;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
        public CommandOrBuilder getCommandOrBuilder() {
            return getCommand();
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public ExecutionCommandWrapper getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
        public String getId() {
            Object obj = this.id_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.id_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
        public ByteString getIdBytes() {
            Object obj = this.id_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.id_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<ExecutionCommandWrapper> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeStringSize = !getIdBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.id_) : 0;
            if (this.command_ != null) {
                iComputeStringSize += CodedOutputStream.computeMessageSize(2, getCommand());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionCommandWrapperOrBuilder
        public boolean hasCommand() {
            return this.command_ != null;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
            if (hasCommand()) {
                iHashCode = getCommand().hashCode() + ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 2, 53);
            }
            int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionCommandWrapper_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(ExecutionCommandWrapper.class, Builder.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.memoizedIsInitialized;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, 0);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ExecutionCommandWrapper();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (!getIdBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.id_);
            }
            if (this.command_ != null) {
                codedOutputStream.writeMessage(2, getCommand());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface ExecutionCommandWrapperOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        Command getCommand();

        CommandOrBuilder getCommandOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        String getId();

        ByteString getIdBytes();

        /* synthetic */ String getInitializationErrorString();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasCommand();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static final class ExecutionResultWrapper extends GeneratedMessageV3 implements ExecutionResultWrapperOrBuilder {
        public static final int ERRORMSG_FIELD_NUMBER = 3;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int RESULT_FIELD_NUMBER = 4;
        public static final int SUCCESS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private volatile Object errorMsg_;
        private volatile Object id_;
        private byte memoizedIsInitialized;
        private Result result_;
        private boolean success_;
        private static final ExecutionResultWrapper DEFAULT_INSTANCE = new ExecutionResultWrapper();
        private static final Parser<ExecutionResultWrapper> PARSER = new AbstractParser<ExecutionResultWrapper>() { // from class: com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapper.1
            @Override // com.google.protobuf.Parser
            public ExecutionResultWrapper parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new ExecutionResultWrapper(codedInputStream, extensionRegistryLite, 0);
            }
        };

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, ExecutionResultWrapperOrBuilder {
            private Object errorMsg_;
            private Object id_;
            private SingleFieldBuilderV3<Result, Result.Builder, ResultOrBuilder> resultBuilder_;
            private Result result_;
            private boolean success_;

            private Builder() {
                this.id_ = "";
                this.errorMsg_ = "";
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.id_ = "";
                this.errorMsg_ = "";
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionResultWrapper_descriptor;
            }

            private SingleFieldBuilderV3<Result, Result.Builder, ResultOrBuilder> getResultFieldBuilder() {
                if (this.resultBuilder_ == null) {
                    this.resultBuilder_ = new SingleFieldBuilderV3<>(getResult(), getParentForChildren(), isClean());
                    this.result_ = null;
                }
                return this.resultBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public ExecutionResultWrapper build() {
                ExecutionResultWrapper executionResultWrapperBuildPartial = buildPartial();
                if (executionResultWrapperBuildPartial.isInitialized()) {
                    return executionResultWrapperBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) executionResultWrapperBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public ExecutionResultWrapper buildPartial() {
                ExecutionResultWrapper executionResultWrapper = new ExecutionResultWrapper(this);
                executionResultWrapper.id_ = this.id_;
                executionResultWrapper.success_ = this.success_;
                executionResultWrapper.errorMsg_ = this.errorMsg_;
                SingleFieldBuilderV3<Result, Result.Builder, ResultOrBuilder> singleFieldBuilderV3 = this.resultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    executionResultWrapper.result_ = this.result_;
                } else {
                    executionResultWrapper.result_ = (Result) singleFieldBuilderV3.build();
                }
                onBuilt();
                return executionResultWrapper;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                this.id_ = "";
                this.success_ = false;
                this.errorMsg_ = "";
                if (this.resultBuilder_ == null) {
                    this.result_ = null;
                    return this;
                }
                this.result_ = null;
                this.resultBuilder_ = null;
                return this;
            }

            public Builder clearErrorMsg() {
                this.errorMsg_ = ExecutionResultWrapper.getDefaultInstance().getErrorMsg();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            public Builder clearId() {
                this.id_ = ExecutionResultWrapper.getDefaultInstance().getId();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo10829clearOneof(oneofDescriptor);
            }

            public Builder clearResult() {
                if (this.resultBuilder_ == null) {
                    this.result_ = null;
                    onChanged();
                    return this;
                }
                this.result_ = null;
                this.resultBuilder_ = null;
                return this;
            }

            public Builder clearSuccess() {
                this.success_ = false;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public ExecutionResultWrapper getDefaultInstanceForType() {
                return ExecutionResultWrapper.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionResultWrapper_descriptor;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
            public String getErrorMsg() {
                Object obj = this.errorMsg_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.errorMsg_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
            public ByteString getErrorMsgBytes() {
                Object obj = this.errorMsg_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.errorMsg_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
            public String getId() {
                Object obj = this.id_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.id_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
            public ByteString getIdBytes() {
                Object obj = this.id_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.id_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
            public Result getResult() {
                SingleFieldBuilderV3<Result, Result.Builder, ResultOrBuilder> singleFieldBuilderV3 = this.resultBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (Result) singleFieldBuilderV3.getMessage$1();
                }
                Result result = this.result_;
                return result == null ? Result.getDefaultInstance() : result;
            }

            public Result.Builder getResultBuilder() {
                onChanged();
                return (Result.Builder) getResultFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
            public ResultOrBuilder getResultOrBuilder() {
                SingleFieldBuilderV3<Result, Result.Builder, ResultOrBuilder> singleFieldBuilderV3 = this.resultBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (ResultOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Result result = this.result_;
                return result == null ? Result.getDefaultInstance() : result;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
            public boolean getSuccess() {
                return this.success_;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
            public boolean hasResult() {
                return (this.resultBuilder_ == null && this.result_ == null) ? false : true;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionResultWrapper_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(ExecutionResultWrapper.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(ExecutionResultWrapper executionResultWrapper) {
                if (executionResultWrapper == ExecutionResultWrapper.getDefaultInstance()) {
                    return this;
                }
                if (!executionResultWrapper.getId().isEmpty()) {
                    this.id_ = executionResultWrapper.id_;
                    onChanged();
                }
                if (executionResultWrapper.getSuccess()) {
                    setSuccess(executionResultWrapper.getSuccess());
                }
                if (!executionResultWrapper.getErrorMsg().isEmpty()) {
                    this.errorMsg_ = executionResultWrapper.errorMsg_;
                    onChanged();
                }
                if (executionResultWrapper.hasResult()) {
                    mergeResult(executionResultWrapper.getResult());
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) executionResultWrapper).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                ExecutionResultWrapper executionResultWrapper = null;
                try {
                    try {
                        ExecutionResultWrapper executionResultWrapper2 = (ExecutionResultWrapper) ExecutionResultWrapper.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (executionResultWrapper2 != null) {
                            mergeFrom(executionResultWrapper2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        ExecutionResultWrapper executionResultWrapper3 = (ExecutionResultWrapper) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            executionResultWrapper = executionResultWrapper3;
                            if (executionResultWrapper != null) {
                                mergeFrom(executionResultWrapper);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (executionResultWrapper != null) {
                        mergeFrom(executionResultWrapper);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof ExecutionResultWrapper) {
                    return mergeFrom((ExecutionResultWrapper) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeResult(Result result) {
                SingleFieldBuilderV3<Result, Result.Builder, ResultOrBuilder> singleFieldBuilderV3 = this.resultBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.mergeFrom(result);
                    return this;
                }
                Result result2 = this.result_;
                if (result2 != null) {
                    this.result_ = Result.newBuilder(result2).mergeFrom(result).buildPartial();
                } else {
                    this.result_ = result;
                }
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
            }

            public Builder setErrorMsg(String str) {
                str.getClass();
                this.errorMsg_ = str;
                onChanged();
                return this;
            }

            public Builder setErrorMsgBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.errorMsg_ = byteString;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            public Builder setId(String str) {
                str.getClass();
                this.id_ = str;
                onChanged();
                return this;
            }

            public Builder setIdBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.id_ = byteString;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
            }

            public Builder setResult(Result.Builder builder) {
                SingleFieldBuilderV3<Result, Result.Builder, ResultOrBuilder> singleFieldBuilderV3 = this.resultBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(builder.build());
                    return this;
                }
                this.result_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setResult(Result result) {
                SingleFieldBuilderV3<Result, Result.Builder, ResultOrBuilder> singleFieldBuilderV3 = this.resultBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(result);
                    return this;
                }
                result.getClass();
                this.result_ = result;
                onChanged();
                return this;
            }

            public Builder setSuccess(boolean z2) {
                this.success_ = z2;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }
        }

        private ExecutionResultWrapper() {
            this.memoizedIsInitialized = (byte) -1;
            this.id_ = "";
            this.errorMsg_ = "";
        }

        public /* synthetic */ ExecutionResultWrapper(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        private ExecutionResultWrapper(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.id_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 16) {
                                this.success_ = codedInputStream.readBool();
                            } else if (tag == 26) {
                                this.errorMsg_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 34) {
                                Result result = this.result_;
                                Result.Builder builder = result != null ? result.toBuilder() : null;
                                Result result2 = (Result) codedInputStream.readMessage(Result.parser(), extensionRegistryLite);
                                this.result_ = result2;
                                if (builder != null) {
                                    builder.mergeFrom(result2);
                                    this.result_ = builder.buildPartial();
                                }
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e2) {
                        e2.unfinishedMessage = this;
                        throw e2;
                    } catch (IOException e3) {
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                        invalidProtocolBufferException.unfinishedMessage = this;
                        throw invalidProtocolBufferException;
                    }
                } catch (Throwable th) {
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public /* synthetic */ ExecutionResultWrapper(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private ExecutionResultWrapper(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ExecutionResultWrapper getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionResultWrapper_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(ExecutionResultWrapper executionResultWrapper) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(executionResultWrapper);
        }

        public static ExecutionResultWrapper parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExecutionResultWrapper) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ExecutionResultWrapper parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExecutionResultWrapper) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ExecutionResultWrapper parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static ExecutionResultWrapper parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ExecutionResultWrapper parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExecutionResultWrapper) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ExecutionResultWrapper parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExecutionResultWrapper) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static ExecutionResultWrapper parseFrom(InputStream inputStream) throws IOException {
            return (ExecutionResultWrapper) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ExecutionResultWrapper parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExecutionResultWrapper) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ExecutionResultWrapper parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static ExecutionResultWrapper parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ExecutionResultWrapper parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static ExecutionResultWrapper parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<ExecutionResultWrapper> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ExecutionResultWrapper)) {
                return super.equals(obj);
            }
            ExecutionResultWrapper executionResultWrapper = (ExecutionResultWrapper) obj;
            if (getId().equals(executionResultWrapper.getId()) && getSuccess() == executionResultWrapper.getSuccess() && getErrorMsg().equals(executionResultWrapper.getErrorMsg()) && hasResult() == executionResultWrapper.hasResult()) {
                return (!hasResult() || getResult().equals(executionResultWrapper.getResult())) && this.unknownFields.equals(executionResultWrapper.unknownFields);
            }
            return false;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public ExecutionResultWrapper getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
        public String getErrorMsg() {
            Object obj = this.errorMsg_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.errorMsg_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
        public ByteString getErrorMsgBytes() {
            Object obj = this.errorMsg_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.errorMsg_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
        public String getId() {
            Object obj = this.id_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.id_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
        public ByteString getIdBytes() {
            Object obj = this.id_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.id_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<ExecutionResultWrapper> getParserForType() {
            return PARSER;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
        public Result getResult() {
            Result result = this.result_;
            return result == null ? Result.getDefaultInstance() : result;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
        public ResultOrBuilder getResultOrBuilder() {
            return getResult();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeStringSize = !getIdBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.id_) : 0;
            boolean z2 = this.success_;
            if (z2) {
                iComputeStringSize += CodedOutputStream.computeBoolSize(2, z2);
            }
            if (!getErrorMsgBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.errorMsg_);
            }
            if (this.result_ != null) {
                iComputeStringSize += CodedOutputStream.computeMessageSize(4, getResult());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
        public boolean getSuccess() {
            return this.success_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ExecutionResultWrapperOrBuilder
        public boolean hasResult() {
            return this.result_ != null;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getErrorMsg().hashCode() + ((((Internal.hashBoolean(getSuccess()) + ((((getId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53);
            if (hasResult()) {
                iHashCode = getResult().hashCode() + ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 4, 53);
            }
            int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_ExecutionResultWrapper_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(ExecutionResultWrapper.class, Builder.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.memoizedIsInitialized;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, 0);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ExecutionResultWrapper();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (!getIdBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.id_);
            }
            boolean z2 = this.success_;
            if (z2) {
                codedOutputStream.writeBool(2, z2);
            }
            if (!getErrorMsgBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.errorMsg_);
            }
            if (this.result_ != null) {
                codedOutputStream.writeMessage(4, getResult());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface ExecutionResultWrapperOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        String getErrorMsg();

        ByteString getErrorMsgBytes();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        String getId();

        ByteString getIdBytes();

        /* synthetic */ String getInitializationErrorString();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        Result getResult();

        ResultOrBuilder getResultOrBuilder();

        boolean getSuccess();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasResult();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static final class Result extends GeneratedMessageV3 implements ResultOrBuilder {
        public static final int BREAK_TYPE_RESULT_FIELD_NUMBER = 3;
        public static final int DELTA_ITINERARY_RESULT_FIELD_NUMBER = 2;
        public static final int EMPTY_RESULT_FIELD_NUMBER = 1;
        public static final int SCAN_PARCEL_RESULT_FIELD_NUMBER = 4;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int resultCase_;
        private Object result_;
        private static final Result DEFAULT_INSTANCE = new Result();
        private static final Parser<Result> PARSER = new AbstractParser<Result>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Result.1
            @Override // com.google.protobuf.Parser
            public Result parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Result(codedInputStream, extensionRegistryLite, 0);
            }
        };

        public static final class BreakTypeResult extends GeneratedMessageV3 implements BreakTypeResultOrBuilder {
            public static final int AVAILABLEBREAKTYPES_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int availableBreakTypesMemoizedSerializedSize;
            private List<Integer> availableBreakTypes_;
            private byte memoizedIsInitialized;
            private static final Internal.ListAdapter.Converter<Integer, BreakOuterClass.BreakType> availableBreakTypes_converter_ = new Internal.ListAdapter.Converter<Integer, BreakOuterClass.BreakType>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResult.1
                @Override // com.google.protobuf.Internal.ListAdapter.Converter
                public BreakOuterClass.BreakType convert(Integer num) {
                    BreakOuterClass.BreakType breakTypeValueOf = BreakOuterClass.BreakType.valueOf(num.intValue());
                    return breakTypeValueOf == null ? BreakOuterClass.BreakType.UNRECOGNIZED : breakTypeValueOf;
                }
            };
            private static final BreakTypeResult DEFAULT_INSTANCE = new BreakTypeResult();
            private static final Parser<BreakTypeResult> PARSER = new AbstractParser<BreakTypeResult>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResult.2
                @Override // com.google.protobuf.Parser
                public BreakTypeResult parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new BreakTypeResult(codedInputStream, extensionRegistryLite, 0);
                }
            };

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, BreakTypeResultOrBuilder {
                private List<Integer> availableBreakTypes_;
                private int bitField0_;

                private Builder() {
                    this.availableBreakTypes_ = Collections.EMPTY_LIST;
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.availableBreakTypes_ = Collections.EMPTY_LIST;
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                private void ensureAvailableBreakTypesIsMutable() {
                    if ((this.bitField0_ & 1) == 0) {
                        this.availableBreakTypes_ = new ArrayList(this.availableBreakTypes_);
                        this.bitField0_ |= 1;
                    }
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_BreakTypeResult_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                public Builder addAllAvailableBreakTypes(Iterable<? extends BreakOuterClass.BreakType> iterable) {
                    ensureAvailableBreakTypesIsMutable();
                    Iterator<? extends BreakOuterClass.BreakType> it = iterable.iterator();
                    while (it.hasNext()) {
                        this.availableBreakTypes_.add(Integer.valueOf(it.next().getNumber()));
                    }
                    onChanged();
                    return this;
                }

                public Builder addAllAvailableBreakTypesValue(Iterable<Integer> iterable) {
                    ensureAvailableBreakTypesIsMutable();
                    for (Integer num : iterable) {
                        num.intValue();
                        this.availableBreakTypes_.add(num);
                    }
                    onChanged();
                    return this;
                }

                public Builder addAvailableBreakTypes(BreakOuterClass.BreakType breakType) {
                    breakType.getClass();
                    ensureAvailableBreakTypesIsMutable();
                    this.availableBreakTypes_.add(Integer.valueOf(breakType.getNumber()));
                    onChanged();
                    return this;
                }

                public Builder addAvailableBreakTypesValue(int i2) {
                    ensureAvailableBreakTypesIsMutable();
                    this.availableBreakTypes_.add(Integer.valueOf(i2));
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BreakTypeResult build() {
                    BreakTypeResult breakTypeResultBuildPartial = buildPartial();
                    if (breakTypeResultBuildPartial.isInitialized()) {
                        return breakTypeResultBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) breakTypeResultBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public BreakTypeResult buildPartial() {
                    BreakTypeResult breakTypeResult = new BreakTypeResult(this);
                    if ((this.bitField0_ & 1) != 0) {
                        this.availableBreakTypes_ = Collections.unmodifiableList(this.availableBreakTypes_);
                        this.bitField0_ &= -2;
                    }
                    breakTypeResult.availableBreakTypes_ = this.availableBreakTypes_;
                    onBuilt();
                    return breakTypeResult;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    this.availableBreakTypes_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    return this;
                }

                public Builder clearAvailableBreakTypes() {
                    this.availableBreakTypes_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
                public BreakOuterClass.BreakType getAvailableBreakTypes(int i2) {
                    return (BreakOuterClass.BreakType) BreakTypeResult.availableBreakTypes_converter_.convert(this.availableBreakTypes_.get(i2));
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
                public int getAvailableBreakTypesCount() {
                    return this.availableBreakTypes_.size();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
                public List<BreakOuterClass.BreakType> getAvailableBreakTypesList() {
                    return new Internal.ListAdapter(this.availableBreakTypes_, BreakTypeResult.availableBreakTypes_converter_);
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
                public int getAvailableBreakTypesValue(int i2) {
                    return this.availableBreakTypes_.get(i2).intValue();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
                public List<Integer> getAvailableBreakTypesValueList() {
                    return Collections.unmodifiableList(this.availableBreakTypes_);
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public BreakTypeResult getDefaultInstanceForType() {
                    return BreakTypeResult.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_BreakTypeResult_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_BreakTypeResult_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(BreakTypeResult.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(BreakTypeResult breakTypeResult) {
                    if (breakTypeResult == BreakTypeResult.getDefaultInstance()) {
                        return this;
                    }
                    if (!breakTypeResult.availableBreakTypes_.isEmpty()) {
                        if (this.availableBreakTypes_.isEmpty()) {
                            this.availableBreakTypes_ = breakTypeResult.availableBreakTypes_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureAvailableBreakTypesIsMutable();
                            this.availableBreakTypes_.addAll(breakTypeResult.availableBreakTypes_);
                        }
                        onChanged();
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) breakTypeResult).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    BreakTypeResult breakTypeResult = null;
                    try {
                        try {
                            BreakTypeResult breakTypeResult2 = (BreakTypeResult) BreakTypeResult.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (breakTypeResult2 != null) {
                                mergeFrom(breakTypeResult2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            BreakTypeResult breakTypeResult3 = (BreakTypeResult) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                breakTypeResult = breakTypeResult3;
                                if (breakTypeResult != null) {
                                    mergeFrom(breakTypeResult);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (breakTypeResult != null) {
                            mergeFrom(breakTypeResult);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof BreakTypeResult) {
                        return mergeFrom((BreakTypeResult) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                public Builder setAvailableBreakTypes(int i2, BreakOuterClass.BreakType breakType) {
                    breakType.getClass();
                    ensureAvailableBreakTypesIsMutable();
                    this.availableBreakTypes_.set(i2, Integer.valueOf(breakType.getNumber()));
                    onChanged();
                    return this;
                }

                public Builder setAvailableBreakTypesValue(int i2, int i3) {
                    ensureAvailableBreakTypesIsMutable();
                    this.availableBreakTypes_.set(i2, Integer.valueOf(i3));
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private BreakTypeResult() {
                this.memoizedIsInitialized = (byte) -1;
                this.availableBreakTypes_ = Collections.EMPTY_LIST;
            }

            public /* synthetic */ BreakTypeResult(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private BreakTypeResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                boolean z3 = false;
                while (!z2) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    int i2 = codedInputStream.readEnum();
                                    if (!z3) {
                                        this.availableBreakTypes_ = new ArrayList();
                                        z3 = true;
                                    }
                                    this.availableBreakTypes_.add(Integer.valueOf(i2));
                                } else if (tag == 10) {
                                    int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        int i3 = codedInputStream.readEnum();
                                        if (!z3) {
                                            this.availableBreakTypes_ = new ArrayList();
                                            z3 = true;
                                        }
                                        this.availableBreakTypes_.add(Integer.valueOf(i3));
                                    }
                                    codedInputStream.popLimit(iPushLimit);
                                } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                }
                            }
                            z2 = true;
                        } catch (InvalidProtocolBufferException e2) {
                            e2.unfinishedMessage = this;
                            throw e2;
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        if (z3) {
                            this.availableBreakTypes_ = Collections.unmodifiableList(this.availableBreakTypes_);
                        }
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                if (z3) {
                    this.availableBreakTypes_ = Collections.unmodifiableList(this.availableBreakTypes_);
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ BreakTypeResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private BreakTypeResult(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static BreakTypeResult getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_BreakTypeResult_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(BreakTypeResult breakTypeResult) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(breakTypeResult);
            }

            public static BreakTypeResult parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (BreakTypeResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static BreakTypeResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BreakTypeResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BreakTypeResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static BreakTypeResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static BreakTypeResult parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (BreakTypeResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static BreakTypeResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BreakTypeResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static BreakTypeResult parseFrom(InputStream inputStream) throws IOException {
                return (BreakTypeResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static BreakTypeResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (BreakTypeResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static BreakTypeResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static BreakTypeResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static BreakTypeResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static BreakTypeResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<BreakTypeResult> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BreakTypeResult)) {
                    return super.equals(obj);
                }
                BreakTypeResult breakTypeResult = (BreakTypeResult) obj;
                return this.availableBreakTypes_.equals(breakTypeResult.availableBreakTypes_) && this.unknownFields.equals(breakTypeResult.unknownFields);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
            public BreakOuterClass.BreakType getAvailableBreakTypes(int i2) {
                return availableBreakTypes_converter_.convert(this.availableBreakTypes_.get(i2));
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
            public int getAvailableBreakTypesCount() {
                return this.availableBreakTypes_.size();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
            public List<BreakOuterClass.BreakType> getAvailableBreakTypesList() {
                return new Internal.ListAdapter(this.availableBreakTypes_, availableBreakTypes_converter_);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
            public int getAvailableBreakTypesValue(int i2) {
                return this.availableBreakTypes_.get(i2).intValue();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.BreakTypeResultOrBuilder
            public List<Integer> getAvailableBreakTypesValueList() {
                return this.availableBreakTypes_;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BreakTypeResult getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<BreakTypeResult> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int iComputeEnumSizeNoTag = 0;
                for (int i3 = 0; i3 < this.availableBreakTypes_.size(); i3++) {
                    iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(this.availableBreakTypes_.get(i3).intValue());
                }
                int iComputeUInt32SizeNoTag = getAvailableBreakTypesList().isEmpty() ? iComputeEnumSizeNoTag : CodedOutputStream.computeUInt32SizeNoTag(iComputeEnumSizeNoTag) + iComputeEnumSizeNoTag + 1;
                this.availableBreakTypesMemoizedSerializedSize = iComputeEnumSizeNoTag;
                int serializedSize = this.unknownFields.getSerializedSize() + iComputeUInt32SizeNoTag;
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (getAvailableBreakTypesCount() > 0) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + this.availableBreakTypes_.hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_BreakTypeResult_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BreakTypeResult.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new BreakTypeResult();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if (getAvailableBreakTypesList().size() > 0) {
                    codedOutputStream.writeUInt32NoTag(10);
                    codedOutputStream.writeUInt32NoTag(this.availableBreakTypesMemoizedSerializedSize);
                }
                for (int i2 = 0; i2 < this.availableBreakTypes_.size(); i2++) {
                    codedOutputStream.writeInt32NoTag(this.availableBreakTypes_.get(i2).intValue());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface BreakTypeResultOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            BreakOuterClass.BreakType getAvailableBreakTypes(int i2);

            int getAvailableBreakTypesCount();

            List<BreakOuterClass.BreakType> getAvailableBreakTypesList();

            int getAvailableBreakTypesValue(int i2);

            List<Integer> getAvailableBreakTypesValueList();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, ResultOrBuilder {
            private SingleFieldBuilderV3<BreakTypeResult, BreakTypeResult.Builder, BreakTypeResultOrBuilder> breakTypeResultBuilder_;
            private SingleFieldBuilderV3<DeltaItineraryResult, DeltaItineraryResult.Builder, DeltaItineraryResultOrBuilder> deltaItineraryResultBuilder_;
            private SingleFieldBuilderV3<EmptyResult, EmptyResult.Builder, EmptyResultOrBuilder> emptyResultBuilder_;
            private int resultCase_;
            private Object result_;
            private SingleFieldBuilderV3<ScanParcelResult, ScanParcelResult.Builder, ScanParcelResultOrBuilder> scanParcelResultBuilder_;

            private Builder() {
                this.resultCase_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.resultCase_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            private SingleFieldBuilderV3<BreakTypeResult, BreakTypeResult.Builder, BreakTypeResultOrBuilder> getBreakTypeResultFieldBuilder() {
                if (this.breakTypeResultBuilder_ == null) {
                    if (this.resultCase_ != 3) {
                        this.result_ = BreakTypeResult.getDefaultInstance();
                    }
                    this.breakTypeResultBuilder_ = new SingleFieldBuilderV3<>((BreakTypeResult) this.result_, getParentForChildren(), isClean());
                    this.result_ = null;
                }
                this.resultCase_ = 3;
                onChanged();
                return this.breakTypeResultBuilder_;
            }

            private SingleFieldBuilderV3<DeltaItineraryResult, DeltaItineraryResult.Builder, DeltaItineraryResultOrBuilder> getDeltaItineraryResultFieldBuilder() {
                if (this.deltaItineraryResultBuilder_ == null) {
                    if (this.resultCase_ != 2) {
                        this.result_ = DeltaItineraryResult.getDefaultInstance();
                    }
                    this.deltaItineraryResultBuilder_ = new SingleFieldBuilderV3<>((DeltaItineraryResult) this.result_, getParentForChildren(), isClean());
                    this.result_ = null;
                }
                this.resultCase_ = 2;
                onChanged();
                return this.deltaItineraryResultBuilder_;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_descriptor;
            }

            private SingleFieldBuilderV3<EmptyResult, EmptyResult.Builder, EmptyResultOrBuilder> getEmptyResultFieldBuilder() {
                if (this.emptyResultBuilder_ == null) {
                    if (this.resultCase_ != 1) {
                        this.result_ = EmptyResult.getDefaultInstance();
                    }
                    this.emptyResultBuilder_ = new SingleFieldBuilderV3<>((EmptyResult) this.result_, getParentForChildren(), isClean());
                    this.result_ = null;
                }
                this.resultCase_ = 1;
                onChanged();
                return this.emptyResultBuilder_;
            }

            private SingleFieldBuilderV3<ScanParcelResult, ScanParcelResult.Builder, ScanParcelResultOrBuilder> getScanParcelResultFieldBuilder() {
                if (this.scanParcelResultBuilder_ == null) {
                    if (this.resultCase_ != 4) {
                        this.result_ = ScanParcelResult.getDefaultInstance();
                    }
                    this.scanParcelResultBuilder_ = new SingleFieldBuilderV3<>((ScanParcelResult) this.result_, getParentForChildren(), isClean());
                    this.result_ = null;
                }
                this.resultCase_ = 4;
                onChanged();
                return this.scanParcelResultBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Result build() {
                Result resultBuildPartial = buildPartial();
                if (resultBuildPartial.isInitialized()) {
                    return resultBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) resultBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Result buildPartial() {
                Result result = new Result(this);
                if (this.resultCase_ == 1) {
                    SingleFieldBuilderV3<EmptyResult, EmptyResult.Builder, EmptyResultOrBuilder> singleFieldBuilderV3 = this.emptyResultBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        result.result_ = this.result_;
                    } else {
                        result.result_ = singleFieldBuilderV3.build();
                    }
                }
                if (this.resultCase_ == 2) {
                    SingleFieldBuilderV3<DeltaItineraryResult, DeltaItineraryResult.Builder, DeltaItineraryResultOrBuilder> singleFieldBuilderV4 = this.deltaItineraryResultBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        result.result_ = this.result_;
                    } else {
                        result.result_ = singleFieldBuilderV4.build();
                    }
                }
                if (this.resultCase_ == 3) {
                    SingleFieldBuilderV3<BreakTypeResult, BreakTypeResult.Builder, BreakTypeResultOrBuilder> singleFieldBuilderV5 = this.breakTypeResultBuilder_;
                    if (singleFieldBuilderV5 == null) {
                        result.result_ = this.result_;
                    } else {
                        result.result_ = singleFieldBuilderV5.build();
                    }
                }
                if (this.resultCase_ == 4) {
                    SingleFieldBuilderV3<ScanParcelResult, ScanParcelResult.Builder, ScanParcelResultOrBuilder> singleFieldBuilderV6 = this.scanParcelResultBuilder_;
                    if (singleFieldBuilderV6 == null) {
                        result.result_ = this.result_;
                    } else {
                        result.result_ = singleFieldBuilderV6.build();
                    }
                }
                result.resultCase_ = this.resultCase_;
                onBuilt();
                return result;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                this.resultCase_ = 0;
                this.result_ = null;
                return this;
            }

            public Builder clearBreakTypeResult() {
                SingleFieldBuilderV3<BreakTypeResult, BreakTypeResult.Builder, BreakTypeResultOrBuilder> singleFieldBuilderV3 = this.breakTypeResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.resultCase_ == 3) {
                        this.resultCase_ = 0;
                        this.result_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.resultCase_ == 3) {
                    this.resultCase_ = 0;
                    this.result_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearDeltaItineraryResult() {
                SingleFieldBuilderV3<DeltaItineraryResult, DeltaItineraryResult.Builder, DeltaItineraryResultOrBuilder> singleFieldBuilderV3 = this.deltaItineraryResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.resultCase_ == 2) {
                        this.resultCase_ = 0;
                        this.result_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.resultCase_ == 2) {
                    this.resultCase_ = 0;
                    this.result_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            public Builder clearEmptyResult() {
                SingleFieldBuilderV3<EmptyResult, EmptyResult.Builder, EmptyResultOrBuilder> singleFieldBuilderV3 = this.emptyResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.resultCase_ == 1) {
                        this.resultCase_ = 0;
                        this.result_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.resultCase_ == 1) {
                    this.resultCase_ = 0;
                    this.result_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo10829clearOneof(oneofDescriptor);
            }

            public Builder clearResult() {
                this.resultCase_ = 0;
                this.result_ = null;
                onChanged();
                return this;
            }

            public Builder clearScanParcelResult() {
                SingleFieldBuilderV3<ScanParcelResult, ScanParcelResult.Builder, ScanParcelResultOrBuilder> singleFieldBuilderV3 = this.scanParcelResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.resultCase_ == 4) {
                        this.resultCase_ = 0;
                        this.result_ = null;
                        onChanged();
                    }
                    return this;
                }
                if (this.resultCase_ == 4) {
                    this.resultCase_ = 0;
                    this.result_ = null;
                }
                singleFieldBuilderV3.clear$1();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public BreakTypeResult getBreakTypeResult() {
                SingleFieldBuilderV3<BreakTypeResult, BreakTypeResult.Builder, BreakTypeResultOrBuilder> singleFieldBuilderV3 = this.breakTypeResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.resultCase_ == 3 ? (BreakTypeResult) this.result_ : BreakTypeResult.getDefaultInstance();
                }
                return this.resultCase_ == 3 ? (BreakTypeResult) singleFieldBuilderV3.getMessage$1() : BreakTypeResult.getDefaultInstance();
            }

            public BreakTypeResult.Builder getBreakTypeResultBuilder() {
                return (BreakTypeResult.Builder) getBreakTypeResultFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public BreakTypeResultOrBuilder getBreakTypeResultOrBuilder() {
                SingleFieldBuilderV3<BreakTypeResult, BreakTypeResult.Builder, BreakTypeResultOrBuilder> singleFieldBuilderV3;
                int i2 = this.resultCase_;
                if (i2 != 3 || (singleFieldBuilderV3 = this.breakTypeResultBuilder_) == null) {
                    return i2 == 3 ? (BreakTypeResult) this.result_ : BreakTypeResult.getDefaultInstance();
                }
                return (BreakTypeResultOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Result getDefaultInstanceForType() {
                return Result.getDefaultInstance();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public DeltaItineraryResult getDeltaItineraryResult() {
                SingleFieldBuilderV3<DeltaItineraryResult, DeltaItineraryResult.Builder, DeltaItineraryResultOrBuilder> singleFieldBuilderV3 = this.deltaItineraryResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.resultCase_ == 2 ? (DeltaItineraryResult) this.result_ : DeltaItineraryResult.getDefaultInstance();
                }
                return this.resultCase_ == 2 ? (DeltaItineraryResult) singleFieldBuilderV3.getMessage$1() : DeltaItineraryResult.getDefaultInstance();
            }

            public DeltaItineraryResult.Builder getDeltaItineraryResultBuilder() {
                return (DeltaItineraryResult.Builder) getDeltaItineraryResultFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public DeltaItineraryResultOrBuilder getDeltaItineraryResultOrBuilder() {
                SingleFieldBuilderV3<DeltaItineraryResult, DeltaItineraryResult.Builder, DeltaItineraryResultOrBuilder> singleFieldBuilderV3;
                int i2 = this.resultCase_;
                if (i2 != 2 || (singleFieldBuilderV3 = this.deltaItineraryResultBuilder_) == null) {
                    return i2 == 2 ? (DeltaItineraryResult) this.result_ : DeltaItineraryResult.getDefaultInstance();
                }
                return (DeltaItineraryResultOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_descriptor;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public EmptyResult getEmptyResult() {
                SingleFieldBuilderV3<EmptyResult, EmptyResult.Builder, EmptyResultOrBuilder> singleFieldBuilderV3 = this.emptyResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.resultCase_ == 1 ? (EmptyResult) this.result_ : EmptyResult.getDefaultInstance();
                }
                return this.resultCase_ == 1 ? (EmptyResult) singleFieldBuilderV3.getMessage$1() : EmptyResult.getDefaultInstance();
            }

            public EmptyResult.Builder getEmptyResultBuilder() {
                return (EmptyResult.Builder) getEmptyResultFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public EmptyResultOrBuilder getEmptyResultOrBuilder() {
                SingleFieldBuilderV3<EmptyResult, EmptyResult.Builder, EmptyResultOrBuilder> singleFieldBuilderV3;
                int i2 = this.resultCase_;
                if (i2 != 1 || (singleFieldBuilderV3 = this.emptyResultBuilder_) == null) {
                    return i2 == 1 ? (EmptyResult) this.result_ : EmptyResult.getDefaultInstance();
                }
                return (EmptyResultOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public ResultCase getResultCase() {
                return ResultCase.forNumber(this.resultCase_);
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public ScanParcelResult getScanParcelResult() {
                SingleFieldBuilderV3<ScanParcelResult, ScanParcelResult.Builder, ScanParcelResultOrBuilder> singleFieldBuilderV3 = this.scanParcelResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    return this.resultCase_ == 4 ? (ScanParcelResult) this.result_ : ScanParcelResult.getDefaultInstance();
                }
                return this.resultCase_ == 4 ? (ScanParcelResult) singleFieldBuilderV3.getMessage$1() : ScanParcelResult.getDefaultInstance();
            }

            public ScanParcelResult.Builder getScanParcelResultBuilder() {
                return (ScanParcelResult.Builder) getScanParcelResultFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public ScanParcelResultOrBuilder getScanParcelResultOrBuilder() {
                SingleFieldBuilderV3<ScanParcelResult, ScanParcelResult.Builder, ScanParcelResultOrBuilder> singleFieldBuilderV3;
                int i2 = this.resultCase_;
                if (i2 != 4 || (singleFieldBuilderV3 = this.scanParcelResultBuilder_) == null) {
                    return i2 == 4 ? (ScanParcelResult) this.result_ : ScanParcelResult.getDefaultInstance();
                }
                return (ScanParcelResultOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public boolean hasBreakTypeResult() {
                return this.resultCase_ == 3;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public boolean hasDeltaItineraryResult() {
                return this.resultCase_ == 2;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public boolean hasEmptyResult() {
                return this.resultCase_ == 1;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
            public boolean hasScanParcelResult() {
                return this.resultCase_ == 4;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(Result.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeBreakTypeResult(BreakTypeResult breakTypeResult) {
                SingleFieldBuilderV3<BreakTypeResult, BreakTypeResult.Builder, BreakTypeResultOrBuilder> singleFieldBuilderV3 = this.breakTypeResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.resultCase_ != 3 || this.result_ == BreakTypeResult.getDefaultInstance()) {
                        this.result_ = breakTypeResult;
                    } else {
                        this.result_ = BreakTypeResult.newBuilder((BreakTypeResult) this.result_).mergeFrom(breakTypeResult).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.resultCase_ == 3) {
                        singleFieldBuilderV3.mergeFrom(breakTypeResult);
                    }
                    this.breakTypeResultBuilder_.setMessage(breakTypeResult);
                }
                this.resultCase_ = 3;
                return this;
            }

            public Builder mergeDeltaItineraryResult(DeltaItineraryResult deltaItineraryResult) {
                SingleFieldBuilderV3<DeltaItineraryResult, DeltaItineraryResult.Builder, DeltaItineraryResultOrBuilder> singleFieldBuilderV3 = this.deltaItineraryResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.resultCase_ != 2 || this.result_ == DeltaItineraryResult.getDefaultInstance()) {
                        this.result_ = deltaItineraryResult;
                    } else {
                        this.result_ = DeltaItineraryResult.newBuilder((DeltaItineraryResult) this.result_).mergeFrom(deltaItineraryResult).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.resultCase_ == 2) {
                        singleFieldBuilderV3.mergeFrom(deltaItineraryResult);
                    }
                    this.deltaItineraryResultBuilder_.setMessage(deltaItineraryResult);
                }
                this.resultCase_ = 2;
                return this;
            }

            public Builder mergeEmptyResult(EmptyResult emptyResult) {
                SingleFieldBuilderV3<EmptyResult, EmptyResult.Builder, EmptyResultOrBuilder> singleFieldBuilderV3 = this.emptyResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.resultCase_ != 1 || this.result_ == EmptyResult.getDefaultInstance()) {
                        this.result_ = emptyResult;
                    } else {
                        this.result_ = EmptyResult.newBuilder((EmptyResult) this.result_).mergeFrom(emptyResult).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.resultCase_ == 1) {
                        singleFieldBuilderV3.mergeFrom(emptyResult);
                    }
                    this.emptyResultBuilder_.setMessage(emptyResult);
                }
                this.resultCase_ = 1;
                return this;
            }

            public Builder mergeFrom(Result result) {
                if (result == Result.getDefaultInstance()) {
                    return this;
                }
                int i2 = AnonymousClass1.$SwitchMap$com$amazon$bunny$datamodels$commands$Commands$Result$ResultCase[result.getResultCase().ordinal()];
                if (i2 == 1) {
                    mergeEmptyResult(result.getEmptyResult());
                } else if (i2 == 2) {
                    mergeDeltaItineraryResult(result.getDeltaItineraryResult());
                } else if (i2 == 3) {
                    mergeBreakTypeResult(result.getBreakTypeResult());
                } else if (i2 == 4) {
                    mergeScanParcelResult(result.getScanParcelResult());
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) result).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Result result = null;
                try {
                    try {
                        Result result2 = (Result) Result.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (result2 != null) {
                            mergeFrom(result2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        Result result3 = (Result) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            result = result3;
                            if (result != null) {
                                mergeFrom(result);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (result != null) {
                        mergeFrom(result);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Result) {
                    return mergeFrom((Result) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeScanParcelResult(ScanParcelResult scanParcelResult) {
                SingleFieldBuilderV3<ScanParcelResult, ScanParcelResult.Builder, ScanParcelResultOrBuilder> singleFieldBuilderV3 = this.scanParcelResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if (this.resultCase_ != 4 || this.result_ == ScanParcelResult.getDefaultInstance()) {
                        this.result_ = scanParcelResult;
                    } else {
                        this.result_ = ScanParcelResult.newBuilder((ScanParcelResult) this.result_).mergeFrom(scanParcelResult).buildPartial();
                    }
                    onChanged();
                } else {
                    if (this.resultCase_ == 4) {
                        singleFieldBuilderV3.mergeFrom(scanParcelResult);
                    }
                    this.scanParcelResultBuilder_.setMessage(scanParcelResult);
                }
                this.resultCase_ = 4;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
            }

            public Builder setBreakTypeResult(BreakTypeResult.Builder builder) {
                SingleFieldBuilderV3<BreakTypeResult, BreakTypeResult.Builder, BreakTypeResultOrBuilder> singleFieldBuilderV3 = this.breakTypeResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.result_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.resultCase_ = 3;
                return this;
            }

            public Builder setBreakTypeResult(BreakTypeResult breakTypeResult) {
                SingleFieldBuilderV3<BreakTypeResult, BreakTypeResult.Builder, BreakTypeResultOrBuilder> singleFieldBuilderV3 = this.breakTypeResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    breakTypeResult.getClass();
                    this.result_ = breakTypeResult;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(breakTypeResult);
                }
                this.resultCase_ = 3;
                return this;
            }

            public Builder setDeltaItineraryResult(DeltaItineraryResult.Builder builder) {
                SingleFieldBuilderV3<DeltaItineraryResult, DeltaItineraryResult.Builder, DeltaItineraryResultOrBuilder> singleFieldBuilderV3 = this.deltaItineraryResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.result_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.resultCase_ = 2;
                return this;
            }

            public Builder setDeltaItineraryResult(DeltaItineraryResult deltaItineraryResult) {
                SingleFieldBuilderV3<DeltaItineraryResult, DeltaItineraryResult.Builder, DeltaItineraryResultOrBuilder> singleFieldBuilderV3 = this.deltaItineraryResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    deltaItineraryResult.getClass();
                    this.result_ = deltaItineraryResult;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(deltaItineraryResult);
                }
                this.resultCase_ = 2;
                return this;
            }

            public Builder setEmptyResult(EmptyResult.Builder builder) {
                SingleFieldBuilderV3<EmptyResult, EmptyResult.Builder, EmptyResultOrBuilder> singleFieldBuilderV3 = this.emptyResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.result_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.resultCase_ = 1;
                return this;
            }

            public Builder setEmptyResult(EmptyResult emptyResult) {
                SingleFieldBuilderV3<EmptyResult, EmptyResult.Builder, EmptyResultOrBuilder> singleFieldBuilderV3 = this.emptyResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    emptyResult.getClass();
                    this.result_ = emptyResult;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(emptyResult);
                }
                this.resultCase_ = 1;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
            }

            public Builder setScanParcelResult(ScanParcelResult.Builder builder) {
                SingleFieldBuilderV3<ScanParcelResult, ScanParcelResult.Builder, ScanParcelResultOrBuilder> singleFieldBuilderV3 = this.scanParcelResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.result_ = builder.build();
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.resultCase_ = 4;
                return this;
            }

            public Builder setScanParcelResult(ScanParcelResult scanParcelResult) {
                SingleFieldBuilderV3<ScanParcelResult, ScanParcelResult.Builder, ScanParcelResultOrBuilder> singleFieldBuilderV3 = this.scanParcelResultBuilder_;
                if (singleFieldBuilderV3 == null) {
                    scanParcelResult.getClass();
                    this.result_ = scanParcelResult;
                    onChanged();
                } else {
                    singleFieldBuilderV3.setMessage(scanParcelResult);
                }
                this.resultCase_ = 4;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }
        }

        public static final class DeltaItineraryResult extends GeneratedMessageV3 implements DeltaItineraryResultOrBuilder {
            public static final int ITINERARY_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private ItineraryOuterClass.Itinerary itinerary_;
            private byte memoizedIsInitialized;
            private static final DeltaItineraryResult DEFAULT_INSTANCE = new DeltaItineraryResult();
            private static final Parser<DeltaItineraryResult> PARSER = new AbstractParser<DeltaItineraryResult>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Result.DeltaItineraryResult.1
                @Override // com.google.protobuf.Parser
                public DeltaItineraryResult parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new DeltaItineraryResult(codedInputStream, extensionRegistryLite, 0);
                }
            };

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, DeltaItineraryResultOrBuilder {
                private SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> itineraryBuilder_;
                private ItineraryOuterClass.Itinerary itinerary_;

                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_DeltaItineraryResult_descriptor;
                }

                private SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> getItineraryFieldBuilder() {
                    if (this.itineraryBuilder_ == null) {
                        this.itineraryBuilder_ = new SingleFieldBuilderV3<>(getItinerary(), getParentForChildren(), isClean());
                        this.itinerary_ = null;
                    }
                    return this.itineraryBuilder_;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public DeltaItineraryResult build() {
                    DeltaItineraryResult deltaItineraryResultBuildPartial = buildPartial();
                    if (deltaItineraryResultBuildPartial.isInitialized()) {
                        return deltaItineraryResultBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) deltaItineraryResultBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public DeltaItineraryResult buildPartial() {
                    DeltaItineraryResult deltaItineraryResult = new DeltaItineraryResult(this);
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        deltaItineraryResult.itinerary_ = this.itinerary_;
                    } else {
                        deltaItineraryResult.itinerary_ = (ItineraryOuterClass.Itinerary) singleFieldBuilderV3.build();
                    }
                    onBuilt();
                    return deltaItineraryResult;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    if (this.itineraryBuilder_ == null) {
                        this.itinerary_ = null;
                        return this;
                    }
                    this.itinerary_ = null;
                    this.itineraryBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                public Builder clearItinerary() {
                    if (this.itineraryBuilder_ == null) {
                        this.itinerary_ = null;
                        onChanged();
                        return this;
                    }
                    this.itinerary_ = null;
                    this.itineraryBuilder_ = null;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public DeltaItineraryResult getDefaultInstanceForType() {
                    return DeltaItineraryResult.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_DeltaItineraryResult_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.DeltaItineraryResultOrBuilder
                public ItineraryOuterClass.Itinerary getItinerary() {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (ItineraryOuterClass.Itinerary) singleFieldBuilderV3.getMessage$1();
                    }
                    ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                    return itinerary == null ? ItineraryOuterClass.Itinerary.getDefaultInstance() : itinerary;
                }

                public ItineraryOuterClass.Itinerary.Builder getItineraryBuilder() {
                    onChanged();
                    return (ItineraryOuterClass.Itinerary.Builder) getItineraryFieldBuilder().getBuilder();
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.DeltaItineraryResultOrBuilder
                public ItineraryOuterClass.ItineraryOrBuilder getItineraryOrBuilder() {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        return (ItineraryOuterClass.ItineraryOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                    }
                    ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                    return itinerary == null ? ItineraryOuterClass.Itinerary.getDefaultInstance() : itinerary;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.DeltaItineraryResultOrBuilder
                public boolean hasItinerary() {
                    return (this.itineraryBuilder_ == null && this.itinerary_ == null) ? false : true;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_DeltaItineraryResult_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(DeltaItineraryResult.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(DeltaItineraryResult deltaItineraryResult) {
                    if (deltaItineraryResult == DeltaItineraryResult.getDefaultInstance()) {
                        return this;
                    }
                    if (deltaItineraryResult.hasItinerary()) {
                        mergeItinerary(deltaItineraryResult.getItinerary());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) deltaItineraryResult).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    DeltaItineraryResult deltaItineraryResult = null;
                    try {
                        try {
                            DeltaItineraryResult deltaItineraryResult2 = (DeltaItineraryResult) DeltaItineraryResult.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (deltaItineraryResult2 != null) {
                                mergeFrom(deltaItineraryResult2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            DeltaItineraryResult deltaItineraryResult3 = (DeltaItineraryResult) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                deltaItineraryResult = deltaItineraryResult3;
                                if (deltaItineraryResult != null) {
                                    mergeFrom(deltaItineraryResult);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (deltaItineraryResult != null) {
                            mergeFrom(deltaItineraryResult);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof DeltaItineraryResult) {
                        return mergeFrom((DeltaItineraryResult) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                public Builder mergeItinerary(ItineraryOuterClass.Itinerary itinerary) {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.mergeFrom(itinerary);
                        return this;
                    }
                    ItineraryOuterClass.Itinerary itinerary2 = this.itinerary_;
                    if (itinerary2 != null) {
                        this.itinerary_ = ItineraryOuterClass.Itinerary.newBuilder(itinerary2).mergeFrom(itinerary).buildPartial();
                    } else {
                        this.itinerary_ = itinerary;
                    }
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                public Builder setItinerary(ItineraryOuterClass.Itinerary.Builder builder) {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(builder.build());
                        return this;
                    }
                    this.itinerary_ = builder.build();
                    onChanged();
                    return this;
                }

                public Builder setItinerary(ItineraryOuterClass.Itinerary itinerary) {
                    SingleFieldBuilderV3<ItineraryOuterClass.Itinerary, ItineraryOuterClass.Itinerary.Builder, ItineraryOuterClass.ItineraryOrBuilder> singleFieldBuilderV3 = this.itineraryBuilder_;
                    if (singleFieldBuilderV3 != null) {
                        singleFieldBuilderV3.setMessage(itinerary);
                        return this;
                    }
                    itinerary.getClass();
                    this.itinerary_ = itinerary;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private DeltaItineraryResult() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ DeltaItineraryResult(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private DeltaItineraryResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 10) {
                                        ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                                        ItineraryOuterClass.Itinerary.Builder builder = itinerary != null ? itinerary.toBuilder() : null;
                                        ItineraryOuterClass.Itinerary itinerary2 = (ItineraryOuterClass.Itinerary) codedInputStream.readMessage(ItineraryOuterClass.Itinerary.parser(), extensionRegistryLite);
                                        this.itinerary_ = itinerary2;
                                        if (builder != null) {
                                            builder.mergeFrom(itinerary2);
                                            this.itinerary_ = builder.buildPartial();
                                        }
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ DeltaItineraryResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private DeltaItineraryResult(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static DeltaItineraryResult getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_DeltaItineraryResult_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(DeltaItineraryResult deltaItineraryResult) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(deltaItineraryResult);
            }

            public static DeltaItineraryResult parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (DeltaItineraryResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static DeltaItineraryResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (DeltaItineraryResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static DeltaItineraryResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static DeltaItineraryResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static DeltaItineraryResult parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (DeltaItineraryResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static DeltaItineraryResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (DeltaItineraryResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static DeltaItineraryResult parseFrom(InputStream inputStream) throws IOException {
                return (DeltaItineraryResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static DeltaItineraryResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (DeltaItineraryResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static DeltaItineraryResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static DeltaItineraryResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static DeltaItineraryResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static DeltaItineraryResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<DeltaItineraryResult> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof DeltaItineraryResult)) {
                    return super.equals(obj);
                }
                DeltaItineraryResult deltaItineraryResult = (DeltaItineraryResult) obj;
                if (hasItinerary() != deltaItineraryResult.hasItinerary()) {
                    return false;
                }
                return (!hasItinerary() || getItinerary().equals(deltaItineraryResult.getItinerary())) && this.unknownFields.equals(deltaItineraryResult.unknownFields);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public DeltaItineraryResult getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.DeltaItineraryResultOrBuilder
            public ItineraryOuterClass.Itinerary getItinerary() {
                ItineraryOuterClass.Itinerary itinerary = this.itinerary_;
                return itinerary == null ? ItineraryOuterClass.Itinerary.getDefaultInstance() : itinerary;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.DeltaItineraryResultOrBuilder
            public ItineraryOuterClass.ItineraryOrBuilder getItineraryOrBuilder() {
                return getItinerary();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<DeltaItineraryResult> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.itinerary_ != null ? CodedOutputStream.computeMessageSize(1, getItinerary()) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.DeltaItineraryResultOrBuilder
            public boolean hasItinerary() {
                return this.itinerary_ != null;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = getDescriptor().hashCode() + 779;
                if (hasItinerary()) {
                    iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getItinerary().hashCode();
                }
                int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_DeltaItineraryResult_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(DeltaItineraryResult.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new DeltaItineraryResult();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.itinerary_ != null) {
                    codedOutputStream.writeMessage(1, getItinerary());
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface DeltaItineraryResultOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            ItineraryOuterClass.Itinerary getItinerary();

            ItineraryOuterClass.ItineraryOrBuilder getItineraryOrBuilder();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            boolean hasItinerary();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public static final class EmptyResult extends GeneratedMessageV3 implements EmptyResultOrBuilder {
            private static final EmptyResult DEFAULT_INSTANCE = new EmptyResult();
            private static final Parser<EmptyResult> PARSER = new AbstractParser<EmptyResult>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Result.EmptyResult.1
                @Override // com.google.protobuf.Parser
                public EmptyResult parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new EmptyResult(codedInputStream, extensionRegistryLite, 0);
                }
            };
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, EmptyResultOrBuilder {
                private Builder() {
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_EmptyResult_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public EmptyResult build() {
                    EmptyResult emptyResultBuildPartial = buildPartial();
                    if (emptyResultBuildPartial.isInitialized()) {
                        return emptyResultBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) emptyResultBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public EmptyResult buildPartial() {
                    EmptyResult emptyResult = new EmptyResult(this);
                    onBuilt();
                    return emptyResult;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public EmptyResult getDefaultInstanceForType() {
                    return EmptyResult.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_EmptyResult_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_EmptyResult_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(EmptyResult.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(EmptyResult emptyResult) {
                    if (emptyResult == EmptyResult.getDefaultInstance()) {
                        return this;
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) emptyResult).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    EmptyResult emptyResult = null;
                    try {
                        try {
                            EmptyResult emptyResult2 = (EmptyResult) EmptyResult.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (emptyResult2 != null) {
                                mergeFrom(emptyResult2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            EmptyResult emptyResult3 = (EmptyResult) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                emptyResult = emptyResult3;
                                if (emptyResult != null) {
                                    mergeFrom(emptyResult);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (emptyResult != null) {
                            mergeFrom(emptyResult);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof EmptyResult) {
                        return mergeFrom((EmptyResult) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private EmptyResult() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public /* synthetic */ EmptyResult(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private EmptyResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag == 0 || !parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                z2 = true;
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            e2.unfinishedMessage = this;
                            throw e2;
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ EmptyResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private EmptyResult(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static EmptyResult getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_EmptyResult_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(EmptyResult emptyResult) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(emptyResult);
            }

            public static EmptyResult parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (EmptyResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static EmptyResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (EmptyResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static EmptyResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static EmptyResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static EmptyResult parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (EmptyResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static EmptyResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (EmptyResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static EmptyResult parseFrom(InputStream inputStream) throws IOException {
                return (EmptyResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static EmptyResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (EmptyResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static EmptyResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static EmptyResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static EmptyResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static EmptyResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<EmptyResult> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof EmptyResult) {
                    return this.unknownFields.equals(((EmptyResult) obj).unknownFields);
                }
                return super.equals(obj);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public EmptyResult getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<EmptyResult> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unknownFields.fields.hashCode() + ((getDescriptor().hashCode() + 779) * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_EmptyResult_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(EmptyResult.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new EmptyResult();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface EmptyResultOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public enum ResultCase implements Internal.EnumLite {
            EMPTY_RESULT(1),
            DELTA_ITINERARY_RESULT(2),
            BREAK_TYPE_RESULT(3),
            SCAN_PARCEL_RESULT(4),
            RESULT_NOT_SET(0);

            private final int value;

            ResultCase(int i2) {
                this.value = i2;
            }

            public static ResultCase forNumber(int i2) {
                if (i2 == 0) {
                    return RESULT_NOT_SET;
                }
                if (i2 == 1) {
                    return EMPTY_RESULT;
                }
                if (i2 == 2) {
                    return DELTA_ITINERARY_RESULT;
                }
                if (i2 == 3) {
                    return BREAK_TYPE_RESULT;
                }
                if (i2 != 4) {
                    return null;
                }
                return SCAN_PARCEL_RESULT;
            }

            @Deprecated
            public static ResultCase valueOf(int i2) {
                return forNumber(i2);
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public int getNumber() {
                return this.value;
            }
        }

        public static final class ScanParcelResult extends GeneratedMessageV3 implements ScanParcelResultOrBuilder {
            private static final ScanParcelResult DEFAULT_INSTANCE = new ScanParcelResult();
            private static final Parser<ScanParcelResult> PARSER = new AbstractParser<ScanParcelResult>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Result.ScanParcelResult.1
                @Override // com.google.protobuf.Parser
                public ScanParcelResult parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new ScanParcelResult(codedInputStream, extensionRegistryLite, 0);
                }
            };
            public static final int STATUS_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private int status_;

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CommandsDslBuilder, ScanParcelResultOrBuilder {
                private int status_;

                private Builder() {
                    this.status_ = 0;
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(int i2) {
                    this();
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.status_ = 0;
                    maybeForceBuilderInitialization();
                }

                public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                    this(builderParent);
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_ScanParcelResult_descriptor;
                }

                private void maybeForceBuilderInitialization() {
                    boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public ScanParcelResult build() {
                    ScanParcelResult scanParcelResultBuildPartial = buildPartial();
                    if (scanParcelResultBuildPartial.isInitialized()) {
                        return scanParcelResultBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) scanParcelResultBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public ScanParcelResult buildPartial() {
                    ScanParcelResult scanParcelResult = new ScanParcelResult(this);
                    scanParcelResult.status_ = this.status_;
                    onBuilt();
                    return scanParcelResult;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo10828clear() {
                    super.mo10828clear();
                    this.status_ = 0;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo10829clearOneof(oneofDescriptor);
                }

                public Builder clearStatus() {
                    this.status_ = 0;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo10830clone() {
                    return (Builder) super.mo10830clone();
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public ScanParcelResult getDefaultInstanceForType() {
                    return ScanParcelResult.getDefaultInstance();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_ScanParcelResult_descriptor;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.ScanParcelResultOrBuilder
                public ScanParcelResultStatus getStatus() {
                    ScanParcelResultStatus scanParcelResultStatusValueOf = ScanParcelResultStatus.valueOf(this.status_);
                    return scanParcelResultStatusValueOf == null ? ScanParcelResultStatus.UNRECOGNIZED : scanParcelResultStatusValueOf;
                }

                @Override // com.amazon.bunny.datamodels.commands.Commands.Result.ScanParcelResultOrBuilder
                public int getStatusValue() {
                    return this.status_;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_ScanParcelResult_fieldAccessorTable;
                    fieldAccessorTable.ensureFieldAccessorsInitialized(ScanParcelResult.class, Builder.class);
                    return fieldAccessorTable;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeFrom(ScanParcelResult scanParcelResult) {
                    if (scanParcelResult == ScanParcelResult.getDefaultInstance()) {
                        return this;
                    }
                    if (scanParcelResult.status_ != 0) {
                        setStatusValue(scanParcelResult.getStatusValue());
                    }
                    mo10831mergeUnknownFields(((GeneratedMessageV3) scanParcelResult).unknownFields);
                    onChanged();
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:16:0x0021  */
                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                    ScanParcelResult scanParcelResult = null;
                    try {
                        try {
                            ScanParcelResult scanParcelResult2 = (ScanParcelResult) ScanParcelResult.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (scanParcelResult2 != null) {
                                mergeFrom(scanParcelResult2);
                            }
                            return this;
                        } catch (InvalidProtocolBufferException e2) {
                            ScanParcelResult scanParcelResult3 = (ScanParcelResult) e2.unfinishedMessage;
                            try {
                                throw e2.unwrapIOException();
                            } catch (Throwable th) {
                                th = th;
                                scanParcelResult = scanParcelResult3;
                                if (scanParcelResult != null) {
                                    mergeFrom(scanParcelResult);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (scanParcelResult != null) {
                            mergeFrom(scanParcelResult);
                        }
                        throw th;
                    }
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof ScanParcelResult) {
                        return mergeFrom((ScanParcelResult) message);
                    }
                    super.mergeFrom(message);
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                    return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
                }

                public Builder setStatus(ScanParcelResultStatus scanParcelResultStatus) {
                    scanParcelResultStatus.getClass();
                    this.status_ = scanParcelResultStatus.getNumber();
                    onChanged();
                    return this;
                }

                public Builder setStatusValue(int i2) {
                    this.status_ = i2;
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }
            }

            private ScanParcelResult() {
                this.memoizedIsInitialized = (byte) -1;
                this.status_ = 0;
            }

            public /* synthetic */ ScanParcelResult(Builder builder) {
                this((GeneratedMessageV3.Builder<?>) builder);
            }

            private ScanParcelResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                this();
                extensionRegistryLite.getClass();
                UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
                boolean z2 = false;
                while (!z2) {
                    try {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 8) {
                                        this.status_ = codedInputStream.readEnum();
                                    } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                    }
                                }
                                z2 = true;
                            } catch (InvalidProtocolBufferException e2) {
                                e2.unfinishedMessage = this;
                                throw e2;
                            }
                        } catch (IOException e3) {
                            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                            invalidProtocolBufferException.unfinishedMessage = this;
                            throw invalidProtocolBufferException;
                        }
                    } catch (Throwable th) {
                        this.unknownFields = builderNewBuilder.build();
                        makeExtensionsImmutable();
                        throw th;
                    }
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
            }

            public /* synthetic */ ScanParcelResult(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
                this(codedInputStream, extensionRegistryLite);
            }

            private ScanParcelResult(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static ScanParcelResult getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_ScanParcelResult_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(ScanParcelResult scanParcelResult) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(scanParcelResult);
            }

            public static ScanParcelResult parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (ScanParcelResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static ScanParcelResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ScanParcelResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static ScanParcelResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static ScanParcelResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static ScanParcelResult parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (ScanParcelResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static ScanParcelResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ScanParcelResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            public static ScanParcelResult parseFrom(InputStream inputStream) throws IOException {
                return (ScanParcelResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static ScanParcelResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (ScanParcelResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static ScanParcelResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static ScanParcelResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static ScanParcelResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static ScanParcelResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static Parser<ScanParcelResult> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ScanParcelResult)) {
                    return super.equals(obj);
                }
                ScanParcelResult scanParcelResult = (ScanParcelResult) obj;
                return this.status_ == scanParcelResult.status_ && this.unknownFields.equals(scanParcelResult.unknownFields);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public ScanParcelResult getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<ScanParcelResult> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int serializedSize = this.unknownFields.getSerializedSize() + (this.status_ != ScanParcelResultStatus.UNKNOWN_SCAN_ERROR.getNumber() ? CodedOutputStream.computeEnumSize(1, this.status_) : 0);
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.ScanParcelResultOrBuilder
            public ScanParcelResultStatus getStatus() {
                ScanParcelResultStatus scanParcelResultStatusValueOf = ScanParcelResultStatus.valueOf(this.status_);
                return scanParcelResultStatusValueOf == null ? ScanParcelResultStatus.UNRECOGNIZED : scanParcelResultStatusValueOf;
            }

            @Override // com.amazon.bunny.datamodels.commands.Commands.Result.ScanParcelResultOrBuilder
            public int getStatusValue() {
                return this.status_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.unknownFields.fields.hashCode() + ((((((getDescriptor().hashCode() + 779) * 37) + 1) * 53) + this.status_) * 29);
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_ScanParcelResult_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(ScanParcelResult.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                byte b2 = this.memoizedIsInitialized;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent, 0);
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new ScanParcelResult();
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                int i2 = 0;
                return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                if (this.status_ != ScanParcelResultStatus.UNKNOWN_SCAN_ERROR.getNumber()) {
                    codedOutputStream.writeInt32(1, this.status_);
                }
                this.unknownFields.writeTo(codedOutputStream);
            }
        }

        public interface ScanParcelResultOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            ScanParcelResultStatus getStatus();

            int getStatusValue();

            @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        public enum ScanParcelResultStatus implements ProtocolMessageEnum {
            UNKNOWN_SCAN_ERROR(0),
            SUCCESS(1),
            NOT_CURRENT_STOP_ERROR(2),
            NO_PARCELS_FOR_SUBSTOP_PRESENT_ERROR(3),
            NO_MATCHING_PARCEL_ERROR(4),
            UNEXPECTED_ERROR(5),
            UNRECOGNIZED(-1);

            public static final int NOT_CURRENT_STOP_ERROR_VALUE = 2;
            public static final int NO_MATCHING_PARCEL_ERROR_VALUE = 4;
            public static final int NO_PARCELS_FOR_SUBSTOP_PRESENT_ERROR_VALUE = 3;
            public static final int SUCCESS_VALUE = 1;
            public static final int UNEXPECTED_ERROR_VALUE = 5;
            public static final int UNKNOWN_SCAN_ERROR_VALUE = 0;
            private final int value;
            private static final Internal.EnumLiteMap<ScanParcelResultStatus> internalValueMap = new Internal.EnumLiteMap<ScanParcelResultStatus>() { // from class: com.amazon.bunny.datamodels.commands.Commands.Result.ScanParcelResultStatus.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public ScanParcelResultStatus findValueByNumber(int i2) {
                    return ScanParcelResultStatus.forNumber(i2);
                }
            };
            private static final ScanParcelResultStatus[] VALUES = values();

            ScanParcelResultStatus(int i2) {
                this.value = i2;
            }

            public static ScanParcelResultStatus forNumber(int i2) {
                if (i2 == 0) {
                    return UNKNOWN_SCAN_ERROR;
                }
                if (i2 == 1) {
                    return SUCCESS;
                }
                if (i2 == 2) {
                    return NOT_CURRENT_STOP_ERROR;
                }
                if (i2 == 3) {
                    return NO_PARCELS_FOR_SUBSTOP_PRESENT_ERROR;
                }
                if (i2 == 4) {
                    return NO_MATCHING_PARCEL_ERROR;
                }
                if (i2 != 5) {
                    return null;
                }
                return UNEXPECTED_ERROR;
            }

            public static final Descriptors.EnumDescriptor getDescriptor() {
                return Result.getDescriptor().getEnumTypes().get(0);
            }

            public static Internal.EnumLiteMap<ScanParcelResultStatus> internalGetValueMap() {
                return internalValueMap;
            }

            @Deprecated
            public static ScanParcelResultStatus valueOf(int i2) {
                return forNumber(i2);
            }

            public static ScanParcelResultStatus valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.type != getDescriptor()) {
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
                int i2 = enumValueDescriptor.index;
                return i2 == -1 ? UNRECOGNIZED : VALUES[i2];
            }

            public final Descriptors.EnumDescriptor getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            public final Descriptors.EnumValueDescriptor getValueDescriptor() {
                if (this != UNRECOGNIZED) {
                    return getDescriptor().getValues().get(ordinal());
                }
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
        }

        private Result() {
            this.resultCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public /* synthetic */ Result(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        private Result(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                EmptyResult.Builder builder = this.resultCase_ == 1 ? ((EmptyResult) this.result_).toBuilder() : null;
                                MessageLite message = codedInputStream.readMessage(EmptyResult.parser(), extensionRegistryLite);
                                this.result_ = message;
                                if (builder != null) {
                                    builder.mergeFrom((EmptyResult) message);
                                    this.result_ = builder.buildPartial();
                                }
                                this.resultCase_ = 1;
                            } else if (tag == 18) {
                                DeltaItineraryResult.Builder builder2 = this.resultCase_ == 2 ? ((DeltaItineraryResult) this.result_).toBuilder() : null;
                                MessageLite message2 = codedInputStream.readMessage(DeltaItineraryResult.parser(), extensionRegistryLite);
                                this.result_ = message2;
                                if (builder2 != null) {
                                    builder2.mergeFrom((DeltaItineraryResult) message2);
                                    this.result_ = builder2.buildPartial();
                                }
                                this.resultCase_ = 2;
                            } else if (tag == 26) {
                                BreakTypeResult.Builder builder3 = this.resultCase_ == 3 ? ((BreakTypeResult) this.result_).toBuilder() : null;
                                MessageLite message3 = codedInputStream.readMessage(BreakTypeResult.parser(), extensionRegistryLite);
                                this.result_ = message3;
                                if (builder3 != null) {
                                    builder3.mergeFrom((BreakTypeResult) message3);
                                    this.result_ = builder3.buildPartial();
                                }
                                this.resultCase_ = 3;
                            } else if (tag == 34) {
                                ScanParcelResult.Builder builder4 = this.resultCase_ == 4 ? ((ScanParcelResult) this.result_).toBuilder() : null;
                                MessageLite message4 = codedInputStream.readMessage(ScanParcelResult.parser(), extensionRegistryLite);
                                this.result_ = message4;
                                if (builder4 != null) {
                                    builder4.mergeFrom((ScanParcelResult) message4);
                                    this.result_ = builder4.buildPartial();
                                }
                                this.resultCase_ = 4;
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e2) {
                        e2.unfinishedMessage = this;
                        throw e2;
                    } catch (IOException e3) {
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                        invalidProtocolBufferException.unfinishedMessage = this;
                        throw invalidProtocolBufferException;
                    }
                } catch (Throwable th) {
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public /* synthetic */ Result(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private Result(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.resultCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Result getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Result result) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(result);
        }

        public static Result parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Result) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Result parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Result) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Result parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Result parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Result parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Result) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Result parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Result) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Result parseFrom(InputStream inputStream) throws IOException {
            return (Result) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Result parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Result) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Result parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Result parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Result parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Result parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<Result> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return super.equals(obj);
            }
            Result result = (Result) obj;
            if (!getResultCase().equals(result.getResultCase())) {
                return false;
            }
            int i2 = this.resultCase_;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4 && !getScanParcelResult().equals(result.getScanParcelResult())) {
                            return false;
                        }
                    } else if (!getBreakTypeResult().equals(result.getBreakTypeResult())) {
                        return false;
                    }
                } else if (!getDeltaItineraryResult().equals(result.getDeltaItineraryResult())) {
                    return false;
                }
            } else if (!getEmptyResult().equals(result.getEmptyResult())) {
                return false;
            }
            return this.unknownFields.equals(result.unknownFields);
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public BreakTypeResult getBreakTypeResult() {
            return this.resultCase_ == 3 ? (BreakTypeResult) this.result_ : BreakTypeResult.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public BreakTypeResultOrBuilder getBreakTypeResultOrBuilder() {
            return this.resultCase_ == 3 ? (BreakTypeResult) this.result_ : BreakTypeResult.getDefaultInstance();
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public Result getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public DeltaItineraryResult getDeltaItineraryResult() {
            return this.resultCase_ == 2 ? (DeltaItineraryResult) this.result_ : DeltaItineraryResult.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public DeltaItineraryResultOrBuilder getDeltaItineraryResultOrBuilder() {
            return this.resultCase_ == 2 ? (DeltaItineraryResult) this.result_ : DeltaItineraryResult.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public EmptyResult getEmptyResult() {
            return this.resultCase_ == 1 ? (EmptyResult) this.result_ : EmptyResult.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public EmptyResultOrBuilder getEmptyResultOrBuilder() {
            return this.resultCase_ == 1 ? (EmptyResult) this.result_ : EmptyResult.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Result> getParserForType() {
            return PARSER;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public ResultCase getResultCase() {
            return ResultCase.forNumber(this.resultCase_);
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public ScanParcelResult getScanParcelResult() {
            return this.resultCase_ == 4 ? (ScanParcelResult) this.result_ : ScanParcelResult.getDefaultInstance();
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public ScanParcelResultOrBuilder getScanParcelResultOrBuilder() {
            return this.resultCase_ == 4 ? (ScanParcelResult) this.result_ : ScanParcelResult.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeMessageSize = this.resultCase_ == 1 ? CodedOutputStream.computeMessageSize(1, (EmptyResult) this.result_) : 0;
            if (this.resultCase_ == 2) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, (DeltaItineraryResult) this.result_);
            }
            if (this.resultCase_ == 3) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(3, (BreakTypeResult) this.result_);
            }
            if (this.resultCase_ == 4) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(4, (ScanParcelResult) this.result_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeMessageSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public boolean hasBreakTypeResult() {
            return this.resultCase_ == 3;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public boolean hasDeltaItineraryResult() {
            return this.resultCase_ == 2;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public boolean hasEmptyResult() {
            return this.resultCase_ == 1;
        }

        @Override // com.amazon.bunny.datamodels.commands.Commands.ResultOrBuilder
        public boolean hasScanParcelResult() {
            return this.resultCase_ == 4;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int iM;
            int iHashCode;
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = getDescriptor().hashCode() + 779;
            int i3 = this.resultCase_;
            if (i3 == 1) {
                iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 1, 53);
                iHashCode = getEmptyResult().hashCode();
            } else if (i3 == 2) {
                iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 2, 53);
                iHashCode = getDeltaItineraryResult().hashCode();
            } else {
                if (i3 != 3) {
                    if (i3 == 4) {
                        iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 4, 53);
                        iHashCode = getScanParcelResult().hashCode();
                    }
                    int iHashCode3 = this.unknownFields.fields.hashCode() + (iHashCode2 * 29);
                    this.memoizedHashCode = iHashCode3;
                    return iHashCode3;
                }
                iM = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode2, 37, 3, 53);
                iHashCode = getBreakTypeResult().hashCode();
            }
            iHashCode2 = iM + iHashCode;
            int iHashCode4 = this.unknownFields.fields.hashCode() + (iHashCode2 * 29);
            this.memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = Commands.internal_static_com_amazon_bunny_datamodels_commands_Result_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Result.class, Builder.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.memoizedIsInitialized;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, 0);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Result();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.resultCase_ == 1) {
                codedOutputStream.writeMessage(1, (EmptyResult) this.result_);
            }
            if (this.resultCase_ == 2) {
                codedOutputStream.writeMessage(2, (DeltaItineraryResult) this.result_);
            }
            if (this.resultCase_ == 3) {
                codedOutputStream.writeMessage(3, (BreakTypeResult) this.result_);
            }
            if (this.resultCase_ == 4) {
                codedOutputStream.writeMessage(4, (ScanParcelResult) this.result_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface ResultOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        Result.BreakTypeResult getBreakTypeResult();

        Result.BreakTypeResultOrBuilder getBreakTypeResultOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        Result.DeltaItineraryResult getDeltaItineraryResult();

        Result.DeltaItineraryResultOrBuilder getDeltaItineraryResultOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Result.EmptyResult getEmptyResult();

        Result.EmptyResultOrBuilder getEmptyResultOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        Result.ResultCase getResultCase();

        Result.ScanParcelResult getScanParcelResult();

        Result.ScanParcelResultOrBuilder getScanParcelResultOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasBreakTypeResult();

        boolean hasDeltaItineraryResult();

        boolean hasEmptyResult();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasScanParcelResult();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_amazon_bunny_datamodels_commands_Command_descriptor = descriptor2;
        internal_static_com_amazon_bunny_datamodels_commands_Command_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"BunnyAuthorizeCbl", "BunnyRequestItinerary", "BunnyBreakStarted", "BunnyRequestBreakTypes", "BunnyBreakEnded", "BunnyParkingAlert", "BunnyPpsIssue", "BunnyParkingBrakeIssue", "BunnyRequestScanParcel", "RabbitUpdateItinerary", "RabbitRequestDisassociate", "RabbitUpdateItineraryV2", "RabbitBreakStarted", "RabbitBreakEnded", "RabbitAvailableBreakTypes", "RabbitPpsIssue", "Command"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyAuthorizeCBL_descriptor = descriptor3;
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyAuthorizeCBL_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Code"});
        Descriptors.Descriptor descriptor4 = descriptor2.getNestedTypes().get(1);
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestScanParcelForSubstop_descriptor = descriptor4;
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestScanParcelForSubstop_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"StopId", "SubstopId", "Barcode"});
        Descriptors.Descriptor descriptor5 = descriptor2.getNestedTypes().get(2);
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestItinerary_descriptor = descriptor5;
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestItinerary_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"BunnyBaseUuid"});
        Descriptors.Descriptor descriptor6 = descriptor2.getNestedTypes().get(3);
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakStarted_descriptor = descriptor6;
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakStarted_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Break"});
        Descriptors.Descriptor descriptor7 = descriptor2.getNestedTypes().get(4);
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakEnded_descriptor = descriptor7;
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyBreakEnded_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Break"});
        Descriptors.Descriptor descriptor8 = descriptor2.getNestedTypes().get(5);
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingAlert_descriptor = descriptor8;
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingAlert_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"PpsAlert"});
        Descriptors.Descriptor descriptor9 = descriptor2.getNestedTypes().get(6);
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestBreakTypes_descriptor = descriptor9;
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyRequestBreakTypes_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[0]);
        Descriptors.Descriptor descriptor10 = descriptor2.getNestedTypes().get(7);
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyReportPPSIssue_descriptor = descriptor10;
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyReportPPSIssue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"LastActionTime"});
        Descriptors.Descriptor descriptor11 = descriptor2.getNestedTypes().get(8);
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingBrakeIssue_descriptor = descriptor11;
        internal_static_com_amazon_bunny_datamodels_commands_Command_BunnyParkingBrakeIssue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[0]);
        Descriptors.Descriptor descriptor12 = descriptor2.getNestedTypes().get(9);
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItinerary_descriptor = descriptor12;
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItinerary_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"Itinerary"});
        Descriptors.Descriptor descriptor13 = descriptor2.getNestedTypes().get(10);
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItineraryV2_descriptor = descriptor13;
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitUpdateItineraryV2_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor13, new String[]{"Itinerary"});
        Descriptors.Descriptor descriptor14 = descriptor2.getNestedTypes().get(11);
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitRequestDisassociate_descriptor = descriptor14;
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitRequestDisassociate_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor14, new String[0]);
        Descriptors.Descriptor descriptor15 = descriptor2.getNestedTypes().get(12);
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakStarted_descriptor = descriptor15;
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakStarted_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor15, new String[]{"Break"});
        Descriptors.Descriptor descriptor16 = descriptor2.getNestedTypes().get(13);
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakEnded_descriptor = descriptor16;
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitBreakEnded_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor16, new String[0]);
        Descriptors.Descriptor descriptor17 = descriptor2.getNestedTypes().get(14);
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitAvailableBreakTypes_descriptor = descriptor17;
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitAvailableBreakTypes_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor17, new String[]{"AvailableBreakTypes"});
        Descriptors.Descriptor descriptor18 = descriptor2.getNestedTypes().get(15);
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitReportPPSIssue_descriptor = descriptor18;
        internal_static_com_amazon_bunny_datamodels_commands_Command_RabbitReportPPSIssue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor18, new String[]{"LastActionTime"});
        Descriptors.Descriptor descriptor19 = getDescriptor().getMessageTypes().get(1);
        internal_static_com_amazon_bunny_datamodels_commands_Result_descriptor = descriptor19;
        internal_static_com_amazon_bunny_datamodels_commands_Result_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor19, new String[]{"EmptyResult", "DeltaItineraryResult", "BreakTypeResult", "ScanParcelResult", "Result"});
        Descriptors.Descriptor descriptor20 = descriptor19.getNestedTypes().get(0);
        internal_static_com_amazon_bunny_datamodels_commands_Result_EmptyResult_descriptor = descriptor20;
        internal_static_com_amazon_bunny_datamodels_commands_Result_EmptyResult_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor20, new String[0]);
        Descriptors.Descriptor descriptor21 = descriptor19.getNestedTypes().get(1);
        internal_static_com_amazon_bunny_datamodels_commands_Result_DeltaItineraryResult_descriptor = descriptor21;
        internal_static_com_amazon_bunny_datamodels_commands_Result_DeltaItineraryResult_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor21, new String[]{"Itinerary"});
        Descriptors.Descriptor descriptor22 = descriptor19.getNestedTypes().get(2);
        internal_static_com_amazon_bunny_datamodels_commands_Result_BreakTypeResult_descriptor = descriptor22;
        internal_static_com_amazon_bunny_datamodels_commands_Result_BreakTypeResult_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor22, new String[]{"AvailableBreakTypes"});
        Descriptors.Descriptor descriptor23 = descriptor19.getNestedTypes().get(3);
        internal_static_com_amazon_bunny_datamodels_commands_Result_ScanParcelResult_descriptor = descriptor23;
        internal_static_com_amazon_bunny_datamodels_commands_Result_ScanParcelResult_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor23, new String[]{"Status"});
        Descriptors.Descriptor descriptor24 = getDescriptor().getMessageTypes().get(2);
        internal_static_com_amazon_bunny_datamodels_commands_ExecutionCommandWrapper_descriptor = descriptor24;
        internal_static_com_amazon_bunny_datamodels_commands_ExecutionCommandWrapper_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor24, new String[]{JsonDocumentFields.POLICY_ID, "Command"});
        Descriptors.Descriptor descriptor25 = getDescriptor().getMessageTypes().get(3);
        internal_static_com_amazon_bunny_datamodels_commands_ExecutionResultWrapper_descriptor = descriptor25;
        internal_static_com_amazon_bunny_datamodels_commands_ExecutionResultWrapper_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor25, new String[]{JsonDocumentFields.POLICY_ID, CommunicationMetricFailedReason.SUCCESS, "ErrorMsg", "Result"});
        TimestampProto.getDescriptor();
        ItineraryOuterClass.getDescriptor();
        BreakOuterClass.getDescriptor();
        PpsAlert.getDescriptor();
    }

    private Commands() {
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
