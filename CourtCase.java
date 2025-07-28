public class CourtCase {
    int caseId;
    String caseTitle;
    String caseType;
    String plaintiff;
    String defendant;
    String judgeName;
    String hearingDate;
    String status;
    boolean isCriminalCase;

    public CourtCase(int caseId, String caseTitle, String caseType, String plaintiff, String defendant, String judgeName, String hearingDate, String status, boolean isCriminalCase) {
        this.caseId = caseId;
        this.caseTitle = caseTitle;
        this.caseType = caseType;
        this.plaintiff = plaintiff;
        this.defendant = defendant;
        this.judgeName = judgeName;
        this.hearingDate = hearingDate;
        this.status = status;
        this.isCriminalCase = isCriminalCase;
    }

    public void getCaseInfo() {
        System.out.println("Case ID: " + caseId);
        System.out.println("Title: " + caseTitle);
        System.out.println("Type: " + caseType);
        System.out.println("Plaintiff: " + plaintiff);
        System.out.println("Defendant: " + defendant);
        System.out.println("Judge: " + judgeName);
        System.out.println("Hearing Date: " + hearingDate);
        System.out.println("Status: " + status);
        System.out.println("Criminal Case: " + isCriminalCase);
        System.out.println("-----------------------------------------");
    }
}
