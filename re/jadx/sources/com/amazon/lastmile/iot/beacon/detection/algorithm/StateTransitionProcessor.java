package com.amazon.lastmile.iot.beacon.detection.algorithm;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.lastmile.iot.beacon.detection.data.BeaconDataTable;
import com.amazon.lastmile.iot.beacon.detection.data.BeaconDataTableMap;
import com.amazon.lastmile.iot.beacon.detection.data.BeaconSignalData;
import com.amazon.lastmile.iot.beacon.detection.data.BeaconState;
import com.amazon.lastmile.iot.beacon.detection.data.BeaconStateData;
import com.amazon.lastmile.iot.beacon.detection.info.BeaconInfo;
import com.amazon.lastmile.iot.beacon.detection.logging.BLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes25.dex */
public class StateTransitionProcessor {
    private static final String TAG = "StateTranProcessor";
    private List<BeaconInfo> mBeaconInfoList;
    private BeaconDataTableMap<BeaconStateData> mBeaconStateTranDataMap;
    private Map<BeaconInfo, StateMonitor> mStateMonitorMap = new HashMap();

    /* JADX INFO: renamed from: com.amazon.lastmile.iot.beacon.detection.algorithm.StateTransitionProcessor$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$lastmile$iot$beacon$detection$data$BeaconState;

        static {
            int[] iArr = new int[BeaconState.values().length];
            $SwitchMap$com$amazon$lastmile$iot$beacon$detection$data$BeaconState = iArr;
            try {
                iArr[BeaconState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$lastmile$iot$beacon$detection$data$BeaconState[BeaconState.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$lastmile$iot$beacon$detection$data$BeaconState[BeaconState.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$lastmile$iot$beacon$detection$data$BeaconState[BeaconState.OUT_BOUNDARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class StateMonitor {
        private BeaconInfo mBeaconInfo;
        private int mInRssiThreshold;
        private int mNoSignalOutLatency;
        private int mOutRssiThreshold;
        private int mStateTransLatency;
        private long mDetectEntryTime = 0;
        private long mLastSignalTime = 0;
        private BeaconState mCurrentState = BeaconState.IDLE;

        public StateMonitor(BeaconInfo beaconInfo) {
            this.mBeaconInfo = beaconInfo;
            this.mInRssiThreshold = beaconInfo.getBeaconParameters().getInRssiThreshold();
            this.mOutRssiThreshold = this.mBeaconInfo.getBeaconParameters().getOutRssiThreshold();
            this.mStateTransLatency = this.mBeaconInfo.getBeaconParameters().getStateTranLatencyInMs();
            this.mNoSignalOutLatency = this.mBeaconInfo.getBeaconParameters().getNoSignalLatencyInMs();
        }

        public void execute(BeaconDataTable<BeaconSignalData> beaconDataTable) {
            List<T> latestDataEntries = beaconDataTable.readLatestDataEntries();
            long jCurrentTimeMillis = System.currentTimeMillis();
            BeaconState beaconState = this.mCurrentState;
            if (!latestDataEntries.isEmpty()) {
                this.mLastSignalTime = ((BeaconSignalData) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, latestDataEntries)).getTimeStamp();
            }
            if (jCurrentTimeMillis - this.mLastSignalTime > this.mNoSignalOutLatency) {
                BeaconState beaconState2 = BeaconState.IDLE;
                if (this.mCurrentState != beaconState2) {
                    StateTransitionProcessor.this.mBeaconStateTranDataMap.getDataTable(this.mBeaconInfo).addDataEntries(new BeaconStateData(jCurrentTimeMillis, this.mCurrentState, beaconState2));
                    this.mCurrentState = beaconState2;
                    return;
                }
                return;
            }
            for (T t2 : latestDataEntries) {
                long timeStamp = t2.getTimeStamp();
                int rssi = t2.getRssi();
                int i2 = AnonymousClass1.$SwitchMap$com$amazon$lastmile$iot$beacon$detection$data$BeaconState[this.mCurrentState.ordinal()];
                if (i2 == 1) {
                    beaconState = rssi < this.mInRssiThreshold ? BeaconState.OUT : BeaconState.IN;
                } else if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            if (rssi > this.mOutRssiThreshold) {
                                beaconState = BeaconState.IN;
                            } else if (timeStamp - this.mDetectEntryTime >= this.mStateTransLatency) {
                                beaconState = BeaconState.OUT;
                                this.mDetectEntryTime = 0L;
                            }
                        }
                    } else if (rssi < this.mOutRssiThreshold) {
                        beaconState = BeaconState.OUT_BOUNDARY;
                        this.mDetectEntryTime = timeStamp;
                    }
                } else if (rssi >= this.mInRssiThreshold) {
                    beaconState = BeaconState.IN;
                }
                if (this.mCurrentState != beaconState) {
                    StateTransitionProcessor.this.mBeaconStateTranDataMap.getDataTable(this.mBeaconInfo).addDataEntries(new BeaconStateData(jCurrentTimeMillis, this.mCurrentState, beaconState));
                    this.mCurrentState = beaconState;
                }
            }
        }
    }

    public StateTransitionProcessor(List<BeaconInfo> list, BeaconDataTableMap<BeaconStateData> beaconDataTableMap) {
        this.mBeaconStateTranDataMap = beaconDataTableMap;
        this.mBeaconInfoList = list;
        for (BeaconInfo beaconInfo : this.mBeaconInfoList) {
            this.mStateMonitorMap.put(beaconInfo, new StateMonitor(beaconInfo));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void process(BeaconDataTableMap<BeaconSignalData> beaconDataTableMap) {
        if (beaconDataTableMap == null) {
            BLog.e(TAG, "Signal data map is null");
            return;
        }
        for (BeaconInfo beaconInfo : this.mBeaconInfoList) {
            BeaconDataTable<T> dataTable = beaconDataTableMap.getDataTable(beaconInfo);
            if (dataTable != 0) {
                this.mStateMonitorMap.get(beaconInfo).execute(dataTable);
            }
        }
    }
}
