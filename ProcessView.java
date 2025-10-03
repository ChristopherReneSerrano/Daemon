import java.util.List;
public class ProcessView {
    public String getHeader() { return "=== Process Simulator ==="; }
    public String getProcessListView(List<Process> processes) {
        StringBuilder sb = new StringBuilder();
        sb.append("Registered processes:\n");
        for (Process p : processes) sb.append("- ").append(p.toString()).append("\n");
        return sb.toString();
    }
    public String formatLog(List<String> logs) {
        StringBuilder sb = new StringBuilder();
        sb.append("Execution log:\n");
        for (String s : logs) sb.append(s).append("\n");
        return sb.toString();
    }
}