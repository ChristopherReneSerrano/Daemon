import java.util.ArrayList;
import java.util.List;
public class ProcessManager {
    private List<Process> processes;
    public ProcessManager() { processes = new ArrayList<>(); }
    public void addProcess(Process process) { if (!processes.contains(process)) processes.add(process); }
    public void addProcess(int pid, String name, String extra, int value) {
        if ("cpu".equalsIgnoreCase(extra)) addProcess(new CpuProcess(pid, name, value));
        else if ("io".equalsIgnoreCase(extra)) addProcess(new IoProcess(pid, name, "device" + value, value));
        else if ("daemon".equalsIgnoreCase(extra)) addProcess(new DaemonProcess(pid, name, "service" + value, value));
    }
    public List<String> runAll() {
        List<String> logs = new ArrayList<>();
        for (Process p : processes) logs.add(p.execute());
        return logs;
    }
    public String runByPid(int pid) {
        for (Process p : processes) if (p.getPid() == pid) return p.execute();
        return "Process with pid=" + pid + " not found";
    }
    public List<Process> getProcesses() { return new ArrayList<>(processes); }
}