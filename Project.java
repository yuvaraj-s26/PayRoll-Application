package JavaAssign;

public class Project {
    private int projectId;
    private String name;
    private String client;
    private double billableRate;

    public Project(int projectId, String name, String client, double billableRate) {
        this.projectId = projectId;
        this.name = name;
        this.client = client;
        this.billableRate = billableRate;
    }

    public String getName() { return name; }
    public String getClient() { return client; }
    public double getBillableRate() { return billableRate; }
}

