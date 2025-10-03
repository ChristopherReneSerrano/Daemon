public abstract class Process {
    private int pid;
    private String name;
    public Process(int pid, String name) { this.pid = pid; this.name = name; }
    public int getPid() { return pid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public abstract String execute();
    public String execute(int cycles) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cycles; i++) {
            sb.append(execute());
            if (i < cycles - 1) sb.append(" | ");
        }
        return sb.toString();
    }
    public String toString() { return "Process{" + "pid=" + pid + ", name='" + name + "'}"; }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Process other = (Process) obj;
        return this.pid == other.pid;
    }
    public int hashCode() { return Integer.valueOf(pid).hashCode(); }
}