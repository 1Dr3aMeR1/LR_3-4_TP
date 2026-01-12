package patterns.singleton;

public class AppConfig {

    private static AppConfig instance;

    private String env;
    private int param1;
    private float param2;
    private String description;

    private AppConfig() {}

    public static AppConfig getInstance() {
        if(instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    //геттеры и сеттеры
    public String getEnv() {
        return env;
    }
    public void setEnv(String env) {
        this.env = env;
    }

    public int getParam1() {
        return param1;
    }
    public void setParam1(int param1) {
        this.param1 = param1;
    }

    public float getParam2() {
        return param2;
    }
    public void setParam2(float param2) {
        this.param2 = param2;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public void printConfig() {
        System.out.println("##Конфиг приложения##");
        System.out.println("Env: " + env);
        System.out.println("Param1: " + param1);
        System.out.println("Param2: " + param2);
        System.out.println("Description: " + description);
    }
}


