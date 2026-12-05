package SystemDesign;

import java.util.List;

public class DbConnectionPool {
    private String url;
    private int maxPoolSize;
    private String password;
    private List<String> connections;

    public DbConnectionPool(String url, int maxPoolSize, String password, List<String> connections) {
        this.url = url;
        this.maxPoolSize = maxPoolSize;
        this.password = password;
        this.connections = connections;
    }
}
