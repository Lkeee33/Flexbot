package com.amazon.rabbit.android.presentation.widget.tree;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.deg.TransportRequestConverter;
import com.amazon.rabbit.android.data.handlewithcare.HandleWithCareManager;
import com.amazon.rabbit.android.data.model.SortAssistLabelData;
import com.amazon.rabbit.android.data.ptrs.model.LabelExtensionsKt;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequestHelper;
import com.amazon.rabbit.android.data.returns.TransportRequestExtensionsKt;
import com.amazon.rabbit.android.presentation.scan.ScanListAdapter;
import com.amazon.rabbit.android.presentation.util.ContainerUtil;
import com.amazon.rabbit.android.presentation.util.TransportRequestUtil;
import com.amazon.rabbit.android.util.StringUtils;
import com.amazon.rabbit.itinerarycontract.ItineraryTransportRequest;
import com.amazon.rabbit.itinerarycontract.tr.ContainerDetails;
import com.amazon.rabbit.itinerarycontract.tr.TRObjectBoxAttributes;
import java.util.List;

/* JADX INFO: loaded from: classes27.dex */
public class PackageItem extends ScanItem {
    private static final String HTRC_LABEL = "HTRC ";
    private static final int LOCAL_RUSH_RETAIL_SCANNABLE_ID_LENGTH = 3;
    private final TRObjectBoxAttributes boxAttributes;
    private String customerName;
    protected String handleWithCareString;
    private final boolean hasRVPSuppressed;
    private ScanListAdapter.PackageItemHwcIconOnClickListener hwcIconOnClickListener;
    protected Boolean isFromAMXLStation;
    private boolean isHwcEnabled;
    private boolean isLocalRushRetail;
    private boolean isLocationVisible;
    private boolean isPackageIdVisible;
    private boolean isSSDOrder;
    protected String location;
    protected String packageDisplayLabel;
    protected SortAssistLabelData sortAssistLabelData;
    protected String sortZone;
    private String visibleScannableId;

    public PackageItem(String str, String str2, String str3, String str4, String str5, boolean z2, ItemNode.ViewType viewType, @Nullable TRObjectBoxAttributes tRObjectBoxAttributes, @Nullable SortAssistLabelData sortAssistLabelData, @Nullable String str6, @Nullable Boolean bool, Boolean bool2, Boolean bool3, boolean z3) {
        super(str, viewType);
        this.isHwcEnabled = true;
        this.isLocationVisible = false;
        this.isPackageIdVisible = false;
        this.isSSDOrder = false;
        this.packageDisplayLabel = str2;
        this.handleWithCareString = str3;
        this.location = str4;
        this.customerName = str5;
        this.visibleScannableId = StringUtils.getVisibleScannableId(str, z2);
        this.boxAttributes = tRObjectBoxAttributes;
        this.sortAssistLabelData = sortAssistLabelData;
        this.sortZone = str6;
        this.isFromAMXLStation = bool;
        this.isSSDOrder = bool2.booleanValue();
        this.isLocalRushRetail = bool3.booleanValue();
        this.hasRVPSuppressed = z3;
    }

    public static PackageItem createFromTr(@NonNull TransportRequest transportRequest, boolean z2, ItemNode.ViewType viewType, boolean z3) {
        return initializeToCreateFromTr(transportRequest, z2, viewType, false, z3);
    }

    public static PackageItem createFromTr(@NonNull ItineraryTransportRequest itineraryTransportRequest, boolean z2, ItemNode.ViewType viewType, boolean z3) {
        return createFromTr(TransportRequestConverter.toTransportRequest(itineraryTransportRequest), z2, viewType, z3);
    }

    public static PackageItem createFromTrForPUBRFlow(@NonNull TransportRequest transportRequest, boolean z2, ItemNode.ViewType viewType, boolean z3, boolean z4) {
        return initializeToCreateFromTr(transportRequest, z2, viewType, z3, z4);
    }

    public static PackageItem createSpooIdPackageItemFromTr(@NonNull TransportRequest transportRequest, boolean z2, ItemNode.ViewType viewType, boolean z3) {
        String str;
        if (transportRequest == null) {
            throw new NullPointerException("tr is marked non-null but is null");
        }
        String clientObjectDisplayLabel = transportRequest.getTrClientMetadata().getClientObjectDisplayLabel();
        List<ContainerDetails> containers = transportRequest.getContainers();
        return new PackageItem(transportRequest.getVerifiedDeliverySpooId(), clientObjectDisplayLabel, getHandleWithCareInfoString(transportRequest), (containers == null || containers.isEmpty() || containers.get(0).location == null || org.apache.commons.lang3.StringUtils.isEmpty(containers.get(0).location)) ? "" : containers.get(0).location, (!TransportRequestHelper.isDiverted(transportRequest) || (str = transportRequest.getDestinationAddress().address.name) == null) ? "" : str, z2, viewType, transportRequest.getBoxAttributes(), LabelExtensionsKt.getSortAssistLabelData(transportRequest), LabelExtensionsKt.getSortZone(transportRequest), Boolean.valueOf(z3), Boolean.valueOf(TransportRequestExtensionsKt.isSsdOrder(transportRequest)), Boolean.valueOf(TransportRequestExtensionsKt.isLocalRushRetail(transportRequest)), TransportRequestExtensionsKt.hasCustomerReturnVerificationSuppressed(transportRequest));
    }

    public static String getHandleWithCareInfoString(TransportRequest transportRequest) {
        if (!TransportRequestUtil.isHandleWithCareTR(transportRequest)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        List<String> htrcsForHwcInfo = HandleWithCareManager.getHtrcsForHwcInfo(transportRequest.getHandleWithCareInformation());
        if (!htrcsForHwcInfo.isEmpty()) {
            for (String str : htrcsForHwcInfo) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(HTRC_LABEL);
                sb.append(str);
            }
        }
        List<String> unidsForHwcInfo = HandleWithCareManager.getUnidsForHwcInfo(transportRequest.getHandleWithCareInformation());
        if (!unidsForHwcInfo.isEmpty()) {
            for (String str2 : unidsForHwcInfo) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(str2);
            }
        }
        return sb.toString();
    }

    public static PackageItem initializeToCreateFromTr(@NonNull TransportRequest transportRequest, boolean z2, ItemNode.ViewType viewType, boolean z3, boolean z4) {
        String str;
        String str2;
        if (transportRequest == null) {
            throw new NullPointerException("tr is marked non-null but is null");
        }
        String clientObjectDisplayLabel = transportRequest.getTrClientMetadata().getClientObjectDisplayLabel();
        ContainerDetails firstNonCartContainer = !z3 ? ContainerUtil.getFirstNonCartContainer(transportRequest.getContainers()) : null;
        return new PackageItem(TransportRequestHelper.getAssociatedGenericLabel(transportRequest) != null ? TransportRequestHelper.getAssociatedGenericLabel(transportRequest) : transportRequest.getScannableId(), clientObjectDisplayLabel, getHandleWithCareInfoString(transportRequest), (firstNonCartContainer == null || (str2 = firstNonCartContainer.location) == null || org.apache.commons.lang3.StringUtils.isEmpty(str2)) ? "" : firstNonCartContainer.location, (!TransportRequestHelper.isDiverted(transportRequest) || (str = transportRequest.getDestinationAddress().address.name) == null) ? "" : str, z2, viewType, transportRequest.getBoxAttributes(), LabelExtensionsKt.getSortAssistLabelData(transportRequest), LabelExtensionsKt.getSortZone(transportRequest), Boolean.valueOf(z4), Boolean.valueOf(TransportRequestExtensionsKt.isSsdOrder(transportRequest)), Boolean.valueOf(TransportRequestExtensionsKt.isLocalRushRetail(transportRequest)), TransportRequestExtensionsKt.hasCustomerReturnVerificationSuppressed(transportRequest));
    }

    @Override // com.amazon.rabbit.android.presentation.widget.tree.ScanItem, com.amazon.rabbit.android.presentation.widget.tree.ItemNode, com.amazon.rabbit.android.presentation.widget.tree.ItemNodeVisitable
    public void accept(@NonNull ItemNodeVisitor itemNodeVisitor) {
        if (itemNodeVisitor == null) {
            throw new NullPointerException("visitor is marked non-null but is null");
        }
        itemNodeVisitor.visit(this);
    }

    @Nullable
    public TRObjectBoxAttributes getBoxAttributes() {
        return this.boxAttributes;
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public String getHandleWithCareString() {
        return this.handleWithCareString;
    }

    public ScanListAdapter.PackageItemHwcIconOnClickListener getHwcIconOnClickListener() {
        return this.hwcIconOnClickListener;
    }

    public String getLocation() {
        return this.location;
    }

    public String getPackageDisplayLabel() {
        return this.packageDisplayLabel;
    }

    public String getSortAssistId() {
        SortAssistLabelData sortAssistLabelData = this.sortAssistLabelData;
        if (sortAssistLabelData != null) {
            return sortAssistLabelData.getText();
        }
        return null;
    }

    public SortAssistLabelData getSortAssistLabelData() {
        return this.sortAssistLabelData;
    }

    public String getVisibleScannableId() {
        return this.visibleScannableId;
    }

    public String getVisibleScannableId(WeblabManager weblabManager) {
        if (!isLocalRushRetail() || this.visibleScannableId.length() <= 3) {
            return getVisibleScannableId();
        }
        String str = this.visibleScannableId;
        return str.substring(str.length() - 3);
    }

    public boolean hasRVPSuppressed() {
        return this.hasRVPSuppressed;
    }

    public boolean isHandleWithCare() {
        return !TextUtils.isEmpty(this.handleWithCareString) && this.isHwcEnabled;
    }

    public boolean isLocalRushRetail() {
        return this.isLocalRushRetail;
    }

    public boolean isLocationVisible() {
        return this.isLocationVisible;
    }

    public boolean isPackageIdVisible() {
        return this.isPackageIdVisible;
    }

    public boolean isSSDOrder() {
        return this.isSSDOrder;
    }

    public void setHandleWithCareEnabled(boolean z2) {
        this.isHwcEnabled = z2;
    }

    public void setHwcIconOnClickListener(@Nullable ScanListAdapter.PackageItemHwcIconOnClickListener packageItemHwcIconOnClickListener) {
        this.hwcIconOnClickListener = packageItemHwcIconOnClickListener;
    }

    public void setLocationVisible(boolean z2) {
        this.isLocationVisible = z2;
    }

    public void setPackageIdVisible(boolean z2) {
        this.isPackageIdVisible = z2;
    }
}
