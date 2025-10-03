public class DaemonProcess extends Process {
    private String serviceName;
    private int interval;
    public DaemonProcess(int pid, String name, String serviceName, int interval) {
        super(pid, name);
        this.serviceName = serviceName;
        this.interval = interval;
    }
    public String getServiceName() { return serviceName; }
    public int getInterval() { return interval; }
    public String execute() {
        return "Daemon Process pid=" + getPid() + " name=" + getName() + " service=" + serviceName + " -> running every " + interval + "s";
    }
}