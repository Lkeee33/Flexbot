package com.amazon.rabbit.android.presentation.widget.tree;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.rabbit.android.onroad.core.containers.ContainerColor;
import com.amazon.rabbit.android.presentation.scan.ScanListAdapter;
import com.amazon.rabbit.android.presentation.util.ContainerUtil;
import com.amazon.rabbit.itinerarycontract.tr.ContainerDetails;
import com.amazon.rabbit.itinerarycontract.tr.ExternalContainerType;
import com.amazon.rds.bagid.RDSBagId;
import com.google.common.collect.Iterables;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes27.dex */
public class ContainerItem extends ScanItem {
    public static final String DUMMY_CONTAINER_NAME = "NOT_IN_CONTAINER";

    @Nullable
    private final ContainerColor containerColor;
    private final ExternalContainerType externalContainerType;
    private boolean hasContainer;
    private boolean hasOVPackages;
    private ScanListAdapter.PackageItemHwcIconOnClickListener hwcIconOnClickListener;
    private final Set<String> hwcStrings;
    private boolean isComminglingGroceryGuidanceActive;
    private final boolean isContainerColorVisible;
    private boolean isPackageCountVisible;
    private final String location;
    private final String name;
    private int ovPackageCount;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.presentation.widget.tree.ContainerItem$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor;

        static {
            int[] iArr = new int[ContainerColor.values().length];
            $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor = iArr;
            try {
                iArr[ContainerColor.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.GRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.NAVY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.PINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.BLACK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.BROWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.GREEN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.WHITE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.ORANGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.PURPLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[ContainerColor.YELLOW.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public ContainerItem(String str, ItemNode.ViewType viewType, String str2, String str3, boolean z2, ExternalContainerType externalContainerType) {
        super(str, viewType);
        boolean z3 = false;
        this.isPackageCountVisible = false;
        this.hasContainer = false;
        this.hasOVPackages = false;
        this.ovPackageCount = 0;
        this.isComminglingGroceryGuidanceActive = false;
        this.hwcStrings = new HashSet();
        this.name = str2;
        this.location = str3;
        ContainerColor containerColorFromContainerName = ContainerColor.fromContainerName(str2);
        this.containerColor = containerColorFromContainerName;
        if (containerColorFromContainerName != null && z2) {
            z3 = true;
        }
        this.isContainerColorVisible = z3;
        this.externalContainerType = externalContainerType;
    }

    public static ContainerItem createDummyContainerItem(ItemNode.ViewType viewType) {
        return new ContainerItem(null, viewType, DUMMY_CONTAINER_NAME, null, false, ExternalContainerType.BAG);
    }

    public static ContainerItem createFromContainerDetails(ContainerDetails containerDetails, ItemNode.ViewType viewType, boolean z2) {
        return new ContainerItem(ContainerUtil.getSanitizedScannableId(containerDetails), viewType, containerDetails.name, containerDetails.location, z2, containerDetails.externalContainerType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$containsHwcItems$0(ItemNode itemNode) {
        return (itemNode instanceof PackageItem) && ((PackageItem) itemNode).isHandleWithCare();
    }

    @Override // com.amazon.rabbit.android.presentation.widget.tree.ScanItem, com.amazon.rabbit.android.presentation.widget.tree.ItemNode, com.amazon.rabbit.android.presentation.widget.tree.ItemNodeVisitable
    public void accept(@NonNull ItemNodeVisitor itemNodeVisitor) {
        itemNodeVisitor.visit(this);
    }

    @Override // com.amazon.rabbit.android.presentation.widget.tree.ItemNode
    public void addChild(ItemNode itemNode) {
        super.addChild(itemNode);
        if (itemNode instanceof PackageItem) {
            PackageItem packageItem = (PackageItem) itemNode;
            if (packageItem.isHandleWithCare()) {
                this.hwcStrings.add(packageItem.handleWithCareString);
            }
        }
    }

    public boolean containsHwcItems() {
        return Iterables.any(this.children, new ContainerItem$$ExternalSyntheticLambda0());
    }

    public RDSBagId.BagIdColor getBagIdColor() {
        if (getContainerColor() == null) {
            return null;
        }
        switch (AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$onroad$core$containers$ContainerColor[getContainerColor().ordinal()]) {
            case 1:
                return RDSBagId.BagIdColor.RED;
            case 2:
                return RDSBagId.BagIdColor.GRAY;
            case 3:
                return RDSBagId.BagIdColor.NAVY;
            case 4:
                return RDSBagId.BagIdColor.PINK;
            case 5:
                return RDSBagId.BagIdColor.BLACK;
            case 6:
                return RDSBagId.BagIdColor.BROWN;
            case 7:
                return RDSBagId.BagIdColor.GREEN;
            case 8:
                return RDSBagId.BagIdColor.WHITE;
            case 9:
                return RDSBagId.BagIdColor.ORANGE;
            case 10:
                return RDSBagId.BagIdColor.PURPLE;
            case 11:
                return RDSBagId.BagIdColor.YELLOW;
            default:
                return null;
        }
    }

    @Nullable
    public ContainerColor getContainerColor() {
        return this.containerColor;
    }

    public ScanListAdapter.PackageItemHwcIconOnClickListener getHwcIconOnClickListener() {
        return this.hwcIconOnClickListener;
    }

    public Set<String> getHwcStrings() {
        return this.hwcStrings;
    }

    public String getLocation() {
        return this.location;
    }

    public String getName() {
        return this.name;
    }

    public int getOVPackageCount() {
        return this.ovPackageCount;
    }

    public String getShortName(Context context) {
        return this.externalContainerType == ExternalContainerType.CART ? ContainerUtil.cartContainerShortName(context, this.name) : this.name;
    }

    public boolean hasContainer() {
        return this.hasContainer;
    }

    public boolean hasOVPackages() {
        return this.hasOVPackages;
    }

    public boolean isComminglingGroceryGuidanceActive() {
        return this.isComminglingGroceryGuidanceActive;
    }

    public boolean isContainerColorVisible() {
        return this.isContainerColorVisible;
    }

    public boolean isPackageCountVisible() {
        return this.isPackageCountVisible;
    }

    public void setHasContainer(boolean z2) {
        this.hasContainer = z2;
    }

    public void setHasOVPackages(boolean z2) {
        this.hasOVPackages = z2;
    }

    public void setHwcIconOnClickListener(ScanListAdapter.PackageItemHwcIconOnClickListener packageItemHwcIconOnClickListener) {
        this.hwcIconOnClickListener = packageItemHwcIconOnClickListener;
    }

    public void setIsComminglingGroceryGuidanceActive(boolean z2) {
        this.isComminglingGroceryGuidanceActive = z2;
    }

    public void setOVPackageCount(int i2) {
        this.ovPackageCount = i2;
    }

    public void setPackageCountVisible(boolean z2) {
        this.isPackageCountVisible = z2;
    }
}
