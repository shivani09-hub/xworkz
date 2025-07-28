public class CourtCaseRunner {
    public static void main(String[] args) {
        CourtCase case1 = new CourtCase(101, "State vs John", "Criminal", "State", "John Doe", "Justice Rao", "2025-07-25", "Pending", true);
        case1.getCaseInfo();

        CourtCase case2 = new CourtCase(102, "Alice vs Bob", "Civil", "Alice", "Bob", "Justice Meena", "2025-08-10", "Open", false);
        case2.getCaseInfo();

        CourtCase case3 = new CourtCase(103, "XYZ Ltd vs ABC Inc", "Corporate", "XYZ Ltd", "ABC Inc", "Justice Shah", "2025-07-30", "Scheduled", false);
        case3.getCaseInfo();

        CourtCase case4 = new CourtCase(104, "Union vs Ramesh", "Criminal", "Union", "Ramesh", "Justice Kumar", "2025-08-02", "Under Investigation", true);
        case4.getCaseInfo();

        CourtCase case5 = new CourtCase(105, "Mohan vs Railway Dept", "Civil", "Mohan", "Railway Dept", "Justice Naik", "2025-08-14", "Judgment Reserved", false);
        case5.getCaseInfo();
    }
}
