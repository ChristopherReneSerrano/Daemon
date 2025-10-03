public class CpuProcess extends Process {
    private int computeLoad;
    public CpuProcess(int pid, String name, int computeLoad) {
        super(pid, name);
        this.computeLoad = computeLoad;
    }
    public int getComputeLoad() { return computeLoad; }
    public String execute() {
        return "CPU Process pid=" + getPid() + " name=" + getName() + " computeLoad=" + computeLoad + " -> computing";
    }
    public String execute(int cycles) {
        return "CPU Process pid=" + getPid() + " name=" + getName() + " computeLoad=" + computeLoad + " -> cycles=" + cycles;
    }
}