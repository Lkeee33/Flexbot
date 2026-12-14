package com.amazon.lastmile.iot.beacon.detection.algorithm.signal;

import com.amazon.lastmile.iot.beacon.detection.data.BeaconDataTable;
import com.amazon.lastmile.iot.beacon.detection.data.BeaconDataTableMap;
import com.amazon.lastmile.iot.beacon.detection.data.BeaconSignalData;
import com.amazon.lastmile.iot.beacon.detection.info.BeaconInfo;
import java.util.List;

/* JADX INFO: loaded from: classes25.dex */
public class MovingAverageSignalAlgo implements SignalProcessingAlgorithm {
    private static final String TAG = "MovingAvgSignalAlgo";
    private static final int TIME_INTERVAL_IN_MS = 2000;
    private List<BeaconInfo> mBeaconInfoList;
    private int mNumSample;
    private BeaconDataTableMap<BeaconSignalData> mOutputSignalDataMap;

    public MovingAverageSignalAlgo(List<BeaconInfo> list, int i2) {
        this.mBeaconInfoList = list;
        this.mNumSample = i2;
        this.mOutputSignalDataMap = new BeaconDataTableMap<>(list);
    }

    @Override // com.amazon.lastmile.iot.beacon.detection.algorithm.signal.SignalProcessingAlgorithm
    public BeaconDataTableMap<BeaconSignalData> getProcessedDataTable() {
        return this.mOutputSignalDataMap;
    }

    @Override // com.amazon.lastmile.iot.beacon.detection.algorithm.signal.SignalProcessingAlgorithm
    public void process(BeaconDataTableMap<BeaconSignalData> beaconDataTableMap) {
        for (BeaconInfo beaconInfo : this.mBeaconInfoList) {
            BeaconDataTable<T> dataTable = beaconDataTableMap.getDataTable(beaconInfo);
            if (dataTable != 0) {
                List latestDataEntries = dataTable.readLatestDataEntries();
                List dataEntries = dataTable.getDataEntries();
                for (int size = dataEntries.size() - latestDataEntries.size(); size < dataEntries.size(); size++) {
                    long timeStamp = ((BeaconSignalData) dataEntries.get(size)).getTimeStamp();
                    int i2 = 0;
                    int rssi = 0;
                    for (int i3 = size; i3 >= 0 && i2 < this.mNumSample && timeStamp - ((BeaconSignalData) dataEntries.get(i3)).getTimeStamp() <= 2000; i3--) {
                        rssi += ((BeaconSignalData) dataEntries.get(i3)).getRssi();
                        i2++;
                    }
                    this.mOutputSignalDataMap.getDataTable(beaconInfo).addDataEntries(new BeaconSignalData(((BeaconSignalData) dataEntries.get(size)).getTimeStamp(), (int) Math.round(((double) rssi) / ((double) i2))));
                }
            }
        }
    }
}
