package com.amazon.rabbit.issuecenter.view.viewmodel;

import com.amazon.rabbit.lapin.stringservice.StringKeyV2;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: StringKey.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b2\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5¨\u00066"}, d2 = {"Lcom/amazon/rabbit/issuecenter/view/viewmodel/StringKey;", "Lcom/amazon/rabbit/lapin/stringservice/StringKeyV2;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TITLE", "HOME_REPORT_ISSUE_TITLE", "HOME_REPORT_ISSUE_DESCRIPTION", "HOME_BLOCKS_EMPTY_HEADER", "HOME_BLOCKS_EMPTY_DESCRIPTION", "HOME_APPEALS_EMPTY_DESCRIPTION", "HOME_BLOCKS_HEADER", "HOME_APPEALS_HEADER", "SEE_ALL", "APPEAL_STATUS_PENDING", "APPEAL_STATUS_APPROVED", "APPEAL_STATUS_REJECTED", "APPEAL_FILTER_ALL", "BLOCKS_TITLE", "BLOCK_CANT_FIND_NOTE_BUTTON", "BLOCK_CANT_FIND_NOTE_DETAILS", "BLOCK_CANT_FIND_NOTE_LINK", "BLOCKS_DATE_DESCENDING", "BLOCKS_DATE_ASCENDING", "APPEALS_TITLE", "APPEAL_INFO_NOTE", "TITLE_ISSUE_DETAIL", "ISSUE_DETAIL_REQUEST_ID", "ISSUE_DETAIL_REJECTED", "ISSUE_DETAIL_REJECTED_DESCRIPTION", "ISSUE_DETAIL_APPROVED", "ISSUE_DETAIL_APPROVED_DESCRIPTION", "NEED_MORE_HELP", "CHAT_WITH_SUPPORT", "TITLE_REPORT_ISSUE", "GO_BACK", "NEXT", "REPORT_SUMMARY", "SUBMIT", "SUBMITTING_BACK_TOAST_TITLE", "SUBMITTING_BACK_TOAST_MESSAGE", "SUCCESS_SUBMIT_HEADER", "SUCCESS_SUBMIT_DESCRIPTION", "TITLE_SYSTEM_ERROR", "SUBMIT_ERROR_HEADER", "SUBMIT_ERROR_DESCRIPTION", "GO_BACK_TO_HOME", "GENERAL_ERROR_HEADER", "GENERAL_ERROR_DESCRIPTION", "TRY_AGAIN", "IssueCenter-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum StringKey implements StringKeyV2 {
    TITLE("Title"),
    HOME_REPORT_ISSUE_TITLE("Home_ReportIssue_Title"),
    HOME_REPORT_ISSUE_DESCRIPTION("Home_ReportIssue_Description"),
    HOME_BLOCKS_EMPTY_HEADER("Home_Blocks_Empty_Header"),
    HOME_BLOCKS_EMPTY_DESCRIPTION("Home_Blocks_Empty_Description"),
    HOME_APPEALS_EMPTY_DESCRIPTION("Home_Appeals_Empty_Description"),
    HOME_BLOCKS_HEADER("Home_Blocks_Header"),
    HOME_APPEALS_HEADER("Home_Appeals_Header"),
    SEE_ALL("See_All"),
    APPEAL_STATUS_PENDING("Appeal_Status_Pending"),
    APPEAL_STATUS_APPROVED("Appeal_Status_Approved"),
    APPEAL_STATUS_REJECTED("Appeal_Status_Rejected"),
    APPEAL_FILTER_ALL("Appeal_Filter_All"),
    BLOCKS_TITLE("Blocks_Title"),
    BLOCK_CANT_FIND_NOTE_BUTTON("Block_Cant_Find_Note_Button"),
    BLOCK_CANT_FIND_NOTE_DETAILS("Block_Cant_Find_Note_Details"),
    BLOCK_CANT_FIND_NOTE_LINK("Block_Cant_Find_Note_Link"),
    BLOCKS_DATE_DESCENDING("Blocks_Date_Descending"),
    BLOCKS_DATE_ASCENDING("Blocks_Date_Ascending"),
    APPEALS_TITLE("Appeals_Title"),
    APPEAL_INFO_NOTE("Appeal_Info_Note"),
    TITLE_ISSUE_DETAIL("Title_Issue_Detail"),
    ISSUE_DETAIL_REQUEST_ID("Issue_Detail_Request_Id"),
    ISSUE_DETAIL_REJECTED("Issue_Detail_Rejected"),
    ISSUE_DETAIL_REJECTED_DESCRIPTION("Issue_Detail_Rejected_Description"),
    ISSUE_DETAIL_APPROVED("Issue_Detail_Approved"),
    ISSUE_DETAIL_APPROVED_DESCRIPTION("Issue_Detail_Approved_Description"),
    NEED_MORE_HELP("Need_More_Help"),
    CHAT_WITH_SUPPORT("Chat_With_Support"),
    TITLE_REPORT_ISSUE("Title_Report_Issue"),
    GO_BACK("Go_Back"),
    NEXT("Next"),
    REPORT_SUMMARY("Report_Summary"),
    SUBMIT("Submit"),
    SUBMITTING_BACK_TOAST_TITLE("Submitting_Back_Toast_Title"),
    SUBMITTING_BACK_TOAST_MESSAGE("Submitting_Back_Toast_Message"),
    SUCCESS_SUBMIT_HEADER("Success_Submit_Header"),
    SUCCESS_SUBMIT_DESCRIPTION("Success_Submit_Description"),
    TITLE_SYSTEM_ERROR("Title_System_Error"),
    SUBMIT_ERROR_HEADER("Submit_Error_Header"),
    SUBMIT_ERROR_DESCRIPTION("Submit_Error_Description"),
    GO_BACK_TO_HOME("Go_Back_To_Home"),
    GENERAL_ERROR_HEADER("General_Error_Header"),
    GENERAL_ERROR_DESCRIPTION("General_Error_Description"),
    TRY_AGAIN("Try_Again");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    StringKey(String str) {
        this.value = str;
    }

    public static EnumEntries<StringKey> getEntries() {
        return $ENTRIES;
    }

    @Override // com.amazon.rabbit.lapin.stringservice.StringKeyV2
    public String getValue() {
        return this.value;
    }
}
