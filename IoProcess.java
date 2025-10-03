public class IoProcess extends Process {
    private String device;
    private int waitTime;
    public IoProcess(int pid, String name, String device, int waitTime) {
        super(pid, name);
        this.device = device;
        this.waitTime = waitTime;
    }
    public String getDevice() { return device; }
    public int getWaitTime() { return waitTime; }
    public String execute() {
        return "IO Process pid=" + getPid() + " name=" + getName() + " device=" + device + " -> io wait=" + waitTime + "ms";
    }
    public String execute(boolean blocking) {
        if (blocking) return "IO Process pid=" + getPid() + " name=" + getName() + " device=" + device + " -> blocking io";
        else return "IO Process pid=" + getPid() + " name=" + getName() + " device=" + device + " -> non-blocking io";
    }
}