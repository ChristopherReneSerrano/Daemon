import java.util.List;
public class Main {
    public static void main(String[] args) {
        ProcessManager manager = new ProcessManager();
        ProcessView view = new ProcessView();
        manager.addProcess(new CpuProcess(1, "compiler", 80));
        manager.addProcess(new IoProcess(2, "diskWriter", "disk0", 120));
        manager.addProcess(new DaemonProcess(3, "logger", "eventLogger", 30));
        manager.addProcess(4, "backgroundTask", "daemon", 15);
        manager.addProcess(5, "render", "cpu", 95);
        System.out.println(view.getHeader());
        System.out.println(view.getProcessListView(manager.getProcesses()));
        List<String> logs = manager.runAll();
        System.out.println(view.formatLog(logs));
        System.out.println("Run specific pid 2:");
        System.out.println(manager.runByPid(2));
        System.out.println("Run cpu pid 5 with overloaded cycles:");
        Process p5 = null;
        for (Process p : manager.getProcesses()) if (p.getPid() == 5) p5 = p;
        if (p5 != null) System.out.println(p5.execute(3));
    }
}