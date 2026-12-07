class Task {
    private String title;
    private String status = "待办";

    public Task(String title) { this.title = title; }

    public String getTitle() { return title; }
    public String getStatus() { return status; }

    // 封装的价值：set 里做校验
    public void setStatus(String status) {
        if (!status.equals("待办") && !status.equals("进行中") && !status.equals("已完成")) {
            throw new IllegalArgumentException("非法状态：" + status);
        }
        this.status = status;
    }

    public void doTask() {
        System.out.println(title + "：执行中");
    }
}

class BugTask extends Task {          // 继承
    public BugTask(String title) { super(title); }

    @Override
    public void doTask() {            // 重写：子类特化行为
        System.out.println(getTitle() + "：复现Bug并修复");
    }
}

class FeatureTask extends Task {
    public FeatureTask(String title) { super(title); }

    @Override
    public void doTask() {
        System.out.println(getTitle() + "：开发新功能");
    }
}

public class OopDemo {
    public static void main(String[] args) {
        // 多态：父类引用装不同子类对象
        Task[] tasks = {
                new Task("通用任务"),
                new BugTask("修复登录Bug"),
                new FeatureTask("开发提醒功能")
        };

        for (Task t : tasks) {
            t.doTask();               // 同一行代码，三种不同行为
        }

        tasks[1].setStatus("已完成");
        System.out.println(tasks[1].getTitle() + " 状态：" + tasks[1].getStatus());

        try {
            tasks[1].setStatus("随便写");
        } catch (IllegalArgumentException e) {
            System.out.println("校验拦截：" + e.getMessage());
        }
    }
}
